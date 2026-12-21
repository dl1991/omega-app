package com.openminis.app.mibot.vault;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.mibot.plugins.DshToolPolicy;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.sandbox.ShellExecutor;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultOffloadHandler.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0016\u0010\u0011\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0016\u0010\u0012\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0016\u0010\u0013\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u0016\u0010\u0014\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J\u001e\u0010\u0015\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u0016\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "opt", "", "args", "", HintConstants.AUTOFILL_HINT_NAME, "select", "Lcom/openminis/app/mibot/vault/VaultEntry;", "ls", "show", NotificationCompat.CATEGORY_STATUS, "checkin", "use", KnowledgeIndex.SITE, "readGuestFile", "path", "cwd", "shellQuote", "s", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultOffloadHandler implements NativeOffloadHandler {
    public static final String NAME = "vault";
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String HELP = "vault — Mibot Account Vault (secrets are never printed)\n\n  vault ls [--category X] [--json]     list accounts (metadata only)\n  vault show <id>                      one account, secret masked\n  vault status [--all|<id>|--category X] [--cached]\n                                       refresh balance/points/quota via site manifests\n  vault checkin [--all|<id>|--category X]\n                                       run check-ins (captcha sites report state=manual)\n  vault use <id> [--purpose TEXT] -- <cmd...>\n                                       run cmd with VAULT_USERNAME / VAULT_SECRET env vars;\n                                       permission-checked, audited, secret scrubbed from output\n  vault site ls | vault site add <manifest.json|'{json}'>\n                                       list / add status+checkin site manifests\n\nIn tool calls you can also write {{vault:<id>}} or {{vault:<id>.username}}\ninside shell_execute commands or browser_use text; Mibot substitutes it.\n";

    public VaultOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        List argv = CollectionsKt.drop(request.getArgv(), 1);
        if (argv.isEmpty() || SetsKt.setOf((Object[]) new String[]{"-h", "--help", "help"}).contains(argv.get(0))) {
            return new NativeOffloadResult(0, HELP);
        }
        VaultStore.INSTANCE.ensureLoaded(this.context);
        try {
            String str = (String) argv.get(0);
            switch (str.hashCode()) {
                case -892481550:
                    if (str.equals(NotificationCompat.CATEGORY_STATUS)) {
                        return status(CollectionsKt.drop(argv, 1));
                    }
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                case 3463:
                    if (!str.equals("ls")) {
                        return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                    }
                    return ls(CollectionsKt.drop(argv, 1));
                case 116103:
                    if (str.equals("use")) {
                        return use(CollectionsKt.drop(argv, 1), request);
                    }
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                case 3322014:
                    if (!str.equals("list")) {
                        return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                    }
                    return ls(CollectionsKt.drop(argv, 1));
                case 3529469:
                    if (str.equals("show")) {
                        return show(CollectionsKt.drop(argv, 1));
                    }
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                case 3530567:
                    if (str.equals(KnowledgeIndex.SITE)) {
                        return site(CollectionsKt.drop(argv, 1), request);
                    }
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                case 742314029:
                    if (str.equals("checkin")) {
                        return checkin(CollectionsKt.drop(argv, 1));
                    }
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
                default:
                    return new NativeOffloadResult(2, "vault: unknown command '" + argv.get(0) + "'\n" + HELP);
            }
        } catch (Throwable e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return new NativeOffloadResult(1, "vault: " + message + StringUtils.LF);
        }
    }

    private final String opt(List<String> args, String name) {
        int i = args.indexOf(name);
        if (i < 0 || i + 1 >= args.size()) {
            return null;
        }
        return args.get(i + 1);
    }

    private final List<VaultEntry> select(List<String> args) {
        Object obj;
        List<VaultEntry> value = VaultStore.INSTANCE.entries(this.context).getValue();
        String cat = opt(args, "--category");
        if (args.contains("--all")) {
            return value;
        }
        if (cat != null) {
            List<VaultEntry> $this$filter$iv = value;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                VaultEntry it = (VaultEntry) element$iv$iv;
                if (Intrinsics.areEqual(it.getCategory(), cat)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }
        List<String> $this$firstOrNull$iv = args;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            String it3 = (String) element$iv;
            if (!StringsKt.startsWith$default(it3, "--", false, 2, (Object) null)) {
                obj = element$iv;
                break;
            }
        }
        String id = (String) obj;
        if (id == null) {
            return CollectionsKt.emptyList();
        }
        List<VaultEntry> $this$filter$iv2 = value;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            VaultEntry it4 = (VaultEntry) element$iv$iv2;
            if (Intrinsics.areEqual(it4.getId(), id)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv2;
    }

    private final NativeOffloadResult ls(List<String> args) {
        String cat = opt(args, "--category");
        Iterable $this$filter$iv = VaultStore.INSTANCE.entries(this.context).getValue();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            if (cat == null || Intrinsics.areEqual(((VaultEntry) element$iv$iv).getCategory(), cat)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List list = (List) destination$iv$iv;
        if (args.contains("--json")) {
            JSONArray arr = new JSONArray();
            List $this$forEach$iv = list;
            for (Object element$iv : $this$forEach$iv) {
                arr.put(((VaultEntry) element$iv).toPublicJson());
            }
            return new NativeOffloadResult(0, arr.toString(2) + StringUtils.LF);
        }
        if (list.isEmpty()) {
            return new NativeOffloadResult(0, "(no accounts)\n");
        }
        StringBuilder sb = new StringBuilder();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%-9s %-10s %-26s %-24s %s\n", Arrays.copyOf(new Object[]{"ID", "CATEGORY", "SITE", "USERNAME", "PERMISSION"}, 5));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        List $this$forEach$iv2 = list;
        for (Object element$iv2 : $this$forEach$iv2) {
            VaultEntry it2 = (VaultEntry) element$iv2;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String id = it2.getId();
            String strTake = StringsKt.take(it2.getCategory(), 10);
            String strTake2 = StringsKt.take(it2.getSite(), 26);
            String strTake3 = StringsKt.take(it2.getUsername(), 24);
            String cat2 = cat;
            String lowerCase = it2.getPermission().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str2 = String.format("%-9s %-10s %-26s %-24s %s\n", Arrays.copyOf(new Object[]{id, strTake, strTake2, strTake3, lowerCase}, 5));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            cat = cat2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    private final NativeOffloadResult show(List<String> args) throws JSONException {
        VaultEntry e;
        String it = (String) CollectionsKt.firstOrNull((List) args);
        if (it == null || (e = VaultStore.INSTANCE.get(this.context, it)) == null) {
            return new NativeOffloadResult(1, "vault show: unknown id\n");
        }
        JSONObject o = e.toPublicJson().put("secret", e.getHasSecret() ? DshToolPolicy.MASK : JSONObject.NULL);
        return new NativeOffloadResult(0, o.toString(2) + StringUtils.LF);
    }

    private final NativeOffloadResult status(List<String> args) throws JSONException {
        JSONObject jSONObject;
        List<VaultEntry> value = args.isEmpty() ? VaultStore.INSTANCE.entries(this.context).getValue() : select(args);
        if (value.isEmpty()) {
            return new NativeOffloadResult(1, "vault status: nothing selected (use --all, an id, or --category X)\n");
        }
        boolean refresh = !args.contains("--cached");
        JSONArray arr = new JSONArray();
        for (VaultEntry e : value) {
            String result = refresh ? (String) BuildersKt__BuildersKt.runBlocking$default(null, new VaultOffloadHandler$status$result$1(this, e, null), 1, null) : "cached";
            VaultEntry fresh = VaultStore.INSTANCE.get(this.context, e.getId());
            if (fresh == null) {
                fresh = e;
            }
            JSONObject jSONObjectPut = new JSONObject().put("id", e.getId()).put(KnowledgeIndex.SITE, e.getSite()).put("result", result);
            VaultStatus status = fresh.getStatus();
            if (status == null || (jSONObject = status.toJson()) == null) {
                jSONObject = new JSONObject();
            }
            arr.put(jSONObjectPut.put(NotificationCompat.CATEGORY_STATUS, jSONObject));
        }
        return new NativeOffloadResult(0, arr.toString(2) + StringUtils.LF);
    }

    private final NativeOffloadResult checkin(List<String> args) throws JSONException {
        List<VaultEntry> listSelect = select(args);
        if (listSelect.isEmpty()) {
            return new NativeOffloadResult(1, "vault checkin: nothing selected (use --all, an id, or --category X)\n");
        }
        JSONArray arr = new JSONArray();
        for (VaultEntry e : listSelect) {
            VaultSites.CheckinResult r = (VaultSites.CheckinResult) BuildersKt__BuildersKt.runBlocking$default(null, new VaultOffloadHandler$checkin$r$1(this, e, null), 1, null);
            JSONObject $this$checkin_u24lambda_u2410 = new JSONObject().put("id", e.getId()).put(KnowledgeIndex.SITE, e.getSite()).put("state", r.getState()).put("message", r.getMessage());
            String it = r.getUrl();
            if (it != null) {
                $this$checkin_u24lambda_u2410.put("open_url", it);
            }
            arr.put($this$checkin_u24lambda_u2410);
        }
        return new NativeOffloadResult(0, arr.toString(2) + StringUtils.LF);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x018b  */
    private final NativeOffloadResult use(List<String> args, NativeOffloadRequest request) {
        String purpose;
        String str;
        int sep = args.indexOf("--");
        boolean z = true;
        if (sep < 1 || sep == CollectionsKt.getLastIndex(args)) {
            return new NativeOffloadResult(2, "usage: vault use <id> [--purpose TEXT] -- <command>\n");
        }
        List<String> listSubList = args.subList(0, sep);
        String command = CollectionsKt.joinToString$default(args.subList(sep + 1, args.size()), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.mibot.vault.VaultOffloadHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultOffloadHandler.use$lambda$11(this.f$0, (String) obj);
            }
        }, 30, null);
        VaultEntry e = VaultStore.INSTANCE.get(this.context, listSubList.get(0));
        if (e != null) {
            String strOpt = opt(listSubList, "--purpose");
            if (strOpt == null) {
                purpose = "cli: " + StringsKt.take(CollectionsKt.joinToString$default(args.subList(sep + 1, args.size()), StringUtils.SPACE, null, null, 0, null, null, 62, null), 80);
            } else {
                purpose = strOpt;
            }
            String refusal = (String) BuildersKt__BuildersKt.runBlocking$default(null, new VaultOffloadHandler$use$refusal$1(this, e, purpose, command, null), 1, null);
            if (refusal != null) {
                return new NativeOffloadResult(3, "vault use: " + refusal + StringUtils.LF);
            }
            String secret = VaultStore.INSTANCE.revealSecret$app_githubDebug(this.context, e);
            if (secret == null) {
                return new NativeOffloadResult(1, "vault use: account has no stored secret\n");
            }
            Map<String, String> mapEnvFor = VaultBroker.INSTANCE.envFor(e, secret);
            String it = request.getSessionId();
            Map env = MapsKt.plus(mapEnvFor, MapsKt.toMap(CollectionsKt.listOfNotNull(it != null ? TuplesKt.to("MINIS_CHAT_SESSION_ID", it) : null)));
            ShellExecutor.ShellResult result = (ShellExecutor.ShellResult) BuildersKt__BuildersKt.runBlocking$default(null, new VaultOffloadHandler$use$result$1(this, request, command, env, null), 1, null);
            String out = VaultBroker.INSTANCE.scrub(result.getOutput(), CollectionsKt.listOf(secret));
            int exitCode = result.getExitCode();
            if (StringsKt.endsWith$default(out, StringUtils.LF, false, 2, (Object) null)) {
                str = out;
            } else {
                if (out.length() != 0) {
                    z = false;
                }
                if (z) {
                    str = out;
                } else {
                    str = out + StringUtils.LF;
                }
            }
            return new NativeOffloadResult(exitCode, str);
        }
        return new NativeOffloadResult(1, "vault use: unknown id " + ((Object) listSubList.get(0)) + StringUtils.LF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence use$lambda$11(VaultOffloadHandler this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.shellQuote(it);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d1, code lost:
    
        if (r0.equals("ls") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r0.equals("list") != false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult site(List<String> args, NativeOffloadRequest request) throws JSONException {
        String json;
        String str = (String) CollectionsKt.firstOrNull((List) args);
        if (str != null) {
            switch (str.hashCode()) {
                case 3463:
                    break;
                case 96417:
                    if (str.equals("add")) {
                        String src = (String) CollectionsKt.getOrNull(args, 1);
                        if (src == null) {
                            return new NativeOffloadResult(2, "usage: vault site add <manifest.json | '{...json...}'>\n");
                        }
                        if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) src).toString(), "{", false, 2, (Object) null)) {
                            json = src;
                        } else {
                            json = readGuestFile(src, request.getCwd());
                            if (json == null) {
                                return new NativeOffloadResult(1, "vault site add: cannot read " + src + " (pass the JSON inline if the file is under /var/minis)\n");
                            }
                        }
                        String err = VaultSites.INSTANCE.add(this.context, json);
                        if (err != null) {
                            NativeOffloadResult nativeOffloadResult = new NativeOffloadResult(1, "vault site add: " + err + StringUtils.LF);
                            VaultStore.INSTANCE.log(this.context, null, "cli", "site add", "error");
                            return nativeOffloadResult;
                        }
                        NativeOffloadResult nativeOffloadResult2 = new NativeOffloadResult(0, "ok\n");
                        VaultStore.INSTANCE.log(this.context, null, "cli", "site add", "ok");
                        return nativeOffloadResult2;
                    }
                    break;
                case 3322014:
                    break;
            }
            JSONArray arr = new JSONArray();
            Iterable $this$forEach$iv = VaultSites.INSTANCE.all(this.context);
            for (Object element$iv : $this$forEach$iv) {
                VaultSites.Manifest it = (VaultSites.Manifest) element$iv;
                arr.put(new JSONObject().put("id", it.getId()).put(HintConstants.AUTOFILL_HINT_NAME, it.getName()).put("builtin", it.getBuiltIn()).put(NotificationCompat.CATEGORY_STATUS, it.getHasStatus()).put("checkin", it.getHasCheckin()));
            }
            return new NativeOffloadResult(0, arr.toString(2) + StringUtils.LF);
        }
        return new NativeOffloadResult(2, "usage: vault site ls | vault site add <manifest.json>\n");
    }

    private final String readGuestFile(String path, String cwd) {
        Object objM13175constructorimpl;
        String abs = StringsKt.startsWith$default(path, "/", false, 2, (Object) null) ? path : StringsKt.trimEnd(cwd, IOUtils.DIR_SEPARATOR_UNIX) + "/" + path;
        File host = new File(RootfsManager.INSTANCE.getInstance(this.context).getRootfsDir(), StringsKt.trimStart(abs, IOUtils.DIR_SEPARATOR_UNIX));
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultOffloadHandler vaultOffloadHandler = this;
            objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(host, null, 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shellQuote(String s) {
        if (new Regex("[A-Za-z0-9_@%+=:,./-]+").matches(s)) {
            return s;
        }
        return "'" + StringsKt.replace$default(s, "'", "'\"'\"'", false, 4, (Object) null) + "'";
    }

    /* JADX INFO: compiled from: VaultOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultOffloadHandler$Companion;", "", "<init>", "()V", "NAME", "", "HELP", "getHELP", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getHELP() {
            return VaultOffloadHandler.HELP;
        }
    }
}
