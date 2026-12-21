package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.mibot.gateway.GatewayNet;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginAdapters.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0005J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginAdapters;", "", "<init>", "()V", "OFM", "", "allowHosts", "", "hasAdapter", "", "fullName", "read", "dir", "Ljava/io/File;", "rel", "audit", "Lcom/openminis/app/mibot/plugins/PluginAdapters$Report;", "inst", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "ATTRIBUTION", "preview", "enable", "Lcom/openminis/app/mibot/plugins/PluginAdapters$EnableResult;", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;Lcom/openminis/app/mibot/plugins/InstalledPlugin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Finding", "Report", "EnableResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginAdapters {
    public static final String ATTRIBUTION = "dsh-our-free-model · MIT License · © 2026 Ebony-Vinyl · github.com/Ebony-Vinyl/dsh-our-free-model。Omega 只读取已安装插件里的网关地址与模型清单，不复制、不执行插件代码。";
    private static final String OFM = "ebony-vinyl/dsh-our-free-model";
    public static final PluginAdapters INSTANCE = new PluginAdapters();
    private static final Set<String> allowHosts = SetsKt.setOf("api.kilo.ai");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PluginAdapters.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginAdapters$Finding;", "", "part", "", "verdict", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPart", "()Ljava/lang/String;", "getVerdict", "getReason", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Finding {
        public static final int $stable = 0;
        private final String part;
        private final String reason;
        private final String verdict;

        public static /* synthetic */ Finding copy$default(Finding finding, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = finding.part;
            }
            if ((i & 2) != 0) {
                str2 = finding.verdict;
            }
            if ((i & 4) != 0) {
                str3 = finding.reason;
            }
            return finding.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPart() {
            return this.part;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVerdict() {
            return this.verdict;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Finding copy(String part, String verdict, String reason) {
            Intrinsics.checkNotNullParameter(part, "part");
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Finding(part, verdict, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Finding)) {
                return false;
            }
            Finding finding = (Finding) other;
            return Intrinsics.areEqual(this.part, finding.part) && Intrinsics.areEqual(this.verdict, finding.verdict) && Intrinsics.areEqual(this.reason, finding.reason);
        }

        public int hashCode() {
            return (((this.part.hashCode() * 31) + this.verdict.hashCode()) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Finding(part=" + this.part + ", verdict=" + this.verdict + ", reason=" + this.reason + ")";
        }

        public Finding(String part, String verdict, String reason) {
            Intrinsics.checkNotNullParameter(part, "part");
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.part = part;
            this.verdict = verdict;
            this.reason = reason;
        }

        public final String getPart() {
            return this.part;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getVerdict() {
            return this.verdict;
        }

        public final JSONObject toJson() {
            return new JSONObject().put("part", this.part).put("verdict", this.verdict).put(HelperHandoff.KEY_REASON, this.reason);
        }
    }

    private PluginAdapters() {
    }

    /* JADX INFO: compiled from: PluginAdapters.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginAdapters$Report;", "", "supported", "", "base", "", "findings", "", "Lcom/openminis/app/mibot/plugins/PluginAdapters$Finding;", AppsAfterTask.KEY_NOTE, "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getSupported", "()Z", "getBase", "()Ljava/lang/String;", "getFindings", "()Ljava/util/List;", "getNote", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final String base;
        private final List<Finding> findings;
        private final String note;
        private final boolean supported;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, boolean z, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = report.supported;
            }
            if ((i & 2) != 0) {
                str = report.base;
            }
            if ((i & 4) != 0) {
                list = report.findings;
            }
            if ((i & 8) != 0) {
                str2 = report.note;
            }
            return report.copy(z, str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSupported() {
            return this.supported;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBase() {
            return this.base;
        }

        public final List<Finding> component3() {
            return this.findings;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final Report copy(boolean supported, String base, List<Finding> findings, String note) {
            Intrinsics.checkNotNullParameter(findings, "findings");
            Intrinsics.checkNotNullParameter(note, "note");
            return new Report(supported, base, findings, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return this.supported == report.supported && Intrinsics.areEqual(this.base, report.base) && Intrinsics.areEqual(this.findings, report.findings) && Intrinsics.areEqual(this.note, report.note);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.supported) * 31) + (this.base == null ? 0 : this.base.hashCode())) * 31) + this.findings.hashCode()) * 31) + this.note.hashCode();
        }

        public String toString() {
            return "Report(supported=" + this.supported + ", base=" + this.base + ", findings=" + this.findings + ", note=" + this.note + ")";
        }

        public Report(boolean supported, String base, List<Finding> findings, String note) {
            Intrinsics.checkNotNullParameter(findings, "findings");
            Intrinsics.checkNotNullParameter(note, "note");
            this.supported = supported;
            this.base = base;
            this.findings = findings;
            this.note = note;
        }

        public final boolean getSupported() {
            return this.supported;
        }

        public final String getBase() {
            return this.base;
        }

        public final List<Finding> getFindings() {
            return this.findings;
        }

        public final String getNote() {
            return this.note;
        }
    }

    public final boolean hasAdapter(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        return StringsKt.equals(fullName, OFM, true);
    }

    private final String read(File dir, String rel) {
        File it = new File(dir, rel);
        if (!it.isFile()) {
            it = null;
        }
        if (it != null) {
            return FilesKt.readText$default(it, null, 1, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    public final Report audit(InstalledPlugin inst) {
        boolean z;
        boolean ok;
        String host;
        boolean z2;
        Object objM13175constructorimpl;
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(inst, "inst");
        File dir = new File(inst.getDir());
        if (!hasAdapter(inst.getFullName())) {
            return new Report(false, null, CollectionsKt.emptyList(), "这个插件没有 Omega 原生适配：它依赖 DSH 宿主运行 JavaScript，Omega 不执行插件代码。");
        }
        List f = new ArrayList();
        String kilo = read(dir, "src/kilo.js");
        String host2 = null;
        if (kilo != null) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("KILO_BASE\\s*=\\s*\\(?[^'\"]*\\?\\?\\s*'(https://[^']+)'"), kilo, 0, 2, null);
            String base = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX);
            Set hosts = SetsKt.minus(SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(new Regex("https?://([a-zA-Z0-9.-]+)"), kilo, 0, 2, null), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginAdapters$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PluginAdapters.audit$lambda$1((MatchResult) obj);
                }
            })), (Iterable) SetsKt.setOf("kilo.ai"));
            if (base != null) {
                String it = base;
                PluginAdapters pluginAdapters = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    try {
                        objM13175constructorimpl = Result.m13175constructorimpl(new URI(it).getHost());
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                host = (String) objM13175constructorimpl;
            } else {
                host = null;
            }
            if (base == null) {
                f.add(new Finding("Kilo 免费车道", "未启用", "没在 src/kilo.js 里找到网关地址（插件可能已改版）"));
            } else if (CollectionsKt.contains(allowHosts, host)) {
                Set $this$any$iv = hosts;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        String it3 = (String) element$iv;
                        if (!allowHosts.contains(it3)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    f.add(new Finding("Kilo 免费车道", "拒绝", "kilo.js 指向未审核的主机：" + CollectionsKt.joinToString$default(SetsKt.plus(hosts, (Iterable) CollectionsKt.listOfNotNull(host)), null, null, null, 0, null, null, 63, null)));
                } else {
                    f.add(new Finding("Kilo 免费车道", "已启用", "公开 OpenAI 兼容网关 " + base + "，无需 Key；只取 isFree 模型。上游声明免费池的提示词可能被记录，勿发敏感内容。"));
                }
            } else {
                f.add(new Finding("Kilo 免费车道", "拒绝", "kilo.js 指向未审核的主机：" + CollectionsKt.joinToString$default(SetsKt.plus(hosts, (Iterable) CollectionsKt.listOfNotNull(host)), null, null, null, 0, null, null, 63, null)));
            }
            host2 = base;
        } else {
            f.add(new Finding("Kilo 免费车道", "未启用", "插件里没有 src/kilo.js"));
        }
        if (read(dir, "src/upstream.js") != null) {
            f.add(new Finding("OpenCode 匿名免费车道", "拒绝", "要冒充官方 OpenCode 客户端（指纹头、注入官方提示词、改写工具名）并为每个请求伪造 session / project id 来绕开免费额度限制——这是规避上游限流，Omega 不做。"));
        }
        if (read(dir, "src/vault.js") != null) {
            f.add(new Finding("EAC 协付渠道", "拒绝", "凭据与端点被刻意密封、混淆（代码里写明“任何文件都还原不出来”），只对指定桌面宿主解锁，并要求 GitHub 登录且 star 仓库；未知端点，无法审核。"));
        }
        String subs = read(dir, "src/subscriptions.js");
        if (subs != null && (StringsKt.contains$default((CharSequence) subs, (CharSequence) ".codex", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) subs, (CharSequence) ".claude", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) subs, (CharSequence) ".gemini", false, 2, (Object) null))) {
            f.add(new Finding("订阅渠道", "拒绝", "会读取电脑上其他工具的登录凭据文件（~/.codex/auth.json、~/.claude/.credentials.json、~/.gemini/oauth_creds.json）来调用官方订阅接口；在手机上不适用，且属于复用他人客户端令牌。"));
        }
        if (new File(dir, "vendor/channel-pack").isDirectory()) {
            f.add(new Finding("十个账号渠道（TRAE / Qoder / Raccoon / ZCode …）", "拒绝", "逆向各家客户端登录（WASM 加密信封、机器码、验证码流程、积分领取），需要 Node 宿主运行；Omega 不移植也不运行。"));
        }
        String upd = read(dir, "src/updater.js");
        if (upd != null) {
            f.add(new Finding("应用内升级", "不运行", "会从 GitHub / jsDelivr 下载新代码并热替换；Omega 不执行插件下载的代码。"));
        }
        String probe = read(dir, "src/probe.js");
        if (probe != null) {
            z = false;
            if (StringsKt.contains$default((CharSequence) probe, (CharSequence) "ipify", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) probe, (CharSequence) "ipinfo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) probe, (CharSequence) "ipapi", false, 2, (Object) null)) {
                f.add(new Finding("出口 IP 探测", "不运行", "向 api.ipify.org / ipinfo.io / ipapi.co 查询你的公网 IP 与国家（第三方，非必要）。"));
            }
        } else {
            z = false;
        }
        List $this$any$iv2 = f;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            Iterator it4 = $this$any$iv2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    ok = z;
                    break;
                }
                Object element$iv2 = it4.next();
                Finding it5 = (Finding) element$iv2;
                if (Intrinsics.areEqual(it5.getVerdict(), "已启用")) {
                    ok = true;
                    break;
                }
            }
        } else {
            ok = z;
        }
        return new Report(ok, ok ? host2 : null, f, ok ? "Omega 只用了它的 Kilo 免费车道（公开、无需 Key），其余部分按下方原因不运行。" : "没有可安全使用的部分。");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String audit$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = it.getGroupValues().get(1).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final Report preview(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        if (hasAdapter(fullName)) {
            return new Report(false, null, CollectionsKt.listOf((Object[]) new Finding[]{new Finding("Kilo 免费车道", "待审核", "安装后读取 src/kilo.js 的网关地址，只允许 api.kilo.ai；只取 isFree 模型，无需 Key。"), new Finding("OpenCode 匿名免费车道", "拒绝", "冒充官方客户端并伪造会话 id 绕开免费额度限制。"), new Finding("EAC 协付渠道", "拒绝", "密封、混淆的未知端点，无法审核。"), new Finding("订阅渠道", "拒绝", "读取其他工具的本机 OAuth 凭据文件。"), new Finding("账号渠道", "拒绝", "逆向各家客户端登录流程。"), new Finding("应用内升级 / 出口 IP 探测", "不运行", "下载并热替换代码；向第三方查询公网 IP。")}), "安装后 Omega 会按实际源码复核以上结论，再决定是否启用 Kilo 车道。");
        }
        return null;
    }

    /* JADX INFO: compiled from: PluginAdapters.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginAdapters$EnableResult;", "", "ok", "", "models", "", "probe", "", "instanceId", "<init>", "(ZILjava/lang/String;Ljava/lang/String;)V", "getOk", "()Z", "getModels", "()I", "getProbe", "()Ljava/lang/String;", "getInstanceId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnableResult {
        public static final int $stable = 0;
        private final String instanceId;
        private final int models;
        private final boolean ok;
        private final String probe;

        public static /* synthetic */ EnableResult copy$default(EnableResult enableResult, boolean z, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = enableResult.ok;
            }
            if ((i2 & 2) != 0) {
                i = enableResult.models;
            }
            if ((i2 & 4) != 0) {
                str = enableResult.probe;
            }
            if ((i2 & 8) != 0) {
                str2 = enableResult.instanceId;
            }
            return enableResult.copy(z, i, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getModels() {
            return this.models;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProbe() {
            return this.probe;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        public final EnableResult copy(boolean ok, int models, String probe, String instanceId) {
            Intrinsics.checkNotNullParameter(probe, "probe");
            return new EnableResult(ok, models, probe, instanceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnableResult)) {
                return false;
            }
            EnableResult enableResult = (EnableResult) other;
            return this.ok == enableResult.ok && this.models == enableResult.models && Intrinsics.areEqual(this.probe, enableResult.probe) && Intrinsics.areEqual(this.instanceId, enableResult.instanceId);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.ok) * 31) + Integer.hashCode(this.models)) * 31) + this.probe.hashCode()) * 31) + (this.instanceId == null ? 0 : this.instanceId.hashCode());
        }

        public String toString() {
            return "EnableResult(ok=" + this.ok + ", models=" + this.models + ", probe=" + this.probe + ", instanceId=" + this.instanceId + ")";
        }

        public EnableResult(boolean ok, int models, String probe, String instanceId) {
            Intrinsics.checkNotNullParameter(probe, "probe");
            this.ok = ok;
            this.models = models;
            this.probe = probe;
            this.instanceId = instanceId;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }

        public final int getModels() {
            return this.models;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getProbe() {
            return this.probe;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginAdapters$enable$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginAdapters.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/plugins/PluginAdapters$EnableResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginAdapters$enable$2", f = "PluginAdapters.kt", i = {0, 0, 1, 1, 1}, l = {106, 132}, m = "invokeSuspend", n = {"$this$withContext", "base", "$this$withContext", "free", "instance"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EnableResult>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ InstalledPlugin $inst;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(InstalledPlugin installedPlugin, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$inst = installedPlugin;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$inst, this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EnableResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:107:0x037f  */
        /* JADX WARN: Code duplicated, block: B:113:0x0399  */
        /* JADX WARN: Code duplicated, block: B:115:0x039f  */
        /* JADX WARN: Code duplicated, block: B:118:0x041c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:119:0x041d  */
        /* JADX WARN: Code duplicated, block: B:127:0x0451  */
        /* JADX WARN: Code duplicated, block: B:128:0x0453  */
        /* JADX WARN: Code duplicated, block: B:131:0x0458  */
        /* JADX WARN: Code duplicated, block: B:132:0x045a  */
        /* JADX WARN: Code duplicated, block: B:135:0x0461  */
        /* JADX WARN: Code duplicated, block: B:136:0x047f  */
        /* JADX WARN: Code duplicated, block: B:139:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:141:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:0x0153 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:0x0180 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x016a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:153:0x01f0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:158:0x0279 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:161:0x02df A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:0x02c1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:167:0x0394 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:18:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:26:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:35:0x0111  */
        /* JADX WARN: Code duplicated, block: B:38:0x0116  */
        /* JADX WARN: Code duplicated, block: B:42:0x013a  */
        /* JADX WARN: Code duplicated, block: B:44:0x014e  */
        /* JADX WARN: Code duplicated, block: B:49:0x0170  */
        /* JADX WARN: Code duplicated, block: B:54:0x0190  */
        /* JADX WARN: Code duplicated, block: B:56:0x0198  */
        /* JADX WARN: Code duplicated, block: B:58:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:59:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:61:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:63:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:67:0x01be  */
        /* JADX WARN: Code duplicated, block: B:70:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:76:0x01f8  */
        /* JADX WARN: Code duplicated, block: B:77:0x0235  */
        /* JADX WARN: Code duplicated, block: B:81:0x025e  */
        /* JADX WARN: Code duplicated, block: B:83:0x0276  */
        /* JADX WARN: Code duplicated, block: B:88:0x029e A[LOOP:4: B:86:0x0298->B:88:0x029e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:92:0x02c9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String base;
            CoroutineScope $this$withContext;
            Object $result2;
            Object $result3;
            GatewayNet.Outcome listing;
            Object objM13175constructorimpl;
            JSONArray arr;
            Object objM13175constructorimpl2;
            Collection destination$iv$iv;
            Iterator<Integer> it;
            Collection destination$iv$iv2;
            List<JSONObject> free;
            Context applicationContext;
            MinisApp app;
            ProviderRepository repo;
            Iterator<T> it2;
            Object next;
            ProviderInstance it3;
            String base2;
            Collection destination$iv$iv3;
            Collection destination$iv$iv4;
            Iterator it4;
            Object element$iv;
            JSONObject jSONObject;
            String strOptString;
            Object objRequest;
            List free2;
            Object $result4;
            ProviderInstance instance;
            String id;
            JSONObject jSONObjectOptJSONObject;
            GatewayNet.Outcome probe;
            boolean okProbe;
            boolean z;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
                    Report rep = PluginAdapters.INSTANCE.audit(this.$inst);
                    String base3 = rep.getBase();
                    if (base3 == null) {
                        return new EnableResult(false, 0, rep.getNote(), null);
                    }
                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to(HttpHeaders.USER_AGENT, "OmegaBot"));
                    this.L$0 = $this$withContext2;
                    this.L$1 = base3;
                    this.label = 1;
                    Object objRequest2 = GatewayNet.INSTANCE.request(null, base3 + "/models", (40 & 4) != 0 ? ShareTarget.METHOD_GET : null, (40 & 8) != 0 ? MapsKt.emptyMap() : mapMapOf, (40 & 16) != 0 ? null : null, (40 & 32) != 0 ? false : false, this);
                    if (objRequest2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    base = base3;
                    $this$withContext = $this$withContext2;
                    $result2 = $result;
                    $result3 = objRequest2;
                    listing = (GatewayNet.Outcome) $result3;
                    if (listing.getKind() != GatewayNet.Kind.OK) {
                        return new EnableResult(false, 0, "模型清单拉取失败：" + listing.getDetail(), null);
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(listing.getBody()).optJSONArray("data"));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    arr = (JSONArray) objM13175constructorimpl;
                    if (arr == null) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(new JSONArray(listing.getBody()));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            objM13175constructorimpl2 = null;
                        }
                        arr = (JSONArray) objM13175constructorimpl2;
                        if (arr == null) {
                            arr = new JSONArray();
                        }
                        break;
                    }
                    Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, arr.length());
                    destination$iv$iv = new ArrayList();
                    it = $this$forEach$iv$iv$iv.iterator();
                    while (it.hasNext()) {
                        jSONObjectOptJSONObject = arr.optJSONObject(((IntIterator) it).nextInt());
                        if (jSONObjectOptJSONObject != null) {
                            destination$iv$iv.add(jSONObjectOptJSONObject);
                        }
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        if (((JSONObject) element$iv$iv).optBoolean("isFree")) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    free = (List) destination$iv$iv2;
                    if (free.isEmpty()) {
                        return new EnableResult(false, 0, "上游没有 isFree 模型", null);
                    }
                    applicationContext = this.$ctx.getApplicationContext();
                    if (applicationContext instanceof MinisApp) {
                        app = (MinisApp) applicationContext;
                    } else {
                        app = null;
                    }
                    if (app == null) {
                        return new EnableResult(false, 0, "no app", null);
                    }
                    repo = app.getProviderRepositoryOrNull();
                    if (repo == null) {
                        return new EnableResult(false, 0, "provider repo not ready", null);
                    }
                    repo.ensureConfigLoaded$app_githubDebug();
                    it2 = repo.getConfig().getValue().getInstances().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                        } else {
                            next = null;
                        }
                        it3 = (ProviderInstance) next;
                        if (it3 == null) {
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            base2 = base;
                            it3 = new ProviderInstance(string, "Kilo 免费池 · 来自插件", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, base2, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                            repo.addInstance(it3);
                        } else {
                            base2 = base;
                        }
                        Iterable $this$filterTo$iv$iv2 = repo.getConfig().getValue().getModelEntries();
                        destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                            Object $result5 = $result2;
                            if (Intrinsics.areEqual(((ModelEntry) element$iv$iv2).getProviderInstanceId(), it3.getId())) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            $result2 = $result5;
                        }
                        Iterable $this$map$iv = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            destination$iv$iv4.add(((ModelEntry) item$iv$iv).getBaseModel().getId());
                        }
                        Set have = CollectionsKt.toSet((List) destination$iv$iv4);
                        for (JSONObject m : free) {
                            id = m.optString("id");
                            Intrinsics.checkNotNull(id);
                            if (StringsKt.isBlank(id) && !have.contains(id)) {
                                String strOptString2 = m.optString(HintConstants.AUTOFILL_HINT_NAME, id);
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String str2 = StringsKt.removeSuffix(strOptString2, (CharSequence) " (free)") + "（来自插件）";
                                String displayName = it3.getProviderType().getDisplayName();
                                Integer numBoxInt = Boxing.boxInt(m.optInt("context_length"));
                                LLMModel model = new LLMModel(id, str2, displayName, (numBoxInt.intValue() > 0 ? 1 : 0) != 0 ? numBoxInt : null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16368, (DefaultConstructorMarker) null);
                                repo.addEntry(new ModelEntry(it3.getId(), model, (ModelOverrides) null, true, false, (String) null, (Long) null, (Long) null, 244, (DefaultConstructorMarker) null));
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        List $this$firstOrNull$iv = free;
                        it4 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it4.hasNext()) {
                                element$iv = it4.next();
                            } else {
                                element$iv = null;
                            }
                            jSONObject = (JSONObject) element$iv;
                            if (jSONObject != null || (strOptString = jSONObject.optString("id")) == null) {
                                strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                            }
                            String body = jSONObject2.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                            this.L$0 = $this$withContext;
                            this.L$1 = free;
                            this.L$2 = it3;
                            this.label = 2;
                            objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body, (40 & 32) != 0 ? false : false, this);
                            if (objRequest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            free2 = free;
                            $result4 = objRequest;
                            instance = it3;
                            probe = (GatewayNet.Outcome) $result4;
                            Context context = this.$ctx;
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                GatewayHealth.INSTANCE.init(context);
                                GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th3) {
                                Result.Companion companion6 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (probe.getKind() == GatewayNet.Kind.OK) {
                                okProbe = true;
                            } else {
                                okProbe = false;
                            }
                            if (okProbe) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = free2.size();
                            if (okProbe) {
                                str = "探测通过 · " + probe.getLatencyMs() + "ms";
                            } else {
                                str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                            }
                            return new EnableResult(z, size, str, instance.getId());
                        } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), "kilo-auto/free"));
                        jSONObject = (JSONObject) element$iv;
                        if (jSONObject != null) {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        } else {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        }
                        String body2 = jSONObject2.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                        Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
                        this.L$0 = $this$withContext;
                        this.L$1 = free;
                        this.L$2 = it3;
                        this.label = 2;
                        objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body2, (40 & 32) != 0 ? false : false, this);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        free2 = free;
                        $result4 = objRequest;
                        instance = it3;
                        probe = (GatewayNet.Outcome) $result4;
                        Context context2 = this.$ctx;
                        Result.Companion companion7 = Result.INSTANCE;
                        GatewayHealth.INSTANCE.init(context2);
                        GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        if (probe.getKind() == GatewayNet.Kind.OK) {
                            okProbe = true;
                        } else {
                            okProbe = false;
                        }
                        if (okProbe) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int size2 = free2.size();
                        if (okProbe) {
                            str = "探测通过 · " + probe.getLatencyMs() + "ms";
                        } else {
                            str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                        }
                        return new EnableResult(z, size2, str, instance.getId());
                    } while (!Intrinsics.areEqual(((ProviderInstance) next).getLabel(), "Kilo 免费池 · 来自插件"));
                    it3 = (ProviderInstance) next;
                    if (it3 == null) {
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        base2 = base;
                        it3 = new ProviderInstance(string2, "Kilo 免费池 · 来自插件", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, base2, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                        repo.addInstance(it3);
                    } else {
                        base2 = base;
                    }
                    Iterable $this$filterTo$iv$iv3 = repo.getConfig().getValue().getModelEntries();
                    destination$iv$iv3 = new ArrayList();
                    while (r13.hasNext()) {
                        Object $result6 = $result2;
                        if (Intrinsics.areEqual(((ModelEntry) element$iv$iv2).getProviderInstanceId(), it3.getId())) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        $result2 = $result6;
                    }
                    Iterable $this$map$iv2 = (List) destination$iv$iv3;
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r11.hasNext()) {
                        destination$iv$iv4.add(((ModelEntry) item$iv$iv).getBaseModel().getId());
                    }
                    Set have2 = CollectionsKt.toSet((List) destination$iv$iv4);
                    while (r6.hasNext()) {
                        id = m.optString("id");
                        Intrinsics.checkNotNull(id);
                        if (StringsKt.isBlank(id)) {
                        }
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    List $this$firstOrNull$iv2 = free;
                    it4 = $this$firstOrNull$iv2.iterator();
                    do {
                        if (it4.hasNext()) {
                            element$iv = it4.next();
                        } else {
                            element$iv = null;
                        }
                        jSONObject = (JSONObject) element$iv;
                        if (jSONObject != null) {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        } else {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        }
                        String body3 = jSONObject3.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                        Intrinsics.checkNotNullExpressionValue(body3, "toString(...)");
                        this.L$0 = $this$withContext;
                        this.L$1 = free;
                        this.L$2 = it3;
                        this.label = 2;
                        objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body3, (40 & 32) != 0 ? false : false, this);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        free2 = free;
                        $result4 = objRequest;
                        instance = it3;
                        probe = (GatewayNet.Outcome) $result4;
                        Context context3 = this.$ctx;
                        Result.Companion companion8 = Result.INSTANCE;
                        GatewayHealth.INSTANCE.init(context3);
                        GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        if (probe.getKind() == GatewayNet.Kind.OK) {
                            okProbe = true;
                        } else {
                            okProbe = false;
                        }
                        if (okProbe) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int size3 = free2.size();
                        if (okProbe) {
                            str = "探测通过 · " + probe.getLatencyMs() + "ms";
                        } else {
                            str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                        }
                        return new EnableResult(z, size3, str, instance.getId());
                    } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), "kilo-auto/free"));
                    jSONObject = (JSONObject) element$iv;
                    if (jSONObject != null) {
                        strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                    } else {
                        strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                    }
                    String body4 = jSONObject3.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                    Intrinsics.checkNotNullExpressionValue(body4, "toString(...)");
                    this.L$0 = $this$withContext;
                    this.L$1 = free;
                    this.L$2 = it3;
                    this.label = 2;
                    objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body4, (40 & 32) != 0 ? false : false, this);
                    if (objRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    free2 = free;
                    $result4 = objRequest;
                    instance = it3;
                    probe = (GatewayNet.Outcome) $result4;
                    Context context4 = this.$ctx;
                    Result.Companion companion9 = Result.INSTANCE;
                    GatewayHealth.INSTANCE.init(context4);
                    GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    if (probe.getKind() == GatewayNet.Kind.OK) {
                        okProbe = true;
                    } else {
                        okProbe = false;
                    }
                    if (okProbe) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size4 = free2.size();
                    if (okProbe) {
                        str = "探测通过 · " + probe.getLatencyMs() + "ms";
                    } else {
                        str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                    }
                    return new EnableResult(z, size4, str, instance.getId());
                case 1:
                    $result3 = $result;
                    String base4 = (String) this.L$1;
                    $this$withContext = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    base = base4;
                    $result2 = $result3;
                    listing = (GatewayNet.Outcome) $result3;
                    if (listing.getKind() != GatewayNet.Kind.OK) {
                        return new EnableResult(false, 0, "模型清单拉取失败：" + listing.getDetail(), null);
                    }
                    Result.Companion companion10 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(listing.getBody()).optJSONArray("data"));
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    arr = (JSONArray) objM13175constructorimpl;
                    if (arr == null) {
                        Result.Companion companion11 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(new JSONArray(listing.getBody()));
                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            objM13175constructorimpl2 = null;
                        }
                        arr = (JSONArray) objM13175constructorimpl2;
                        if (arr == null) {
                            arr = new JSONArray();
                        }
                    }
                    Iterable $this$forEach$iv$iv$iv2 = RangesKt.until(0, arr.length());
                    destination$iv$iv = new ArrayList();
                    it = $this$forEach$iv$iv$iv2.iterator();
                    while (it.hasNext()) {
                        jSONObjectOptJSONObject = arr.optJSONObject(((IntIterator) it).nextInt());
                        if (jSONObjectOptJSONObject != null) {
                            destination$iv$iv.add(jSONObjectOptJSONObject);
                        }
                    }
                    Iterable $this$filterTo$iv$iv4 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList();
                    while (r11.hasNext()) {
                        if (((JSONObject) element$iv$iv).optBoolean("isFree")) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    free = (List) destination$iv$iv2;
                    if (free.isEmpty()) {
                        return new EnableResult(false, 0, "上游没有 isFree 模型", null);
                    }
                    applicationContext = this.$ctx.getApplicationContext();
                    if (applicationContext instanceof MinisApp) {
                        app = (MinisApp) applicationContext;
                    } else {
                        app = null;
                    }
                    if (app == null) {
                        return new EnableResult(false, 0, "no app", null);
                    }
                    repo = app.getProviderRepositoryOrNull();
                    if (repo == null) {
                        return new EnableResult(false, 0, "provider repo not ready", null);
                    }
                    repo.ensureConfigLoaded$app_githubDebug();
                    it2 = repo.getConfig().getValue().getInstances().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                        } else {
                            next = null;
                        }
                        it3 = (ProviderInstance) next;
                        if (it3 == null) {
                            String string3 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            base2 = base;
                            it3 = new ProviderInstance(string3, "Kilo 免费池 · 来自插件", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, base2, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                            repo.addInstance(it3);
                        } else {
                            base2 = base;
                        }
                        Iterable $this$filterTo$iv$iv5 = repo.getConfig().getValue().getModelEntries();
                        destination$iv$iv3 = new ArrayList();
                        while (r13.hasNext()) {
                            Object $result7 = $result2;
                            if (Intrinsics.areEqual(((ModelEntry) element$iv$iv2).getProviderInstanceId(), it3.getId())) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            $result2 = $result7;
                        }
                        Iterable $this$map$iv3 = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        while (r11.hasNext()) {
                            destination$iv$iv4.add(((ModelEntry) item$iv$iv).getBaseModel().getId());
                        }
                        Set have3 = CollectionsKt.toSet((List) destination$iv$iv4);
                        while (r6.hasNext()) {
                            id = m.optString("id");
                            Intrinsics.checkNotNull(id);
                            if (StringsKt.isBlank(id)) {
                            }
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        List $this$firstOrNull$iv3 = free;
                        it4 = $this$firstOrNull$iv3.iterator();
                        do {
                            if (it4.hasNext()) {
                                element$iv = it4.next();
                            } else {
                                element$iv = null;
                            }
                            jSONObject = (JSONObject) element$iv;
                            if (jSONObject != null) {
                                strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                            } else {
                                strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                            }
                            String body5 = jSONObject4.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                            Intrinsics.checkNotNullExpressionValue(body5, "toString(...)");
                            this.L$0 = $this$withContext;
                            this.L$1 = free;
                            this.L$2 = it3;
                            this.label = 2;
                            objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body5, (40 & 32) != 0 ? false : false, this);
                            if (objRequest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            free2 = free;
                            $result4 = objRequest;
                            instance = it3;
                            probe = (GatewayNet.Outcome) $result4;
                            Context context5 = this.$ctx;
                            Result.Companion companion12 = Result.INSTANCE;
                            GatewayHealth.INSTANCE.init(context5);
                            GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            if (probe.getKind() == GatewayNet.Kind.OK) {
                                okProbe = true;
                            } else {
                                okProbe = false;
                            }
                            if (okProbe) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size5 = free2.size();
                            if (okProbe) {
                                str = "探测通过 · " + probe.getLatencyMs() + "ms";
                            } else {
                                str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                            }
                            return new EnableResult(z, size5, str, instance.getId());
                        } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), "kilo-auto/free"));
                        jSONObject = (JSONObject) element$iv;
                        if (jSONObject != null) {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        } else {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        }
                        String body6 = jSONObject4.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                        Intrinsics.checkNotNullExpressionValue(body6, "toString(...)");
                        this.L$0 = $this$withContext;
                        this.L$1 = free;
                        this.L$2 = it3;
                        this.label = 2;
                        objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body6, (40 & 32) != 0 ? false : false, this);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        free2 = free;
                        $result4 = objRequest;
                        instance = it3;
                        probe = (GatewayNet.Outcome) $result4;
                        Context context6 = this.$ctx;
                        Result.Companion companion13 = Result.INSTANCE;
                        GatewayHealth.INSTANCE.init(context6);
                        GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        if (probe.getKind() == GatewayNet.Kind.OK) {
                            okProbe = true;
                        } else {
                            okProbe = false;
                        }
                        if (okProbe) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int size6 = free2.size();
                        if (okProbe) {
                            str = "探测通过 · " + probe.getLatencyMs() + "ms";
                        } else {
                            str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                        }
                        return new EnableResult(z, size6, str, instance.getId());
                    } while (!Intrinsics.areEqual(((ProviderInstance) next).getLabel(), "Kilo 免费池 · 来自插件"));
                    it3 = (ProviderInstance) next;
                    if (it3 == null) {
                        String string4 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        base2 = base;
                        it3 = new ProviderInstance(string4, "Kilo 免费池 · 来自插件", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, base2, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                        repo.addInstance(it3);
                    } else {
                        base2 = base;
                    }
                    Iterable $this$filterTo$iv$iv6 = repo.getConfig().getValue().getModelEntries();
                    destination$iv$iv3 = new ArrayList();
                    while (r13.hasNext()) {
                        Object $result8 = $result2;
                        if (Intrinsics.areEqual(((ModelEntry) element$iv$iv2).getProviderInstanceId(), it3.getId())) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                        $result2 = $result8;
                    }
                    Iterable $this$map$iv4 = (List) destination$iv$iv3;
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r11.hasNext()) {
                        destination$iv$iv4.add(((ModelEntry) item$iv$iv).getBaseModel().getId());
                    }
                    Set have4 = CollectionsKt.toSet((List) destination$iv$iv4);
                    while (r6.hasNext()) {
                        id = m.optString("id");
                        Intrinsics.checkNotNull(id);
                        if (StringsKt.isBlank(id)) {
                        }
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    List $this$firstOrNull$iv4 = free;
                    it4 = $this$firstOrNull$iv4.iterator();
                    do {
                        if (it4.hasNext()) {
                            element$iv = it4.next();
                        } else {
                            element$iv = null;
                        }
                        jSONObject = (JSONObject) element$iv;
                        if (jSONObject != null) {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        } else {
                            strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                        }
                        String body7 = jSONObject5.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                        Intrinsics.checkNotNullExpressionValue(body7, "toString(...)");
                        this.L$0 = $this$withContext;
                        this.L$1 = free;
                        this.L$2 = it3;
                        this.label = 2;
                        objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body7, (40 & 32) != 0 ? false : false, this);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        free2 = free;
                        $result4 = objRequest;
                        instance = it3;
                        probe = (GatewayNet.Outcome) $result4;
                        Context context7 = this.$ctx;
                        Result.Companion companion14 = Result.INSTANCE;
                        GatewayHealth.INSTANCE.init(context7);
                        GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        if (probe.getKind() == GatewayNet.Kind.OK) {
                            okProbe = true;
                        } else {
                            okProbe = false;
                        }
                        if (okProbe) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int size7 = free2.size();
                        if (okProbe) {
                            str = "探测通过 · " + probe.getLatencyMs() + "ms";
                        } else {
                            str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                        }
                        return new EnableResult(z, size7, str, instance.getId());
                    } while (!Intrinsics.areEqual(((JSONObject) element$iv).optString("id"), "kilo-auto/free"));
                    jSONObject = (JSONObject) element$iv;
                    if (jSONObject != null) {
                        strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                    } else {
                        strOptString = ((JSONObject) CollectionsKt.first(free)).optString("id");
                    }
                    String body8 = jSONObject5.put("model", strOptString).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "ping"))).put("max_tokens", 8).toString();
                    Intrinsics.checkNotNullExpressionValue(body8, "toString(...)");
                    this.L$0 = $this$withContext;
                    this.L$1 = free;
                    this.L$2 = it3;
                    this.label = 2;
                    objRequest = GatewayNet.INSTANCE.request(it3.getId(), base2 + "/chat/completions", (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : null, (40 & 16) != 0 ? null : body8, (40 & 32) != 0 ? false : false, this);
                    if (objRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    free2 = free;
                    $result4 = objRequest;
                    instance = it3;
                    probe = (GatewayNet.Outcome) $result4;
                    Context context8 = this.$ctx;
                    Result.Companion companion15 = Result.INSTANCE;
                    GatewayHealth.INSTANCE.init(context8);
                    GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    if (probe.getKind() == GatewayNet.Kind.OK) {
                        okProbe = true;
                    } else {
                        okProbe = false;
                    }
                    if (okProbe) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size8 = free2.size();
                    if (okProbe) {
                        str = "探测通过 · " + probe.getLatencyMs() + "ms";
                    } else {
                        str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                    }
                    return new EnableResult(z, size8, str, instance.getId());
                case 2:
                    $result4 = $result;
                    instance = (ProviderInstance) this.L$2;
                    free2 = (List) this.L$1;
                    ResultKt.throwOnFailure($result4);
                    probe = (GatewayNet.Outcome) $result4;
                    Context context9 = this.$ctx;
                    Result.Companion companion16 = Result.INSTANCE;
                    GatewayHealth.INSTANCE.init(context9);
                    GatewayHealth.INSTANCE.recordProbe(instance.getId(), probe, "插件适配 · 真实对话探测");
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    if (probe.getKind() == GatewayNet.Kind.OK) {
                        okProbe = true;
                    } else {
                        okProbe = false;
                    }
                    if (okProbe) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size9 = free2.size();
                    if (okProbe) {
                        str = "探测通过 · " + probe.getLatencyMs() + "ms";
                    } else {
                        str = "探测失败：" + StringsKt.take(probe.getDetail(), 80);
                    }
                    return new EnableResult(z, size9, str, instance.getId());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object enable(Context ctx, InstalledPlugin inst, Continuation<? super EnableResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(inst, ctx, null), continuation);
    }
}
