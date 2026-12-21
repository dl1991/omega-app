package com.openminis.app.mibot.gateway;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.google.mlkit.common.MlKitException;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.oauth.XaiAuth;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.vault.VaultBroker;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.Map;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Gateway.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J@\u0010\r\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0002J4\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u001aJ0\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010 J&\u0010!\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\"J(\u0010#\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayProbe;", "", "<init>", "()V", "GEMINI", "", "defaultBase", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lcom/openminis/app/data/model/ProviderType;", "isGemini", "", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "target", "Lkotlin/Pair;", "", "key", "baseOverride", "summarize", "o", "Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "gemini", "probe", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "doh", "(Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/ProviderInstance;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "", "ctx", "Landroid/content/Context;", "autoRepair", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/ProviderInstance;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "repair", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/ProviderInstance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RunFacts.LEGACY_FINISH, "id", "okNote", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GatewayProbe {
    public static final int $stable = 0;
    private static final String GEMINI = "https://generativelanguage.googleapis.com";
    public static final GatewayProbe INSTANCE = new GatewayProbe();

    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.gateway.GatewayProbe$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.gateway.GatewayProbe", f = "Gateway.kt", i = {0, 0, 0, 0, 0}, l = {277, 283}, m = "check", n = {"this", "ctx", "repo", "inst", "autoRepair"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GatewayProbe.this.check(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.gateway.GatewayProbe$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.gateway.GatewayProbe", f = "Gateway.kt", i = {0, 0, 0}, l = {269}, m = "probe", n = {"this", "inst", "key"}, s = {"L$0", "L$1", "L$2"})
    static final class C15991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15991(Continuation<? super C15991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GatewayProbe.this.probe(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.gateway.GatewayProbe$repair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.gateway.GatewayProbe", f = "Gateway.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {300, MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 310, 319}, m = "repair", n = {"this", "ctx", "repo", "inst", "last", "this", "ctx", "repo", "inst", "last", "ctx", "repo", "inst", "last", "$this$repair_u24lambda_u243", "ctx", "repo", "inst", "last", "m"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C16001 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16001(Continuation<? super C16001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GatewayProbe.this.repair(null, null, null, this);
        }
    }

    private GatewayProbe() {
    }

    public final String defaultBase(ProviderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return "https://api.openai.com/v1";
            case 2:
                return OpenRouterAuth.API_BASE;
            case 3:
                return XaiAuth.API_BASE;
            default:
                return null;
        }
    }

    private final boolean isGemini(ProviderInstance inst) {
        return inst.getProviderType() == ProviderType.gemini && inst.getEffectiveBaseURL() == null;
    }

    static /* synthetic */ Pair target$default(GatewayProbe gatewayProbe, ProviderInstance providerInstance, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return gatewayProbe.target(providerInstance, str, str2);
    }

    private final Pair<String, Map<String, String>> target(ProviderInstance inst, String key, String baseOverride) {
        String base;
        String it;
        if (isGemini(inst)) {
            String root = StringsKt.trimEnd(baseOverride == null ? GEMINI : baseOverride, IOUtils.DIR_SEPARATOR_UNIX);
            if (key == null || (it = "?key=" + key) == null) {
                it = "";
            }
            return TuplesKt.to(root + "/v1beta/models" + it, MapsKt.emptyMap());
        }
        if (baseOverride == null) {
            base = inst.getEffectiveBaseURL();
            if (base == null && (base = defaultBase(inst.getProviderType())) == null) {
                return null;
            }
        } else {
            base = baseOverride;
        }
        String str = key;
        Map h = str == null || str.length() == 0 ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, "Bearer " + key));
        return TuplesKt.to(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX) + "/models", h);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    private final String summarize(GatewayNet.Outcome o, boolean gemini) {
        Object objM13175constructorimpl;
        String str;
        if (o.getKind() != GatewayNet.Kind.OK) {
            return o.getDetail();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GatewayProbe gatewayProbe = this;
            JSONArray jSONArrayOptJSONArray = new JSONObject(o.getBody()).optJSONArray(gemini ? "models" : "data");
            objM13175constructorimpl = Result.m13175constructorimpl(jSONArrayOptJSONArray != null ? Integer.valueOf(jSONArrayOptJSONArray.length()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Integer count = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        Integer code = o.getCode();
        if (count != null) {
            int it = count.intValue();
            str = ReadableCore.listSeparatorKey + it + " models";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return "HTTP " + code + str + ScheduledTaskDetailModel.CARD_SEPARATOR + o.getLatencyMs() + " ms";
    }

    public static /* synthetic */ Object probe$default(GatewayProbe gatewayProbe, ProviderRepository providerRepository, ProviderInstance providerInstance, boolean z, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str = null;
        }
        return gatewayProbe.probe(providerRepository, providerInstance, z2, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object probe(ProviderRepository repo, ProviderInstance inst, boolean doh, String baseOverride, Continuation<? super GatewayNet.Outcome> continuation) {
        C15991 c15991;
        String key;
        Object objRequest;
        GatewayProbe gatewayProbe;
        ProviderInstance inst2;
        if (continuation instanceof C15991) {
            c15991 = (C15991) continuation;
            if ((c15991.label & Integer.MIN_VALUE) != 0) {
                c15991.label -= Integer.MIN_VALUE;
            } else {
                c15991 = new C15991(continuation);
            }
        } else {
            c15991 = new C15991(continuation);
        }
        Object $result = c15991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String key2 = repo.usableApiKey(inst);
                Pair<String, Map<String, String>> pairTarget = target(inst, key2, baseOverride);
                if (pairTarget != null) {
                    String strComponent1 = pairTarget.component1();
                    Map<String, String> mapComponent2 = pairTarget.component2();
                    GatewayNet gatewayNet = GatewayNet.INSTANCE;
                    String id = inst.getId();
                    boolean z = doh;
                    c15991.L$0 = this;
                    c15991.L$1 = inst;
                    c15991.L$2 = key2;
                    c15991.label = 1;
                    key = key2;
                    objRequest = gatewayNet.request(id, strComponent1, (40 & 4) != 0 ? ShareTarget.METHOD_GET : null, (40 & 8) != 0 ? MapsKt.emptyMap() : mapComponent2, (40 & 16) != 0 ? null : null, (40 & 32) != 0 ? false : z, c15991);
                    if (objRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    gatewayProbe = this;
                    inst2 = inst;
                } else {
                    return new GatewayNet.Outcome(GatewayNet.Kind.UNSUPPORTED, null, 0L, "no base URL (OAuth/native provider)", null, 16, null);
                }
                break;
            case 1:
                String key3 = (String) c15991.L$2;
                inst2 = (ProviderInstance) c15991.L$1;
                gatewayProbe = (GatewayProbe) c15991.L$0;
                ResultKt.throwOnFailure($result);
                key = key3;
                objRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GatewayNet.Outcome o = (GatewayNet.Outcome) objRequest;
        String scrubbed = VaultBroker.INSTANCE.scrub(gatewayProbe.summarize(o, gatewayProbe.isGemini(inst2)), CollectionsKt.listOfNotNull(key));
        return GatewayNet.Outcome.copy$default(o, null, null, 0L, scrubbed, "", 7, null);
    }

    public static /* synthetic */ Object check$default(GatewayProbe gatewayProbe, Context context, ProviderRepository providerRepository, ProviderInstance providerInstance, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return gatewayProbe.check(context, providerRepository, providerInstance, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009a  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:35:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object check(Context ctx, ProviderRepository repo, ProviderInstance inst, boolean autoRepair, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean autoRepair2;
        Object objProbe$default;
        GatewayProbe gatewayProbe;
        ProviderRepository repo2;
        ProviderInstance inst2;
        Context ctx2;
        GatewayNet.Outcome o;
        boolean recent;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                GatewayHealth.INSTANCE.init(ctx);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = repo;
                anonymousClass1.L$3 = inst;
                anonymousClass1.Z$0 = autoRepair;
                anonymousClass1.label = 1;
                autoRepair2 = autoRepair;
                objProbe$default = probe$default(this, repo, inst, false, null, anonymousClass1, 12, null);
                if (objProbe$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gatewayProbe = this;
                repo2 = repo;
                inst2 = inst;
                ctx2 = ctx;
                o = (GatewayNet.Outcome) objProbe$default;
                if (o.getKind() == GatewayNet.Kind.UNSUPPORTED) {
                    GatewayHealth.recordProbe$default(GatewayHealth.INSTANCE, inst2.getId(), o, null, 4, null);
                    return Unit.INSTANCE;
                }
                GatewayHealth.recordProbe$default(GatewayHealth.INSTANCE, inst2.getId(), o, null, 4, null);
                if (o.getKind() == GatewayNet.Kind.NETWORK && autoRepair2) {
                    GatewayHealth.State s = GatewayHealth.INSTANCE.state(inst2.getId());
                    recent = s.getRepair() != GatewayHealth.Repair.FAILED && System.currentTimeMillis() - s.getRepairAt() < 300000;
                    if (!recent) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 2;
                        if (gatewayProbe.repair(ctx2, repo2, inst2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                boolean autoRepair3 = anonymousClass1.Z$0;
                inst2 = (ProviderInstance) anonymousClass1.L$3;
                repo2 = (ProviderRepository) anonymousClass1.L$2;
                ctx2 = (Context) anonymousClass1.L$1;
                gatewayProbe = (GatewayProbe) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                autoRepair2 = autoRepair3;
                objProbe$default = $result;
                o = (GatewayNet.Outcome) objProbe$default;
                if (o.getKind() == GatewayNet.Kind.UNSUPPORTED) {
                    GatewayHealth.recordProbe$default(GatewayHealth.INSTANCE, inst2.getId(), o, null, 4, null);
                    return Unit.INSTANCE;
                }
                GatewayHealth.recordProbe$default(GatewayHealth.INSTANCE, inst2.getId(), o, null, 4, null);
                if (o.getKind() == GatewayNet.Kind.NETWORK) {
                    GatewayHealth.State s2 = GatewayHealth.INSTANCE.state(inst2.getId());
                    recent = s2.getRepair() != GatewayHealth.Repair.FAILED && System.currentTimeMillis() - s2.getRepairAt() < 300000;
                    if (!recent) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 2;
                        if (gatewayProbe.repair(ctx2, repo2, inst2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:20:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x011f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0161  */
    /* JADX WARN: Code duplicated, block: B:28:0x0179  */
    /* JADX WARN: Code duplicated, block: B:30:0x019f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.openminis.app.mibot.gateway.GatewayProbe] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.openminis.app.mibot.gateway.GatewayProbe] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.openminis.app.mibot.gateway.GatewayHealth] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.openminis.app.mibot.gateway.GatewayProbe] */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, com.openminis.app.mibot.gateway.GatewayNet$Outcome] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, com.openminis.app.mibot.gateway.GatewayNet$Outcome] */
    /* JADX WARN: Type inference failed for: r4v13, types: [com.openminis.app.mibot.gateway.GatewayHealth] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.openminis.app.mibot.gateway.GatewayProbe] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.openminis.app.mibot.gateway.GatewayProbe] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v23, types: [T, com.openminis.app.mibot.gateway.GatewayNet$Outcome] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0161 -> B:26:0x016d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object repair(android.content.Context r44, com.openminis.app.data.repository.ProviderRepository r45, com.openminis.app.data.model.ProviderInstance r46, kotlin.coroutines.Continuation<? super java.lang.Boolean> r47) {
        /*
            Method dump skipped, instruction units count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.gateway.GatewayProbe.repair(android.content.Context, com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ProviderInstance, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean finish(Context ctx, String id, GatewayNet.Outcome o, String okNote) {
        String str;
        GatewayHealth gatewayHealth = GatewayHealth.INSTANCE;
        GatewayHealth.Repair repair = o.getKind() == GatewayNet.Kind.OK ? GatewayHealth.Repair.FIXED : GatewayHealth.Repair.FAILED;
        if (o.getKind() == GatewayNet.Kind.OK) {
            str = okNote;
        } else {
            str = LangKt.tc(ctx, "网络已通，但：", "Network OK, but: ") + StringsKt.take(o.getDetail(), 80);
        }
        gatewayHealth.setRepair(id, repair, str);
        return o.getKind() == GatewayNet.Kind.OK;
    }
}
