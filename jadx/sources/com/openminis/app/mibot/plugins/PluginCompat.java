package com.openminis.app.mibot.plugins;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginCompat;", "", "<init>", "()V", "desktopWords", "", "", "desktopReasons", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "phoneUsable", "", "store", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "notPhone", "f", "Lcom/openminis/app/mibot/plugins/PluginCompat$Fit;", "verdict", "Lcom/openminis/app/mibot/plugins/PluginCompat$Verdict;", "m", "Lcom/openminis/app/mibot/plugins/ManifestFacts;", "Fit", "Verdict", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginCompat {
    public static final PluginCompat INSTANCE = new PluginCompat();
    private static final List<String> desktopWords = CollectionsKt.listOf((Object[]) new String[]{"electron", "desktop", "桌面", "windows", "win32", "macos", "mac os", ".exe", "powershell", "autohotkey", "pyautogui", "wallpaper engine", "tui", "terminal ui", "sidebar", "侧边栏", "界面", "client ui", "客户端", "workbuddy", "native app", "tray", "托盘"});
    public static final int $stable = 8;

    private PluginCompat() {
    }

    public final List<String> desktopReasons(MarketPlugin p) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(p, "p");
        String hay = (p.getName() + StringUtils.SPACE + p.getDescription() + StringUtils.SPACE + CollectionsKt.joinToString$default(p.getTopics(), StringUtils.SPACE, null, null, 0, null, null, 62, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        List out = new ArrayList();
        if (Intrinsics.areEqual(p.getCategoryKey(), "client") || Intrinsics.areEqual(p.getCategoryKey(), "fun-dressup")) {
            out.add("改造 DSH 桌面/网页界面");
        }
        boolean z3 = false;
        if (StringsKt.contains$default((CharSequence) hay, (CharSequence) "electron", false, 2, (Object) null)) {
            out.add("Electron 桌面窗口");
        }
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"windows", "win32", ".exe", "powershell", "autohotkey"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            out.add("Windows 专用程序/路径");
        }
        Iterable $this$any$iv2 = CollectionsKt.listOf((Object[]) new String[]{"macos", "mac os"});
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv2 = it3.next();
                    String it4 = (String) element$iv2;
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it4, false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            out.add("macOS 专用");
        }
        if (StringsKt.contains$default((CharSequence) hay, (CharSequence) "pyautogui", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) hay, (CharSequence) "自动操作桌面", false, 2, (Object) null)) {
            out.add("桌面自动化");
        }
        if (out.isEmpty()) {
            Iterable $this$any$iv3 = desktopWords;
            if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                for (Object element$iv3 : $this$any$iv3) {
                    String it5 = (String) element$iv3;
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it5, false, 2, (Object) null)) {
                        z3 = true;
                        break;
                    }
                }
            }
            if (z3) {
                out.add("依赖桌面环境");
            }
        }
        return CollectionsKt.distinct(out);
    }

    public final boolean phoneUsable(MarketPlugin p, InstalledPlugin store) {
        Intrinsics.checkNotNullParameter(p, "p");
        return verdict(p, store, PluginManifests.INSTANCE.get(p.getFullName())).getKind() == Fit.PHONE;
    }

    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginCompat$Fit;", "", "<init>", "(Ljava/lang/String;I)V", "PHONE", "PARTIAL", "DESKTOP", "UNVERIFIED", "PENDING", "UNSUPPORTED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Fit {
        PHONE,
        PARTIAL,
        DESKTOP,
        UNVERIFIED,
        PENDING,
        UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Fit> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginCompat$Verdict;", "", "kind", "Lcom/openminis/app/mibot/plugins/PluginCompat$Fit;", "reasons", "", "", "<init>", "(Lcom/openminis/app/mibot/plugins/PluginCompat$Fit;Ljava/util/List;)V", "getKind", "()Lcom/openminis/app/mibot/plugins/PluginCompat$Fit;", "getReasons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Verdict {
        public static final int $stable = 8;
        private final Fit kind;
        private final List<String> reasons;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Verdict copy$default(Verdict verdict, Fit fit, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                fit = verdict.kind;
            }
            if ((i & 2) != 0) {
                list = verdict.reasons;
            }
            return verdict.copy(fit, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Fit getKind() {
            return this.kind;
        }

        public final List<String> component2() {
            return this.reasons;
        }

        public final Verdict copy(Fit kind, List<String> reasons) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            return new Verdict(kind, reasons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Verdict)) {
                return false;
            }
            Verdict verdict = (Verdict) other;
            return this.kind == verdict.kind && Intrinsics.areEqual(this.reasons, verdict.reasons);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.reasons.hashCode();
        }

        public String toString() {
            return "Verdict(kind=" + this.kind + ", reasons=" + this.reasons + ")";
        }

        public Verdict(Fit kind, List<String> reasons) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            this.kind = kind;
            this.reasons = reasons;
        }

        public final Fit getKind() {
            return this.kind;
        }

        public final List<String> getReasons() {
            return this.reasons;
        }
    }

    public final boolean notPhone(Fit f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f == Fit.DESKTOP || f == Fit.PENDING || f == Fit.UNSUPPORTED;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        if (r3.equals("STOPPED") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00eb, code lost:
    
        if (r3.equals(kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt.RUNNING) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f9, code lost:
    
        if (r0.getDegraded().isEmpty() != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0148, code lost:
    
        return new com.openminis.app.mibot.plugins.PluginCompat.Verdict(com.openminis.app.mibot.plugins.PluginCompat.Fit.PHONE, kotlin.collections.CollectionsKt.listOf("DSH 宿主已加载"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
    
        return new com.openminis.app.mibot.plugins.PluginCompat.Verdict(com.openminis.app.mibot.plugins.PluginCompat.Fit.PARTIAL, kotlin.collections.CollectionsKt.listOf("部分可用：工具和命令已加载；桌面界面服务（" + kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.take(r0.getDegraded(), 5), null, null, null, 0, null, null, 63, null) + "）在手机上以空实现提供"));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Verdict verdict(MarketPlugin p, InstalledPlugin store, ManifestFacts m) {
        String it;
        Conversion c;
        HostResult h;
        Intrinsics.checkNotNullParameter(p, "p");
        if (m == null || (it = m.getBlocked()) == null) {
            it = DshPolicy.INSTANCE.blockReason(p.getFullName(), null, null);
        }
        if (it != null) {
            return new Verdict(Fit.UNSUPPORTED, CollectionsKt.listOf(it));
        }
        if (PluginAdapters.INSTANCE.hasAdapter(p.getFullName())) {
            return new Verdict(Fit.PHONE, CollectionsKt.listOf("Omega 原生适配"));
        }
        if (store != null && (h = store.getHost()) != null) {
            String state = h.getState();
            switch (state.hashCode()) {
                case -2026200673:
                    break;
                case -1847233470:
                    if (state.equals("SKILLS")) {
                        return new Verdict(Fit.PHONE, CollectionsKt.listOf("已导入为 Omega 技能"));
                    }
                    break;
                case -1166336595:
                    break;
                case 35394935:
                    if (state.equals("PENDING")) {
                        Fit fit = Fit.PENDING;
                        List<String> missing = h.getMissing();
                        if (missing.isEmpty()) {
                            missing = CollectionsKt.listOf("宿主服务");
                        }
                        return new Verdict(fit, CollectionsKt.listOf("待支持：" + CollectionsKt.joinToString$default(missing, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)));
                    }
                    break;
                case 696544716:
                    if (state.equals("BLOCKED")) {
                        Fit fit2 = Fit.UNSUPPORTED;
                        String error = h.getError();
                        if (error == null) {
                            error = "不支持";
                        }
                        return new Verdict(fit2, CollectionsKt.listOfNotNull(error));
                    }
                    break;
            }
        }
        if (store != null && (c = store.getConversion()) != null) {
            if (c.getState() != ConvState.FAIL) {
                return new Verdict(Fit.PHONE, CollectionsKt.listOf("已转换"));
            }
            Fit fit3 = Fit.DESKTOP;
            String reason = c.getReason();
            if (reason == null) {
                reason = "转换失败";
            }
            return new Verdict(fit3, CollectionsKt.listOfNotNull(reason));
        }
        List<String> listDesktopReasons = desktopReasons(p);
        if (m == null) {
            return !listDesktopReasons.isEmpty() ? new Verdict(Fit.DESKTOP, listDesktopReasons) : new Verdict(Fit.UNVERIFIED, CollectionsKt.listOf("清单未读取"));
        }
        if (m.getSkillOnly()) {
            return new Verdict(Fit.PHONE, CollectionsKt.listOf("技能插件：可导入为 Omega 技能"));
        }
        List $this$verdict_u24lambda_u247 = CollectionsKt.createListBuilder();
        $this$verdict_u24lambda_u247.addAll(m.getDesktop());
        if (Intrinsics.areEqual(p.getCategoryKey(), "client") || Intrinsics.areEqual(p.getCategoryKey(), "fun-dressup")) {
            $this$verdict_u24lambda_u247.add("改造 DSH 桌面/网页界面");
        }
        List r = CollectionsKt.build($this$verdict_u24lambda_u247);
        if (!r.isEmpty()) {
            return new Verdict(Fit.DESKTOP, CollectionsKt.distinct(r));
        }
        if (m.getDshHost()) {
            return new Verdict(Fit.PARTIAL, CollectionsKt.listOf("部分可用（安装后自动启动核实）：桌面界面服务以空实现提供，缺少的核心服务会在启动后列出"));
        }
        return (m.getHasPackageJson() || m.getHasRequirements()) ? new Verdict(Fit.PHONE, CollectionsKt.emptyList()) : new Verdict(Fit.UNVERIFIED, CollectionsKt.listOf("仓库没有 package.json / requirements.txt"));
    }
}
