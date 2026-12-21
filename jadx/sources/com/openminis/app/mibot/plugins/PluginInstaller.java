package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.omegabot.core.OmegaPlugins;
import com.openminis.app.mibot.feed.Feed;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J4\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\n \u001d*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u001fJ4\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001a0$H\u0002J\u0018\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006)"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginInstaller;", "", "<init>", "()V", "TAG", "", "MAX_BYTES", "", "_downloads", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/plugins/PluginInstaller$Dl;", "downloads", "Lkotlinx/coroutines/flow/StateFlow;", "getDownloads", "()Lkotlinx/coroutines/flow/StateFlow;", "zipUrls", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "ref", "install", "ctx", "Landroid/content/Context;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Landroid/content/Context;Lcom/openminis/app/mibot/plugins/MarketPlugin;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "host", "kotlin.jvm.PlatformType", "u", "(Ljava/lang/String;)Ljava/lang/String;", "download", "out", "Ljava/io/File;", "onBytes", "Lkotlin/Function2;", "unzipStripTop", ArchiveStreamFactory.ZIP, "dest", "Dl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginInstaller {
    private static final long MAX_BYTES = 125829120;
    private static final String TAG = "MibotPlugins";
    public static final PluginInstaller INSTANCE = new PluginInstaller();
    private static final MutableStateFlow<Map<String, Dl>> _downloads = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    public static final int $stable = 8;

    private PluginInstaller() {
    }

    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginInstaller$Dl;", "", "bytes", "", "total", "<init>", "(JJ)V", "getBytes", "()J", "getTotal", "fraction", "", "getFraction", "()Ljava/lang/Float;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dl {
        public static final int $stable = 0;
        private final long bytes;
        private final long total;

        public static /* synthetic */ Dl copy$default(Dl dl, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dl.bytes;
            }
            if ((i & 2) != 0) {
                j2 = dl.total;
            }
            return dl.copy(j, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTotal() {
            return this.total;
        }

        public final Dl copy(long bytes, long total) {
            return new Dl(bytes, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dl)) {
                return false;
            }
            Dl dl = (Dl) other;
            return this.bytes == dl.bytes && this.total == dl.total;
        }

        public int hashCode() {
            return (Long.hashCode(this.bytes) * 31) + Long.hashCode(this.total);
        }

        public String toString() {
            return "Dl(bytes=" + this.bytes + ", total=" + this.total + ")";
        }

        public Dl(long bytes, long total) {
            this.bytes = bytes;
            this.total = total;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final long getTotal() {
            return this.total;
        }

        public final Float getFraction() {
            if (this.total > 0) {
                return Float.valueOf(RangesKt.coerceIn(this.bytes / this.total, 0.0f, 1.0f));
            }
            return null;
        }
    }

    public final StateFlow<Map<String, Dl>> getDownloads() {
        return _downloads;
    }

    public final List<String> zipUrls(MarketPlugin p, String ref) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(ref, "ref");
        String gh = "https://github.com/" + p.getOwner() + "/" + p.getName() + "/archive/" + ref + ".zip";
        return CollectionsKt.listOf((Object[]) new String[]{"https://codeload.github.com/" + p.getOwner() + "/" + p.getName() + "/zip/" + ref, "https://ghfast.top/" + gh, "https://gh-proxy.com/" + gh, gh});
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginInstaller$install$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginInstaller$install$2", f = "PluginMarket.kt", i = {0}, l = {423}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MarketPlugin $p;
        final /* synthetic */ Function1<String, Unit> $progress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(MarketPlugin marketPlugin, Context context, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = marketPlugin;
            this.$ctx = context;
            this.$progress = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$p, this.$ctx, this.$progress, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x03e7  */
        /* JADX WARN: Code duplicated, block: B:104:0x03f0  */
        /* JADX WARN: Code duplicated, block: B:106:0x03ff A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:108:0x0401  */
        /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x016a  */
        /* JADX WARN: Code duplicated, block: B:46:0x017e  */
        /* JADX WARN: Code duplicated, block: B:53:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:55:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:58:0x021a  */
        /* JADX WARN: Code duplicated, block: B:65:0x024e  */
        /* JADX WARN: Code duplicated, block: B:73:0x02b1  */
        /* JADX WARN: Code duplicated, block: B:76:0x02e3 A[LOOP:2: B:74:0x02dd->B:76:0x02e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:79:0x0311  */
        /* JADX WARN: Code duplicated, block: B:80:0x0318  */
        /* JADX WARN: Code duplicated, block: B:83:0x035a  */
        /* JADX WARN: Code duplicated, block: B:90:0x0385  */
        /* JADX WARN: Code duplicated, block: B:93:0x0391  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            CoroutineScope $this$withContext;
            Object $result2;
            File dest;
            File staging;
            Object objM13175constructorimpl;
            Throwable it;
            File sb;
            InstalledPlugin prev;
            Map destination$iv$iv;
            int $i$f$associateTo;
            Map map;
            Conversion conversion;
            InstalledPlugin inst;
            Function1<String, Unit> function1;
            Context context;
            MarketPlugin marketPlugin;
            Object objM13175constructorimpl2;
            List listEmptyList;
            final List skills;
            Object objM13175constructorimpl3;
            Boolean boolBoxBoolean;
            Map<String, Boolean> perms;
            Object objM13175constructorimpl4;
            Throwable it2;
            Object r;
            String message;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = 1;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    $this$withContext = (CoroutineScope) this.L$0;
                    this.L$0 = $this$withContext;
                    this.label = 1;
                    Object objHeadSha = SkillHubApi.INSTANCE.headSha(this.$p, this);
                    if (objHeadSha == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objHeadSha;
                    break;
                    break;
                case 1:
                    $result2 = obj;
                    CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    $this$withContext = $this$withContext2;
                    $result = $result2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String defaultBranch = (String) $result2;
            if (defaultBranch == null) {
                defaultBranch = this.$p.getDefaultBranch();
            }
            String ref = defaultBranch;
            File tmp = new File(this.$ctx.getCacheDir(), "plugin-" + this.$p.getId() + ".zip");
            String lastErr = "";
            boolean ok = false;
            for (String u : CollectionsKt.plus((Collection) PluginInstaller.INSTANCE.zipUrls(this.$p, ref), (Iterable) (!Intrinsics.areEqual(ref, this.$p.getDefaultBranch()) ? PluginInstaller.INSTANCE.zipUrls(this.$p, this.$p.getDefaultBranch()) : CollectionsKt.emptyList()))) {
                int attempt = 1;
                String lastErr2 = lastErr;
                while (true) {
                    if (attempt < 3) {
                        this.$progress.invoke("下载中（" + PluginInstaller.INSTANCE.host(u) + (attempt > i ? " · 重试" : "") + "）");
                        final MarketPlugin marketPlugin2 = this.$p;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            PluginInstaller.INSTANCE.download(u, tmp, new Function2() { // from class: com.openminis.app.mibot.plugins.PluginInstaller$install$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return PluginInstaller.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(marketPlugin2, ((Long) obj2).longValue(), ((Long) obj3).longValue());
                                }
                            });
                            r = Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            r = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        PluginInstaller._downloads.setValue(MapsKt.minus((Map<? extends String, ? extends V>) PluginInstaller._downloads.getValue(), this.$p.getFullName()));
                        if (Result.m13182isSuccessimpl(r)) {
                            ok = true;
                            lastErr = lastErr2;
                            if (!ok) {
                                return "下载失败（已尝试 GitHub 与镜像）：" + lastErr;
                            }
                            this.$progress.invoke("解压中");
                            dest = new File(PluginStore.INSTANCE.storeDir(this.$ctx), this.$p.getId());
                            staging = new File(PluginStore.INSTANCE.storeDir(this.$ctx), this.$p.getId() + ".staging");
                            FilesKt.deleteRecursively(staging);
                            staging.mkdirs();
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxLong(PluginInstaller.INSTANCE.unzipStripTop(tmp, staging)));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it == null) {
                                FilesKt.deleteRecursively(staging);
                                tmp.delete();
                                return "解压失败：" + it.getMessage();
                            }
                            long jLongValue = ((Number) objM13175constructorimpl).longValue();
                            tmp.delete();
                            FilesKt.deleteRecursively(dest);
                            if (!staging.renameTo(dest)) {
                                FilesKt.copyRecursively$default(staging, dest, true, null, 4, null);
                                FilesKt.deleteRecursively(staging);
                            }
                            sb = PluginStore.INSTANCE.sandboxDir(this.$ctx, this.$p.getId());
                            if (sb != null) {
                                this.$progress.invoke("同步到沙箱");
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    FilesKt.deleteRecursively(sb);
                                    objM13175constructorimpl4 = Result.m13175constructorimpl(Boxing.boxBoolean(FilesKt.copyRecursively$default(dest, sb, true, null, 4, null)));
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                }
                                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                                if (it2 != null) {
                                    Log.w(PluginInstaller.TAG, "sandbox copy: " + it2.getMessage());
                                }
                                Result.m13174boximpl(objM13175constructorimpl4);
                            }
                            prev = PluginStore.INSTANCE.get(this.$ctx, this.$p.getFullName());
                            PluginStore pluginStore = PluginStore.INSTANCE;
                            Context context2 = this.$ctx;
                            String fullName = this.$p.getFullName();
                            String id = this.$p.getId();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long pushedAt = this.$p.getPushedAt();
                            String absolutePath = dest.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            if (prev != null || (perms = prev.getPerms()) == null) {
                                Iterable $this$associate$iv = PluginPerms.INSTANCE.getAll();
                                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                                destination$iv$iv = new LinkedHashMap(capacity$iv);
                                $i$f$associateTo = 0;
                                for (Object element$iv$iv : $this$associate$iv) {
                                    Pair pair = TuplesKt.to(((Pair) element$iv$iv).getFirst(), Boxing.boxBoolean(false));
                                    destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                                    $i$f$associateTo = $i$f$associateTo;
                                }
                                map = destination$iv$iv;
                            } else {
                                map = perms;
                            }
                            if (prev != null) {
                                conversion = prev.getConversion();
                            } else {
                                conversion = null;
                            }
                            pluginStore.put(context2, new InstalledPlugin(fullName, id, jCurrentTimeMillis, pushedAt, ref, absolutePath, jLongValue, null, map, conversion, null, null, null, 7296, null));
                            Feed.m9852pluginEventBWLJW6A$default(Feed.INSTANCE, this.$ctx, this.$p.getFullName(), "installed", null, 8, null);
                            inst = PluginStore.INSTANCE.get(this.$ctx, this.$p.getFullName());
                            if (inst != null) {
                                return null;
                            }
                            function1 = this.$progress;
                            context = this.$ctx;
                            marketPlugin = this.$p;
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(OmegaPlugins.INSTANCE.importSkills(context, inst, dest));
                            } catch (Throwable th4) {
                                Result.Companion companion8 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            }
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = listEmptyList;
                            }
                            skills = (List) objM13175constructorimpl2;
                            if (!skills.isEmpty()) {
                                function1.invoke("已导入 " + skills.size() + " 个技能");
                                PluginStore.INSTANCE.update(context, marketPlugin.getFullName(), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginInstaller$install$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return PluginInstaller.AnonymousClass2.invokeSuspend$lambda$11$lambda$9(skills, (InstalledPlugin) obj2);
                                    }
                                });
                            }
                            try {
                                Result.Companion companion9 = Result.INSTANCE;
                                objM13175constructorimpl3 = Result.m13175constructorimpl(Boxing.boxBoolean(DshHostManager.INSTANCE.isDshPlugin(inst)));
                            } catch (Throwable th5) {
                                Result.Companion companion10 = Result.INSTANCE;
                                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
                            }
                            boolBoxBoolean = Boxing.boxBoolean(false);
                            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                                objM13175constructorimpl3 = boolBoxBoolean;
                            }
                            if (((Boolean) objM13175constructorimpl3).booleanValue()) {
                                return null;
                            }
                            DshHostManager.launchStart$default(DshHostManager.INSTANCE, context, marketPlugin.getFullName(), false, 4, null);
                            return null;
                        }
                        Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(r);
                        if (thM13178exceptionOrNullimpl == null || (message = thM13178exceptionOrNullimpl.getMessage()) == null) {
                            message = "unknown";
                        }
                        lastErr2 = message;
                        Log.w(PluginInstaller.TAG, "download " + u + ": " + lastErr2);
                        attempt++;
                        i = 1;
                    } else {
                        lastErr = lastErr2;
                        i = 1;
                    }
                }
            }
            if (!ok) {
                return "下载失败（已尝试 GitHub 与镜像）：" + lastErr;
            }
            this.$progress.invoke("解压中");
            dest = new File(PluginStore.INSTANCE.storeDir(this.$ctx), this.$p.getId());
            staging = new File(PluginStore.INSTANCE.storeDir(this.$ctx), this.$p.getId() + ".staging");
            FilesKt.deleteRecursively(staging);
            staging.mkdirs();
            Result.Companion companion11 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxLong(PluginInstaller.INSTANCE.unzipStripTop(tmp, staging)));
            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it == null) {
                FilesKt.deleteRecursively(staging);
                tmp.delete();
                return "解压失败：" + it.getMessage();
            }
            long jLongValue2 = ((Number) objM13175constructorimpl).longValue();
            tmp.delete();
            FilesKt.deleteRecursively(dest);
            if (!staging.renameTo(dest)) {
                FilesKt.copyRecursively$default(staging, dest, true, null, 4, null);
                FilesKt.deleteRecursively(staging);
            }
            sb = PluginStore.INSTANCE.sandboxDir(this.$ctx, this.$p.getId());
            if (sb != null) {
                this.$progress.invoke("同步到沙箱");
                Result.Companion companion12 = Result.INSTANCE;
                FilesKt.deleteRecursively(sb);
                objM13175constructorimpl4 = Result.m13175constructorimpl(Boxing.boxBoolean(FilesKt.copyRecursively$default(dest, sb, true, null, 4, null)));
                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                if (it2 != null) {
                    Log.w(PluginInstaller.TAG, "sandbox copy: " + it2.getMessage());
                }
                Result.m13174boximpl(objM13175constructorimpl4);
            }
            prev = PluginStore.INSTANCE.get(this.$ctx, this.$p.getFullName());
            PluginStore pluginStore2 = PluginStore.INSTANCE;
            Context context3 = this.$ctx;
            String fullName2 = this.$p.getFullName();
            String id2 = this.$p.getId();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long pushedAt2 = this.$p.getPushedAt();
            String absolutePath2 = dest.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            if (prev != null) {
                Iterable $this$associate$iv2 = PluginPerms.INSTANCE.getAll();
                int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv2);
                $i$f$associateTo = 0;
                while (r17.hasNext()) {
                    Pair pair2 = TuplesKt.to(((Pair) element$iv$iv).getFirst(), Boxing.boxBoolean(false));
                    destination$iv$iv.put(pair2.getFirst(), pair2.getSecond());
                    $i$f$associateTo = $i$f$associateTo;
                }
                map = destination$iv$iv;
            } else {
                Iterable $this$associate$iv3 = PluginPerms.INSTANCE.getAll();
                int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv3, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv3);
                $i$f$associateTo = 0;
                while (r17.hasNext()) {
                    Pair pair3 = TuplesKt.to(((Pair) element$iv$iv).getFirst(), Boxing.boxBoolean(false));
                    destination$iv$iv.put(pair3.getFirst(), pair3.getSecond());
                    $i$f$associateTo = $i$f$associateTo;
                }
                map = destination$iv$iv;
            }
            if (prev != null) {
                conversion = prev.getConversion();
            } else {
                conversion = null;
            }
            pluginStore2.put(context3, new InstalledPlugin(fullName2, id2, jCurrentTimeMillis2, pushedAt2, ref, absolutePath2, jLongValue2, null, map, conversion, null, null, null, 7296, null));
            Feed.m9852pluginEventBWLJW6A$default(Feed.INSTANCE, this.$ctx, this.$p.getFullName(), "installed", null, 8, null);
            inst = PluginStore.INSTANCE.get(this.$ctx, this.$p.getFullName());
            if (inst != null) {
                return null;
            }
            function1 = this.$progress;
            context = this.$ctx;
            marketPlugin = this.$p;
            Result.Companion companion13 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(OmegaPlugins.INSTANCE.importSkills(context, inst, dest));
            listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = listEmptyList;
            }
            skills = (List) objM13175constructorimpl2;
            if (!skills.isEmpty()) {
                function1.invoke("已导入 " + skills.size() + " 个技能");
                PluginStore.INSTANCE.update(context, marketPlugin.getFullName(), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginInstaller$install$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PluginInstaller.AnonymousClass2.invokeSuspend$lambda$11$lambda$9(skills, (InstalledPlugin) obj2);
                    }
                });
            }
            Result.Companion companion14 = Result.INSTANCE;
            objM13175constructorimpl3 = Result.m13175constructorimpl(Boxing.boxBoolean(DshHostManager.INSTANCE.isDshPlugin(inst)));
            boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                objM13175constructorimpl3 = boolBoxBoolean;
            }
            if (((Boolean) objM13175constructorimpl3).booleanValue()) {
                return null;
            }
            DshHostManager.launchStart$default(DshHostManager.INSTANCE, context, marketPlugin.getFullName(), false, 4, null);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(MarketPlugin $p, long b, long t) {
            PluginInstaller._downloads.setValue(MapsKt.plus((Map) PluginInstaller._downloads.getValue(), TuplesKt.to($p.getFullName(), new Dl(b, t))));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InstalledPlugin invokeSuspend$lambda$11$lambda$9(List $skills, InstalledPlugin it) {
            return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : null, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : "已导入技能：" + CollectionsKt.joinToString$default($skills, null, null, null, 0, null, null, 63, null), (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
        }
    }

    public final Object install(Context ctx, MarketPlugin p, Function1<? super String, Unit> function1, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(p, ctx, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String host(String u) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginInstaller pluginInstaller = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URL(u).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = u;
        }
        return (String) objM13175constructorimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void download$default(PluginInstaller pluginInstaller, String str, File file, Function2 function2, int i, Object obj) throws Throwable {
        if ((i & 4) != 0) {
            function2 = new Function2() { // from class: com.openminis.app.mibot.plugins.PluginInstaller$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PluginInstaller.download$lambda$1(((Long) obj2).longValue(), ((Long) obj3).longValue());
                }
            };
        }
        pluginInstaller.download(str, file, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$1(long j, long j2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void download(String u, File out, Function2<? super Long, ? super Long, Unit> onBytes) throws Throwable {
        Throwable th;
        Throwable th2;
        URLConnection uRLConnectionOpenConnection = new URL(u).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
        c.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
        c.setReadTimeout(60000);
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty(HttpHeaders.USER_AGENT, "OmegaBot-Android");
        try {
            int code = c.getResponseCode();
            try {
                if (!(200 <= code && code < 300)) {
                    throw new IOException("HTTP " + code);
                }
                long total = 0;
                long len = c.getContentLengthLong();
                long lastTick = 0;
                onBytes.invoke(0L, Long.valueOf(len));
                InputStream inputStream = c.getInputStream();
                try {
                    try {
                        InputStream input = inputStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(out);
                        try {
                            FileOutputStream o = fileOutputStream;
                            byte[] buf = new byte[65536];
                            while (true) {
                                int n = input.read(buf);
                                if (n < 0) {
                                    c = c;
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileOutputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(inputStream, null);
                                    FileInputStream fileInputStream = new FileInputStream(out);
                                    try {
                                        FileInputStream it = fileInputStream;
                                        byte[] b = new byte[2];
                                        it.read(b);
                                        CloseableKt.closeFinally(fileInputStream, null);
                                        if (b[0] != 80 || b[1] != 75) {
                                            throw new IOException("not a zip");
                                        }
                                        c.disconnect();
                                        return;
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            CloseableKt.closeFinally(fileInputStream, th3);
                                            throw th4;
                                        }
                                    }
                                }
                                c = c;
                                code = code;
                                total += (long) n;
                                if (total > MAX_BYTES) {
                                    throw new IOException("too large (>120 MB)");
                                }
                                try {
                                    o.write(buf, 0, n);
                                    long now = System.currentTimeMillis();
                                    if (now - lastTick > 150) {
                                        lastTick = now;
                                        onBytes.invoke(Long.valueOf(total), Long.valueOf(len));
                                        o = o;
                                    }
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    try {
                                        throw th2;
                                    } catch (Throwable th6) {
                                        CloseableKt.closeFinally(fileOutputStream, th2);
                                        throw th6;
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            c = c;
                            th2 = th7;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        try {
                            throw th;
                        } catch (Throwable th9) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    c = c;
                    th = th10;
                    throw th;
                }
            } catch (Throwable th11) {
                th = th11;
                c.disconnect();
                throw th;
            }
        } catch (Throwable th12) {
            th = th12;
            c = c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long unzipStripTop(File zip, File dest) throws IOException {
        Throwable th;
        Throwable th2;
        long total = 0;
        String root = dest.getCanonicalPath() + File.separator;
        InputStream fileInputStream = new FileInputStream(zip);
        ZipInputStream zipInputStream = new ZipInputStream(fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192));
        try {
            ZipInputStream zin = zipInputStream;
            while (true) {
                ZipEntry e = zin.getNextEntry();
                if (e == null) {
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        return total;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    String name = e.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String rel = StringsKt.substringAfter(name, IOUtils.DIR_SEPARATOR_UNIX, "");
                    if (!(rel.length() == 0)) {
                        try {
                            File f = new File(dest, rel);
                            String canonicalPath = f.getCanonicalPath();
                            Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                            if (!StringsKt.startsWith$default(canonicalPath, root, false, 2, (Object) null)) {
                                throw new SecurityException("bad entry " + e.getName());
                            }
                            if (e.isDirectory()) {
                                try {
                                    f.mkdirs();
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } else {
                                File parentFile = f.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(f);
                                try {
                                    FileOutputStream o = fileOutputStream;
                                    String root2 = root;
                                    try {
                                        total += ByteStreamsKt.copyTo$default(zin, o, 0, 2, null);
                                        Unit unit2 = Unit.INSTANCE;
                                        try {
                                            CloseableKt.closeFinally(fileOutputStream, null);
                                            root = root2;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        try {
                                            throw th2;
                                        } catch (Throwable th7) {
                                            CloseableKt.closeFinally(fileOutputStream, th2);
                                            throw th7;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th2 = th8;
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            th = th;
                        }
                    }
                    root = root;
                }
                try {
                    throw th;
                } catch (Throwable th10) {
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th10;
                }
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }
}
