package com.openminis.app.mibot.vault;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.data.db.FolderEntity;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKey.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKeyDemo;", "", "<init>", "()V", "ID", "", "HOST", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "autoStart", "getAutoStart", "setAutoStart", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", "getService", "()Lcom/openminis/app/mibot/vault/VaultService;", "recipe", "Lorg/json/JSONObject;", "seed", "", "ctx", "Landroid/content/Context;", "html", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoKeyDemo {
    public static final String HOST = "demo-console.mibot.invalid";
    public static final String ID = "mibot-demo";
    private static volatile boolean autoStart;
    private static volatile boolean enabled;
    public static final AutoKeyDemo INSTANCE = new AutoKeyDemo();
    public static final int $stable = 8;

    private AutoKeyDemo() {
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean z) {
        enabled = z;
    }

    public final boolean getAutoStart() {
        return autoStart;
    }

    public final void setAutoStart(boolean z) {
        autoStart = z;
    }

    public final VaultService getService() {
        return new VaultService(ID, "演示控制台（CI）", "本机演示页，验证自动获取 Key 流程", FolderEntity.ORIGIN_AI, CollectionsKt.listOf(HOST), CollectionsKt.emptyList(), "api_key", "https://demo-console.mibot.invalid/console/api-keys", null, null, "sk-mibotdemo[0-9a-f]{32}", null, "#6E7784", false, "https://demo-console.mibot.invalid/console/api-keys", null, null, null, null, null, 1024000, null);
    }

    public final JSONObject recipe() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("v", 1).put(RootControl.KEY_START, "https://demo-console.mibot.invalid/console/api-keys").put("keyRegex", "sk-mibotdemo[0-9a-f]{32}");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final void seed(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Iterable $this$any$iv = VaultStore.INSTANCE.entries(ctx).getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                VaultEntry it = (VaultEntry) element$iv;
                if (Intrinsics.areEqual(it.getServiceId(), ID)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        VaultStore.INSTANCE.upsert(ctx, new VaultEntry(VaultStore.INSTANCE.newId(), HOST, "demo@mibot.invalid", "AI 服务", null, null, null, null, null, ID, HintConstants.AUTOFILL_HINT_PASSWORD, null, null, 0L, 0L, 31216, null), "demo-password");
    }

    public final String html() {
        return "<!doctype html><html lang=\"zh\"><head><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>演示控制台</title>\n<style>body{font-family:sans-serif;margin:0;background:#f4f5f7;color:#222}header{background:#263146;color:#fff;padding:14px 18px;font-weight:600}\nmain{padding:18px}.card{background:#fff;border-radius:10px;padding:16px;margin-bottom:14px;box-shadow:0 1px 3px rgba(0,0,0,.08)}input{width:100%;box-sizing:border-box;padding:10px;margin:6px 0;border:1px solid #ccd;border-radius:6px}\nbutton{padding:10px 16px;border:0;border-radius:6px;background:#3b6cf6;color:#fff;font-size:15px}.captcha-panel{border:2px dashed #e0a23b;padding:16px;border-radius:10px;background:#fff8ec}\n.bar{height:36px;background:#eee;border-radius:18px;position:relative;margin-top:10px}.knob{position:absolute;left:0;top:0;width:60px;height:36px;border-radius:18px;background:#e0a23b;transition:left 6s linear}\n[role=dialog]{position:fixed;left:16px;right:16px;top:30%;background:#fff;border-radius:12px;padding:18px;box-shadow:0 6px 30px rgba(0,0,0,.25)}code{word-break:break-all}</style></head>\n<body><header>演示控制台 · Omega CI（不是真实服务）</header><main id=\"m\"></main><script>\nvar m=document.getElementById('m');function S(k,v){if(v===undefined)return sessionStorage.getItem(k);sessionStorage.setItem(k,v)}\nfunction login(){m.innerHTML='<div class=\"card\"><h3>登录</h3><form id=\"f\"><input type=\"email\" name=\"email\" placeholder=\"邮箱\"><input type=\"password\" name=\"password\" placeholder=\"密码\"><button type=\"submit\">登录</button></form></div>';\ndocument.getElementById('f').onsubmit=function(e){e.preventDefault();captcha()}}\nfunction captcha(){m.innerHTML='<div class=\"card captcha-panel\"><h3>安全验证</h3><p>请完成验证：拖动滑块完成验证</p><div class=\"bar\"><div class=\"knob\" id=\"k\"></div></div><p style=\"font-size:12px;color:#777\">演示：人工验证约 9 秒（CI 自动模拟），Omega 不会自己解验证码</p></div>';\nsetTimeout(function(){document.getElementById('k').style.left='calc(100% - 60px)'},300);setTimeout(function(){S('in','1');keys()},9000)}\nfunction keys(){m.innerHTML='<div class=\"card\"><h3>API Keys</h3><p>sk-demo••••••••a1b2 · default</p><button id=\"c\">创建 API Key</button></div>';\ndocument.getElementById('c').onclick=function(){var d=document.createElement('div');d.setAttribute('role','dialog');d.innerHTML='<h3>创建 API key</h3><input type=\"text\" placeholder=\"名称\"><button id=\"ok\">创建</button>';document.body.appendChild(d);\ndocument.getElementById('ok').onclick=function(){var h='';for(var i=0;i<32;i++)h+='0123456789abcdef'[Math.floor(Math.random()*16)];d.innerHTML='<h3>Key 已创建</h3><p>请立即复制，之后不再显示：</p><input readonly value=\"sk-mibotdemo'+h+'\"><button>复制</button>'}}}\nif(S('in'))keys();else login();</script></body></html>";
    }
}
