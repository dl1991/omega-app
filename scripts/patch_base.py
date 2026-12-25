#!/usr/bin/env python3
"""
在 apktool 解出来的原版 1.0.8 目录上打 omega 扩展挂点（幂等：已打过的跳过）。
锚点找不到就报错退出，绝不静默跳过 —— 挂点清单见 docs/HOOKS.md。

用法: patch_base.py <apktool 解包目录> <ext assets 目录>
"""
import glob
import os
import re
import shutil
import sys

BASE = sys.argv[1]
ASSETS = sys.argv[2]
EXT = "Lcom/omega/ext/OmegaExt;"
MARK = "# omega-ext hook"


def find(rel):
    hits = glob.glob(os.path.join(BASE, "smali*", rel))
    if len(hits) != 1:
        sys.exit(f"[patch] 找不到唯一文件 {rel}: {hits}")
    return hits[0]


def read(p):
    with open(p, encoding="utf-8") as f:
        return f.read()


def write(p, s):
    with open(p, "w", encoding="utf-8") as f:
        f.write(s)


def method_span(src, header_regex, path):
    m = re.search(header_regex, src, re.M)
    if not m:
        sys.exit(f"[patch] {path} 里找不到方法 {header_regex}")
    end = src.find(".end method", m.end())
    return m.start(), end


def after_locals(src, start, end, insert, path, tag):
    body = src[start:end]
    if f"{MARK} {tag}" in body:
        print(f"[patch] {tag} 已打过，跳过")
        return src
    lm = re.search(r"^\s*\.locals \d+\s*$", body, re.M)
    if not lm:
        sys.exit(f"[patch] {path} {tag}: 没有 .locals")
    pos = start + lm.end()
    return src[:pos] + f"\n\n    {MARK} {tag}\n" + insert + src[pos:]


# H1 MinisApp.onCreate：super.onCreate() 之后 init
p = find("com/openminis/app/MinisApp.smali")
s = read(p)
st, en = method_span(s, r"^\.method public onCreate\(\)V", p)
if f"{MARK} H1" not in s[st:en]:
    anchor = "invoke-super/range {p0 .. p0}, Landroid/app/Application;->onCreate()V"
    i = s.find(anchor, st, en)
    if i < 0:
        anchor = "invoke-super {p0}, Landroid/app/Application;->onCreate()V"
        i = s.find(anchor, st, en)
    if i < 0:
        sys.exit("[patch] H1 找不到 super.onCreate()")
    j = i + len(anchor)
    s = s[:j] + f"\n\n    {MARK} H1\n    invoke-static/range {{p0 .. p0}}, {EXT}->init(Landroid/app/Application;)V\n" + s[j:]
    write(p, s)
    print("[patch] H1 ok")

# H2 OmegaGlassBar 开头：hideTabBar() 为真直接返回（不画底部任务栏）
p = find("com/openminis/app/ui/glass/GlassTabBarKt.smali")
s = read(p)
st, en = method_span(s, r"^\.method private static final OmegaGlassBar\(Lcom/openminis/app/ui/glass/GlassTab;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II\)V", p)
s = after_locals(s, st, en,
                 f"    invoke-static {{}}, {EXT}->hideTabBar()Z\n    move-result v0\n    if-eqz v0, :omega_show_bar\n    return-void\n    :omega_show_bar\n",
                 p, "H2")
# H3 getGlassTabBarHeight：隐藏时高度给 0，内容不留底部空白
st, en = method_span(s, r"^\.method public static final getGlassTabBarHeight\(\)F", p)
body = s[st:en]
if f"{MARK} H3" not in body:
    old = "sget v0, Lcom/openminis/app/ui/glass/GlassTabBarKt;->GlassTabBarHeight:F"
    k = s.find(old, st, en)
    if k < 0:
        sys.exit("[patch] H3 锚点不在")
    k += len(old)
    s = s[:k] + f"\n\n    {MARK} H3\n    invoke-static {{v0}}, {EXT}->tabBarHeight(F)F\n    move-result v0\n" + s[k:]
    print("[patch] H3 ok")
write(p, s)
print("[patch] H2 ok")

