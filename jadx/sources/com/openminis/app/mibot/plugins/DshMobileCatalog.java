package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0016\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshMobileCatalog;", "", "<init>", "()V", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "loading", "", "contains", "fullName", "ensure", "", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "text", "get", "u", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshMobileCatalog {
    private static volatile boolean loading;
    public static final DshMobileCatalog INSTANCE = new DshMobileCatalog();
    private static final MutableStateFlow<Set<String>> state = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    public static final int $stable = 8;

    private DshMobileCatalog() {
    }

    public final StateFlow<Set<String>> getEntries() {
        return state;
    }

    public final boolean contains(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Set<String> value = state.getValue();
        String lowerCase = fullName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return value.contains(lowerCase);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshMobileCatalog$ensure$2, reason: invalid class name */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshMobileCatalog$ensure$2", f = "DshHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:53:0x00f4 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:12:0x0037, B:14:0x004c, B:20:0x0062, B:23:0x006b, B:24:0x0087, B:26:0x008d, B:32:0x00ad, B:35:0x00b4, B:37:0x00b8, B:53:0x00f4, B:58:0x0100, B:63:0x010b, B:49:0x00e6, B:31:0x00a3, B:28:0x0094, B:46:0x00d9), top: B:71:0x0037, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:56:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:58:0x0100 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:12:0x0037, B:14:0x004c, B:20:0x0062, B:23:0x006b, B:24:0x0087, B:26:0x008d, B:32:0x00ad, B:35:0x00b4, B:37:0x00b8, B:53:0x00f4, B:58:0x0100, B:63:0x010b, B:49:0x00e6, B:31:0x00a3, B:28:0x0094, B:46:0x00d9), top: B:71:0x0037, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0105  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String it;
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!((Collection) DshMobileCatalog.state.getValue()).isEmpty() || DshMobileCatalog.loading) {
                        return Unit.INSTANCE;
                    }
                    DshMobileCatalog dshMobileCatalog = DshMobileCatalog.INSTANCE;
                    DshMobileCatalog.loading = true;
                    try {
                        File f = new File(PluginStore.INSTANCE.storeDir(this.$ctx), "mobile-catalog.json");
                        boolean fresh = f.exists() && System.currentTimeMillis() - f.lastModified() < 86400000;
                        String text$default = null;
                        String text$default2 = fresh ? FilesKt.readText$default(f, null, 1, null) : null;
                        if (text$default2 == null) {
                            Iterator it2 = CollectionsKt.listOf((Object[]) new String[]{"https://registry.npmmirror.com/dsh-mobile-plugin-catalog/latest/files/plugins.json", "https://cdn.jsdelivr.net/npm/dsh-mobile-plugin-catalog/plugins.json", "https://unpkg.com/dsh-mobile-plugin-catalog/plugins.json"}).iterator();
                            do {
                                if (it2.hasNext()) {
                                    String u = (String) it2.next();
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(DshMobileCatalog.INSTANCE.get(u));
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = null;
                                    }
                                    it = (String) objM13175constructorimpl;
                                    if (it == null || !StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) it).toString(), "{", false, 2, (Object) null)) {
                                        it = null;
                                    }
                                } else {
                                    it = null;
                                }
                                if (it != null) {
                                    String it3 = it;
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        FilesKt.writeText$default(f, it3, null, 2, null);
                                        Result.m13175constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th2) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                    }
                                } else {
                                    it = null;
                                }
                                if (it == null) {
                                    if (f.exists()) {
                                        f = null;
                                    }
                                    if (f != null) {
                                        text$default = FilesKt.readText$default(f, null, 1, null);
                                    }
                                } else {
                                    text$default = it;
                                }
                                break;
                            } while (it == null);
                            if (it != null) {
                                String it4 = it;
                                Result.Companion companion5 = Result.INSTANCE;
                                FilesKt.writeText$default(f, it4, null, 2, null);
                                Result.m13175constructorimpl(Unit.INSTANCE);
                            } else {
                                it = null;
                            }
                            if (it == null) {
                                if (f.exists()) {
                                    f = null;
                                }
                                if (f != null) {
                                    text$default = FilesKt.readText$default(f, null, 1, null);
                                }
                            } else {
                                text$default = it;
                            }
                        } else {
                            text$default = text$default2;
                        }
                        String text = text$default;
                        if (text != null) {
                            DshMobileCatalog.state.setValue(DshMobileCatalog.INSTANCE.parse(text));
                            break;
                        }
                        DshMobileCatalog dshMobileCatalog2 = DshMobileCatalog.INSTANCE;
                        DshMobileCatalog.loading = false;
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        DshMobileCatalog dshMobileCatalog3 = DshMobileCatalog.INSTANCE;
                        DshMobileCatalog.loading = false;
                        throw th3;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object ensure(Context ctx, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00c2 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0007, B:5:0x001b, B:6:0x0020, B:7:0x003b, B:9:0x0041, B:37:0x0147, B:12:0x0064, B:15:0x0089, B:17:0x0096, B:18:0x00c2, B:19:0x0101, B:21:0x0109, B:26:0x0123, B:28:0x012a, B:39:0x015b), top: B:48:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0109 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0007, B:5:0x001b, B:6:0x0020, B:7:0x003b, B:9:0x0041, B:37:0x0147, B:12:0x0064, B:15:0x0089, B:17:0x0096, B:18:0x00c2, B:19:0x0101, B:21:0x0109, B:26:0x0123, B:28:0x012a, B:39:0x015b), top: B:48:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x011d  */
    /* JADX WARN: Code duplicated, block: B:24:0x011f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0123 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0007, B:5:0x001b, B:6:0x0020, B:7:0x003b, B:9:0x0041, B:37:0x0147, B:12:0x0064, B:15:0x0089, B:17:0x0096, B:18:0x00c2, B:19:0x0101, B:21:0x0109, B:26:0x0123, B:28:0x012a, B:39:0x015b), top: B:48:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0128  */
    /* JADX WARN: Code duplicated, block: B:31:0x013c  */
    /* JADX WARN: Code duplicated, block: B:32:0x013e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0142  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133 A[EDGE_INSN: B:53:0x0133->B:29:0x0133 BREAK  A[LOOP:1: B:19:0x0101->B:28:0x012a], SYNTHETIC] */
    public final Set<String> parse(String text) {
        Object objM13175constructorimpl;
        DshMobileCatalog $this$parse_u24lambda_u243;
        int i;
        JSONArray a;
        Iterable $this$mapNotNull$iv;
        boolean z;
        String lowerCase;
        String it;
        CharSequence $this$count$iv;
        int i2;
        int count$iv;
        String str;
        boolean z2;
        char element$iv;
        char c;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            DshMobileCatalog $this$parse_u24lambda_u244 = this;
            int i3 = 0;
            JSONArray a2 = new JSONObject(text).optJSONArray("plugins");
            if (a2 == null) {
                a2 = new JSONArray();
            }
            Iterable $this$mapNotNull$iv2 = RangesKt.until(0, a2.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it2 = $this$mapNotNull$iv2.iterator();
            while (it2.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it2).nextInt();
                JSONObject o = a2.optJSONObject(element$iv$iv$iv);
                String str2 = null;
                if (o == null) {
                    $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                    i = i3;
                    a = a2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    z = false;
                } else {
                    $this$parse_u24lambda_u243 = $this$parse_u24lambda_u244;
                    String owner = o.optString("owner");
                    i = i3;
                    String name = o.optString(HintConstants.AUTOFILL_HINT_NAME);
                    Intrinsics.checkNotNull(owner);
                    a = a2;
                    if (StringsKt.isBlank(owner)) {
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        String strOptString = o.optString(ImagesContract.URL);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        z = false;
                        lowerCase = StringsKt.trim(StringsKt.removePrefix(strOptString, (CharSequence) "https://github.com/"), IOUtils.DIR_SEPARATOR_UNIX).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        it = lowerCase;
                        $this$count$iv = it;
                        i2 = 0;
                        count$iv = 0;
                        while (true) {
                            str = lowerCase;
                            if (i2 < $this$count$iv.length()) {
                                break;
                                break;
                            }
                            CharSequence $this$count$iv2 = $this$count$iv;
                            element$iv = $this$count$iv2.charAt(i2);
                            String it3 = it;
                            if (element$iv == '/') {
                                c = 1;
                            } else {
                                c = 0;
                            }
                            if (c != 0) {
                                count$iv++;
                            }
                            i2++;
                            it = it3;
                            lowerCase = str;
                            $this$count$iv = $this$count$iv2;
                        }
                        if (count$iv == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            str2 = str;
                        }
                    } else {
                        Intrinsics.checkNotNull(name);
                        if (StringsKt.isBlank(name)) {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            String strOptString2 = o.optString(ImagesContract.URL);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            z = false;
                            lowerCase = StringsKt.trim(StringsKt.removePrefix(strOptString2, (CharSequence) "https://github.com/"), IOUtils.DIR_SEPARATOR_UNIX).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            it = lowerCase;
                            $this$count$iv = it;
                            i2 = 0;
                            count$iv = 0;
                            while (true) {
                                str = lowerCase;
                                if (i2 < $this$count$iv.length()) {
                                    break;
                                }
                                CharSequence $this$count$iv3 = $this$count$iv;
                                element$iv = $this$count$iv3.charAt(i2);
                                String it4 = it;
                                if (element$iv == '/') {
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                                if (c != 0) {
                                    count$iv++;
                                }
                                i2++;
                                it = it4;
                                lowerCase = str;
                                $this$count$iv = $this$count$iv3;
                            }
                            if (count$iv == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                str2 = str;
                            }
                        } else {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            String lowerCase2 = (owner + "/" + name).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            str2 = lowerCase2;
                            z = false;
                        }
                    }
                }
                if (str2 != null) {
                    destination$iv$iv.add(str2);
                }
                $this$parse_u24lambda_u244 = $this$parse_u24lambda_u243;
                i3 = i;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                a2 = a;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.toSet((List) destination$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Set setEmptySet = SetsKt.emptySet();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = setEmptySet;
        }
        return (Set) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String get(String u) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(u).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
        c.setConnectTimeout(8000);
        c.setReadTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
        boolean z = true;
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty(HttpHeaders.USER_AGENT, "OmegaBot-Android");
        try {
            int responseCode = c.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                z = false;
            }
            if (!z) {
                throw new IOException("HTTP " + c.getResponseCode());
            }
            InputStream inputStream = c.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                c.disconnect();
                return text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            c.disconnect();
            throw th3;
        }
    }
}
