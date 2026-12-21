package com.openminis.app.mibot.agent;

import android.content.Context;
import com.openminis.app.data.model.AgentSchemaNode;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.mibot.gateway.GatewayNet;
import com.openminis.app.mibot.providers.ProviderPreset;
import com.openminis.app.mibot.providers.ProviderPresets;
import com.openminis.app.mibot.vault.VaultBroker;
import com.openminis.app.mibot.vault.VaultConfirmBus;
import com.openminis.app.tools.ToolExecutionResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MibotTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000fJ8\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0014J4\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u001bJ&\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/openminis/app/mibot/agent/MibotTools;", "", "<init>", "()V", "VAULT_TOOL", "", "PROVIDER_TOOL", "vaultDefinition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "providerDefinition", "executeVault", "Lcom/openminis/app/tools/ToolExecutionResult;", "ctx", "Landroid/content/Context;", "argsJson", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keyFromVault", "Lkotlin/Pair;", "vaultId", "purpose", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probe", "baseUrl", "key", "gemini", "", "instanceId", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeProvider", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotTools {
    public static final int $stable = 0;
    public static final MibotTools INSTANCE = new MibotTools();
    public static final String PROVIDER_TOOL = "provider_manage";
    public static final String VAULT_TOOL = "account_vault";

    /* JADX INFO: renamed from: com.openminis.app.mibot.agent.MibotTools$executeProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: MibotTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.agent.MibotTools", f = "MibotTools.kt", i = {0, 0, 0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4}, l = {164, 166, 178, 192, 209}, m = "executeProvider", n = {"this", "inst", "base", "gemini", "inst", "key", "this", "ctx", "repo", "a", "name", "protocol", "base", "auth", "manifestId", "type", "risk", "repo", "name", "base", "manifestId", "type", "repo", "a", "inst"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MibotTools.this.executeProvider(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.agent.MibotTools$executeVault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MibotTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.agent.MibotTools", f = "MibotTools.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {96, 106, 119}, m = "executeVault", n = {"ctx", "arr", "e", "ctx", "arr", "e", "ctx", "m"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0", "L$1"})
    static final class C00031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00031(Continuation<? super C00031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MibotTools.this.executeVault(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.agent.MibotTools$keyFromVault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MibotTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.agent.MibotTools", f = "MibotTools.kt", i = {}, l = {136}, m = "keyFromVault", n = {}, s = {})
    static final class C00041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00041(Continuation<? super C00041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MibotTools.this.keyFromVault(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.agent.MibotTools$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MibotTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.agent.MibotTools", f = "MibotTools.kt", i = {0, 0}, l = {145}, m = "probe", n = {"this", "gemini"}, s = {"L$0", "Z$0"})
    static final class C00051 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00051(Continuation<? super C00051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MibotTools.this.probe(null, null, false, null, (Continuation) this);
        }
    }

    private MibotTools() {
    }

    public final AgentToolDefinition vaultDefinition() {
        return new AgentToolDefinition(VAULT_TOOL, "The user's Account Vault (账号台账). action=list returns accounts as metadata (id, site, username, category, permission, status) — never secrets. To USE an account, put {{vault:<id>}} (secret) or {{vault:<id>.username}} inside a shell_execute command or browser_use text; the app substitutes it after the user's permission check and scrubs it from output. Never ask the user to paste passwords into chat. action=status refreshes balance/points/quota; action=checkin runs daily check-ins (captcha sites come back as manual — tell the user, never try to solve captchas). action=sites lists site manifests; action=site_add stores a new manifest (JSON with id, match, status/checkin http specs using {{secret}}). The sandbox also has a `vault` CLI (vault --help).", MapsKt.mapOf(new Pair[]{TuplesKt.to("tool_title", new AgentToolParam("string", "A concise 5-10 word summary shown to the user. Use the user's language.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("action", new AgentToolParam("string", "list | status | checkin | sites | site_add", CollectionsKt.listOf(new String[]{"list", "status", "checkin", "sites", "site_add"}), (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to("id", new AgentToolParam("string", "Account id for status/checkin; omit (or 'all') for every account.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("category", new AgentToolParam("string", "Optional category filter for list/status/checkin.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("manifest", new AgentToolParam("string", "action=site_add: the manifest JSON as a string.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null))}), CollectionsKt.listOf(new String[]{"tool_title", "action"}), CollectionsKt.listOf(new String[]{"tool_title", "action", "id", "category", "manifest"}));
    }

    public final AgentToolDefinition providerDefinition() {
        return new AgentToolDefinition(PROVIDER_TOOL, "Manage model providers for the user. action=presets lists built-in/registered provider manifests. action=test checks an endpoint (GET {base_url}/models) using a key from the vault (key_vault_id) — never ask for keys in chat; ask the user to save the key in 账号台账 first. action=add creates a provider (protocol openai|anthropic|gemini, base_url, name, optional models, key_vault_id) after the user confirms in a dialog, and saves a manifest so it appears in the provider picker. action=update changes label/base_url/enabled of an existing provider instance (instance_id), also confirmed. For consumer apps without an official API, a manifest may use auth=web_login_capture; such entries are unofficial (ToS / ban risk) and must say so; never implement captcha or anti-bot bypass.", MapsKt.mapOf(new Pair[]{TuplesKt.to("tool_title", new AgentToolParam("string", "A concise 5-10 word summary shown to the user. Use the user's language.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("action", new AgentToolParam("string", "presets | test | add | update", CollectionsKt.listOf(new String[]{"presets", "test", "add", "update"}), (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to("name", new AgentToolParam("string", "Display name for add.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("id", new AgentToolParam("string", "Manifest id for add (a-z0-9_.-).", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("protocol", new AgentToolParam("string", "openai | anthropic | gemini", CollectionsKt.listOf(new String[]{"openai", "anthropic", "gemini"}), (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to("base_url", new AgentToolParam("string", "API base URL, e.g. https://api.example.com/v1", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("models", new AgentToolParam("string", "Optional comma-separated model ids.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("key_vault_id", new AgentToolParam("string", "Vault account id holding the API key/token.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("key_url", new AgentToolParam("string", "Optional console URL where the user gets a key.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("notes", new AgentToolParam("string", "Optional short note (free limits etc.).", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("auth", new AgentToolParam("string", "api_key | none | web_login_capture", CollectionsKt.listOf(new String[]{"api_key", "none", "web_login_capture"}), (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to("instance_id", new AgentToolParam("string", "action=update/test: existing provider instance id.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null)), TuplesKt.to("enabled", new AgentToolParam("boolean", "action=update: enable or disable.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null))}), CollectionsKt.listOf(new String[]{"tool_title", "action"}), CollectionsKt.listOf(new String[]{"tool_title", "action", "name", "id", "protocol", "base_url", "models", "key_vault_id", "key_url", "notes", "auth", "instance_id", "enabled"}));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x040b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0424 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x0425  */
    /* JADX WARN: Code duplicated, block: B:130:0x0459  */
    /* JADX WARN: Code duplicated, block: B:134:0x0465  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0425 -> B:128:0x042f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01bd -> B:73:0x01c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object executeVault(android.content.Context r49, java.lang.String r50, kotlin.coroutines.Continuation<? super com.openminis.app.tools.ToolExecutionResult> r51) {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.agent.MibotTools.executeVault(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object keyFromVault(Context ctx, String vaultId, String purpose, Continuation<? super Pair<String, String>> continuation) {
        C00041 c00041;
        Object objSubstitute;
        if (continuation instanceof C00041) {
            c00041 = (C00041) continuation;
            if ((c00041.label & Integer.MIN_VALUE) != 0) {
                c00041.label -= Integer.MIN_VALUE;
            } else {
                c00041 = new C00041(continuation);
            }
        } else {
            c00041 = new C00041(continuation);
        }
        Object $result = c00041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = vaultId;
                if (str == null || StringsKt.isBlank(str)) {
                    return TuplesKt.to((Object) null, (Object) null);
                }
                c00041.label = 1;
                objSubstitute = VaultBroker.INSTANCE.substitute(ctx, "{{vault:" + vaultId + "}}", "agent", purpose, false, c00041);
                if (objSubstitute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objSubstitute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        VaultBroker.Substitution sub = (VaultBroker.Substitution) objSubstitute;
        return sub.getError() != null ? TuplesKt.to((Object) null, sub.getError()) : TuplesKt.to(sub.getText(), (Object) null);
    }

    public static /* synthetic */ Object probe$default(MibotTools mibotTools, String str, String str2, boolean z, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return mibotTools.probe(str, str2, z, str3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object probe(String str, String key, boolean gemini, String instanceId, Continuation<? super String> continuation) {
        C00051 c00051;
        String url;
        MibotTools mibotTools;
        Object objRequest$default;
        boolean gemini2;
        String it;
        Object obj;
        String str2;
        if (continuation instanceof C00051) {
            c00051 = (C00051) continuation;
            if ((c00051.label & Integer.MIN_VALUE) != 0) {
                c00051.label -= Integer.MIN_VALUE;
            } else {
                c00051 = new C00051(continuation);
            }
        } else {
            c00051 = new C00051(continuation);
        }
        C00051 c00052 = c00051;
        Object $result = c00052.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00052.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (gemini) {
                    if (key == null || (it = "?key=" + key) == null) {
                        it = "";
                    }
                    url = "https://generativelanguage.googleapis.com/v1beta/models" + it;
                } else {
                    url = StringsKt.trimEnd(str, new char[]{'/'}) + "/models";
                }
                Map headers = (gemini || key == null) ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + key));
                GatewayNet gatewayNet = GatewayNet.INSTANCE;
                c00052.L$0 = this;
                c00052.Z$0 = gemini;
                c00052.label = 1;
                mibotTools = this;
                objRequest$default = GatewayNet.request$default(gatewayNet, instanceId, url, (String) null, headers, (String) null, false, c00052, 52, (Object) null);
                if (objRequest$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gemini2 = gemini;
                break;
                break;
            case 1:
                gemini2 = c00052.Z$0;
                MibotTools mibotTools2 = (MibotTools) c00052.L$0;
                ResultKt.throwOnFailure($result);
                mibotTools = mibotTools2;
                objRequest$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GatewayNet.Outcome o = (GatewayNet.Outcome) objRequest$default;
        if (o.getCode() == null) {
            return o.getDetail();
        }
        try {
            Result.Companion companion = Result.Companion;
            JSONArray jSONArrayOptJSONArray = new JSONObject(o.getBody()).optJSONArray(gemini2 ? "models" : "data");
            obj = Result.constructor-impl(jSONArrayOptJSONArray != null ? Boxing.boxInt(jSONArrayOptJSONArray.length()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer count = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        Integer code = o.getCode();
        if (count != null) {
            int it2 = count.intValue();
            str2 = ", " + it2 + " models";
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        return "HTTP " + code + str2 + (new IntRange(200, 299).contains(o.getCode().intValue()) ? "" : ": " + StringsKt.take(o.getBody(), 200));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x027e  */
    /* JADX WARN: Code duplicated, block: B:113:0x029e  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:151:0x04da  */
    /* JADX WARN: Code duplicated, block: B:153:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x050b  */
    /* JADX WARN: Code duplicated, block: B:156:0x050e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0570 A[LOOP:0: B:158:0x056a->B:160:0x0570, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:166:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:167:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:172:0x0603  */
    /* JADX WARN: Code duplicated, block: B:174:0x0620 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0622  */
    /* JADX WARN: Code duplicated, block: B:177:0x0640  */
    /* JADX WARN: Code duplicated, block: B:179:0x0677 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x0678  */
    /* JADX WARN: Code duplicated, block: B:183:0x068f  */
    /* JADX WARN: Code duplicated, block: B:185:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:187:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:190:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:194:0x0702  */
    /* JADX WARN: Code duplicated, block: B:196:0x0706  */
    /* JADX WARN: Code duplicated, block: B:219:0x084c  */
    /* JADX WARN: Code duplicated, block: B:221:0x086a  */
    /* JADX WARN: Code duplicated, block: B:223:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:224:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:227:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:229:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:232:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:234:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:236:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:239:0x08da  */
    /* JADX WARN: Code duplicated, block: B:254:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x05c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:91:0x0259  */
    /* JADX WARN: Code duplicated, block: B:92:0x025c  */
    /* JADX WARN: Code duplicated, block: B:94:0x025f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0261  */
    /* JADX WARN: Code duplicated, block: B:97:0x0264 A[Catch: all -> 0x0289, TryCatch #4 {all -> 0x0289, blocks: (B:89:0x0251, B:97:0x0264, B:99:0x026b), top: B:254:0x0251 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x026a  */
    public final Object executeProvider(Context ctx, ProviderRepository repo, String argsJson, Continuation<? super ToolExecutionResult> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        MibotTools mibotTools;
        String argsJson2;
        Object obj;
        String str;
        boolean z;
        String it;
        Object objAsk$default;
        ProviderRepository repo2;
        JSONObject a;
        ProviderInstance inst;
        Context ctx2;
        String auth;
        JSONObject a2;
        boolean risk;
        ProviderRepository repo3;
        String protocol;
        ProviderType type;
        String name;
        String base;
        String manifestId;
        ProviderRepository repo4;
        ProviderInstance providerInstanceInstance;
        ProviderInstance inst2;
        String base2;
        int i;
        Object objKeyFromVault;
        MibotTools mibotTools2;
        String base3;
        Pair pair;
        ProviderInstance inst3;
        String key;
        String err;
        ProviderInstance inst4;
        String key2;
        String str2;
        boolean z2;
        String id;
        Object objProbe;
        Object obj2;
        Throwable it2;
        String r;
        boolean ok;
        String str3;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        String it3;
        Object objKeyFromVault2;
        ProviderType type2;
        String base4;
        String name2;
        ProviderRepository repo5;
        String manifestId2;
        String it4;
        boolean z3;
        String key3;
        String err2;
        String str4;
        ProviderInstance instance;
        String str5;
        boolean z4;
        boolean ok2;
        ProviderInstance $this$executeProvider_u24lambda_u2433;
        String it5;
        boolean z5;
        String it6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String manifestId3 = "auth";
        String str6 = "id";
        String str7 = "key_vault_id";
        String str8 = "instance_id";
        String str9 = "name";
        String str10 = "toString(...)";
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mibotTools = this;
                try {
                    Result.Companion companion = Result.Companion;
                    argsJson2 = argsJson;
                    try {
                        obj = Result.constructor-impl(new JSONObject(argsJson2));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    argsJson2 = argsJson;
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    return new ToolExecutionResult("invalid arguments", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                JSONObject a3 = (JSONObject) obj;
                str = "";
                String strOptString = a3.optString("action");
                if (strOptString != null) {
                    switch (strOptString.hashCode()) {
                        case -838846263:
                            z = false;
                            it = null;
                            String argsJson3 = argsJson2;
                            if (strOptString.equals("update")) {
                                String strOptString2 = a3.optString("instance_id");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                ProviderInstance inst5 = repo.instance(strOptString2);
                                if (inst5 == null) {
                                    return new ToolExecutionResult("unknown instance_id", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                VaultConfirmBus vaultConfirmBus = VaultConfirmBus.INSTANCE;
                                String strTc = LangKt.tc(ctx, "修改服务商？", "Change provider?");
                                String str11 = inst5.getLabel() + "\n" + StringsKt.take(argsJson3, 400);
                                anonymousClass2.L$0 = repo;
                                anonymousClass2.L$1 = a3;
                                anonymousClass2.L$2 = inst5;
                                anonymousClass2.label = 5;
                                objAsk$default = VaultConfirmBus.ask$default(vaultConfirmBus, strTc, str11, false, anonymousClass2, 4, (Object) null);
                                if (objAsk$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                repo2 = repo;
                                a = a3;
                                inst = inst5;
                                ok2 = ((Boolean) objAsk$default).booleanValue();
                                if (!ok2) {
                                    return new ToolExecutionResult("The user declined.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                $this$executeProvider_u24lambda_u2433 = ProviderInstance.copy$default(inst, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8191, (Object) null);
                                it5 = a.optString("name");
                                Intrinsics.checkNotNull(it5);
                                if (StringsKt.isBlank(it5)) {
                                    z5 = z;
                                } else {
                                    z5 = true;
                                }
                                if (!z5) {
                                    it5 = it;
                                }
                                if (it5 != null) {
                                    $this$executeProvider_u24lambda_u2433.setLabel(it5);
                                    Unit unit = Unit.INSTANCE;
                                }
                                it6 = a.optString("base_url");
                                Intrinsics.checkNotNull(it6);
                                if (!StringsKt.isBlank(it6)) {
                                    z = true;
                                }
                                if (z) {
                                    it = it6;
                                }
                                if (it != null) {
                                    $this$executeProvider_u24lambda_u2433.setCustomBaseURL(it);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                if (a.has("enabled")) {
                                    $this$executeProvider_u24lambda_u2433.setEnabled(a.optBoolean("enabled"));
                                }
                                repo2.updateInstance($this$executeProvider_u24lambda_u2433);
                                return new ToolExecutionResult("updated", true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                            }
                            break;
                        case -318277260:
                            if (strOptString.equals("presets")) {
                                JSONArray arr = new JSONArray();
                                Iterable $this$forEach$iv = ProviderPresets.INSTANCE.all(ctx);
                                for (Object element$iv : $this$forEach$iv) {
                                    arr.put(((ProviderPreset) element$iv).toJson());
                                }
                                String string = arr.toString(2);
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return new ToolExecutionResult(string, true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                            }
                            break;
                        case 96417:
                            ctx2 = ctx;
                            if (strOptString.equals("add")) {
                                String strOptString3 = a3.optString("name");
                                if (StringsKt.isBlank(strOptString3)) {
                                    return new ToolExecutionResult("name required", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                String name3 = strOptString3;
                                String protocol2 = a3.optString("protocol", "openai");
                                String base5 = a3.optString("base_url");
                                auth = a3.optString("auth", "api_key");
                                String strOptString4 = a3.optString("id");
                                if (StringsKt.isBlank(strOptString4)) {
                                    Intrinsics.checkNotNull(name3);
                                    String lowerCase = name3.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    String strTake = StringsKt.take(StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "-"), new char[]{'-'}), 40);
                                    if (StringsKt.isBlank(strTake)) {
                                        String string2 = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                        strTake = "custom-" + StringsKt.take(string2, 6);
                                    }
                                    strOptString4 = strTake;
                                }
                                String manifestId4 = strOptString4;
                                ProviderType type3 = Intrinsics.areEqual(protocol2, "anthropic") ? ProviderType.anthropic : Intrinsics.areEqual(protocol2, "gemini") ? ProviderType.gemini : ProviderType.openAI;
                                boolean risk2 = Intrinsics.areEqual(auth, "web_login_capture");
                                VaultConfirmBus vaultConfirmBus2 = VaultConfirmBus.INSTANCE;
                                String strTc2 = LangKt.tc(ctx2, "添加服务商？", "Add provider?");
                                String strTc3 = LangKt.tc(ctx2, "名称：" + name3 + "\n协议：" + protocol2 + "\n地址：" + base5 + "\n密钥：", "Name: " + name3 + "\nProtocol: " + protocol2 + "\nBase URL: " + base5 + "\nKey: ");
                                String strOptString5 = a3.optString("key_vault_id");
                                if (StringsKt.isBlank(strOptString5)) {
                                    strOptString5 = LangKt.tc(ctx2, "无", "none");
                                }
                                String str12 = strTc3 + ((Object) strOptString5) + (risk2 ? LangKt.tc(ctx2, "\n\n⚠ 非官方接入，风险自负（可能违反服务条款或封号）。", "\n\n⚠ Unofficial — at your own risk (ToS / ban).") : str);
                                anonymousClass2.L$0 = mibotTools;
                                anonymousClass2.L$1 = ctx2;
                                anonymousClass2.L$2 = repo;
                                anonymousClass2.L$3 = a3;
                                anonymousClass2.L$4 = name3;
                                anonymousClass2.L$5 = protocol2;
                                anonymousClass2.L$6 = base5;
                                anonymousClass2.L$7 = auth;
                                anonymousClass2.L$8 = manifestId4;
                                anonymousClass2.L$9 = type3;
                                anonymousClass2.Z$0 = risk2;
                                anonymousClass2.label = 3;
                                Object objAsk = vaultConfirmBus2.ask(strTc2, str12, risk2, anonymousClass2);
                                coroutine_suspended = coroutine_suspended;
                                if (objAsk == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                a2 = a3;
                                risk = risk2;
                                $result = objAsk;
                                repo3 = repo;
                                protocol = protocol2;
                                type = type3;
                                name = name3;
                                base = manifestId4;
                                manifestId = base5;
                                ok = ((Boolean) $result).booleanValue();
                                if (!ok) {
                                    return new ToolExecutionResult("The user declined.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                JSONObject jSONObjectPut = new JSONObject().put(str6, base).put(str9, name);
                                if (risk) {
                                    str3 = "web_login";
                                } else {
                                    str3 = "custom";
                                }
                                JSONObject jSONObjectPut2 = jSONObjectPut.put("group", str3).put("protocol", protocol).put(manifestId3, auth).put("baseUrl", manifestId).put("appendV1", false);
                                String strOptString6 = a2.optString("models");
                                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                Iterable $this$map$iv = StringsKt.split$default(strOptString6, new char[]{','}, false, 0, 6, (Object) null);
                                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                for (Object item$iv$iv : $this$map$iv) {
                                    String it7 = (String) item$iv$iv;
                                    destination$iv$iv.add(StringsKt.trim(it7).toString());
                                }
                                Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                                destination$iv$iv2 = new ArrayList();
                                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                    it4 = (String) element$iv$iv;
                                    if (it4.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        destination$iv$iv2.add(element$iv$iv);
                                    }
                                }
                                JSONObject manifest = jSONObjectPut2.put("models", new JSONArray(destination$iv$iv2)).put("keyUrl", a2.optString("key_url")).put("note_zh", a2.optString("notes")).put("note_en", a2.optString("notes"));
                                ProviderPresets providerPresets = ProviderPresets.INSTANCE;
                                Intrinsics.checkNotNull(manifest);
                                it3 = providerPresets.save(ctx2, manifest);
                                if (it3 != null) {
                                    return new ToolExecutionResult(it3, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                if (risk) {
                                    return new ToolExecutionResult("Manifest saved as an unofficial web-login entry. Web-login capture providers are not runnable in this build yet (documented as coming soon).", true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                anonymousClass2.L$0 = repo3;
                                anonymousClass2.L$1 = name;
                                anonymousClass2.L$2 = manifestId;
                                anonymousClass2.L$3 = base;
                                anonymousClass2.L$4 = type;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.L$8 = null;
                                anonymousClass2.L$9 = null;
                                anonymousClass2.label = 4;
                                objKeyFromVault2 = mibotTools.keyFromVault(ctx2, a2.optString(str7), "provider add: " + name, anonymousClass2);
                                if (objKeyFromVault2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                type2 = type;
                                base4 = manifestId;
                                name2 = name;
                                repo5 = repo3;
                                manifestId2 = base;
                                Pair pair2 = (Pair) objKeyFromVault2;
                                key3 = (String) pair2.component1();
                                err2 = (String) pair2.component2();
                                if (err2 != null) {
                                    return new ToolExecutionResult(err2, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                String string3 = UUID.randomUUID().toString();
                                String str13 = str10;
                                Intrinsics.checkNotNullExpressionValue(string3, str13);
                                Intrinsics.checkNotNull(name2);
                                ProviderCredential providerCredential = ProviderCredential.apiKey;
                                str4 = base4;
                                if (StringsKt.isBlank(str4)) {
                                    str4 = null;
                                }
                                instance = new ProviderInstance(string3, name2, type2, providerCredential, false, 0L, str4, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                                repo5.addInstance(instance);
                                str5 = key3;
                                if (str5 != null || StringsKt.isBlank(str5)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    repo5.saveApiKey(instance.getId(), key3);
                                }
                                ProviderRepository.triggerAsyncModelReconcile$default(repo5, instance.getId(), false, 2, (Object) null);
                                String string4 = new JSONObject().put(str8, instance.getId()).put("manifest_id", manifestId2).put("status", "added").toString();
                                Intrinsics.checkNotNullExpressionValue(string4, str13);
                                return new ToolExecutionResult(string4, true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                            }
                            break;
                        case 3556498:
                            if (strOptString.equals("test")) {
                                String it8 = a3.optString("instance_id");
                                Intrinsics.checkNotNull(it8);
                                if (!(!StringsKt.isBlank(it8))) {
                                    it8 = null;
                                }
                                if (it8 != null) {
                                    repo4 = repo;
                                    providerInstanceInstance = repo4.instance(it8);
                                } else {
                                    repo4 = repo;
                                    providerInstanceInstance = null;
                                }
                                inst2 = providerInstanceInstance;
                                if (inst2 == null || (base2 = inst2.getEffectiveBaseURL()) == null) {
                                    base2 = a3.optString("base_url");
                                }
                                i = ((inst2 != null ? inst2.getProviderType() : null) == ProviderType.gemini || Intrinsics.areEqual(a3.optString("protocol"), "gemini")) ? 1 : 0;
                                String str14 = base2;
                                if ((str14 == null || StringsKt.isBlank(str14)) && i == 0) {
                                    return new ToolExecutionResult("base_url or instance_id required", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                if (inst2 != null) {
                                    pair = TuplesKt.to(repo4.usableApiKey(inst2), (Object) null);
                                    inst3 = inst2;
                                } else {
                                    String strOptString7 = a3.optString("key_vault_id");
                                    anonymousClass2.L$0 = mibotTools;
                                    anonymousClass2.L$1 = inst2;
                                    anonymousClass2.L$2 = base2;
                                    anonymousClass2.I$0 = i;
                                    anonymousClass2.label = 1;
                                    objKeyFromVault = mibotTools.keyFromVault(ctx, strOptString7, "provider test", anonymousClass2);
                                    if (objKeyFromVault == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    String str15 = base2;
                                    mibotTools2 = mibotTools;
                                    base3 = str15;
                                    pair = (Pair) objKeyFromVault;
                                    inst3 = inst2;
                                    MibotTools mibotTools3 = mibotTools2;
                                    base2 = base3;
                                    mibotTools = mibotTools3;
                                }
                                key = (String) pair.component1();
                                err = (String) pair.component2();
                                if (err != null) {
                                    return new ToolExecutionResult(err, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    MibotTools mibotTools4 = mibotTools;
                                    if (base2 == null) {
                                        str2 = str;
                                    } else {
                                        str2 = base2;
                                    }
                                    if (i != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (inst3 != null) {
                                        id = inst3.getId();
                                    } else {
                                        id = null;
                                    }
                                    anonymousClass2.L$0 = inst3;
                                    anonymousClass2.L$1 = key;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.label = 2;
                                    objProbe = mibotTools4.probe(str2, key, z2, id, anonymousClass2);
                                    if (objProbe == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    inst4 = inst3;
                                    try {
                                        obj2 = Result.constructor-impl((String) objProbe);
                                        break;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        key2 = key;
                                        Result.Companion companion4 = Result.Companion;
                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        key = key2;
                                    }
                                    it2 = Result.exceptionOrNull-impl(obj2);
                                    if (it2 != null) {
                                        obj2 = "error: " + it2.getMessage();
                                    }
                                    r = (String) obj2;
                                    if (inst4 != null) {
                                        ProviderInstance it9 = inst4;
                                        GatewayHealth.INSTANCE.recordCheck(it9.getId(), VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)));
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                    return new ToolExecutionResult(VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)), StringsKt.startsWith$default(r, "HTTP 2", false, 2, (Object) null), (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                } catch (Throwable th4) {
                                    th = th4;
                                    inst4 = inst3;
                                    key2 = key;
                                    Result.Companion companion5 = Result.Companion;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    key = key2;
                                    it2 = Result.exceptionOrNull-impl(obj2);
                                    if (it2 != null) {
                                        obj2 = "error: " + it2.getMessage();
                                    }
                                    r = (String) obj2;
                                    if (inst4 != null) {
                                        ProviderInstance it10 = inst4;
                                        GatewayHealth.INSTANCE.recordCheck(it10.getId(), VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)));
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    return new ToolExecutionResult(VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)), StringsKt.startsWith$default(r, "HTTP 2", false, 2, (Object) null), (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                                }
                            }
                            break;
                        default:
                            break;
                    }
                }
                return new ToolExecutionResult("unknown action", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            case 1:
                int i2 = anonymousClass2.I$0;
                base3 = (String) anonymousClass2.L$2;
                inst2 = (ProviderInstance) anonymousClass2.L$1;
                MibotTools mibotTools5 = (MibotTools) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                str = "";
                mibotTools2 = mibotTools5;
                i = i2;
                objKeyFromVault = $result;
                pair = (Pair) objKeyFromVault;
                inst3 = inst2;
                MibotTools mibotTools6 = mibotTools2;
                base2 = base3;
                mibotTools = mibotTools6;
                key = (String) pair.component1();
                err = (String) pair.component2();
                if (err != null) {
                    return new ToolExecutionResult(err, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                Result.Companion companion6 = Result.Companion;
                MibotTools mibotTools7 = mibotTools;
                if (base2 == null) {
                    str2 = str;
                } else {
                    str2 = base2;
                }
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (inst3 != null) {
                    id = inst3.getId();
                } else {
                    id = null;
                }
                anonymousClass2.L$0 = inst3;
                anonymousClass2.L$1 = key;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 2;
                objProbe = mibotTools7.probe(str2, key, z2, id, anonymousClass2);
                if (objProbe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inst4 = inst3;
                obj2 = Result.constructor-impl((String) objProbe);
                it2 = Result.exceptionOrNull-impl(obj2);
                if (it2 != null) {
                    obj2 = "error: " + it2.getMessage();
                }
                r = (String) obj2;
                if (inst4 != null) {
                    ProviderInstance it11 = inst4;
                    GatewayHealth.INSTANCE.recordCheck(it11.getId(), VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)));
                    Unit unit5 = Unit.INSTANCE;
                }
                return new ToolExecutionResult(VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)), StringsKt.startsWith$default(r, "HTTP 2", false, 2, (Object) null), (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            case 2:
                key2 = (String) anonymousClass2.L$1;
                inst4 = (ProviderInstance) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    key = key2;
                    objProbe = $result;
                    obj2 = Result.constructor-impl((String) objProbe);
                    break;
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion7 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    key = key2;
                    it2 = Result.exceptionOrNull-impl(obj2);
                    if (it2 != null) {
                        obj2 = "error: " + it2.getMessage();
                    }
                    r = (String) obj2;
                    if (inst4 != null) {
                        ProviderInstance it12 = inst4;
                        GatewayHealth.INSTANCE.recordCheck(it12.getId(), VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)));
                        Unit unit6 = Unit.INSTANCE;
                    }
                    return new ToolExecutionResult(VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)), StringsKt.startsWith$default(r, "HTTP 2", false, 2, (Object) null), (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                it2 = Result.exceptionOrNull-impl(obj2);
                if (it2 != null) {
                    obj2 = "error: " + it2.getMessage();
                }
                r = (String) obj2;
                if (inst4 != null) {
                    ProviderInstance it13 = inst4;
                    GatewayHealth.INSTANCE.recordCheck(it13.getId(), VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)));
                    Unit unit7 = Unit.INSTANCE;
                }
                return new ToolExecutionResult(VaultBroker.INSTANCE.scrub(r, CollectionsKt.listOfNotNull(key)), StringsKt.startsWith$default(r, "HTTP 2", false, 2, (Object) null), (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            case 3:
                boolean risk3 = anonymousClass2.Z$0;
                type = (ProviderType) anonymousClass2.L$9;
                base = (String) anonymousClass2.L$8;
                String auth2 = (String) anonymousClass2.L$7;
                String base6 = (String) anonymousClass2.L$6;
                String protocol3 = (String) anonymousClass2.L$5;
                String name4 = (String) anonymousClass2.L$4;
                JSONObject a4 = (JSONObject) anonymousClass2.L$3;
                ProviderRepository repo6 = (ProviderRepository) anonymousClass2.L$2;
                Context ctx3 = (Context) anonymousClass2.L$1;
                MibotTools mibotTools8 = (MibotTools) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                protocol = protocol3;
                manifestId3 = "auth";
                str6 = "id";
                str7 = "key_vault_id";
                str9 = "name";
                name = name4;
                a2 = a4;
                repo3 = repo6;
                manifestId = base6;
                auth = auth2;
                ctx2 = ctx3;
                mibotTools = mibotTools8;
                risk = risk3;
                ok = ((Boolean) $result).booleanValue();
                if (!ok) {
                    return new ToolExecutionResult("The user declined.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                JSONObject jSONObjectPut3 = new JSONObject().put(str6, base).put(str9, name);
                if (risk) {
                    str3 = "web_login";
                } else {
                    str3 = "custom";
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("group", str3).put("protocol", protocol).put(manifestId3, auth).put("baseUrl", manifestId).put("appendV1", false);
                String strOptString8 = a2.optString("models");
                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                Iterable $this$map$iv2 = StringsKt.split$default(strOptString8, new char[]{','}, false, 0, 6, (Object) null);
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r20.hasNext()) {
                    String it14 = (String) item$iv$iv;
                    destination$iv$iv.add(StringsKt.trim(it14).toString());
                }
                Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList();
                while (r21.hasNext()) {
                    it4 = (String) element$iv$iv;
                    if (it4.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                JSONObject manifest2 = jSONObjectPut4.put("models", new JSONArray(destination$iv$iv2)).put("keyUrl", a2.optString("key_url")).put("note_zh", a2.optString("notes")).put("note_en", a2.optString("notes"));
                ProviderPresets providerPresets2 = ProviderPresets.INSTANCE;
                Intrinsics.checkNotNull(manifest2);
                it3 = providerPresets2.save(ctx2, manifest2);
                if (it3 != null) {
                    return new ToolExecutionResult(it3, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                if (risk) {
                    return new ToolExecutionResult("Manifest saved as an unofficial web-login entry. Web-login capture providers are not runnable in this build yet (documented as coming soon).", true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                anonymousClass2.L$0 = repo3;
                anonymousClass2.L$1 = name;
                anonymousClass2.L$2 = manifestId;
                anonymousClass2.L$3 = base;
                anonymousClass2.L$4 = type;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.L$8 = null;
                anonymousClass2.L$9 = null;
                anonymousClass2.label = 4;
                objKeyFromVault2 = mibotTools.keyFromVault(ctx2, a2.optString(str7), "provider add: " + name, anonymousClass2);
                if (objKeyFromVault2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                type2 = type;
                base4 = manifestId;
                name2 = name;
                repo5 = repo3;
                manifestId2 = base;
                Pair pair3 = (Pair) objKeyFromVault2;
                key3 = (String) pair3.component1();
                err2 = (String) pair3.component2();
                if (err2 != null) {
                    return new ToolExecutionResult(err2, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                String string5 = UUID.randomUUID().toString();
                String str16 = str10;
                Intrinsics.checkNotNullExpressionValue(string5, str16);
                Intrinsics.checkNotNull(name2);
                ProviderCredential providerCredential2 = ProviderCredential.apiKey;
                str4 = base4;
                if (StringsKt.isBlank(str4)) {
                    str4 = null;
                }
                instance = new ProviderInstance(string5, name2, type2, providerCredential2, false, 0L, str4, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                repo5.addInstance(instance);
                str5 = key3;
                if (str5 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    repo5.saveApiKey(instance.getId(), key3);
                }
                ProviderRepository.triggerAsyncModelReconcile$default(repo5, instance.getId(), false, 2, (Object) null);
                String string6 = new JSONObject().put(str8, instance.getId()).put("manifest_id", manifestId2).put("status", "added").toString();
                Intrinsics.checkNotNullExpressionValue(string6, str16);
                return new ToolExecutionResult(string6, true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            case 4:
                ProviderType type4 = (ProviderType) anonymousClass2.L$4;
                manifestId2 = (String) anonymousClass2.L$3;
                base4 = (String) anonymousClass2.L$2;
                String name5 = (String) anonymousClass2.L$1;
                repo5 = (ProviderRepository) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                type2 = type4;
                name2 = name5;
                str8 = "instance_id";
                objKeyFromVault2 = $result;
                str10 = "toString(...)";
                Pair pair4 = (Pair) objKeyFromVault2;
                key3 = (String) pair4.component1();
                err2 = (String) pair4.component2();
                if (err2 != null) {
                    return new ToolExecutionResult(err2, false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                String string7 = UUID.randomUUID().toString();
                String str17 = str10;
                Intrinsics.checkNotNullExpressionValue(string7, str17);
                Intrinsics.checkNotNull(name2);
                ProviderCredential providerCredential3 = ProviderCredential.apiKey;
                str4 = base4;
                if (StringsKt.isBlank(str4)) {
                    str4 = null;
                }
                instance = new ProviderInstance(string7, name2, type2, providerCredential3, false, 0L, str4, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7984, (DefaultConstructorMarker) null);
                repo5.addInstance(instance);
                str5 = key3;
                if (str5 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    repo5.saveApiKey(instance.getId(), key3);
                }
                ProviderRepository.triggerAsyncModelReconcile$default(repo5, instance.getId(), false, 2, (Object) null);
                String string8 = new JSONObject().put(str8, instance.getId()).put("manifest_id", manifestId2).put("status", "added").toString();
                Intrinsics.checkNotNullExpressionValue(string8, str17);
                return new ToolExecutionResult(string8, true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            case 5:
                inst = (ProviderInstance) anonymousClass2.L$2;
                JSONObject a5 = (JSONObject) anonymousClass2.L$1;
                repo2 = (ProviderRepository) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                a = a5;
                objAsk$default = $result;
                z = false;
                it = null;
                ok2 = ((Boolean) objAsk$default).booleanValue();
                if (!ok2) {
                    return new ToolExecutionResult("The user declined.", false, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
                }
                $this$executeProvider_u24lambda_u2433 = ProviderInstance.copy$default(inst, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8191, (Object) null);
                it5 = a.optString("name");
                Intrinsics.checkNotNull(it5);
                if (StringsKt.isBlank(it5)) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                if (!z5) {
                    it5 = it;
                }
                if (it5 != null) {
                    $this$executeProvider_u24lambda_u2433.setLabel(it5);
                    Unit unit8 = Unit.INSTANCE;
                }
                it6 = a.optString("base_url");
                Intrinsics.checkNotNull(it6);
                if (!StringsKt.isBlank(it6)) {
                    z = true;
                }
                if (z) {
                    it = it6;
                }
                if (it != null) {
                    $this$executeProvider_u24lambda_u2433.setCustomBaseURL(it);
                    Unit unit9 = Unit.INSTANCE;
                }
                if (a.has("enabled")) {
                    $this$executeProvider_u24lambda_u2433.setEnabled(a.optBoolean("enabled"));
                }
                repo2.updateInstance($this$executeProvider_u24lambda_u2433);
                return new ToolExecutionResult("updated", true, (byte[]) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 508, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