# H4 GlassDrawerHost 开头：拿 NavHostController
p = find("com/openminis/app/ui/glass/GlassNavigationKt.smali")
s = read(p)
st, en = method_span(s, r"^\.method public static final GlassDrawerHost\(Landroidx/navigation/NavHostController;", p)
s = after_locals(s, st, en, f"    invoke-static/range {{p0 .. p0}}, {EXT}->attachNav(Ljava/lang/Object;)V\n", p, "H4")
write(p, s)
print("[patch] H4 ok")

# H5 子智能体提示词：getInstructions() → OmegaExt.instructionsFor(def)（角色设定 + 当前工作模式）
H5 = [
    ("com/openminis/app/ui/chat/ChatViewModel.smali", 1),
    ("com/openminis/app/ui/chat/ChatViewModel$executeDelegateTask$childVm$1.smali", 1),
]
pat = re.compile(r"invoke-virtual(/range)? \{([^}]*)\}, Lcom/openminis/app/data/model/SubAgentDefinition;->getInstructions\(\)Ljava/lang/String;")
for rel, expect in H5:
    p = find(rel)
    s = read(p)
    if "OmegaExt;->instructionsFor" in s:
        print(f"[patch] H5 {rel} 已打过")
        continue
    n = len(pat.findall(s))
    if n != expect:
        sys.exit(f"[patch] H5 {rel}: 期望 {expect} 处，实际 {n} 处")
    s = pat.sub(lambda m: f"invoke-static{m.group(1) or ''} {{{m.group(2)}}}, {EXT}->instructionsFor(Ljava/lang/Object;)Ljava/lang/String;", s)
    write(p, s)
    print(f"[patch] H5 {rel} ok")

# Manifest：新组件 + 权限（已存在的权限不重复加）
mp = os.path.join(BASE, "AndroidManifest.xml")
m = read(mp)
if "com.omega.ext.hub.HubActivity" not in m:
    perms = ["android.permission.SYSTEM_ALERT_WINDOW", "android.permission.POST_NOTIFICATIONS",
             "android.permission.FOREGROUND_SERVICE", "android.permission.FOREGROUND_SERVICE_SPECIAL_USE",
             "android.permission.RECORD_AUDIO", "android.permission.RECEIVE_BOOT_COMPLETED",
             "android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"]
    add = "".join(f'    <uses-permission android:name="{x}"/>\n' for x in perms if f'"{x}"' not in m)
    m = m.replace("<application", add + "    <application", 1)
    theme = 'android:theme="@android:style/Theme.DeviceDefault.NoActionBar"'
    acts = ["com.omega.ext.hub.HubActivity", "com.omega.ext.agents.AgentActivity", "com.omega.ext.agents.ModeEditActivity",
            "com.omega.ext.avatar.LibraryActivity", "com.omega.ext.earn.EarnActivity", "com.omega.ext.lessons.LessonsActivity",
            "com.omega.ext.runtime.RuntimeActivity", "com.omega.ext.vd.CloudDemoActivity", "com.omega.ext.voice.VoiceActivity"]
    comp = "".join(f'        <activity android:name="{a}" android:exported="false" {theme}/>\n' for a in acts)
    comp += '        <service android:name="com.omega.ext.vd.CapsuleService" android:exported="false"/>\n'
    comp += ('        <service android:name="com.omega.ext.runtime.KeepAliveService" android:exported="false" '
             'android:foregroundServiceType="specialUse">\n'
             '            <property android:name="android.app.PROPERTY_SPECIAL_USE_FGS_SUBTYPE" android:value="agent task resume"/>\n'
             '        </service>\n')
    comp += ('        <receiver android:name="com.omega.ext.proactive.ProactiveScheduler" android:exported="false">\n'
             '            <intent-filter>\n'
             '                <action android:name="android.intent.action.BOOT_COMPLETED"/>\n'
             '                <action android:name="android.intent.action.MY_PACKAGE_REPLACED"/>\n'
             '                <action android:name="com.omega.ext.PATROL_TICK"/>\n'
             '            </intent-filter>\n'
             '        </receiver>\n')
    idx = m.rfind("</application>")
    m = m[:idx] + comp + "    " + m[idx:]
    write(mp, m)
    print("[patch] manifest ok")
else:
    print("[patch] manifest 已打过")

# 资产：毛绒形象库
dst = os.path.join(BASE, "assets", "omega")
if os.path.exists(dst):
    shutil.rmtree(dst)
shutil.copytree(os.path.join(ASSETS, "omega"), dst)
print("[patch] assets ok")
print("[patch] 全部挂点完成")
