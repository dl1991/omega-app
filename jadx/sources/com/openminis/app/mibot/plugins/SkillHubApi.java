package com.openminis.app.mibot.plugins;

import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.acra.ACRAConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0002J2\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J \u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mibot/plugins/SkillHubApi;", "", "<init>", "()V", "BASE", "", "TAG", "get", ImagesContract.URL, "timeoutMs", "", "list", "Lcom/openminis/app/mibot/plugins/SkillHubApi$Page;", "page", "sort", "Lcom/openminis/app/mibot/plugins/MarketSort;", "q", "pageSize", "(ILcom/openminis/app/mibot/plugins/MarketSort;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readme", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "(Lcom/openminis/app/mibot/plugins/MarketPlugin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headSha", "rawFile", "path", "(Lcom/openminis/app/mibot/plugins/MarketPlugin;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Page", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillHubApi {
    public static final int $stable = 0;
    private static final String BASE = "https://api.skillhub.cn/api/v1/plugins";
    public static final SkillHubApi INSTANCE = new SkillHubApi();
    private static final String TAG = "MibotPlugins";

    private SkillHubApi() {
    }

    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/plugins/SkillHubApi$Page;", "", "items", "", "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "total", "", "<init>", "(Ljava/util/List;I)V", "getItems", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Page {
        public static final int $stable = 8;
        private final List<MarketPlugin> items;
        private final int total;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Page copy$default(Page page, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = page.items;
            }
            if ((i2 & 2) != 0) {
                i = page.total;
            }
            return page.copy(list, i);
        }

        public final List<MarketPlugin> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        public final Page copy(List<MarketPlugin> items, int total) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Page(items, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return Intrinsics.areEqual(this.items, page.items) && this.total == page.total;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            return "Page(items=" + this.items + ", total=" + this.total + ")";
        }

        public Page(List<MarketPlugin> items, int total) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.total = total;
        }

        public final List<MarketPlugin> getItems() {
            return this.items;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    static /* synthetic */ String get$default(SkillHubApi skillHubApi, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD;
        }
        return skillHubApi.get(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String get(String url, int timeoutMs) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
        c.setConnectTimeout(timeoutMs);
        c.setReadTimeout(timeoutMs);
        boolean z = true;
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty(HttpHeaders.ACCEPT, "application/json, text/markdown, */*");
        c.setRequestProperty(HttpHeaders.USER_AGENT, "OmegaBot-Android");
        try {
            int code = c.getResponseCode();
            if (200 > code || code >= 300) {
                z = false;
            }
            if (!z) {
                throw new IOException("HTTP " + code);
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

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.SkillHubApi$list$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/plugins/SkillHubApi$Page;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.SkillHubApi$list$2", f = "PluginMarket.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Page>, Object> {
        final /* synthetic */ int $page;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $q;
        final /* synthetic */ MarketSort $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16302(int i, int i2, MarketSort marketSort, String str, Continuation<? super C16302> continuation) {
            super(2, continuation);
            this.$page = i;
            this.$pageSize = i2;
            this.$sort = marketSort;
            this.$q = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16302(this.$page, this.$pageSize, this.$sort, this.$q, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Page> continuation) {
            return ((C16302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = new StringBuilder("https://api.skillhub.cn/api/v1/plugins?page=" + this.$page + "&page_size=" + this.$pageSize + "&sort=" + this.$sort.getApi() + "&scope=verified");
                    String str = this.$q;
                    if (!(str == null || StringsKt.isBlank(str))) {
                        sb.append("&q=").append(URLEncoder.encode(StringsKt.trim((CharSequence) this.$q).toString(), ACRAConstants.UTF8));
                    }
                    SkillHubApi skillHubApi = SkillHubApi.INSTANCE;
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    JSONObject j = new JSONObject(SkillHubApi.get$default(skillHubApi, string, 0, 2, null));
                    JSONArray arr = j.optJSONArray("items");
                    if (arr == null) {
                        arr = new JSONArray();
                    }
                    Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, arr.length());
                    Collection destination$iv$iv = new ArrayList();
                    Iterator<Integer> it = $this$forEach$iv$iv$iv.iterator();
                    while (it.hasNext()) {
                        int it2 = ((IntIterator) it).nextInt();
                        JSONObject p0 = arr.optJSONObject(it2);
                        MarketPlugin marketPluginFrom = p0 != null ? MarketPlugin.INSTANCE.from(p0) : null;
                        if (marketPluginFrom != null) {
                            destination$iv$iv.add(marketPluginFrom);
                        }
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        MarketPlugin it3 = (MarketPlugin) element$iv$iv;
                        if (!StringsKt.isBlank(it3.getFullName())) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    return new Page((List) destination$iv$iv2, j.optInt("total"));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object list$default(SkillHubApi skillHubApi, int i, MarketSort marketSort, String str, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 48;
        }
        return skillHubApi.list(i, marketSort, str, i2, continuation);
    }

    public final Object list(int page, MarketSort sort, String q, int pageSize, Continuation<? super Page> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16302(page, pageSize, sort, q, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.SkillHubApi$readme$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.SkillHubApi$readme$2", f = "PluginMarket.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ MarketPlugin $p;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16322(MarketPlugin marketPlugin, Continuation<? super C16322> continuation) {
            super(2, continuation);
            this.$p = marketPlugin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16322 c16322 = new C16322(this.$p, continuation);
            c16322.L$0 = obj;
            return c16322;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C16322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MarketPlugin marketPlugin = this.$p;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SkillHubApi skillHubApi = SkillHubApi.INSTANCE;
                        String lowerCase = marketPlugin.getOwner().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = marketPlugin.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        objM13175constructorimpl = Result.m13175constructorimpl(skillHubApi.get("https://api.skillhub.cn/api/v1/plugins/" + lowerCase + "/" + lowerCase2 + "/readme", 20000));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    MarketPlugin marketPlugin2 = this.$p;
                    if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(SkillHubApi.INSTANCE.get("https://raw.githubusercontent.com/" + marketPlugin2.getOwner() + "/" + marketPlugin2.getName() + "/" + marketPlugin2.getDefaultBranch() + "/README.md", 20000));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                        break;
                    }
                    return Result.m13178exceptionOrNullimpl(objM13175constructorimpl) == null ? objM13175constructorimpl : "";
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object readme(MarketPlugin p, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16322(p, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.SkillHubApi$headSha$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.SkillHubApi$headSha$2", f = "PluginMarket.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ MarketPlugin $p;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MarketPlugin marketPlugin, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = marketPlugin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$p, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x008a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            String it;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MarketPlugin marketPlugin = this.$p;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SkillHubApi skillHubApi = SkillHubApi.INSTANCE;
                        String lowerCase = marketPlugin.getOwner().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = marketPlugin.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        JSONObject jSONObjectOptJSONObject = new JSONObject(SkillHubApi.get$default(skillHubApi, "https://api.skillhub.cn/api/v1/plugins/" + lowerCase + "/" + lowerCase2 + "/install-plan", 0, 2, null)).optJSONObject("plugin");
                        if (jSONObjectOptJSONObject == null || (it = jSONObjectOptJSONObject.optString("headSha")) == null) {
                            it = null;
                        } else {
                            if (!(it.length() >= 7)) {
                                it = null;
                            }
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(it);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it2 != null) {
                        Log.w(SkillHubApi.TAG, "install-plan: " + it2.getMessage());
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        return null;
                    }
                    return objM13175constructorimpl;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object headSha(MarketPlugin p, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(p, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.SkillHubApi$rawFile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.SkillHubApi$rawFile$2", f = "PluginMarket.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ MarketPlugin $p;
        final /* synthetic */ String $path;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16312(MarketPlugin marketPlugin, String str, Continuation<? super C16312> continuation) {
            super(2, continuation);
            this.$p = marketPlugin;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16312 c16312 = new C16312(this.$p, this.$path, continuation);
            c16312.L$0 = obj;
            return c16312;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C16312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            String r;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List urls = CollectionsKt.listOf((Object[]) new String[]{"https://raw.githubusercontent.com/" + this.$p.getOwner() + "/" + this.$p.getName() + "/" + this.$p.getDefaultBranch() + "/" + this.$path, "https://ghfast.top/https://raw.githubusercontent.com/" + this.$p.getOwner() + "/" + this.$p.getName() + "/" + this.$p.getDefaultBranch() + "/" + this.$path});
                    Iterator it = urls.iterator();
                    do {
                        if (!it.hasNext()) {
                            return null;
                        }
                        String u = (String) it.next();
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(SkillHubApi.INSTANCE.get(u, 10000));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        r = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                        break;
                    } while (r == null);
                    return r;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object rawFile(MarketPlugin p, String path, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16312(p, path, null), continuation);
    }
}
