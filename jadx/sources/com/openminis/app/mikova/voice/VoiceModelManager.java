package com.openminis.app.mikova.voice;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;

/* JADX INFO: compiled from: VoiceModelManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u00014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0013J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0005J\u0018\u0010+\u001a\u00020,2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010-\u001a\u00020$H\u0002J\u001e\u0010.\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0013J\u0018\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#0&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00065"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager;", "", "<init>", "()V", "TAG", "", "ASR_TAG", "TTS_TAG", "BASE", "modelsRoot", "Ljava/io/File;", "context", "Landroid/content/Context;", "asrModelDir", "ttsModelDir", "ASR_ID", "TTS_ID", "CATALOG", "", "Lcom/openminis/app/mikova/voice/VoiceModelInfo;", "getCATALOG", "()Ljava/util/List;", "catalogFor", "kind", "Lcom/openminis/app/mikova/voice/VoiceModelKind;", "installed", "isInstalled", "", "info", "hasAsrModel", "hasTtsModel", "dirFor", "downloadDir", NotificationCompat.CATEGORY_PROGRESS, "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "progressFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProgressFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "stateOf", "id", "set", "", "s", "download", "(Landroid/content/Context;Lcom/openminis/app/mikova/voice/VoiceModelInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "extractTarBz2", "archive", "dest", "DownloadState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelManager {
    private static final String ASR_TAG = "asr-models";
    private static final String BASE = "https://github.com/k2-fsa/sherpa-onnx/releases/download";
    private static final String TAG = "VoiceModels";
    private static final String TTS_TAG = "tts-models";
    public static final VoiceModelManager INSTANCE = new VoiceModelManager();
    private static final String ASR_ID = "streaming-zipformer-zh-en";
    private static final String TTS_ID = "vits-zh-aishell3";
    private static final List<VoiceModelInfo> CATALOG = CollectionsKt.listOf((Object[]) new VoiceModelInfo[]{new VoiceModelInfo(VoiceModelKind.ASR, ASR_ID, "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20.tar.bz2", "https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20.tar.bz2", 52428800, "流式中文 ASR(zipformer 中英双语)", "实时识别 · 约 50MB · 解包后含 encoder/decoder/joiner + tokens"), new VoiceModelInfo(VoiceModelKind.TTS, TTS_ID, "vits-zh-aishell3-icefall.tar.bz2", "https://github.com/k2-fsa/sherpa-onnx/releases/download/tts-models/vits-zh-aishell3-icefall.tar.bz2", 115343360, "中文 TTS(vits · aishell3)", "离线合成 · 约 110MB · 含 model + tokens + lexicon")});
    private static final MutableStateFlow<Map<String, DownloadState>> progress = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, DownloadState>> progressFlow = FlowKt.asStateFlow(progress);
    public static final int $stable = 8;

    private VoiceModelManager() {
    }

    public final File modelsRoot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "models");
    }

    public final File asrModelDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(modelsRoot(context), ASR_ID);
    }

    public final File ttsModelDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(modelsRoot(context), TTS_ID);
    }

    public final List<VoiceModelInfo> getCATALOG() {
        return CATALOG;
    }

    public final List<VoiceModelInfo> catalogFor(VoiceModelKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Iterable $this$filter$iv = CATALOG;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            VoiceModelInfo it = (VoiceModelInfo) element$iv$iv;
            if (it.getKind() == kind) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<VoiceModelInfo> installed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$filter$iv = CATALOG;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            VoiceModelInfo it = (VoiceModelInfo) element$iv$iv;
            if (INSTANCE.isInstalled(context, it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final boolean isInstalled(Context context, VoiceModelInfo info) {
        boolean hasTokens;
        boolean hasOnnx;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        File dir = dirFor(context, info);
        if (!dir.isDirectory()) {
            return false;
        }
        String[] names = dir.list();
        if (names == null) {
            names = new String[0];
        }
        String[] strArr = names;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String str = strArr[i];
                Intrinsics.checkNotNull(str);
                if (StringsKt.endsWith$default(str, ".txt", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) "tokens", false, 2, (Object) null)) {
                    hasTokens = true;
                    break;
                }
                i++;
            } else {
                hasTokens = false;
                break;
            }
        }
        String[] strArr2 = names;
        int length2 = strArr2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length2) {
                String str2 = strArr2[i2];
                Intrinsics.checkNotNull(str2);
                if (StringsKt.endsWith$default(str2, ".onnx", false, 2, (Object) null)) {
                    hasOnnx = true;
                    break;
                }
                i2++;
            } else {
                hasOnnx = false;
                break;
            }
        }
        return hasTokens && hasOnnx;
    }

    public final boolean hasAsrModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$filter$iv = CATALOG;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            VoiceModelInfo it2 = (VoiceModelInfo) element$iv$iv;
            if (it2.getKind() == VoiceModelKind.ASR) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$any$iv = (List) destination$iv$iv;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            VoiceModelInfo it3 = (VoiceModelInfo) element$iv;
            if (INSTANCE.isInstalled(context, it3)) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasTtsModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterable $this$filter$iv = CATALOG;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            VoiceModelInfo it2 = (VoiceModelInfo) element$iv$iv;
            if (it2.getKind() == VoiceModelKind.TTS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$any$iv = (List) destination$iv$iv;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            VoiceModelInfo it3 = (VoiceModelInfo) element$iv;
            if (INSTANCE.isInstalled(context, it3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File dirFor(Context context, VoiceModelInfo info) {
        return new File(modelsRoot(context), info.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File downloadDir(Context context) {
        File $this$downloadDir_u24lambda_u248 = new File(modelsRoot(context), "downloads");
        $this$downloadDir_u24lambda_u248.mkdirs();
        return $this$downloadDir_u24lambda_u248;
    }

    /* JADX INFO: compiled from: VoiceModelManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "", "Idle", "Downloading", "Extracting", "Done", "Failed", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Done;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Downloading;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Extracting;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Failed;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Idle;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DownloadState {

        /* JADX INFO: compiled from: VoiceModelManager.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Idle;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Idle implements DownloadState {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 145135066;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* JADX INFO: compiled from: VoiceModelManager.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Downloading;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "percent", "", "bytesSoFar", "", "total", "<init>", "(IJJ)V", "getPercent", "()I", "getBytesSoFar", "()J", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Downloading implements DownloadState {
            public static final int $stable = 0;
            private final long bytesSoFar;
            private final int percent;
            private final long total;

            public static /* synthetic */ Downloading copy$default(Downloading downloading, int i, long j, long j2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = downloading.percent;
                }
                if ((i2 & 2) != 0) {
                    j = downloading.bytesSoFar;
                }
                long j3 = j;
                if ((i2 & 4) != 0) {
                    j2 = downloading.total;
                }
                return downloading.copy(i, j3, j2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getPercent() {
                return this.percent;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getBytesSoFar() {
                return this.bytesSoFar;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final long getTotal() {
                return this.total;
            }

            public final Downloading copy(int percent, long bytesSoFar, long total) {
                return new Downloading(percent, bytesSoFar, total);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Downloading)) {
                    return false;
                }
                Downloading downloading = (Downloading) other;
                return this.percent == downloading.percent && this.bytesSoFar == downloading.bytesSoFar && this.total == downloading.total;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.percent) * 31) + Long.hashCode(this.bytesSoFar)) * 31) + Long.hashCode(this.total);
            }

            public String toString() {
                return "Downloading(percent=" + this.percent + ", bytesSoFar=" + this.bytesSoFar + ", total=" + this.total + ")";
            }

            public Downloading(int percent, long bytesSoFar, long total) {
                this.percent = percent;
                this.bytesSoFar = bytesSoFar;
                this.total = total;
            }

            public final long getBytesSoFar() {
                return this.bytesSoFar;
            }

            public final int getPercent() {
                return this.percent;
            }

            public final long getTotal() {
                return this.total;
            }
        }

        /* JADX INFO: compiled from: VoiceModelManager.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Extracting;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Extracting implements DownloadState {
            public static final int $stable = 0;
            public static final Extracting INSTANCE = new Extracting();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Extracting)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -556918457;
            }

            public String toString() {
                return "Extracting";
            }

            private Extracting() {
            }
        }

        /* JADX INFO: compiled from: VoiceModelManager.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Done;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements DownloadState {
            public static final int $stable = 0;
            public static final Done INSTANCE = new Done();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 144996744;
            }

            public String toString() {
                return "Done";
            }

            private Done() {
            }
        }

        /* JADX INFO: compiled from: VoiceModelManager.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState$Failed;", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements DownloadState {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            public Failed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    public final StateFlow<Map<String, DownloadState>> getProgressFlow() {
        return progressFlow;
    }

    public final DownloadState stateOf(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        DownloadState downloadState = progress.getValue().get(id);
        return downloadState == null ? DownloadState.Idle.INSTANCE : downloadState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set(String id, DownloadState s) {
        progress.setValue(MapsKt.plus(progress.getValue(), TuplesKt.to(id, s)));
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceModelManager$download$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.voice.VoiceModelManager$download$2", f = "VoiceModelManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadState>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ VoiceModelInfo $info;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, VoiceModelInfo voiceModelInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$info = voiceModelInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$info, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloadState> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            int pct;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (VoiceModelManager.INSTANCE.isInstalled(this.$context, this.$info)) {
                        VoiceModelManager.INSTANCE.set(this.$info.getId(), DownloadState.Done.INSTANCE);
                        return DownloadState.Done.INSTANCE;
                    }
                    Context app = this.$context.getApplicationContext();
                    VoiceModelManager voiceModelManager = VoiceModelManager.INSTANCE;
                    Intrinsics.checkNotNull(app);
                    File target = voiceModelManager.dirFor(app, this.$info);
                    File archive = new File(VoiceModelManager.INSTANCE.downloadDir(app), this.$info.getFilename());
                    try {
                        VoiceModelManager.INSTANCE.set(this.$info.getId(), new DownloadState.Downloading(0, 0L, this.$info.getApproxBytes()));
                        URLConnection uRLConnectionOpenConnection = new URL(this.$info.getUrl()).openConnection();
                        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                        conn.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
                        conn.setReadTimeout(30000);
                        boolean z = true;
                        conn.setInstanceFollowRedirects(true);
                        conn.connect();
                        int responseCode = conn.getResponseCode();
                        int i = 0;
                        if (!(200 <= responseCode && responseCode < 300)) {
                            VoiceModelManager.INSTANCE.set(this.$info.getId(), new DownloadState.Failed("HTTP " + conn.getResponseCode()));
                            return new DownloadState.Failed("HTTP " + conn.getResponseCode());
                        }
                        Long lBoxLong = Boxing.boxLong(conn.getContentLengthLong());
                        long it = lBoxLong.longValue();
                        if (it <= 0) {
                            z = false;
                        }
                        if (!z) {
                            lBoxLong = null;
                        }
                        long total = lBoxLong != null ? lBoxLong.longValue() : this.$info.getApproxBytes();
                        InputStream inputStream = conn.getInputStream();
                        VoiceModelInfo voiceModelInfo = this.$info;
                        try {
                            InputStream input = inputStream;
                            int i2 = 0;
                            FileOutputStream fileOutputStream = new FileOutputStream(archive);
                            try {
                                FileOutputStream out = fileOutputStream;
                                byte[] buf = new byte[65536];
                                long soFar = 0;
                                int lastPct = -1;
                                while (true) {
                                    int n = input.read(buf);
                                    if (n >= 0) {
                                        out = out;
                                        try {
                                            out.write(buf, i, n);
                                            fileOutputStream = fileOutputStream;
                                            soFar += (long) n;
                                            if (total > 0) {
                                                try {
                                                    pct = RangesKt.coerceIn((int) ((((long) 100) * soFar) / total), 0, 100);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fileOutputStream = fileOutputStream;
                                                }
                                            } else {
                                                pct = 0;
                                            }
                                            int lastPct2 = lastPct;
                                            if (pct != lastPct2) {
                                                lastPct = pct;
                                                VoiceModelInfo voiceModelInfo2 = voiceModelInfo;
                                                VoiceModelManager.INSTANCE.set(voiceModelInfo.getId(), new DownloadState.Downloading(pct, soFar, total));
                                                voiceModelInfo = voiceModelInfo2;
                                                i = 0;
                                            } else {
                                                lastPct = lastPct2;
                                                i = 0;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th = th;
                                        }
                                        break;
                                    } else {
                                        FileOutputStream fileOutputStream2 = fileOutputStream;
                                        try {
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(fileOutputStream2, null);
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(inputStream, null);
                                            VoiceModelManager.INSTANCE.set(this.$info.getId(), DownloadState.Extracting.INSTANCE);
                                            target.mkdirs();
                                            VoiceModelManager.INSTANCE.extractTarBz2(archive, target);
                                            if (!VoiceModelManager.INSTANCE.isInstalled(app, this.$info)) {
                                                VoiceModelManager.INSTANCE.set(this.$info.getId(), new DownloadState.Failed("解包后没找到 tokens + onnx,模型包结构可能变了"));
                                                return new DownloadState.Failed("解包后没找到 tokens + onnx");
                                            }
                                            archive.delete();
                                            VoiceModelManager.INSTANCE.set(this.$info.getId(), DownloadState.Done.INSTANCE);
                                            return DownloadState.Done.INSTANCE;
                                        } catch (Throwable th4) {
                                            fileOutputStream = fileOutputStream2;
                                            th = th4;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th5) {
                                        CloseableKt.closeFinally(fileOutputStream, th);
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                CloseableKt.closeFinally(inputStream, th7);
                                throw th8;
                            }
                        }
                    } catch (Throwable t) {
                        Log.w(VoiceModelManager.TAG, "download " + this.$info.getId() + " failed: " + t.getMessage());
                        VoiceModelManager voiceModelManager2 = VoiceModelManager.INSTANCE;
                        String id = this.$info.getId();
                        String message = t.getMessage();
                        if (message == null) {
                            message = "下载失败";
                        }
                        voiceModelManager2.set(id, new DownloadState.Failed(message));
                        String message2 = t.getMessage();
                        return new DownloadState.Failed(message2 != null ? message2 : "下载失败");
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object download(Context context, VoiceModelInfo info, Continuation<? super DownloadState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, info, null), continuation);
    }

    public final boolean delete(Context context, VoiceModelInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        File dir = dirFor(context, info);
        if (!dir.exists()) {
            return true;
        }
        boolean ok = FilesKt.deleteRecursively(dir);
        progress.setValue(MapsKt.plus(progress.getValue(), TuplesKt.to(info.getId(), DownloadState.Idle.INSTANCE)));
        return ok;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extractTarBz2(File archive, File dest) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        String str = "getPath(...)";
        FileInputStream fileInputStream = new FileInputStream(archive);
        try {
            FileInputStream fin = fileInputStream;
            int i = 0;
            BZip2CompressorInputStream bZip2CompressorInputStream = new BZip2CompressorInputStream(fin);
            try {
                BZip2CompressorInputStream bz = bZip2CompressorInputStream;
                int i2 = 0;
                TarArchiveInputStream tarArchiveInputStream = new TarArchiveInputStream(bz);
                try {
                    TarArchiveInputStream tar = tarArchiveInputStream;
                    while (true) {
                        TarArchiveEntry entry = tar.getNextTarEntry();
                        if (entry == null) {
                            try {
                                Unit unit = Unit.INSTANCE;
                                try {
                                    CloseableKt.closeFinally(tarArchiveInputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(bZip2CompressorInputStream, null);
                                    Unit unit3 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    try {
                                        throw th;
                                    } catch (Throwable th5) {
                                        try {
                                            CloseableKt.closeFinally(bZip2CompressorInputStream, th);
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            Throwable th7 = th;
                                            try {
                                                throw th7;
                                            } catch (Throwable th8) {
                                                CloseableKt.closeFinally(fileInputStream, th7);
                                                throw th8;
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th9) {
                                th2 = th9;
                                throw th2;
                            }
                        }
                        try {
                            File out = new File(dest, entry.getName()).getCanonicalFile();
                            String path = out.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, str);
                            String path2 = dest.getCanonicalFile().getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, str);
                            str = str;
                            fin = fin;
                            try {
                                if (StringsKt.startsWith$default(path, path2, false, 2, (Object) null)) {
                                    if (entry.isDirectory()) {
                                        try {
                                            out.mkdirs();
                                        } catch (Throwable th10) {
                                            th2 = th10;
                                        }
                                    } else {
                                        File parentFile = out.getParentFile();
                                        if (parentFile != null) {
                                            parentFile.mkdirs();
                                        }
                                        Intrinsics.checkNotNull(out);
                                        FileOutputStream fileOutputStream = new FileOutputStream(out);
                                        try {
                                            FileOutputStream it = fileOutputStream;
                                            int i3 = i;
                                            BZip2CompressorInputStream bz2 = bz;
                                            int i4 = i2;
                                            try {
                                                Long.valueOf(ByteStreamsKt.copyTo$default(tar, it, 0, 2, null));
                                                try {
                                                    CloseableKt.closeFinally(fileOutputStream, null);
                                                    bz = bz2;
                                                    i2 = i4;
                                                    i = i3;
                                                } catch (Throwable th11) {
                                                    th2 = th11;
                                                }
                                            } catch (Throwable th12) {
                                                th3 = th12;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th13) {
                                                    CloseableKt.closeFinally(fileOutputStream, th3);
                                                    throw th13;
                                                }
                                            }
                                        } catch (Throwable th14) {
                                            th3 = th14;
                                        }
                                    }
                                }
                            } catch (Throwable th15) {
                                th2 = th15;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            th2 = th;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th17) {
                            try {
                                CloseableKt.closeFinally(tarArchiveInputStream, th2);
                                throw th17;
                            } catch (Throwable th18) {
                                th = th18;
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th19) {
                    th = th19;
                }
            } catch (Throwable th20) {
                th = th20;
            }
        } catch (Throwable th21) {
            th = th21;
        }
    }
}
