package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import com.omegabot.core.OmegaControl;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.TitleCandidates;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginTranslator.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0005J\u0010\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0018\u0010!\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005J\"\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J0\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010*J$\u0010+\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050-H\u0086@¢\u0006\u0002\u0010.J \u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00101R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u00062"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginTranslator;", "", "<init>", "()V", "TAG", "", "cache", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "loaded", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "version", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getVersion", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "lastError", "getLastError", "file", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "key", "s", "ensure", "", "persist", "cjkRatio", "", "isChinese", "chinesePart", "zh", "freeScore", "id", "label", "base", "ask", "system", "user", "maxTokens", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translateDescriptions", "texts", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translateReadme", "md", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class PluginTranslator {
    private static final String TAG = "MibotPluginTr";
    private static boolean loaded;
    public static final PluginTranslator INSTANCE = new PluginTranslator();
    private static final HashMap<String, String> cache = new HashMap<>();
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    private static final MutableStateFlow<Integer> version = StateFlowKt.MutableStateFlow(0);
    private static final MutableStateFlow<String> lastError = StateFlowKt.MutableStateFlow((Object) null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginTranslator$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginTranslator.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginTranslator", f = "PluginTranslator.kt", i = {}, l = {109}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PluginTranslator.this.ask(null, null, null, 0, (Continuation) this);
        }
    }

    private PluginTranslator() {
    }

    public final MutableStateFlow<Integer> getVersion() {
        return version;
    }

    public final MutableStateFlow<String> getLastError() {
        return lastError;
    }

    private final File file(Context ctx) {
        return new File(PluginStore.INSTANCE.storeDir(ctx), "translations.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(String s) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginTranslator$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PluginTranslator.key$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence key$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensure(Context ctx) {
        if (loaded) {
            return;
        }
        synchronized (cache) {
            if (loaded) {
                return;
            }
            PluginTranslator $this$ensure_u24lambda_u243_u24lambda_u242 = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                JSONObject o = new JSONObject(FilesKt.readText$default($this$ensure_u24lambda_u243_u24lambda_u242.file(ctx), (Charset) null, 1, (Object) null));
                Iterator<String> itKeys = o.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    Object element$iv = itKeys.next();
                    String it = (String) element$iv;
                    cache.put(it, o.getString(it));
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist(Context ctx) {
        JSONObject o = new JSONObject();
        synchronized (cache) {
            Map $this$forEach$iv = cache;
            for (Map.Entry<String, String> entry : $this$forEach$iv.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                o.put(k, v);
            }
            Unit unit = Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            PluginTranslator $this$persist_u24lambda_u246 = this;
            File file = $this$persist_u24lambda_u246.file(ctx);
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, (Charset) null, 2, (Object) null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float cjkRatio(String s) {
        String $this$count$iv = s;
        int count$iv = 0;
        for (int i = 0; i < $this$count$iv.length(); i++) {
            char element$iv = $this$count$iv.charAt(i);
            if (Character.isLetter(element$iv)) {
                count$iv++;
            }
        }
        int letters = count$iv;
        if (letters == 0) {
            return 0.0f;
        }
        String $this$count$iv2 = s;
        int count$iv2 = 0;
        for (int i2 = 0; i2 < $this$count$iv2.length(); i2++) {
            char element$iv2 = $this$count$iv2.charAt(i2);
            if (Character.UnicodeScript.of(element$iv2) == Character.UnicodeScript.HAN) {
                count$iv2++;
            }
        }
        return count$iv2 / letters;
    }

    public final boolean isChinese(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return cjkRatio(StringsKt.take(s, 4000)) > 0.25f;
    }

    public final String chinesePart(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (StringsKt.isBlank(s)) {
            return null;
        }
        if (cjkRatio(s) > 0.6f) {
            return StringsKt.trim(s).toString();
        }
        Iterable $this$map$iv = new Regex("\\s[|｜·—–/]\\s|｜|\\n|(?<=[。！？])\\s+|(?<=\\.)\\s+(?=[\\u4e00-\\u9fff])").split(s, 0);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((String) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if ((it2.length() > 0) && INSTANCE.cjkRatio(it2) > 0.35f) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List segs = (List) destination$iv$iv2;
        if (segs.isEmpty()) {
            return null;
        }
        String it3 = StringsKt.trim(CollectionsKt.joinToString$default(segs, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
        if (INSTANCE.cjkRatio(it3) > 0.35f) {
            return it3;
        }
        return null;
    }

    public final String zh(Context ctx, String s) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        if (StringsKt.isBlank(s)) {
            return s;
        }
        String it = chinesePart(s);
        if (it != null) {
            return it;
        }
        ensure(ctx);
        synchronized (cache) {
            str = cache.get(INSTANCE.key(s));
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int freeScore(String id, String label, String base) {
        String h = (id + " " + label + " " + (base == null ? "" : base)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        boolean z = false;
        if (StringsKt.contains$default(h, ":free", false, 2, (Object) null) || StringsKt.contains$default(h, "免费", false, 2, (Object) null) || StringsKt.contains$default(h, "free", false, 2, (Object) null)) {
            return 0;
        }
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"flash", "lite", "mini", "glm-4-flash", "groq", "siliconflow", "speed"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.contains$default(h, it, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ask(Context ctx, String system, String user, int maxTokens, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        final ProviderRepository repo;
        Object objWalk$default;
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
                MinisApp applicationContext = ctx.getApplicationContext();
                MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
                if (minisApp != null && (repo = minisApp.getProviderRepositoryOrNull()) != null) {
                    Iterable $this$sortedBy$iv = TitleCandidates.INSTANCE.forSession(repo, "mibot-plugin-translate", (TitleCandidates.PrimarySource) null, (String) null);
                    List cands = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.mibot.plugins.PluginTranslator$ask$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            String label;
                            String label2;
                            ModelEntry e = (ModelEntry) t;
                            ProviderInstance inst = repo.instance(e.getProviderInstanceId());
                            PluginTranslator pluginTranslator = PluginTranslator.INSTANCE;
                            String id = e.getModel().getId();
                            String str = "";
                            if (inst == null || (label = inst.getLabel()) == null) {
                                label = "";
                            }
                            Integer numValueOf = Integer.valueOf(pluginTranslator.freeScore(id, label, inst != null ? inst.getEffectiveBaseURL() : null));
                            ModelEntry e2 = (ModelEntry) t2;
                            ProviderInstance inst2 = repo.instance(e2.getProviderInstanceId());
                            PluginTranslator pluginTranslator2 = PluginTranslator.INSTANCE;
                            String id2 = e2.getModel().getId();
                            if (inst2 != null && (label2 = inst2.getLabel()) != null) {
                                str = label2;
                            }
                            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(pluginTranslator2.freeScore(id2, str, inst2 != null ? inst2.getEffectiveBaseURL() : null)));
                        }
                    });
                    if (cands.isEmpty()) {
                        lastError.setValue("未配置可用模型，显示原文");
                        return null;
                    }
                    TitleCandidates titleCandidates = TitleCandidates.INSTANCE;
                    PluginTranslator$ask$r$1 pluginTranslator$ask$r$1 = new PluginTranslator$ask$r$1(repo, ctx, user, system, maxTokens, null);
                    anonymousClass1.label = 1;
                    objWalk$default = TitleCandidates.walk$default(titleCandidates, cands, "plugin-translate", 3, 0L, (Function1) null, pluginTranslator$ask$r$1, anonymousClass1, 24, (Object) null);
                    if (objWalk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                objWalk$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String r = (String) objWalk$default;
        lastError.setValue(r == null ? "翻译失败（模型不可用），显示原文" : null);
        return r;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginTranslator$translateDescriptions$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginTranslator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginTranslator$translateDescriptions$2", f = "PluginTranslator.kt", i = {0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI}, l = {190, 134}, m = "invokeSuspend", n = {"$this$withContext", "todo", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "still"}, s = {"L$0", "L$1", "L$2", "L$0", "L$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ List<String> $texts;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$texts = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$ctx, this.$texts, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:106:0x02fc A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x0327  */
        /* JADX WARN: Code duplicated, block: B:131:0x02ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x02ed A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:136:0x0111 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:139:0x0147 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f3 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0109  */
        /* JADX WARN: Code duplicated, block: B:38:0x010b  */
        /* JADX WARN: Code duplicated, block: B:40:0x010e A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x011f A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x013c A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0144 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:66:0x020c A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x022f  */
        /* JADX WARN: Code duplicated, block: B:72:0x0234  */
        /* JADX WARN: Code duplicated, block: B:73:0x0236 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0251 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0271 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:79:0x0273 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x02a3 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:88:0x02b1 A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x02ba  */
        /* JADX WARN: Code duplicated, block: B:91:0x02bc  */
        /* JADX WARN: Code duplicated, block: B:93:0x02bf A[Catch: all -> 0x0335, TryCatch #1 {all -> 0x0335, blocks: (B:64:0x0206, B:66:0x020c, B:67:0x0229, B:70:0x0230, B:111:0x0329, B:73:0x0236, B:74:0x024b, B:76:0x0251, B:79:0x0273, B:81:0x0285, B:83:0x02a3, B:88:0x02b1, B:93:0x02bf, B:94:0x02c3, B:97:0x02e1, B:98:0x02e2, B:100:0x02ea, B:101:0x02eb, B:104:0x02f3, B:106:0x02fc, B:32:0x00dd, B:33:0x00ed, B:35:0x00f3, B:40:0x010e, B:42:0x0113, B:44:0x011f, B:45:0x0136, B:47:0x013c, B:49:0x0144, B:50:0x0147, B:51:0x0194, B:96:0x02c6), top: B:119:0x00dd, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x02c4  */
        public final Object invokeSuspend(Object $result) throws Throwable {
            List todo;
            Object $result2;
            Mutex $this$withLock_u24default$iv;
            Context context;
            Object owner$iv;
            Object $result3;
            CoroutineScope $this$withContext;
            Collection destination$iv$iv;
            List still;
            Collection destination$iv$iv2;
            int index$iv$iv;
            List still2;
            Object $result4;
            CoroutineScope coroutineScope;
            Context context2;
            Object owner$iv2;
            Mutex $this$withLock_u24default$iv2;
            int i;
            boolean z;
            Object obj;
            Throwable it;
            String out;
            Ref.IntRef added;
            int $i$f$forEach;
            MatchResult m;
            Integer intOrNull;
            int i2;
            String zhText;
            boolean z2;
            boolean z3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Object $this$withContext2 = (CoroutineScope) this.L$0;
                    PluginTranslator.INSTANCE.ensure(this.$ctx);
                    Iterable $this$filterTo$iv$iv = this.$texts;
                    Context context3 = this.$ctx;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        String it2 = (String) element$iv$iv;
                        if (!StringsKt.isBlank(it2) && PluginTranslator.INSTANCE.zh(context3, it2) == null) {
                            destination$iv$iv3.add(element$iv$iv);
                        }
                    }
                    todo = CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv3), 24);
                    if (todo.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    Mutex $this$withLock_u24default$iv3 = PluginTranslator.mutex;
                    Context context4 = this.$ctx;
                    this.L$0 = $this$withContext2;
                    this.L$1 = todo;
                    this.L$2 = $this$withLock_u24default$iv3;
                    this.L$3 = context4;
                    this.label = 1;
                    if ($this$withLock_u24default$iv3.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    context = context4;
                    owner$iv = null;
                    $result3 = $this$withContext2;
                    $this$withContext = null;
                    try {
                        Iterable $this$filterTo$iv$iv2 = todo;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                            if (PluginTranslator.INSTANCE.zh(context, (String) element$iv$iv2) == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        still = (List) destination$iv$iv;
                        if (!still.isEmpty()) {
                            List $this$mapIndexed$iv = still;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                            index$iv$iv = 0;
                            for (Object item$iv$iv : $this$mapIndexed$iv) {
                                int index$iv$iv2 = index$iv$iv + 1;
                                if (index$iv$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                String s = (String) item$iv$iv;
                                destination$iv$iv2.add((index$iv$iv + 1) + "\t" + StringsKt.take(StringsKt.replace$default(StringsKt.replace$default(s, '\n', ' ', false, 4, (Object) null), '\t', ' ', false, 4, (Object) null), 500));
                                $result3 = $result3;
                                index$iv$iv = index$iv$iv2;
                            }
                            String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                            try {
                                Result.Companion companion = Result.Companion;
                                PluginTranslator pluginTranslator = PluginTranslator.INSTANCE;
                                this.L$0 = $this$withLock_u24default$iv;
                                this.L$1 = context;
                                this.L$2 = still;
                                this.L$3 = null;
                                this.label = 2;
                                $result4 = pluginTranslator.ask(context, "你是软件插件简介的翻译。把每行译成简洁自然的简体中文；产品名、模型名、命令、代码保持原样。严格按行输出“编号<TAB>译文”，不要输出其它内容。", strJoinToString$default, 1800, this);
                                if ($result4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                still2 = still;
                                coroutineScope = $this$withContext;
                                context2 = context;
                                owner$iv2 = owner$iv;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                i = 0;
                                try {
                                    owner$iv = owner$iv2;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                    obj = Result.constructor-impl((String) $result4);
                                } catch (Throwable th) {
                                    th = th;
                                    $result4 = $result2;
                                    try {
                                        Result.Companion companion2 = Result.Companion;
                                        owner$iv = owner$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        owner$iv = owner$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        $this$withLock_u24default$iv.unlock(owner$iv);
                                        throw th;
                                    }
                                }
                                it = Result.exceptionOrNull-impl(obj);
                                if (it != null) {
                                    Log.w(PluginTranslator.TAG, "translate: " + it.getMessage());
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                out = (String) obj;
                                if (out != null) {
                                    added = new Ref.IntRef();
                                    Iterable $this$forEach$iv = StringsKt.lines(out);
                                    $i$f$forEach = 0;
                                    for (Object element$iv : $this$forEach$iv) {
                                        String line = (String) element$iv;
                                        int $i$f$forEach2 = $i$f$forEach;
                                        int i3 = i;
                                        m = Regex.find$default(new Regex("^\\s*(\\d+)\\s*[\\t:：.、)]\\s*(.+)$"), line, 0, 2, (Object) null);
                                        if (m == null && (intOrNull = StringsKt.toIntOrNull((String) m.getGroupValues().get(1))) != null) {
                                            i2 = intOrNull.intValue() - 1;
                                            zhText = StringsKt.trim((String) m.getGroupValues().get(2)).toString();
                                            if (i2 >= 0 || i2 >= still2.size()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                continue;
                                            } else {
                                                if (zhText.length() > 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (z3) {
                                                    synchronized (PluginTranslator.cache) {
                                                        PluginTranslator.cache.put(PluginTranslator.INSTANCE.key((String) still2.get(i2)), zhText);
                                                        Unit unit = Unit.INSTANCE;
                                                    }
                                                    added.element++;
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                        $i$f$forEach = $i$f$forEach2;
                                        i = i3;
                                    }
                                    if (added.element > 0) {
                                        PluginTranslator.INSTANCE.persist(context2);
                                        PluginTranslator.INSTANCE.getVersion().setValue(Boxing.boxInt(((Number) PluginTranslator.INSTANCE.getVersion().getValue()).intValue() + 1));
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                still2 = still;
                                $result4 = $result2;
                                coroutineScope = $this$withContext;
                                context2 = context;
                                owner$iv2 = owner$iv;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                i = 0;
                                Result.Companion companion3 = Result.Companion;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                obj = Result.constructor-impl(ResultKt.createFailure(th));
                                it = Result.exceptionOrNull-impl(obj);
                                if (it != null) {
                                    Log.w(PluginTranslator.TAG, "translate: " + it.getMessage());
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                out = (String) obj;
                                if (out != null) {
                                    added = new Ref.IntRef();
                                    Iterable $this$forEach$iv2 = StringsKt.lines(out);
                                    $i$f$forEach = 0;
                                    while (r6.hasNext()) {
                                        String line2 = (String) element$iv;
                                        int $i$f$forEach3 = $i$f$forEach;
                                        int i4 = i;
                                        m = Regex.find$default(new Regex("^\\s*(\\d+)\\s*[\\t:：.、)]\\s*(.+)$"), line2, 0, 2, (Object) null);
                                        if (m == null) {
                                            i2 = intOrNull.intValue() - 1;
                                            zhText = StringsKt.trim((String) m.getGroupValues().get(2)).toString();
                                            if (i2 >= 0) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                if (zhText.length() > 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (z3) {
                                                    synchronized (PluginTranslator.cache) {
                                                        PluginTranslator.cache.put(PluginTranslator.INSTANCE.key((String) still2.get(i2)), zhText);
                                                        Unit unit2 = Unit.INSTANCE;
                                                        added.element++;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                        $i$f$forEach = $i$f$forEach3;
                                        i = i4;
                                    }
                                    if (added.element > 0) {
                                        PluginTranslator.INSTANCE.persist(context2);
                                        PluginTranslator.INSTANCE.getVersion().setValue(Boxing.boxInt(((Number) PluginTranslator.INSTANCE.getVersion().getValue()).intValue() + 1));
                                    }
                                }
                                Unit unit3 = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return Unit.INSTANCE;
                            }
                        }
                        Unit unit4 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw th;
                    }
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    Context context5 = (Context) this.L$3;
                    Mutex $this$withLock_u24default$iv4 = (Mutex) this.L$2;
                    todo = (List) this.L$1;
                    Object $this$withContext3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    context = context5;
                    owner$iv = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    $result3 = $this$withContext3;
                    $this$withContext = null;
                    Iterable $this$filterTo$iv$iv3 = todo;
                    destination$iv$iv = new ArrayList();
                    while (r6.hasNext()) {
                        if (PluginTranslator.INSTANCE.zh(context, (String) element$iv$iv2) == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    still = (List) destination$iv$iv;
                    if (!still.isEmpty()) {
                        List $this$mapIndexed$iv2 = still;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                        index$iv$iv = 0;
                        while (r11.hasNext()) {
                            int index$iv$iv3 = index$iv$iv + 1;
                            if (index$iv$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String s2 = (String) item$iv$iv;
                            destination$iv$iv2.add((index$iv$iv + 1) + "\t" + StringsKt.take(StringsKt.replace$default(StringsKt.replace$default(s2, '\n', ' ', false, 4, (Object) null), '\t', ' ', false, 4, (Object) null), 500));
                            $result3 = $result3;
                            index$iv$iv = index$iv$iv3;
                        }
                        String strJoinToString$default2 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        Result.Companion companion4 = Result.Companion;
                        PluginTranslator pluginTranslator2 = PluginTranslator.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = context;
                        this.L$2 = still;
                        this.L$3 = null;
                        this.label = 2;
                        $result4 = pluginTranslator2.ask(context, "你是软件插件简介的翻译。把每行译成简洁自然的简体中文；产品名、模型名、命令、代码保持原样。严格按行输出“编号<TAB>译文”，不要输出其它内容。", strJoinToString$default2, 1800, this);
                        if ($result4 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        still2 = still;
                        coroutineScope = $this$withContext;
                        context2 = context;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        i = 0;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        obj = Result.constructor-impl((String) $result4);
                        it = Result.exceptionOrNull-impl(obj);
                        if (it != null) {
                            Log.w(PluginTranslator.TAG, "translate: " + it.getMessage());
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        out = (String) obj;
                        if (out != null) {
                            added = new Ref.IntRef();
                            Iterable $this$forEach$iv3 = StringsKt.lines(out);
                            $i$f$forEach = 0;
                            while (r6.hasNext()) {
                                String line3 = (String) element$iv;
                                int $i$f$forEach4 = $i$f$forEach;
                                int i5 = i;
                                m = Regex.find$default(new Regex("^\\s*(\\d+)\\s*[\\t:：.、)]\\s*(.+)$"), line3, 0, 2, (Object) null);
                                if (m == null) {
                                    i2 = intOrNull.intValue() - 1;
                                    zhText = StringsKt.trim((String) m.getGroupValues().get(2)).toString();
                                    if (i2 >= 0) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        if (zhText.length() > 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            synchronized (PluginTranslator.cache) {
                                                PluginTranslator.cache.put(PluginTranslator.INSTANCE.key((String) still2.get(i2)), zhText);
                                                Unit unit5 = Unit.INSTANCE;
                                                added.element++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                $i$f$forEach = $i$f$forEach4;
                                i = i5;
                            }
                            if (added.element > 0) {
                                PluginTranslator.INSTANCE.persist(context2);
                                PluginTranslator.INSTANCE.getVersion().setValue(Boxing.boxInt(((Number) PluginTranslator.INSTANCE.getVersion().getValue()).intValue() + 1));
                            }
                        }
                    }
                    Unit unit6 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return Unit.INSTANCE;
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    $result4 = $result;
                    coroutineScope = null;
                    i = 0;
                    still2 = (List) this.L$2;
                    context2 = (Context) this.L$1;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result4);
                        $result2 = $result4;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        obj = Result.constructor-impl((String) $result4);
                    } catch (Throwable th5) {
                        th = th5;
                        Result.Companion companion5 = Result.Companion;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        it = Result.exceptionOrNull-impl(obj);
                        if (it != null) {
                            Log.w(PluginTranslator.TAG, "translate: " + it.getMessage());
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        out = (String) obj;
                        if (out != null) {
                            added = new Ref.IntRef();
                            Iterable $this$forEach$iv4 = StringsKt.lines(out);
                            $i$f$forEach = 0;
                            while (r6.hasNext()) {
                                String line4 = (String) element$iv;
                                int $i$f$forEach5 = $i$f$forEach;
                                int i6 = i;
                                m = Regex.find$default(new Regex("^\\s*(\\d+)\\s*[\\t:：.、)]\\s*(.+)$"), line4, 0, 2, (Object) null);
                                if (m == null) {
                                    i2 = intOrNull.intValue() - 1;
                                    zhText = StringsKt.trim((String) m.getGroupValues().get(2)).toString();
                                    if (i2 >= 0) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        if (zhText.length() > 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            synchronized (PluginTranslator.cache) {
                                                PluginTranslator.cache.put(PluginTranslator.INSTANCE.key((String) still2.get(i2)), zhText);
                                                Unit unit7 = Unit.INSTANCE;
                                                added.element++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                $i$f$forEach = $i$f$forEach5;
                                i = i6;
                            }
                            if (added.element > 0) {
                                PluginTranslator.INSTANCE.persist(context2);
                                PluginTranslator.INSTANCE.getVersion().setValue(Boxing.boxInt(((Number) PluginTranslator.INSTANCE.getVersion().getValue()).intValue() + 1));
                            }
                        }
                        Unit unit8 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return Unit.INSTANCE;
                    }
                    it = Result.exceptionOrNull-impl(obj);
                    if (it != null) {
                        Log.w(PluginTranslator.TAG, "translate: " + it.getMessage());
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    out = (String) obj;
                    if (out != null) {
                        added = new Ref.IntRef();
                        Iterable $this$forEach$iv5 = StringsKt.lines(out);
                        $i$f$forEach = 0;
                        while (r6.hasNext()) {
                            String line5 = (String) element$iv;
                            int $i$f$forEach6 = $i$f$forEach;
                            int i7 = i;
                            m = Regex.find$default(new Regex("^\\s*(\\d+)\\s*[\\t:：.、)]\\s*(.+)$"), line5, 0, 2, (Object) null);
                            if (m == null) {
                                i2 = intOrNull.intValue() - 1;
                                zhText = StringsKt.trim((String) m.getGroupValues().get(2)).toString();
                                if (i2 >= 0) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    if (zhText.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        synchronized (PluginTranslator.cache) {
                                            PluginTranslator.cache.put(PluginTranslator.INSTANCE.key((String) still2.get(i2)), zhText);
                                            Unit unit9 = Unit.INSTANCE;
                                            added.element++;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            $i$f$forEach = $i$f$forEach6;
                            i = i7;
                        }
                        if (added.element > 0) {
                            PluginTranslator.INSTANCE.persist(context2);
                            PluginTranslator.INSTANCE.getVersion().setValue(Boxing.boxInt(((Number) PluginTranslator.INSTANCE.getVersion().getValue()).intValue() + 1));
                        }
                    }
                    Unit unit10 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object translateDescriptions(Context ctx, List<String> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginTranslator$translateReadme$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PluginTranslator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginTranslator$translateReadme$2", f = "PluginTranslator.kt", i = {0, 0, 0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI}, l = {190, 169}, m = "invokeSuspend", n = {"src", "out", "c", "k", "$this$withLock_u24default$iv", "src", "out", "k", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$0", "L$1", "L$3", "L$4"})
    static final class C00622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $md;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00622(Context context, String str, Continuation<? super C00622> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$md = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00622(this.$ctx, this.$md, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x013e  */
        /* JADX WARN: Code duplicated, block: B:40:0x0168  */
        /* JADX WARN: Code duplicated, block: B:45:0x0178  */
        /* JADX WARN: Code duplicated, block: B:47:0x019a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x019b  */
        /* JADX WARN: Code duplicated, block: B:52:0x01d1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:59:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:66:0x0211  */
        /* JADX WARN: Code duplicated, block: B:75:0x0226  */
        /* JADX WARN: Code duplicated, block: B:77:0x022f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0231  */
        /* JADX WARN: Code duplicated, block: B:80:0x0234 A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0236  */
        /* JADX WARN: Code duplicated, block: B:83:0x023b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0175 -> B:73:0x0223). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01d2 -> B:96:0x01df). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 660
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.plugins.PluginTranslator.C00622.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object translateReadme(Context ctx, String md, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00622(ctx, md, null), continuation);
    }
}
