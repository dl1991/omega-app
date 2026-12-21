package com.openminis.app.mibot.plugins;

import android.content.Context;
import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.core.OmegaControl;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.sandbox.ShellExecutor;
import com.openminis.app.ui.DisplayBitmapLimits;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginConvert.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003#$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00062\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150!H\u0086@¢\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginConverter;", "", "<init>", "()V", "ELECTRON_DEPS", "", "", "AUTOMATION_DEPS", "NATIVE_HINT_DEPS", "PY_DESKTOP", "PATH_PATTERNS", "", "Lkotlin/text/Regex;", "AUTOMATION_PATTERNS", "analyze", "Lcom/openminis/app/mibot/plugins/PluginConverter$Analysis;", "dir", "Ljava/io/File;", "pickMirror", "candidates", "writeShims", "", RootControl.PREFS, "controlAllowed", "", "shq", "s", "convert", "Lcom/openminis/app/mibot/plugins/Conversion;", "ctx", "Landroid/content/Context;", "fullName", "log", "Lkotlin/Function1;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BlockerKind", "Blocker", "Analysis", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class PluginConverter {
    public static final PluginConverter INSTANCE = new PluginConverter();
    private static final Set<String> ELECTRON_DEPS = SetsKt.setOf(new String[]{"electron", "electron-builder", "electron-store", "@electron/remote", "electron-updater"});
    private static final Set<String> AUTOMATION_DEPS = SetsKt.setOf(new String[]{"robotjs", "@nut-tree/nut-js", "@nut-tree-fork/nut-js", "nut-js", "iohook", "uiohook-napi", "node-window-manager", "active-win", "screenshot-desktop", "node-key-sender"});
    private static final Set<String> NATIVE_HINT_DEPS = SetsKt.setOf(new String[]{"ffi-napi", "ref-napi", "edge-js", "winreg", "node-pty", "sharp", "better-sqlite3", "sqlite3", "canvas"});
    private static final Set<String> PY_DESKTOP = SetsKt.setOf(new String[]{"pyautogui", "pynput", "keyboard", "mouse", "pywinauto", "pywin32", "pypiwin32", "pyobjc", "pygetwindow", "pyscreeze", "wxpython", "pyqt5", "pyqt6", "pyside6", "tkinter"});
    private static final List<Regex> PATH_PATTERNS = CollectionsKt.listOf(new Regex[]{new Regex("[A-Za-z]:\\\\\\\\"), new Regex("%APPDATA%", RegexOption.IGNORE_CASE), new Regex("process\\.env\\.(APPDATA|LOCALAPPDATA|USERPROFILE)"), new Regex("/Applications/"), new Regex("Library/Application Support"), new Regex("process\\.platform\\s*===?\\s*['\"](win32|darwin)['\"]")});
    private static final List<Regex> AUTOMATION_PATTERNS = CollectionsKt.listOf(new Regex[]{new Regex("require\\(['\"](robotjs|@nut-tree[^'\"]*)['\"]\\)"), new Regex("^\\s*import\\s+(pyautogui|pynput)", RegexOption.MULTILINE)});
    public static final int $stable = 8;

    private PluginConverter() {
    }

    /* JADX INFO: compiled from: PluginConvert.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginConverter$BlockerKind;", "", "zh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getZh", "()Ljava/lang/String;", "ELECTRON", "NATIVE_BINARY", "NATIVE_MODULE", "OS_PATH", "AUTOMATION", "DSH_HOST", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public enum BlockerKind {
        ELECTRON("Electron / 桌面窗口"),
        NATIVE_BINARY("系统原生二进制"),
        NATIVE_MODULE("原生 Node 模块（需为 arm64 重编译）"),
        OS_PATH("Windows / macOS 路径"),
        AUTOMATION("桌面自动化"),
        DSH_HOST("DSH 插件（由 Omega DSH 宿主加载）");

        private final String zh;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        BlockerKind(String zh) {
            this.zh = zh;
        }

        public final String getZh() {
            return this.zh;
        }

        public static EnumEntries<BlockerKind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PluginConvert.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginConverter$Blocker;", "", "kind", "Lcom/openminis/app/mibot/plugins/PluginConverter$BlockerKind;", "detail", "", "<init>", "(Lcom/openminis/app/mibot/plugins/PluginConverter$BlockerKind;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/mibot/plugins/PluginConverter$BlockerKind;", "getDetail", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Blocker {
        public static final int $stable = 0;
        private final String detail;
        private final BlockerKind kind;

        public static /* synthetic */ Blocker copy$default(Blocker blocker, BlockerKind blockerKind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                blockerKind = blocker.kind;
            }
            if ((i & 2) != 0) {
                str = blocker.detail;
            }
            return blocker.copy(blockerKind, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BlockerKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Blocker copy(BlockerKind kind, String detail) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Blocker(kind, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Blocker)) {
                return false;
            }
            Blocker blocker = (Blocker) other;
            return this.kind == blocker.kind && Intrinsics.areEqual(this.detail, blocker.detail);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Blocker(kind=" + this.kind + ", detail=" + this.detail + ")";
        }

        public Blocker(BlockerKind kind, String detail) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.kind = kind;
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final BlockerKind getKind() {
            return this.kind;
        }
    }

    /* JADX INFO: compiled from: PluginConvert.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003Jo\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016¨\u0006)"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginConverter$Analysis;", "", "blockers", "", "Lcom/openminis/app/mibot/plugins/PluginConverter$Blocker;", "nodeEntry", "", "pyEntry", "hasPackageJson", "", "requirements", "desktopOnlyPy", "needsNetwork", "needsFiles", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;ZZ)V", "getBlockers", "()Ljava/util/List;", "getNodeEntry", "()Ljava/lang/String;", "getPyEntry", "getHasPackageJson", "()Z", "getRequirements", "getDesktopOnlyPy", "getNeedsNetwork", "getNeedsFiles", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Analysis {
        public static final int $stable = 8;
        private final List<Blocker> blockers;
        private final List<String> desktopOnlyPy;
        private final boolean hasPackageJson;
        private final boolean needsFiles;
        private final boolean needsNetwork;
        private final String nodeEntry;
        private final String pyEntry;
        private final List<String> requirements;

        public final List<Blocker> component1() {
            return this.blockers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNodeEntry() {
            return this.nodeEntry;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPyEntry() {
            return this.pyEntry;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getHasPackageJson() {
            return this.hasPackageJson;
        }

        public final List<String> component5() {
            return this.requirements;
        }

        public final List<String> component6() {
            return this.desktopOnlyPy;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getNeedsNetwork() {
            return this.needsNetwork;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getNeedsFiles() {
            return this.needsFiles;
        }

        public final Analysis copy(List<Blocker> blockers, String nodeEntry, String pyEntry, boolean hasPackageJson, List<String> requirements, List<String> desktopOnlyPy, boolean needsNetwork, boolean needsFiles) {
            Intrinsics.checkNotNullParameter(blockers, "blockers");
            Intrinsics.checkNotNullParameter(requirements, "requirements");
            Intrinsics.checkNotNullParameter(desktopOnlyPy, "desktopOnlyPy");
            return new Analysis(blockers, nodeEntry, pyEntry, hasPackageJson, requirements, desktopOnlyPy, needsNetwork, needsFiles);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analysis)) {
                return false;
            }
            Analysis analysis = (Analysis) other;
            return Intrinsics.areEqual(this.blockers, analysis.blockers) && Intrinsics.areEqual(this.nodeEntry, analysis.nodeEntry) && Intrinsics.areEqual(this.pyEntry, analysis.pyEntry) && this.hasPackageJson == analysis.hasPackageJson && Intrinsics.areEqual(this.requirements, analysis.requirements) && Intrinsics.areEqual(this.desktopOnlyPy, analysis.desktopOnlyPy) && this.needsNetwork == analysis.needsNetwork && this.needsFiles == analysis.needsFiles;
        }

        public int hashCode() {
            return (((((((((((((this.blockers.hashCode() * 31) + (this.nodeEntry == null ? 0 : this.nodeEntry.hashCode())) * 31) + (this.pyEntry != null ? this.pyEntry.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasPackageJson)) * 31) + this.requirements.hashCode()) * 31) + this.desktopOnlyPy.hashCode()) * 31) + Boolean.hashCode(this.needsNetwork)) * 31) + Boolean.hashCode(this.needsFiles);
        }

        public String toString() {
            return "Analysis(blockers=" + this.blockers + ", nodeEntry=" + this.nodeEntry + ", pyEntry=" + this.pyEntry + ", hasPackageJson=" + this.hasPackageJson + ", requirements=" + this.requirements + ", desktopOnlyPy=" + this.desktopOnlyPy + ", needsNetwork=" + this.needsNetwork + ", needsFiles=" + this.needsFiles + ")";
        }

        public Analysis(List<Blocker> list, String nodeEntry, String pyEntry, boolean hasPackageJson, List<String> list2, List<String> list3, boolean needsNetwork, boolean needsFiles) {
            Intrinsics.checkNotNullParameter(list, "blockers");
            Intrinsics.checkNotNullParameter(list2, "requirements");
            Intrinsics.checkNotNullParameter(list3, "desktopOnlyPy");
            this.blockers = list;
            this.nodeEntry = nodeEntry;
            this.pyEntry = pyEntry;
            this.hasPackageJson = hasPackageJson;
            this.requirements = list2;
            this.desktopOnlyPy = list3;
            this.needsNetwork = needsNetwork;
            this.needsFiles = needsFiles;
        }

        public final List<Blocker> getBlockers() {
            return this.blockers;
        }

        public final String getNodeEntry() {
            return this.nodeEntry;
        }

        public final String getPyEntry() {
            return this.pyEntry;
        }

        public final boolean getHasPackageJson() {
            return this.hasPackageJson;
        }

        public final List<String> getRequirements() {
            return this.requirements;
        }

        public final List<String> getDesktopOnlyPy() {
            return this.desktopOnlyPy;
        }

        public final boolean getNeedsNetwork() {
            return this.needsNetwork;
        }

        public final boolean getNeedsFiles() {
            return this.needsFiles;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:174:0x048e  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:185:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:189:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:193:0x0545  */
    /* JADX WARN: Code duplicated, block: B:200:0x0592  */
    /* JADX WARN: Code duplicated, block: B:202:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:212:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:215:0x0601  */
    /* JADX WARN: Code duplicated, block: B:288:0x0761  */
    /* JADX WARN: Code duplicated, block: B:290:0x0765  */
    /* JADX WARN: Code duplicated, block: B:294:0x0798  */
    /* JADX WARN: Code duplicated, block: B:296:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:299:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:301:0x080c  */
    /* JADX WARN: Code duplicated, block: B:306:0x0820  */
    /* JADX WARN: Code duplicated, block: B:309:0x082a  */
    /* JADX WARN: Code duplicated, block: B:311:0x083a  */
    /* JADX WARN: Code duplicated, block: B:312:0x083c  */
    /* JADX WARN: Code duplicated, block: B:315:0x0842 A[LOOP:7: B:307:0x0824->B:315:0x0842, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:318:0x0848  */
    /* JADX WARN: Code duplicated, block: B:322:0x086f  */
    /* JADX WARN: Code duplicated, block: B:337:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x04e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0559 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0784 A[EDGE_INSN: B:344:0x0784->B:292:0x0784 BREAK  A[LOOP:4: B:198:0x0588->B:291:0x0772], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0844 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x083f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0896 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x088e A[SYNTHETIC] */
    public final Analysis analyze(File dir) {
        Object obj;
        boolean z;
        boolean z2;
        String nodeEntry;
        Object element$iv;
        String strOptString;
        boolean z3;
        Iterator<String> itKeys;
        File it;
        List req;
        final Function1 pyName;
        Iterable $this$filter$iv;
        Collection destination$iv$iv;
        List desktopPy;
        Iterator it2;
        Object element$iv2;
        String pyEntry;
        int scanned;
        List bins;
        Set pathHits;
        boolean autoHit;
        boolean gyp;
        Sequence $this$forEach$iv;
        int $i$f$forEach;
        Iterator it3;
        Function1 pyName2;
        Iterable $this$distinctBy$iv;
        HashSet set$iv;
        ArrayList list$iv;
        Blocker it4;
        Iterable $this$none$iv;
        Iterator it5;
        boolean z4;
        Object element$iv3;
        boolean z5;
        File f;
        List req2;
        List desktopPy2;
        String pyEntry2;
        int $i$f$forEach2;
        Iterator it6;
        String n;
        Object obj2;
        boolean z6;
        Iterable lines$default;
        int $i$f$filter;
        int $i$f$filter2;
        File file = dir;
        Intrinsics.checkNotNullParameter(file, "dir");
        Iterable blockers = (List) new ArrayList();
        File pkgFile = new File(file, "package.json");
        String nodeEntry2 = null;
        boolean netHint = false;
        boolean fileHint = false;
        if (pkgFile.exists()) {
            try {
                Result.Companion companion = Result.Companion;
                PluginConverter pluginConverter = this;
                obj = Result.constructor-impl(new JSONObject(FilesKt.readText$default(pkgFile, (Charset) null, 1, (Object) null)));
                while (true) {
                    pyName2 = pyName;
                    if (it3.hasNext()) {
                        break;
                    }
                    Object element$iv4 = it3.next();
                    Sequence $this$forEach$iv2 = $this$forEach$iv;
                    f = (File) element$iv4;
                    if (f.isFile()) {
                        $i$f$forEach2 = $i$f$forEach;
                        String name = f.getName();
                        it6 = it3;
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        n = name.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
                        req2 = req;
                        desktopPy2 = desktopPy;
                        pyEntry2 = pyEntry;
                        if (StringsKt.endsWith$default(n, ".exe", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".dll", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".dylib", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".msi", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".app", false, 2, (Object) null)) {
                            bins.add(FilesKt.relativeTo(f, file).getPath());
                        }
                        if (Intrinsics.areEqual(n, "binding.gyp")) {
                            gyp = true;
                        }
                        if (scanned >= 300 && f.length() < 256000) {
                            if (StringsKt.endsWith$default(n, ".js", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".ts", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".mjs", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".cjs", false, 2, (Object) null) || StringsKt.endsWith$default(n, ".py", false, 2, (Object) null)) {
                                int scanned2 = scanned + 1;
                                PluginConverter pluginConverter2 = INSTANCE;
                                try {
                                    Result.Companion companion2 = Result.Companion;
                                    try {
                                        obj2 = Result.constructor-impl(FilesKt.readText$default(f, (Charset) null, 1, (Object) null));
                                    } catch (Throwable th) {
                                        th = th;
                                        Result.Companion companion3 = Result.Companion;
                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = null;
                                }
                                String text = (String) obj2;
                                if (text == null) {
                                    scanned = scanned2;
                                } else {
                                    Iterable $this$forEach$iv3 = PATH_PATTERNS;
                                    int $i$f$forEach3 = 0;
                                    for (Object element$iv5 : $this$forEach$iv3) {
                                        Regex r = (Regex) element$iv5;
                                        int scanned3 = scanned2;
                                        Iterable $this$forEach$iv4 = $this$forEach$iv3;
                                        int $i$f$forEach4 = $i$f$forEach3;
                                        MatchResult it7 = Regex.find$default(r, text, 0, 2, (Object) null);
                                        if (it7 != null) {
                                            pathHits.add(StringsKt.take(it7.getValue(), 40));
                                            Unit unit = Unit.INSTANCE;
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        scanned2 = scanned3;
                                        $this$forEach$iv3 = $this$forEach$iv4;
                                        $i$f$forEach3 = $i$f$forEach4;
                                    }
                                    int scanned4 = scanned2;
                                    Iterable $this$any$iv = AUTOMATION_PATTERNS;
                                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                        z6 = false;
                                    } else {
                                        Iterator it8 = $this$any$iv.iterator();
                                        while (true) {
                                            if (!it8.hasNext()) {
                                                z6 = false;
                                                break;
                                            }
                                            Object element$iv6 = it8.next();
                                            Iterable $this$any$iv2 = $this$any$iv;
                                            if (((Regex) element$iv6).containsMatchIn(text)) {
                                                z6 = true;
                                                break;
                                            }
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    }
                                    if (z6) {
                                        autoHit = true;
                                    }
                                    if (!netHint && (StringsKt.contains$default(text, "fetch(", false, 2, (Object) null) || StringsKt.contains$default(text, "http.request", false, 2, (Object) null) || StringsKt.contains$default(text, "requests.", false, 2, (Object) null))) {
                                        netHint = true;
                                    }
                                    if (fileHint || !(StringsKt.contains$default(text, "fs.writeFile", false, 2, (Object) null) || (StringsKt.contains$default(text, "open(", false, 2, (Object) null) && StringsKt.endsWith$default(n, ".py", false, 2, (Object) null)))) {
                                        scanned = scanned4;
                                    } else {
                                        fileHint = true;
                                        scanned = scanned4;
                                    }
                                }
                            }
                        }
                    } else {
                        req2 = req;
                        desktopPy2 = desktopPy;
                        pyEntry2 = pyEntry;
                        $i$f$forEach2 = $i$f$forEach;
                        it6 = it3;
                    }
                    file = dir;
                    pyName = pyName2;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    it3 = it6;
                    desktopPy = desktopPy2;
                    req = req2;
                    pyEntry = pyEntry2;
                }
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject pkg = (JSONObject) obj;
            if (pkg != null) {
                Iterable deps = (Set) new LinkedHashSet();
                for (Object element$iv7 : CollectionsKt.listOf(new String[]{"dependencies", "optionalDependencies", "peerDependencies", "devDependencies"})) {
                    String k = (String) element$iv7;
                    JSONObject jSONObjectOptJSONObject = pkg.optJSONObject(k);
                    if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                        while (itKeys.hasNext()) {
                            Object element$iv8 = itKeys.next();
                            ((Collection) deps).add((String) element$iv8);
                        }
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
                Iterable $this$filter$iv2 = deps;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv2) {
                    if (ELECTRON_DEPS.contains((String) element$iv$iv)) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                List it9 = (List) destination$iv$iv2;
                if (it9.isEmpty()) {
                    it9 = null;
                }
                if (it9 != null) {
                    ((Collection) blockers).add(new Blocker(BlockerKind.ELECTRON, CollectionsKt.joinToString$default(it9, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
                    Unit unit4 = Unit.INSTANCE;
                    Unit unit5 = Unit.INSTANCE;
                }
                Iterable $this$filter$iv3 = deps;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv3) {
                    String nodeEntry3 = nodeEntry2;
                    if (AUTOMATION_DEPS.contains((String) element$iv$iv2)) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                    nodeEntry2 = nodeEntry3;
                }
                List it10 = (List) destination$iv$iv3;
                if (it10.isEmpty()) {
                    it10 = null;
                }
                if (it10 != null) {
                    ((Collection) blockers).add(new Blocker(BlockerKind.AUTOMATION, CollectionsKt.joinToString$default(it10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
                    Unit unit6 = Unit.INSTANCE;
                    Unit unit7 = Unit.INSTANCE;
                }
                Iterable $this$filter$iv4 = deps;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv4) {
                    Iterable $this$filter$iv5 = $this$filter$iv4;
                    if (NATIVE_HINT_DEPS.contains((String) element$iv$iv3)) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                    $this$filter$iv4 = $this$filter$iv5;
                }
                List it11 = (List) destination$iv$iv4;
                if (it11.isEmpty()) {
                    it11 = null;
                }
                if (it11 != null) {
                    ((Collection) blockers).add(new Blocker(BlockerKind.NATIVE_MODULE, CollectionsKt.joinToString$default(it11, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
                    Unit unit8 = Unit.INSTANCE;
                    Unit unit9 = Unit.INSTANCE;
                }
                JSONArray a = pkg.optJSONArray("os");
                if (a != null) {
                    int length = a.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int it12 = 0; it12 < length; it12++) {
                        arrayList.add(a.optString(it12));
                    }
                    ArrayList oses = arrayList;
                    if (!oses.isEmpty()) {
                        ArrayList $this$none$iv2 = oses;
                        if (($this$none$iv2 instanceof Collection) && $this$none$iv2.isEmpty()) {
                            z3 = true;
                        } else {
                            Iterator it13 = $this$none$iv2.iterator();
                            while (true) {
                                if (!it13.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                Object element$iv9 = it13.next();
                                String it14 = (String) element$iv9;
                                JSONArray a2 = a;
                                if (Intrinsics.areEqual(it14, "linux") || Intrinsics.areEqual(it14, "android")) {
                                    z3 = false;
                                    break;
                                }
                                a = a2;
                            }
                        }
                        if (z3) {
                            ((Collection) blockers).add(new Blocker(BlockerKind.OS_PATH, "package.json os=" + CollectionsKt.joinToString$default(oses, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
                        }
                    }
                    Unit unit10 = Unit.INSTANCE;
                    Unit unit11 = Unit.INSTANCE;
                }
                if (pkg.has("dsh")) {
                    ((Collection) blockers).add(new Blocker(BlockerKind.DSH_HOST, "package.json → dsh（DSH 插件清单）"));
                }
                Iterable $this$any$iv3 = deps;
                if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                    Iterator it15 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it15.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv10 = it15.next();
                        if (SetsKt.setOf(new String[]{"axios", "node-fetch", "undici", "got", "ws", "express"}).contains((String) element$iv10)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                netHint = z;
                Iterable $this$any$iv4 = deps;
                if (!($this$any$iv4 instanceof Collection) || !((Collection) $this$any$iv4).isEmpty()) {
                    Iterator it16 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it16.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv11 = it16.next();
                        if (SetsKt.setOf(new String[]{"fs-extra", "chokidar", "glob"}).contains((String) element$iv11)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                fileHint = z2;
                String strOptString2 = pkg.optString("main");
                if (StringsKt.isBlank(strOptString2)) {
                    strOptString2 = null;
                }
                nodeEntry = strOptString2;
                if (nodeEntry == null) {
                    JSONObject jSONObjectOptJSONObject2 = pkg.optJSONObject("exports");
                    if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString(".")) == null) {
                        nodeEntry = null;
                    } else {
                        String str = strOptString;
                        if (StringsKt.isBlank(str)) {
                            str = null;
                        }
                        nodeEntry = str;
                    }
                    if (nodeEntry == null) {
                        Iterable $this$firstOrNull$iv = CollectionsKt.listOf(new String[]{"index.js", "index.mjs", "dist/index.js", "src/index.js"});
                        Iterator it17 = $this$firstOrNull$iv.iterator();
                        do {
                            if (!it17.hasNext()) {
                                element$iv = null;
                                break;
                            }
                            element$iv = it17.next();
                        } while (!new File(file, (String) element$iv).exists());
                        nodeEntry = (String) element$iv;
                    }
                }
            }
            it = new File(file, "requirements.txt");
            if (!it.exists()) {
                it = null;
            }
            if (it != null || (lines$default = FilesKt.readLines$default(it, (Charset) null, 1, (Object) null)) == null) {
                req = CollectionsKt.emptyList();
            } else {
                Iterable $this$map$iv = lines$default;
                Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv5.add(StringsKt.trim(StringsKt.substringBefore$default((String) item$iv$iv, '#', (String) null, 2, (Object) null)).toString());
                    netHint = netHint;
                    fileHint = fileHint;
                }
                netHint = netHint;
                fileHint = fileHint;
                Iterable $this$filter$iv6 = (List) destination$iv$iv5;
                int $i$f$filter3 = 0;
                Collection destination$iv$iv6 = new ArrayList();
                for (Object element$iv$iv4 : $this$filter$iv6) {
                    String it18 = (String) element$iv$iv4;
                    if (it18.length() > 0) {
                        $i$f$filter = $i$f$filter3;
                        $i$f$filter2 = StringsKt.startsWith$default(it18, "-", false, 2, (Object) null) ? 0 : 1;
                        if ($i$f$filter2 != 0) {
                            destination$iv$iv6.add(element$iv$iv4);
                        }
                        $i$f$filter3 = $i$f$filter;
                    } else {
                        $i$f$filter = $i$f$filter3;
                    }
                    if ($i$f$filter2 != 0) {
                        destination$iv$iv6.add(element$iv$iv4);
                    }
                    $i$f$filter3 = $i$f$filter;
                }
                req = (List) destination$iv$iv6;
            }
            pyName = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda0
                public final Object invoke(Object obj3) {
                    return PluginConverter.analyze$lambda$23((String) obj3);
                }
            };
            $this$filter$iv = req;
            destination$iv$iv = new ArrayList();
            for (Object element$iv$iv5 : $this$filter$iv) {
                Iterable $this$filter$iv7 = $this$filter$iv;
                if (PY_DESKTOP.contains(pyName.invoke((String) element$iv$iv5))) {
                    destination$iv$iv.add(element$iv$iv5);
                }
                $this$filter$iv = $this$filter$iv7;
            }
            desktopPy = (List) destination$iv$iv;
            if (!desktopPy.isEmpty()) {
                ((Collection) blockers).add(new Blocker(BlockerKind.AUTOMATION, CollectionsKt.joinToString$default(desktopPy, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3) {
                        return PluginConverter.analyze$lambda$25(pyName, (String) obj3);
                    }
                }, 31, (Object) null)));
            }
            Iterable $this$firstOrNull$iv2 = CollectionsKt.listOf(new String[]{"main.py", "app.py", "plugin.py", "src/main.py"});
            it2 = $this$firstOrNull$iv2.iterator();
            do {
                if (it2.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it2.next();
            } while (!new File(file, (String) element$iv2).exists());
            pyEntry = (String) element$iv2;
            scanned = 0;
            bins = new ArrayList();
            pathHits = new LinkedHashSet();
            autoHit = false;
            gyp = false;
            $this$forEach$iv = SequencesKt.take(FilesKt.walkTopDown(dir).onEnter(new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda2
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(PluginConverter.analyze$lambda$27((File) obj3));
                }
            }), 6000);
            $i$f$forEach = 0;
            it3 = $this$forEach$iv.iterator();
            List req3 = req;
            List desktopPy3 = desktopPy;
            String pyEntry3 = pyEntry;
            if (!bins.isEmpty()) {
                ((Collection) blockers).add(new Blocker(BlockerKind.NATIVE_BINARY, CollectionsKt.joinToString$default(CollectionsKt.take(bins, 5), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
            }
            if (gyp) {
                ((Collection) blockers).add(new Blocker(BlockerKind.NATIVE_MODULE, "binding.gyp"));
            }
            if (!pathHits.isEmpty()) {
                ((Collection) blockers).add(new Blocker(BlockerKind.OS_PATH, CollectionsKt.joinToString$default(CollectionsKt.take(pathHits, 4), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
            }
            if (autoHit) {
                $this$none$iv = blockers;
                if (($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    it5 = $this$none$iv.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z4 = true;
                            break;
                        }
                        element$iv3 = it5.next();
                        if (((Blocker) element$iv3).getKind() == BlockerKind.AUTOMATION) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            z4 = false;
                            break;
                        }
                    }
                } else {
                    z4 = true;
                }
                if (z4) {
                    ((Collection) blockers).add(new Blocker(BlockerKind.AUTOMATION, "源码引用桌面自动化库"));
                }
            }
            $this$distinctBy$iv = blockers;
            set$iv = new HashSet();
            list$iv = new ArrayList();
            for (Object e$iv : $this$distinctBy$iv) {
                it4 = (Blocker) e$iv;
                scanned = scanned;
                $this$distinctBy$iv = $this$distinctBy$iv;
                if (set$iv.add(TuplesKt.to(it4.getKind(), it4.getDetail()))) {
                    list$iv.add(e$iv);
                }
            }
            return new Analysis(list$iv, nodeEntry, pyEntry3, pkgFile.exists(), req3, desktopPy3, netHint, fileHint);
        }
        nodeEntry = null;
        it = new File(file, "requirements.txt");
        if (!it.exists()) {
            it = null;
        }
        if (it != null) {
        }
        req = CollectionsKt.emptyList();
        pyName = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda0
            public final Object invoke(Object obj3) {
                return PluginConverter.analyze$lambda$23((String) obj3);
            }
        };
        $this$filter$iv = req;
        destination$iv$iv = new ArrayList();
        while (r11.hasNext()) {
            Iterable $this$filter$iv8 = $this$filter$iv;
            if (PY_DESKTOP.contains(pyName.invoke((String) element$iv$iv5))) {
                destination$iv$iv.add(element$iv$iv5);
            }
            $this$filter$iv = $this$filter$iv8;
        }
        desktopPy = (List) destination$iv$iv;
        if (!desktopPy.isEmpty()) {
            ((Collection) blockers).add(new Blocker(BlockerKind.AUTOMATION, CollectionsKt.joinToString$default(desktopPy, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda1
                public final Object invoke(Object obj3) {
                    return PluginConverter.analyze$lambda$25(pyName, (String) obj3);
                }
            }, 31, (Object) null)));
        }
        Iterable $this$firstOrNull$iv3 = CollectionsKt.listOf(new String[]{"main.py", "app.py", "plugin.py", "src/main.py"});
        it2 = $this$firstOrNull$iv3.iterator();
        do {
            if (it2.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it2.next();
        } while (!new File(file, (String) element$iv2).exists());
        pyEntry = (String) element$iv2;
        scanned = 0;
        bins = new ArrayList();
        pathHits = new LinkedHashSet();
        autoHit = false;
        gyp = false;
        $this$forEach$iv = SequencesKt.take(FilesKt.walkTopDown(dir).onEnter(new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$$ExternalSyntheticLambda2
            public final Object invoke(Object obj3) {
                return Boolean.valueOf(PluginConverter.analyze$lambda$27((File) obj3));
            }
        }), 6000);
        $i$f$forEach = 0;
        it3 = $this$forEach$iv.iterator();
        while (true) {
            pyName2 = pyName;
            if (it3.hasNext()) {
                break;
                break;
            }
            Object element$iv12 = it3.next();
            Sequence $this$forEach$iv5 = $this$forEach$iv;
            f = (File) element$iv12;
            if (f.isFile()) {
                $i$f$forEach2 = $i$f$forEach;
                String name2 = f.getName();
                it6 = it3;
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                n = name2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
                req2 = req;
                desktopPy2 = desktopPy;
                pyEntry2 = pyEntry;
                if (StringsKt.endsWith$default(n, ".exe", false, 2, (Object) null)) {
                    bins.add(FilesKt.relativeTo(f, file).getPath());
                } else {
                    bins.add(FilesKt.relativeTo(f, file).getPath());
                }
                if (Intrinsics.areEqual(n, "binding.gyp")) {
                    gyp = true;
                }
                if (scanned >= 300) {
                }
            } else {
                req2 = req;
                desktopPy2 = desktopPy;
                pyEntry2 = pyEntry;
                $i$f$forEach2 = $i$f$forEach;
                it6 = it3;
            }
            file = dir;
            pyName = pyName2;
            $this$forEach$iv = $this$forEach$iv5;
            $i$f$forEach = $i$f$forEach2;
            it3 = it6;
            desktopPy = desktopPy2;
            req = req2;
            pyEntry = pyEntry2;
        }
        List req4 = req;
        List desktopPy4 = desktopPy;
        String pyEntry4 = pyEntry;
        if (!bins.isEmpty()) {
            ((Collection) blockers).add(new Blocker(BlockerKind.NATIVE_BINARY, CollectionsKt.joinToString$default(CollectionsKt.take(bins, 5), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
        }
        if (gyp) {
            ((Collection) blockers).add(new Blocker(BlockerKind.NATIVE_MODULE, "binding.gyp"));
        }
        if (!pathHits.isEmpty()) {
            ((Collection) blockers).add(new Blocker(BlockerKind.OS_PATH, CollectionsKt.joinToString$default(CollectionsKt.take(pathHits, 4), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)));
        }
        if (autoHit) {
            $this$none$iv = blockers;
            if ($this$none$iv instanceof Collection) {
                it5 = $this$none$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z4 = true;
                        break;
                    }
                    element$iv3 = it5.next();
                    if (((Blocker) element$iv3).getKind() == BlockerKind.AUTOMATION) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z4 = false;
                        break;
                    }
                }
            } else {
                it5 = $this$none$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z4 = true;
                        break;
                    }
                    element$iv3 = it5.next();
                    if (((Blocker) element$iv3).getKind() == BlockerKind.AUTOMATION) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (z4) {
                ((Collection) blockers).add(new Blocker(BlockerKind.AUTOMATION, "源码引用桌面自动化库"));
            }
        }
        $this$distinctBy$iv = blockers;
        set$iv = new HashSet();
        list$iv = new ArrayList();
        while (r8.hasNext()) {
            it4 = (Blocker) e$iv;
            scanned = scanned;
            $this$distinctBy$iv = $this$distinctBy$iv;
            if (set$iv.add(TuplesKt.to(it4.getKind(), it4.getDetail()))) {
                list$iv.add(e$iv);
            }
        }
        return new Analysis(list$iv, nodeEntry, pyEntry4, pkgFile.exists(), req4, desktopPy4, netHint, fileHint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String analyze$lambda$23(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = ((String) CollectionsKt.first(StringsKt.split$default(it, new char[]{'=', '<', '>', '[', ';', '~', '!', ' '}, false, 0, 6, (Object) null))).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence analyze$lambda$25(Function1 $pyName, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CharSequence) $pyName.invoke(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean analyze$lambda$27(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Intrinsics.areEqual(it.getName(), "node_modules") || Intrinsics.areEqual(it.getName(), ".git") || Intrinsics.areEqual(it.getName(), ".mibot-shim")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String pickMirror(List<String> candidates) {
        String str;
        Object obj;
        Pair best = null;
        for (String u : candidates) {
            long t0 = System.nanoTime();
            try {
                Result.Companion companion = Result.Companion;
                PluginConverter pluginConverter = this;
                URLConnection uRLConnectionOpenConnection = new URL(u).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
                c.setConnectTimeout(4000);
                c.setReadTimeout(4000);
                c.setRequestMethod("GET");
                try {
                    int responseCode = c.getResponseCode();
                    boolean z = 200 <= responseCode && responseCode < 400;
                    c.disconnect();
                    obj = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th) {
                    c.disconnect();
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            boolean ok = ((Boolean) obj).booleanValue();
            long dt = (System.nanoTime() - t0) / ((long) 1000000);
            if (ok && (best == null || dt < ((Number) best.getSecond()).longValue())) {
                best = TuplesKt.to(u, Long.valueOf(dt));
            }
        }
        return (best == null || (str = (String) best.getFirst()) == null) ? (String) CollectionsKt.first(candidates) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeShims(File root, boolean controlAllowed) {
        File $this$writeShims_u24lambda_u2437 = new File(root, ".mibot-shim");
        $this$writeShims_u24lambda_u2437.mkdirs();
        File nm = new File($this$writeShims_u24lambda_u2437, "node_modules");
        writeShims$mod(nm, "electron", StringsKt.trimIndent("\n            // Mibot shim: desktop windows become a Mibot plugin panel (WebView).\n            const fs = require('fs'); const path = require('path');\n            const dir = process.env.MIBOT_BRIDGE || require('path').join(process.cwd(), '.mibot-bridge'); fs.mkdirSync(dir, { recursive: true });\n            class BrowserWindow { constructor(o) { this.opts = o || {}; this.webContents = { on() {}, send() {}, openDevTools() {} }; }\n              loadURL(u) { fs.writeFileSync(path.join(dir, 'panel.json'), JSON.stringify({ url: u, at: Date.now() })); return Promise.resolve(); }\n              loadFile(f) { return this.loadURL('file://' + path.resolve(f)); }\n              on() { return this; } once() { return this; } show() {} hide() {} close() {} setMenu() {} isDestroyed() { return false; } }\n            const app = { whenReady: () => Promise.resolve(), on() { return app; }, quit() {}, getPath: (k) => path.join(process.env.HOME || '/tmp', k), isPackaged: false };\n            module.exports = { app, BrowserWindow, ipcMain: { on() {}, handle() {} }, Menu: { setApplicationMenu() {}, buildFromTemplate: () => ({}) }, Tray: class {}, shell: { openExternal(u) { fs.appendFileSync(path.join(dir, 'open.jsonl'), JSON.stringify({ url: u }) + '\\n'); } }, dialog: { showMessageBox: async () => ({ response: 0 }) }, __mibotShim: true };\n        "));
        String auto = StringsKt.trimIndent("\n            // Mibot shim: desktop automation → Mibot virtual-screen / accessibility bridge queue.\n            const fs = require('fs'); const path = require('path');\n            const allowed = " + (controlAllowed ? "true" : "false") + ";\n            function q(op, args) {\n              if (!allowed) throw new Error('Mibot: 未授予「无障碍/虚拟屏操控」权限');\n              const dir = process.env.MIBOT_BRIDGE || require('path').join(process.cwd(), '.mibot-bridge'); fs.mkdirSync(dir, { recursive: true });\n              fs.appendFileSync(path.join(dir, 'control.jsonl'), JSON.stringify({ op, args, at: Date.now() }) + '\\n');\n            }\n            const api = new Proxy({}, { get: (_, k) => (...a) => q(String(k), a) });\n            module.exports = api; module.exports.default = api; module.exports.__mibotShim = true;\n        ");
        Iterable $this$forEach$iv = CollectionsKt.listOf(new String[]{"robotjs", "@nut-tree/nut-js", "@nut-tree-fork/nut-js", "iohook", "uiohook-napi", "active-win", "screenshot-desktop"});
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            writeShims$mod(nm, it, auto);
        }
        File $this$writeShims_u24lambda_u2440 = new File($this$writeShims_u24lambda_u2437, "py");
        $this$writeShims_u24lambda_u2440.mkdirs();
        String pyAuto = StringsKt.trimIndent("\n            # Mibot shim: desktop automation -> Mibot bridge queue (gated by the plugin's permission toggle).\n            import json, os, time\n            _ALLOWED = " + (controlAllowed ? "True" : "False") + "\n            def _q(op, *a, **k):\n                if not _ALLOWED:\n                    raise PermissionError('Mibot: 未授予「无障碍/虚拟屏操控」权限')\n                d = os.environ.get('MIBOT_BRIDGE', os.path.join(os.getcwd(), '.mibot-bridge'))\n                os.makedirs(d, exist_ok=True)\n                with open(os.path.join(d, 'control.jsonl'), 'a') as f:\n                    f.write(json.dumps({'op': op, 'args': [str(x) for x in a], 'at': time.time()}) + '\\n')\n            def __getattr__(name):\n                return lambda *a, **k: _q(name, *a, **k)\n        ");
        FilesKt.writeText$default(new File($this$writeShims_u24lambda_u2440, "pyautogui.py"), pyAuto, (Charset) null, 2, (Object) null);
        File $this$writeShims_u24lambda_u2441 = new File($this$writeShims_u24lambda_u2440, "pynput");
        $this$writeShims_u24lambda_u2441.mkdirs();
        FilesKt.writeText$default(new File($this$writeShims_u24lambda_u2441, "__init__.py"), pyAuto, (Charset) null, 2, (Object) null);
        FilesKt.writeText$default(new File($this$writeShims_u24lambda_u2440, "keyboard.py"), pyAuto, (Charset) null, 2, (Object) null);
    }

    private static final void writeShims$mod(File nm, String name, String body) {
        File $this$writeShims_u24mod_u24lambda_u2438 = new File(nm, name);
        $this$writeShims_u24mod_u24lambda_u2438.mkdirs();
        FilesKt.writeText$default(new File($this$writeShims_u24mod_u24lambda_u2438, "package.json"), "{\"name\":\"" + name + "\",\"version\":\"0.0.0-mibot-shim\",\"main\":\"index.js\"}", (Charset) null, 2, (Object) null);
        FilesKt.writeText$default(new File($this$writeShims_u24mod_u24lambda_u2438, "index.js"), body, (Charset) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shq(String s) {
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginConverter$convert$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginConvert.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/plugins/Conversion;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginConverter$convert$2", f = "PluginConvert.kt", i = {0, 0, 0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, 3, 3, 4, 4, 4, 4, 5, 5}, l = {257, 263, 270, 272, 285, 289}, m = "invokeSuspend", n = {"sb", "a", "missing", "env", "reg", "sb", "a", "missing", "env", "sb", "a", "missing", "env", "sb", "missing", "sb", "a", "missing", "env", "sb", "missing"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Conversion>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $fullName;
        final /* synthetic */ Function1<String, Unit> $log;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginConverter$convert$2$WhenMappings */
        /* JADX INFO: compiled from: PluginConvert.kt */
        @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BlockerKind.values().length];
                try {
                    iArr[BlockerKind.NATIVE_BINARY.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[BlockerKind.DSH_HOST.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[BlockerKind.ELECTRON.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[BlockerKind.AUTOMATION.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[BlockerKind.OS_PATH.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[BlockerKind.NATIVE_MODULE.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Context context, String str, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$fullName = str;
            this.$log = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$ctx, this.$fullName, this.$log, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Conversion> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:100:0x05dd  */
        /* JADX WARN: Code duplicated, block: B:104:0x060f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:105:0x0610  */
        /* JADX WARN: Code duplicated, block: B:108:0x0671 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:109:0x0672  */
        /* JADX WARN: Code duplicated, block: B:112:0x06c6  */
        /* JADX WARN: Code duplicated, block: B:114:0x06dc  */
        /* JADX WARN: Code duplicated, block: B:117:0x06eb  */
        /* JADX WARN: Code duplicated, block: B:120:0x06f5  */
        /* JADX WARN: Code duplicated, block: B:122:0x0703  */
        /* JADX WARN: Code duplicated, block: B:123:0x0706  */
        /* JADX WARN: Code duplicated, block: B:125:0x0720  */
        /* JADX WARN: Code duplicated, block: B:128:0x0728  */
        /* JADX WARN: Code duplicated, block: B:161:0x08bf  */
        /* JADX WARN: Code duplicated, block: B:163:0x08eb  */
        /* JADX WARN: Code duplicated, block: B:165:0x0949 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:166:0x094a  */
        /* JADX WARN: Code duplicated, block: B:169:0x0961  */
        /* JADX WARN: Code duplicated, block: B:171:0x0997  */
        /* JADX WARN: Code duplicated, block: B:175:0x09a5  */
        /* JADX WARN: Code duplicated, block: B:178:0x09af  */
        /* JADX WARN: Code duplicated, block: B:186:0x058b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:187:0x0589 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:190:? A[LOOP:0: B:83:0x056f->B:190:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x052b  */
        /* JADX WARN: Code duplicated, block: B:77:0x0555  */
        /* JADX WARN: Code duplicated, block: B:82:0x056b  */
        /* JADX WARN: Code duplicated, block: B:85:0x0575  */
        /* JADX WARN: Code duplicated, block: B:87:0x0584  */
        /* JADX WARN: Code duplicated, block: B:88:0x0586  */
        /* JADX WARN: Code duplicated, block: B:93:0x058e  */
        /* JADX WARN: Code duplicated, block: B:95:0x05cb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:96:0x05cc  */
        /* JADX WARN: Code duplicated, block: B:99:0x05d5  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            StringBuilder sb;
            Analysis a;
            Object $result;
            ArrayList missing;
            Object obj2;
            CharSequence charSequence;
            String str;
            String str2;
            String env;
            boolean smokeOk;
            String str3;
            String str4;
            List missing2;
            Object $result2;
            Analysis a2;
            StringBuilder sb2;
            boolean z;
            Object $result3;
            List missing3;
            StringBuilder sb3;
            String env2;
            String reg;
            ShellExecutor.ShellResult inst;
            Iterable $this$any$iv;
            Iterator it;
            boolean z2;
            Object element$iv;
            boolean z3;
            Object $result4;
            StringBuilder sb4;
            Object $result5;
            String env3;
            StringBuilder sb5;
            ShellExecutor.ShellResult rb;
            Object objInvokeSuspend$sh;
            Object $result6;
            StringBuilder sb6;
            Object $result7;
            ShellExecutor.ShellResult smoke;
            boolean smokeOk2;
            MatchResult matchResultFind$default;
            String str5;
            String m;
            String str6;
            String str7;
            List groupValues;
            ShellExecutor.ShellResult inst2;
            Object $result8;
            StringBuilder sb7;
            List missing4;
            ConvState state;
            ShellExecutor.ShellResult smoke2;
            boolean smokeOk3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result9 = obj;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    sb = new StringBuilder();
                    InstalledPlugin p = PluginStore.INSTANCE.get(this.$ctx, this.$fullName);
                    if (p == null) {
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, ConvState.FAIL, CollectionsKt.emptyList(), "插件尚未下载");
                    }
                    File src = new File(p.getDir());
                    invokeSuspend$say(sb, this.$log, "① 分析清单与依赖 …");
                    a = PluginConverter.INSTANCE.analyze(src);
                    if (a.getBlockers().isEmpty()) {
                        invokeSuspend$say(sb, this.$log, "   未发现桌面专用依赖");
                    }
                    Iterable $this$forEach$iv = a.getBlockers();
                    Function1<String, Unit> function1 = this.$log;
                    for (Object element$iv2 : $this$forEach$iv) {
                        Blocker it2 = (Blocker) element$iv2;
                        invokeSuspend$say(sb, function1, "   ⚠ " + it2.getKind().getZh() + "：" + it2.getDetail());
                        $this$withContext = $this$withContext;
                        $result9 = $result9;
                    }
                    $result = $result9;
                    if (a.getNodeEntry() == null && a.getPyEntry() == null) {
                        invokeSuspend$say(sb, this.$log, "   没有找到可加载的 Node / Python 入口");
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, ConvState.FAIL, CollectionsKt.emptyList(), "没有可在沙箱运行的入口（非 Node / Python 插件，或仅含原生程序）");
                    }
                    missing = new ArrayList();
                    Iterable $this$forEach$iv2 = a.getBlockers();
                    int $i$f$forEach = 0;
                    for (Iterator it3 = $this$forEach$iv2.iterator(); it3.hasNext(); it3 = it3) {
                        Object element$iv3 = it3.next();
                        Blocker b = (Blocker) element$iv3;
                        switch (WhenMappings.$EnumSwitchMapping$0[b.getKind().ordinal()]) {
                            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                                missing.add("原生程序不可用：" + b.getDetail());
                                break;
                            case OmegaControl.AUTONOMY_FULL /* 2 */:
                                missing.add("DSH 插件：请在详情页「DSH 宿主」卡片里启动（转换不加载 DSH 插件）");
                                break;
                            case 3:
                                missing.add("桌面窗口 → 插件面板（WebView，实验）");
                                break;
                            case 4:
                                missing.add("桌面自动化 → 虚拟屏/无障碍桥（请求只入队，执行端未接入）");
                                break;
                            case 5:
                                missing.add("Windows/macOS 路径已重定向到沙箱目录，硬编码路径可能失效");
                                break;
                            case 6:
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        $i$f$forEach = $i$f$forEach;
                    }
                    RootfsManager rf = RootfsManager.Companion.getInstance(this.$ctx);
                    if (rf.isInstalled() && PRootKernel.INSTANCE.isBooted()) {
                        File sbDir = new File(rf.getRootfsDir(), "root/.mibot/plugins/" + p.getId());
                        invokeSuspend$say(sb, this.$log, "② 同步到沙箱 /root/.mibot/plugins/" + p.getId());
                        try {
                            Result.Companion companion = Result.Companion;
                            FilesKt.deleteRecursively(sbDir);
                            obj2 = Result.constructor-impl(Boxing.boxBoolean(FilesKt.copyRecursively$default(src, sbDir, true, (Function2) null, 4, (Object) null)));
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        Context context = this.$ctx;
                        String str8 = this.$fullName;
                        Throwable it4 = Result.exceptionOrNull-impl(obj2);
                        if (it4 != null) {
                            return invokeSuspend$done(sb, context, str8, ConvState.FAIL, missing, "复制到沙箱失败：" + it4.getMessage());
                        }
                        boolean control = Intrinsics.areEqual(p.getPerms().get("control"), Boxing.boxBoolean(true));
                        PluginConverter.INSTANCE.writeShims(sbDir, control);
                        invokeSuspend$say(sb, this.$log, "   已写入兼容层：electron → 插件面板，自动化 → 桥接队列（" + (control ? "已授权" : "未授权，调用会被拒绝") + "），路径 → 沙箱目录");
                        String dirIn = "/root/.mibot/plugins/" + p.getId();
                        charSequence = "MIBOT_SMOKE_OK";
                        str = "）";
                        str2 = "依赖安装失败（退出码 ";
                        env = "cd " + PluginConverter.INSTANCE.shq(dirIn) + " && export HOME=" + PluginConverter.INSTANCE.shq(dirIn + "/.home") + " XDG_CONFIG_HOME=" + PluginConverter.INSTANCE.shq(dirIn + "/.home/.config") + " APPDATA=" + PluginConverter.INSTANCE.shq(dirIn + "/.home/AppData") + " LOCALAPPDATA=" + PluginConverter.INSTANCE.shq(dirIn + "/.home/AppData/Local") + " MIBOT_BRIDGE=" + PluginConverter.INSTANCE.shq(dirIn + "/.mibot-bridge") + " NODE_PATH=" + PluginConverter.INSTANCE.shq(dirIn + "/.mibot-shim/node_modules") + " PYTHONPATH=" + PluginConverter.INSTANCE.shq(dirIn + "/.mibot-shim/py") + " && mkdir -p \"$HOME/.config\" \"$APPDATA/Local\" && ";
                        smokeOk = false;
                        if (a.getNodeEntry() == null || !a.getHasPackageJson()) {
                            str3 = str;
                            str4 = str2;
                            if (a.getPyEntry() != null) {
                                String idx = PluginConverter.INSTANCE.pickMirror(CollectionsKt.listOf(new String[]{"https://pypi.tuna.tsinghua.edu.cn/simple/", "https://pypi.org/simple/"}));
                                Iterable $this$filterTo$iv$iv = a.getRequirements();
                                int $i$f$filter = 0;
                                Collection destination$iv$iv = new ArrayList();
                                int $i$f$filterTo = 0;
                                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                    String r = (String) element$iv$iv;
                                    int $i$f$filter2 = $i$f$filter;
                                    Iterable $this$none$iv = a.getDesktopOnlyPy();
                                    int $i$f$filterTo2 = $i$f$filterTo;
                                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                                        z = true;
                                    } else {
                                        Iterator it5 = $this$none$iv.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                Object element$iv4 = it5.next();
                                                Iterator it6 = it5;
                                                if (Intrinsics.areEqual((String) element$iv4, r)) {
                                                    z = false;
                                                } else {
                                                    it5 = it6;
                                                }
                                            } else {
                                                z = true;
                                            }
                                        }
                                    }
                                    if (z) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                    $i$f$filter = $i$f$filter2;
                                    $i$f$filterTo = $i$f$filterTo2;
                                }
                                List reqs = (List) destination$iv$iv;
                                invokeSuspend$say(sb, this.$log, "③ 安装 Python 依赖（镜像 " + new URL(idx).getHost() + "，跳过桌面专用 " + a.getDesktopOnlyPy().size() + " 个）…");
                                String idx2 = reqs.isEmpty() ? "true" : "pip install --no-cache-dir --break-system-packages -i " + idx + " " + CollectionsKt.joinToString$default(reqs, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda2
                                    public final Object invoke(Object obj3) {
                                        return PluginConverter.AnonymousClass2.invokeSuspend$lambda$10((String) obj3);
                                    }
                                }, 30, (Object) null) + " 2>&1 | tail -n 10";
                                this.L$0 = sb;
                                this.L$1 = a;
                                this.L$2 = missing;
                                this.L$3 = env;
                                this.label = 5;
                                $result2 = invokeSuspend$sh(this.$ctx, env, "(command -v python3 >/dev/null || apk add --no-cache python3 py3-pip >/dev/null 2>&1) && (command -v pip >/dev/null || apk add --no-cache py3-pip >/dev/null 2>&1) && " + idx2, 420000L, (Continuation) this);
                                if ($result2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                a2 = a;
                                sb2 = sb;
                                inst2 = (ShellExecutor.ShellResult) $result2;
                                invokeSuspend$say(sb2, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(inst2.getOutput()).toString()), 8), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda3
                                    public final Object invoke(Object obj3) {
                                        return PluginConverter.AnonymousClass2.invokeSuspend$lambda$11((String) obj3);
                                    }
                                }, 30, (Object) null));
                                if (inst2.getExitCode() != 0) {
                                    return invokeSuspend$done(sb2, this.$ctx, this.$fullName, ConvState.FAIL, missing, str4 + inst2.getExitCode() + str3);
                                }
                                invokeSuspend$say(sb2, this.$log, "④ 冒烟测试：编译 " + a2.getPyEntry());
                                Context context2 = this.$ctx;
                                String strShq = PluginConverter.INSTANCE.shq(a2.getPyEntry());
                                this.L$0 = sb2;
                                this.L$1 = missing;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 6;
                                $result8 = invokeSuspend$sh(context2, env, "timeout 25 python3 -m py_compile " + strShq + " && echo MIBOT_SMOKE_OK", 60000L, (Continuation) this);
                                if ($result8 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                sb7 = sb2;
                                missing4 = missing;
                                smoke2 = (ShellExecutor.ShellResult) $result8;
                                smokeOk3 = StringsKt.contains$default(smoke2.getOutput(), charSequence, false, 2, (Object) null);
                                if (!smokeOk3) {
                                    return invokeSuspend$done(sb7, this.$ctx, this.$fullName, ConvState.FAIL, missing4, "Python 入口编译失败：" + StringsKt.takeLast(StringsKt.trim(smoke2.getOutput()).toString(), 160));
                                }
                                sb = sb7;
                                smokeOk = smokeOk3;
                                missing2 = missing4;
                            } else {
                                missing2 = missing;
                            }
                        } else {
                            String reg2 = PluginConverter.INSTANCE.pickMirror(CollectionsKt.listOf(new String[]{"https://registry.npmmirror.com/", "https://registry.npmjs.org/"}));
                            invokeSuspend$say(sb, this.$log, "③ 安装 Node 依赖（镜像 " + new URL(reg2).getHost() + "）…");
                            this.L$0 = sb;
                            this.L$1 = a;
                            this.L$2 = missing;
                            this.L$3 = env;
                            this.L$4 = reg2;
                            this.label = 1;
                            $result3 = invokeSuspend$sh(this.$ctx, env, "(command -v node >/dev/null && command -v npm >/dev/null || apk add --no-cache nodejs npm >/dev/null 2>&1) && npm install --omit=dev --ignore-scripts --no-audit --no-fund --registry=" + reg2 + " 2>&1 | tail -n 15", 420000L, (Continuation) this);
                            if ($result3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            missing3 = missing;
                            sb3 = sb;
                            env2 = env;
                            reg = reg2;
                            inst = (ShellExecutor.ShellResult) $result3;
                            invokeSuspend$say(sb3, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(inst.getOutput()).toString()), 8), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj3) {
                                    return PluginConverter.AnonymousClass2.invokeSuspend$lambda$5((String) obj3);
                                }
                            }, 30, (Object) null));
                            if (inst.getExitCode() != 0) {
                                return invokeSuspend$done(sb3, this.$ctx, this.$fullName, ConvState.FAIL, missing3, str2 + inst.getExitCode() + str);
                            }
                            $this$any$iv = a.getBlockers();
                            if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        element$iv = it.next();
                                        if (((Blocker) element$iv).getKind() == BlockerKind.NATIVE_MODULE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            z2 = true;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                invokeSuspend$say(sb3, this.$log, "   重编译原生模块（arm64）…");
                                this.L$0 = sb3;
                                this.L$1 = a;
                                this.L$2 = missing3;
                                this.L$3 = env2;
                                this.L$4 = null;
                                this.label = 2;
                                $result4 = invokeSuspend$sh(this.$ctx, env2, "(command -v make >/dev/null || apk add --no-cache python3 make g++ >/dev/null 2>&1); npm rebuild --registry=" + reg + " 2>&1 | tail -n 8", 420000L, (Continuation) this);
                                if ($result4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                sb4 = sb3;
                                rb = (ShellExecutor.ShellResult) $result4;
                                if (rb.getExitCode() == 0) {
                                    invokeSuspend$say(sb4, this.$log, "   原生模块重编译完成");
                                } else {
                                    invokeSuspend$say(sb4, this.$log, "   原生模块重编译失败");
                                    missing3.add("部分原生模块无法为 arm64 编译");
                                }
                                sb3 = sb4;
                            }
                            this.L$0 = sb3;
                            this.L$1 = a;
                            this.L$2 = missing3;
                            this.L$3 = env2;
                            this.L$4 = null;
                            this.label = 3;
                            if (invokeSuspend$sh(this.$ctx, env2, "for m in electron robotjs iohook uiohook-napi active-win screenshot-desktop; do [ -d node_modules/$m ] && rm -rf node_modules/$m; done; true", 30000L, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result5 = $result;
                            StringBuilder sb8 = sb3;
                            env3 = env2;
                            sb5 = sb8;
                            invokeSuspend$say(sb5, this.$log, "④ 冒烟测试：加载入口 " + a.getNodeEntry());
                            Context context3 = this.$ctx;
                            String strShq2 = PluginConverter.INSTANCE.shq(a.getNodeEntry());
                            this.L$0 = sb5;
                            this.L$1 = missing3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            objInvokeSuspend$sh = invokeSuspend$sh(context3, env3, "timeout 25 node -e \"require(require('path').resolve(process.argv[1])); console.log('MIBOT_SMOKE_OK')\" " + strShq2 + " 2>&1 | tail -n 12", 60000L, (Continuation) this);
                            if (objInvokeSuspend$sh == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result6 = $result5;
                            sb6 = sb5;
                            missing2 = missing3;
                            $result7 = objInvokeSuspend$sh;
                            smoke = (ShellExecutor.ShellResult) $result7;
                            smokeOk2 = StringsKt.contains$default(smoke.getOutput(), charSequence, false, 2, (Object) null);
                            invokeSuspend$say(sb6, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(smoke.getOutput()).toString()), 6), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj3) {
                                    return PluginConverter.AnonymousClass2.invokeSuspend$lambda$7((String) obj3);
                                }
                            }, 30, (Object) null));
                            if (!smokeOk2) {
                                matchResultFind$default = Regex.find$default(new Regex("Cannot find module '([^']+)'"), smoke.getOutput(), 0, 2, (Object) null);
                                if (matchResultFind$default != null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
                                    str5 = null;
                                } else {
                                    str5 = (String) groupValues.get(1);
                                }
                                m = str5;
                                Context context4 = this.$ctx;
                                String str9 = this.$fullName;
                                ConvState convState = ConvState.FAIL;
                                if (m != null) {
                                    if (StringsKt.contains(m, "dsh", true)) {
                                        str7 = "（DSH 宿主模块，Omega 尚未提供）";
                                    } else {
                                        str7 = "";
                                    }
                                    str6 = "入口加载失败：缺少模块 " + m + str7;
                                } else {
                                    str6 = "入口加载失败（见日志）";
                                }
                                return invokeSuspend$done(sb6, context4, str9, convState, missing2, str6);
                            }
                            smokeOk = smokeOk2;
                            sb = sb6;
                        }
                        invokeSuspend$say(sb, this.$log, "⑤ 结果");
                        if (smokeOk || !missing2.isEmpty()) {
                            state = ConvState.PARTIAL;
                        } else {
                            state = ConvState.OK;
                        }
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                    }
                    invokeSuspend$say(sb, this.$log, "② 沙箱未就绪");
                    return invokeSuspend$done(sb, this.$ctx, this.$fullName, ConvState.FAIL, missing, "Linux 沙箱未就绪：请先在「设置 → 沙箱」完成初始化后重试");
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    $result3 = obj;
                    String reg3 = (String) this.L$4;
                    String env4 = (String) this.L$3;
                    List missing5 = (List) this.L$2;
                    Analysis a3 = (Analysis) this.L$1;
                    StringBuilder sb9 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    $result = $result3;
                    str = "）";
                    str2 = "依赖安装失败（退出码 ";
                    a = a3;
                    charSequence = "MIBOT_SMOKE_OK";
                    sb3 = sb9;
                    reg = reg3;
                    env2 = env4;
                    missing3 = missing5;
                    inst = (ShellExecutor.ShellResult) $result3;
                    invokeSuspend$say(sb3, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(inst.getOutput()).toString()), 8), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$5((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (inst.getExitCode() != 0) {
                        return invokeSuspend$done(sb3, this.$ctx, this.$fullName, ConvState.FAIL, missing3, str2 + inst.getExitCode() + str);
                    }
                    $this$any$iv = a.getBlockers();
                    if ($this$any$iv instanceof Collection) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                if (((Blocker) element$iv).getKind() == BlockerKind.NATIVE_MODULE) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                element$iv = it.next();
                                if (((Blocker) element$iv).getKind() == BlockerKind.NATIVE_MODULE) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    if (z2) {
                        invokeSuspend$say(sb3, this.$log, "   重编译原生模块（arm64）…");
                        this.L$0 = sb3;
                        this.L$1 = a;
                        this.L$2 = missing3;
                        this.L$3 = env2;
                        this.L$4 = null;
                        this.label = 2;
                        $result4 = invokeSuspend$sh(this.$ctx, env2, "(command -v make >/dev/null || apk add --no-cache python3 make g++ >/dev/null 2>&1); npm rebuild --registry=" + reg + " 2>&1 | tail -n 8", 420000L, (Continuation) this);
                        if ($result4 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sb4 = sb3;
                        rb = (ShellExecutor.ShellResult) $result4;
                        if (rb.getExitCode() == 0) {
                            invokeSuspend$say(sb4, this.$log, "   原生模块重编译完成");
                        } else {
                            invokeSuspend$say(sb4, this.$log, "   原生模块重编译失败");
                            missing3.add("部分原生模块无法为 arm64 编译");
                        }
                        sb3 = sb4;
                    }
                    this.L$0 = sb3;
                    this.L$1 = a;
                    this.L$2 = missing3;
                    this.L$3 = env2;
                    this.L$4 = null;
                    this.label = 3;
                    if (invokeSuspend$sh(this.$ctx, env2, "for m in electron robotjs iohook uiohook-napi active-win screenshot-desktop; do [ -d node_modules/$m ] && rm -rf node_modules/$m; done; true", 30000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result5 = $result;
                    StringBuilder sb10 = sb3;
                    env3 = env2;
                    sb5 = sb10;
                    invokeSuspend$say(sb5, this.$log, "④ 冒烟测试：加载入口 " + a.getNodeEntry());
                    Context context5 = this.$ctx;
                    String strShq3 = PluginConverter.INSTANCE.shq(a.getNodeEntry());
                    this.L$0 = sb5;
                    this.L$1 = missing3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                    objInvokeSuspend$sh = invokeSuspend$sh(context5, env3, "timeout 25 node -e \"require(require('path').resolve(process.argv[1])); console.log('MIBOT_SMOKE_OK')\" " + strShq3 + " 2>&1 | tail -n 12", 60000L, (Continuation) this);
                    if (objInvokeSuspend$sh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result6 = $result5;
                    sb6 = sb5;
                    missing2 = missing3;
                    $result7 = objInvokeSuspend$sh;
                    smoke = (ShellExecutor.ShellResult) $result7;
                    smokeOk2 = StringsKt.contains$default(smoke.getOutput(), charSequence, false, 2, (Object) null);
                    invokeSuspend$say(sb6, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(smoke.getOutput()).toString()), 6), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$7((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (!smokeOk2) {
                        smokeOk = smokeOk2;
                        sb = sb6;
                        invokeSuspend$say(sb, this.$log, "⑤ 结果");
                        if (smokeOk) {
                            state = ConvState.PARTIAL;
                        } else {
                            state = ConvState.PARTIAL;
                        }
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                    }
                    matchResultFind$default = Regex.find$default(new Regex("Cannot find module '([^']+)'"), smoke.getOutput(), 0, 2, (Object) null);
                    if (matchResultFind$default != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    m = str5;
                    Context context6 = this.$ctx;
                    String str10 = this.$fullName;
                    ConvState convState2 = ConvState.FAIL;
                    if (m != null) {
                        if (StringsKt.contains(m, "dsh", true)) {
                            str7 = "（DSH 宿主模块，Omega 尚未提供）";
                        } else {
                            str7 = "";
                        }
                        str6 = "入口加载失败：缺少模块 " + m + str7;
                    } else {
                        str6 = "入口加载失败（见日志）";
                    }
                    return invokeSuspend$done(sb6, context6, str10, convState2, missing2, str6);
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    $result4 = obj;
                    env2 = (String) this.L$3;
                    missing3 = (List) this.L$2;
                    a = (Analysis) this.L$1;
                    sb4 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    $result = $result4;
                    charSequence = "MIBOT_SMOKE_OK";
                    rb = (ShellExecutor.ShellResult) $result4;
                    if (rb.getExitCode() == 0) {
                        invokeSuspend$say(sb4, this.$log, "   原生模块重编译完成");
                    } else {
                        invokeSuspend$say(sb4, this.$log, "   原生模块重编译失败");
                        missing3.add("部分原生模块无法为 arm64 编译");
                    }
                    sb3 = sb4;
                    this.L$0 = sb3;
                    this.L$1 = a;
                    this.L$2 = missing3;
                    this.L$3 = env2;
                    this.L$4 = null;
                    this.label = 3;
                    if (invokeSuspend$sh(this.$ctx, env2, "for m in electron robotjs iohook uiohook-napi active-win screenshot-desktop; do [ -d node_modules/$m ] && rm -rf node_modules/$m; done; true", 30000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result5 = $result;
                    StringBuilder sb11 = sb3;
                    env3 = env2;
                    sb5 = sb11;
                    invokeSuspend$say(sb5, this.$log, "④ 冒烟测试：加载入口 " + a.getNodeEntry());
                    Context context7 = this.$ctx;
                    String strShq4 = PluginConverter.INSTANCE.shq(a.getNodeEntry());
                    this.L$0 = sb5;
                    this.L$1 = missing3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                    objInvokeSuspend$sh = invokeSuspend$sh(context7, env3, "timeout 25 node -e \"require(require('path').resolve(process.argv[1])); console.log('MIBOT_SMOKE_OK')\" " + strShq4 + " 2>&1 | tail -n 12", 60000L, (Continuation) this);
                    if (objInvokeSuspend$sh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result6 = $result5;
                    sb6 = sb5;
                    missing2 = missing3;
                    $result7 = objInvokeSuspend$sh;
                    smoke = (ShellExecutor.ShellResult) $result7;
                    smokeOk2 = StringsKt.contains$default(smoke.getOutput(), charSequence, false, 2, (Object) null);
                    invokeSuspend$say(sb6, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(smoke.getOutput()).toString()), 6), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$7((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (!smokeOk2) {
                        smokeOk = smokeOk2;
                        sb = sb6;
                        invokeSuspend$say(sb, this.$log, "⑤ 结果");
                        if (smokeOk) {
                            state = ConvState.PARTIAL;
                        } else {
                            state = ConvState.PARTIAL;
                        }
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                    }
                    matchResultFind$default = Regex.find$default(new Regex("Cannot find module '([^']+)'"), smoke.getOutput(), 0, 2, (Object) null);
                    if (matchResultFind$default != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    m = str5;
                    Context context8 = this.$ctx;
                    String str11 = this.$fullName;
                    ConvState convState3 = ConvState.FAIL;
                    if (m != null) {
                        if (StringsKt.contains(m, "dsh", true)) {
                            str7 = "（DSH 宿主模块，Omega 尚未提供）";
                        } else {
                            str7 = "";
                        }
                        str6 = "入口加载失败：缺少模块 " + m + str7;
                    } else {
                        str6 = "入口加载失败（见日志）";
                    }
                    return invokeSuspend$done(sb6, context8, str11, convState3, missing2, str6);
                case 3:
                    $result5 = obj;
                    String env5 = (String) this.L$3;
                    missing3 = (List) this.L$2;
                    a = (Analysis) this.L$1;
                    StringBuilder sb12 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result5);
                    env3 = env5;
                    charSequence = "MIBOT_SMOKE_OK";
                    sb5 = sb12;
                    invokeSuspend$say(sb5, this.$log, "④ 冒烟测试：加载入口 " + a.getNodeEntry());
                    Context context9 = this.$ctx;
                    String strShq5 = PluginConverter.INSTANCE.shq(a.getNodeEntry());
                    this.L$0 = sb5;
                    this.L$1 = missing3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                    objInvokeSuspend$sh = invokeSuspend$sh(context9, env3, "timeout 25 node -e \"require(require('path').resolve(process.argv[1])); console.log('MIBOT_SMOKE_OK')\" " + strShq5 + " 2>&1 | tail -n 12", 60000L, (Continuation) this);
                    if (objInvokeSuspend$sh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result6 = $result5;
                    sb6 = sb5;
                    missing2 = missing3;
                    $result7 = objInvokeSuspend$sh;
                    smoke = (ShellExecutor.ShellResult) $result7;
                    smokeOk2 = StringsKt.contains$default(smoke.getOutput(), charSequence, false, 2, (Object) null);
                    invokeSuspend$say(sb6, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(smoke.getOutput()).toString()), 6), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$7((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (!smokeOk2) {
                        smokeOk = smokeOk2;
                        sb = sb6;
                        invokeSuspend$say(sb, this.$log, "⑤ 结果");
                        if (smokeOk) {
                            state = ConvState.PARTIAL;
                        } else {
                            state = ConvState.PARTIAL;
                        }
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                    }
                    matchResultFind$default = Regex.find$default(new Regex("Cannot find module '([^']+)'"), smoke.getOutput(), 0, 2, (Object) null);
                    if (matchResultFind$default != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    m = str5;
                    Context context10 = this.$ctx;
                    String str12 = this.$fullName;
                    ConvState convState4 = ConvState.FAIL;
                    if (m != null) {
                        if (StringsKt.contains(m, "dsh", true)) {
                            str7 = "（DSH 宿主模块，Omega 尚未提供）";
                        } else {
                            str7 = "";
                        }
                        str6 = "入口加载失败：缺少模块 " + m + str7;
                    } else {
                        str6 = "入口加载失败（见日志）";
                    }
                    return invokeSuspend$done(sb6, context10, str12, convState4, missing2, str6);
                case 4:
                    $result7 = obj;
                    List missing6 = (List) this.L$1;
                    StringBuilder sb13 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result7);
                    missing2 = missing6;
                    sb6 = sb13;
                    charSequence = "MIBOT_SMOKE_OK";
                    $result6 = $result7;
                    smoke = (ShellExecutor.ShellResult) $result7;
                    smokeOk2 = StringsKt.contains$default(smoke.getOutput(), charSequence, false, 2, (Object) null);
                    invokeSuspend$say(sb6, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(smoke.getOutput()).toString()), 6), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$7((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (!smokeOk2) {
                        smokeOk = smokeOk2;
                        sb = sb6;
                        invokeSuspend$say(sb, this.$log, "⑤ 结果");
                        if (smokeOk) {
                            state = ConvState.PARTIAL;
                        } else {
                            state = ConvState.PARTIAL;
                        }
                        return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                    }
                    matchResultFind$default = Regex.find$default(new Regex("Cannot find module '([^']+)'"), smoke.getOutput(), 0, 2, (Object) null);
                    if (matchResultFind$default != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    m = str5;
                    Context context11 = this.$ctx;
                    String str13 = this.$fullName;
                    ConvState convState5 = ConvState.FAIL;
                    if (m != null) {
                        if (StringsKt.contains(m, "dsh", true)) {
                            str7 = "（DSH 宿主模块，Omega 尚未提供）";
                        } else {
                            str7 = "";
                        }
                        str6 = "入口加载失败：缺少模块 " + m + str7;
                    } else {
                        str6 = "入口加载失败（见日志）";
                    }
                    return invokeSuspend$done(sb6, context11, str13, convState5, missing2, str6);
                case 5:
                    $result2 = obj;
                    env = (String) this.L$3;
                    List missing7 = (List) this.L$2;
                    a2 = (Analysis) this.L$1;
                    StringBuilder sb14 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    str4 = "依赖安装失败（退出码 ";
                    charSequence = "MIBOT_SMOKE_OK";
                    missing = missing7;
                    str3 = "）";
                    sb2 = sb14;
                    inst2 = (ShellExecutor.ShellResult) $result2;
                    invokeSuspend$say(sb2, this.$log, CollectionsKt.joinToString$default(CollectionsKt.takeLast(StringsKt.lines(StringsKt.trim(inst2.getOutput()).toString()), 8), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3) {
                            return PluginConverter.AnonymousClass2.invokeSuspend$lambda$11((String) obj3);
                        }
                    }, 30, (Object) null));
                    if (inst2.getExitCode() != 0) {
                        return invokeSuspend$done(sb2, this.$ctx, this.$fullName, ConvState.FAIL, missing, str4 + inst2.getExitCode() + str3);
                    }
                    invokeSuspend$say(sb2, this.$log, "④ 冒烟测试：编译 " + a2.getPyEntry());
                    Context context12 = this.$ctx;
                    String strShq6 = PluginConverter.INSTANCE.shq(a2.getPyEntry());
                    this.L$0 = sb2;
                    this.L$1 = missing;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 6;
                    $result8 = invokeSuspend$sh(context12, env, "timeout 25 python3 -m py_compile " + strShq6 + " && echo MIBOT_SMOKE_OK", 60000L, (Continuation) this);
                    if ($result8 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sb7 = sb2;
                    missing4 = missing;
                    smoke2 = (ShellExecutor.ShellResult) $result8;
                    smokeOk3 = StringsKt.contains$default(smoke2.getOutput(), charSequence, false, 2, (Object) null);
                    if (!smokeOk3) {
                        return invokeSuspend$done(sb7, this.$ctx, this.$fullName, ConvState.FAIL, missing4, "Python 入口编译失败：" + StringsKt.takeLast(StringsKt.trim(smoke2.getOutput()).toString(), 160));
                    }
                    sb = sb7;
                    smokeOk = smokeOk3;
                    missing2 = missing4;
                    invokeSuspend$say(sb, this.$log, "⑤ 结果");
                    if (smokeOk) {
                        state = ConvState.PARTIAL;
                    } else {
                        state = ConvState.PARTIAL;
                    }
                    return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                case 6:
                    $result8 = obj;
                    List missing8 = (List) this.L$1;
                    StringBuilder sb15 = (StringBuilder) this.L$0;
                    ResultKt.throwOnFailure($result8);
                    charSequence = "MIBOT_SMOKE_OK";
                    missing4 = missing8;
                    sb7 = sb15;
                    smoke2 = (ShellExecutor.ShellResult) $result8;
                    smokeOk3 = StringsKt.contains$default(smoke2.getOutput(), charSequence, false, 2, (Object) null);
                    if (!smokeOk3) {
                        return invokeSuspend$done(sb7, this.$ctx, this.$fullName, ConvState.FAIL, missing4, "Python 入口编译失败：" + StringsKt.takeLast(StringsKt.trim(smoke2.getOutput()).toString(), 160));
                    }
                    sb = sb7;
                    smokeOk = smokeOk3;
                    missing2 = missing4;
                    invokeSuspend$say(sb, this.$log, "⑤ 结果");
                    if (smokeOk) {
                        state = ConvState.PARTIAL;
                    } else {
                        state = ConvState.PARTIAL;
                    }
                    return invokeSuspend$done(sb, this.$ctx, this.$fullName, state, missing2, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final void invokeSuspend$say(StringBuilder sb, Function1<? super String, Unit> function1, String s) {
            sb.append(s).append('\n');
            function1.invoke(s);
        }

        private static final Conversion invokeSuspend$done(StringBuilder sb, Context $ctx, String $fullName, ConvState state, List<String> list, String reason) {
            List listDistinct = CollectionsKt.distinct(list);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final Conversion c = new Conversion(state, listDistinct, reason, string, System.currentTimeMillis());
            PluginStore.INSTANCE.update($ctx, $fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginConverter$convert$2$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return PluginConverter.AnonymousClass2.invokeSuspend$done$lambda$0(c, (InstalledPlugin) obj);
                }
            });
            return c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InstalledPlugin invokeSuspend$done$lambda$0(Conversion $c, InstalledPlugin it) {
            return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : null, (7039 & 256) != 0 ? it.perms : null, (7039 & DisplayBitmapLimits.MAX_THUMBNAIL_EDGE_PX) != 0 ? it.conversion : $c, (7039 & 1024) != 0 ? it.note : null, (7039 & 2048) != 0 ? it.host : null, (7039 & DisplayBitmapLimits.MAX_DISPLAY_EDGE_PX) != 0 ? it.toolPolicy : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invokeSuspend$sh(Context $ctx, String env, String cmd, long timeoutMs, Continuation<? super ShellExecutor.ShellResult> continuation) {
            return ShellExecutor.execute$default(ShellExecutor.INSTANCE, $ctx, env + cmd, timeoutMs, (Map) null, (Function1) null, continuation, 24, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$5(String it) {
            return "   " + it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$7(String it) {
            return "   " + it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$10(String it) {
            return PluginConverter.INSTANCE.shq(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$11(String it) {
            return "   " + it;
        }
    }

    public final Object convert(Context ctx, String fullName, Function1<? super String, Unit> function1, Continuation<? super Conversion> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, fullName, function1, null), continuation);
    }
}
