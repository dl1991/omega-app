package com.openminis.app.provider;

import coil.util.Utils;
import com.mibot.core.verify.Verifier;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ImageBudget.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r*\u0001'\bÇ\u0002\u0018\u00002\u00020\u0001:\bZ[\\]^_`aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0007J\"\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u0007J3\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0002\b#J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0007J\u0018\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0017J\u0018\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0017J\u001a\u00103\u001a\u0004\u0018\u0001042\u0006\u0010\u001e\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u000fJc\u00103\u001a\u0004\u0018\u0001042\u0006\u0010\u001e\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u00010\u000f2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017072\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u001707H\u0000¢\u0006\u0002\b:J\u001a\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u000f2\u0006\u0010>\u001a\u00020\u000fH\u0002J\u0012\u0010?\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0017H\u0002J\u0012\u0010D\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0017H\u0002J\u0012\u0010E\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0017H\u0002J\u0018\u0010F\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010G\u001a\u00020\u0005J\u0014\u0010H\u001a\u00020I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bJ\u001e\u0010K\u001a\u00020L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u001b2\b\b\u0002\u0010O\u001a\u00020\u0005J$\u0010P\u001a\u00020Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u001b2\u000e\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0UJ\u0010\u0010V\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u000fJ \u0010W\u001a\u0004\u0018\u00010\u000f2\u0006\u0010X\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u000fR\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u000e\u00102\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170AX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/openminis/app/provider/ImageBudget;", "", "<init>", "()V", "estimatedBase64Length", "", "rawBytes", "", "MAX_PER_IMAGE_BYTES", "MAX_PER_IMAGE_RAW_BYTES", "MAX_TOTAL_BYTES", "MAX_REQUEST_BYTES", "MAX_EDGE_PX", "JPEG_QUALITY", "TAG", "", "codec", "Lcom/openminis/app/provider/ImageCodec;", "getCodec$app_githubDebug", "()Lcom/openminis/app/provider/ImageCodec;", "setCodec$app_githubDebug", "(Lcom/openminis/app/provider/ImageCodec;)V", "resizeJpegToMaxEdge", "", "data", "maxEdge", "LADDER", "", "Lkotlin/Pair;", "compressBytes", "input", "q", "fitWithin", "w", "h", "fitWithin$app_githubDebug", "downscaleForModel", "Lcom/openminis/app/provider/ImageBudget$Downscaled;", "restoredDownscaleCache", "com/openminis/app/provider/ImageBudget$restoredDownscaleCache$1", "Lcom/openminis/app/provider/ImageBudget$restoredDownscaleCache$1;", "file", "Ljava/io/File;", "bytes", "downscaleNote", "d", "linuxPath", "sniffFormat", "Lcom/openminis/app/provider/ImageBudget$ImageFormat;", "b", "UNSENDABLE_IMAGE_PLACEHOLDER", "prepareForUpload", "Lcom/openminis/app/provider/ImageBudget$UploadImage;", "declaredMime", "transcode", "Lkotlin/Function1;", "budget", "fit", "prepareForUpload$app_githubDebug", "sameMime", "", "declared", "actual", "transcodeToJpeg", "transcodeCache", "Ljava/util/WeakHashMap;", "fitCache", "NO_FIT", "fitCached", "transcodeCached", "compressUnderBudget", "targetMaxBytes", "applyMessageBudget", "Lcom/openminis/app/provider/ImageBudget$BudgetResult;", "bytesIn", "planRequestBudget", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "images", "Lcom/openminis/app/provider/ImageBudget$BudgetImage;", "maxBytes", "applyRequestBudget", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetApplied;", "messages", "Lcom/openminis/app/data/model/LLMMessage;", "resolveAttachmentsRoot", "Lkotlin/Function0;", "elidedImagePlaceholder", "ensureSpillover", "sessionAttachmentsDir", "mimeType", "Downscaled", "ImageFormat", "UploadImage", "BudgetResult", "ImagePartId", "BudgetImage", "RequestBudgetPlan", "RequestBudgetApplied", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageBudget {
    public static final int JPEG_QUALITY = 80;
    public static final int MAX_EDGE_PX = 2000;
    public static final long MAX_PER_IMAGE_BYTES = 5242880;
    public static final long MAX_PER_IMAGE_RAW_BYTES = 3932160;
    public static final long MAX_REQUEST_BYTES = 26214400;
    public static final long MAX_TOTAL_BYTES = 26214400;
    private static final String TAG = "ImageBudget";
    public static final String UNSENDABLE_IMAGE_PLACEHOLDER = "[Image omitted: its file format could not be converted to one this model accepts]";
    public static final ImageBudget INSTANCE = new ImageBudget();
    private static volatile ImageCodec codec = AndroidImageCodec.INSTANCE;
    private static final List<Pair<Integer, Integer>> LADDER = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(2000, 80), TuplesKt.to(Integer.valueOf(SoulStore.CHINESE_CHAR_LIMIT), 75), TuplesKt.to(1280, 70), TuplesKt.to(1024, 65), TuplesKt.to(896, 55), TuplesKt.to(768, 50), TuplesKt.to(640, 45)});
    private static final ImageBudget$restoredDownscaleCache$1 restoredDownscaleCache = new ImageBudget$restoredDownscaleCache$1();
    private static final WeakHashMap<byte[], byte[]> transcodeCache = new WeakHashMap<>();
    private static final WeakHashMap<byte[], Object> fitCache = new WeakHashMap<>();
    private static final Object NO_FIT = new Object();
    public static final int $stable = 8;

    private ImageBudget() {
    }

    public final long estimatedBase64Length(int rawBytes) {
        return estimatedBase64Length(rawBytes);
    }

    public final long estimatedBase64Length(long rawBytes) {
        return ((((long) 2) + rawBytes) / ((long) 3)) * ((long) 4);
    }

    public final ImageCodec getCodec$app_githubDebug() {
        return codec;
    }

    public final void setCodec$app_githubDebug(ImageCodec imageCodec) {
        Intrinsics.checkNotNullParameter(imageCodec, "<set-?>");
        codec = imageCodec;
    }

    public final byte[] resizeJpegToMaxEdge(byte[] data, int maxEdge) {
        Intrinsics.checkNotNullParameter(data, "data");
        ImageCodec codec2 = codec;
        Object bmp = codec2.decode(data);
        if (bmp == null) {
            return null;
        }
        int longest = Math.max(codec2.width(bmp), codec2.height(bmp));
        if (longest <= maxEdge) {
            codec2.recycle(bmp);
            return null;
        }
        float scale = maxEdge / longest;
        int w = (int) (codec2.width(bmp) * scale);
        int h = (int) (codec2.height(bmp) * scale);
        Object resized = codec2.scale(bmp, w, h);
        codec2.recycle(bmp);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        codec2.compress(resized, false, 85, out);
        codec2.recycle(resized);
        return out.toByteArray();
    }

    public static /* synthetic */ byte[] compressBytes$default(ImageBudget imageBudget, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 2000;
        }
        if ((i3 & 4) != 0) {
            i2 = 80;
        }
        return imageBudget.compressBytes(bArr, i, i2);
    }

    public final byte[] compressBytes(byte[] input, int maxEdge, int q) {
        Object out;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length == 0) {
            return input;
        }
        try {
            ImageCodec codec2 = codec;
            Pair<Integer, Integer> pairBounds = codec2.bounds(input);
            int w0 = pairBounds.component1().intValue();
            int h0 = pairBounds.component2().intValue();
            if (w0 > 0 && h0 > 0) {
                int sample = 1;
                while (true) {
                    if (w0 / sample <= maxEdge * 2 && h0 / sample <= maxEdge * 2) {
                        break;
                    }
                    sample *= 2;
                }
                Object decoded = codec2.decode(input, sample);
                if (decoded == null) {
                    return input;
                }
                float scale = Math.min(maxEdge / codec2.width(decoded), Math.min(maxEdge / codec2.height(decoded), 1.0f));
                if (scale < 1.0f) {
                    out = codec2.scale(decoded, RangesKt.coerceAtLeast((int) (codec2.width(decoded) * scale), 1), RangesKt.coerceAtLeast((int) (codec2.height(decoded) * scale), 1));
                } else {
                    out = decoded;
                }
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                codec2.compress(out, false, RangesKt.coerceIn(q, 1, 100), baos);
                if (out != decoded) {
                    codec2.recycle(out);
                }
                codec2.recycle(decoded);
                byte[] byteArray = baos.toByteArray();
                Intrinsics.checkNotNull(byteArray);
                return byteArray;
            }
            return input;
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "compressBytes failed (" + input.length + "B → keeping original): " + t.getMessage());
            return input;
        }
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$Downscaled;", "", "bytes", "", "mimeType", "", "originalWidth", "", "originalHeight", "width", "height", "<init>", "([BLjava/lang/String;IIII)V", "getBytes", "()[B", "getMimeType", "()Ljava/lang/String;", "getOriginalWidth", "()I", "getOriginalHeight", "getWidth", "getHeight", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Downscaled {
        public static final int $stable = 8;
        private final byte[] bytes;
        private final int height;
        private final String mimeType;
        private final int originalHeight;
        private final int originalWidth;
        private final int width;

        public Downscaled(byte[] bytes, String mimeType, int originalWidth, int originalHeight, int width, int height) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.bytes = bytes;
            this.mimeType = mimeType;
            this.originalWidth = originalWidth;
            this.originalHeight = originalHeight;
            this.width = width;
            this.height = height;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final int getOriginalWidth() {
            return this.originalWidth;
        }

        public final int getOriginalHeight() {
            return this.originalHeight;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }
    }

    public final Pair<Integer, Integer> fitWithin$app_githubDebug(int w, int h, int maxEdge) {
        int longest;
        if (w <= 0 || h <= 0 || (longest = Math.max(w, h)) <= maxEdge) {
            return null;
        }
        double scale = ((double) maxEdge) / ((double) longest);
        return new Pair<>(Integer.valueOf(Math.max(1, (int) Math.round(((double) w) * scale))), Integer.valueOf(Math.max(1, (int) Math.round(((double) h) * scale))));
    }

    public static /* synthetic */ Downscaled downscaleForModel$default(ImageBudget imageBudget, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2000;
        }
        return imageBudget.downscaleForModel(bArr, i);
    }

    public final Downscaled downscaleForModel(byte[] input, int maxEdge) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean png = true;
        if (input.length == 0) {
            return null;
        }
        try {
            ImageCodec codec2 = codec;
            Pair<Integer, Integer> pairBounds = codec2.bounds(input);
            int w0 = pairBounds.component1().intValue();
            int h0 = pairBounds.component2().intValue();
            try {
                Pair<Integer, Integer> pairFitWithin$app_githubDebug = fitWithin$app_githubDebug(w0, h0, maxEdge);
                if (pairFitWithin$app_githubDebug == null) {
                    return null;
                }
                int tw = pairFitWithin$app_githubDebug.component1().intValue();
                int th = pairFitWithin$app_githubDebug.component2().intValue();
                int sample = 1;
                while (w0 / (sample * 2) >= tw && h0 / (sample * 2) >= th) {
                    sample *= 2;
                }
                Object decoded = codec2.decode(input, sample);
                if (decoded == null) {
                    return null;
                }
                Object scaled = codec2.scale(decoded, tw, th);
                if (sniffFormat(input) != ImageFormat.PNG) {
                    png = false;
                }
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                codec2.compress(scaled, png, 85, baos);
                if (scaled != decoded) {
                    codec2.recycle(scaled);
                }
                codec2.recycle(decoded);
                byte[] byteArray = baos.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                String mimeType = png ? ImageFormat.PNG.getMimeType() : ImageFormat.JPEG.getMimeType();
                Intrinsics.checkNotNull(mimeType);
                return new Downscaled(byteArray, mimeType, w0, h0, tw, th);
            } catch (Throwable th2) {
                t = th2;
                AppLogger.INSTANCE.warning(TAG, "downscaleForModel failed (" + input.length + "B): " + t.getMessage());
                return null;
            }
        } catch (Throwable th3) {
            t = th3;
        }
    }

    public final Downscaled downscaleForModel(File file, byte[] bytes) {
        Downscaled it;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String key = file.getAbsolutePath() + "|" + file.length() + "|" + file.lastModified();
        synchronized (restoredDownscaleCache) {
            it = (Downscaled) restoredDownscaleCache.get((Object) key);
        }
        if (it != null) {
            return it;
        }
        Downscaled out = downscaleForModel$default(this, bytes, 0, 2, null);
        if (out == null) {
            return null;
        }
        synchronized (restoredDownscaleCache) {
            restoredDownscaleCache.put(key, out);
            Unit unit = Unit.INSTANCE;
        }
        return out;
    }

    public final String downscaleNote(Downscaled d, String linuxPath) {
        Intrinsics.checkNotNullParameter(d, "d");
        StringBuilder $this$downscaleNote_u24lambda_u243 = new StringBuilder();
        $this$downscaleNote_u24lambda_u243.append("[Image downscaled before sending: the original is ");
        $this$downscaleNote_u24lambda_u243.append(d.getOriginalWidth()).append(Typography.times).append(d.getOriginalHeight());
        $this$downscaleNote_u24lambda_u243.append(" px, shown here at ").append(d.getWidth()).append(Typography.times).append(d.getHeight());
        $this$downscaleNote_u24lambda_u243.append(" px, so fine detail and small text may be unreadable.");
        String str = linuxPath;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$downscaleNote_u24lambda_u243.append(" The full-size original is saved at ").append(linuxPath).append('.');
        }
        $this$downscaleNote_u24lambda_u243.append(AbstractJsonLexerKt.END_LIST);
        return $this$downscaleNote_u24lambda_u243.toString();
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$ImageFormat;", "", "mimeType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "JPEG", "PNG", "GIF", "WEBP", "HEIF", "AVIF", "BMP", "TIFF", "UNKNOWN", "isUploadable", "", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ImageFormat {
        JPEG(Utils.MIME_TYPE_JPEG),
        PNG("image/png"),
        GIF("image/gif"),
        WEBP(Utils.MIME_TYPE_WEBP),
        HEIF(null),
        AVIF(null),
        BMP(null),
        TIFF(null),
        UNKNOWN(null);

        private final String mimeType;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        ImageFormat(String mimeType) {
            this.mimeType = mimeType;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final boolean isUploadable() {
            return this.mimeType != null;
        }

        public static EnumEntries<ImageFormat> getEntries() {
            return $ENTRIES;
        }
    }

    private static final int sniffFormat$at(byte[] $b, int i) {
        if (i < $b.length) {
            return $b[i] & 255;
        }
        return -1;
    }

    private static final boolean sniffFormat$ascii(byte[] $b, int from, String s) {
        Iterable $this$all$iv = StringsKt.getIndices(s);
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            return true;
        }
        Iterator it = $this$all$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            int it2 = sniffFormat$at($b, from + element$iv) == s.charAt(element$iv) ? 1 : 0;
            if (it2 == 0) {
                return false;
            }
        }
        return true;
    }

    public final ImageFormat sniffFormat(byte[] b) {
        String it;
        Intrinsics.checkNotNullParameter(b, "b");
        boolean z = true;
        if (sniffFormat$at(b, 0) == 255 && sniffFormat$at(b, 1) == 216 && sniffFormat$at(b, 2) == 255) {
            return ImageFormat.JPEG;
        }
        if (sniffFormat$at(b, 0) == 137 && sniffFormat$ascii(b, 1, "PNG")) {
            return ImageFormat.PNG;
        }
        if (!sniffFormat$ascii(b, 0, "GIF87a") && !sniffFormat$ascii(b, 0, "GIF89a")) {
            if (sniffFormat$ascii(b, 0, "RIFF") && sniffFormat$ascii(b, 8, "WEBP")) {
                return ImageFormat.WEBP;
            }
            if (sniffFormat$ascii(b, 4, "ftyp") && (sniffFormat$ascii(b, 8, "avif") || sniffFormat$ascii(b, 8, "avis"))) {
                return ImageFormat.AVIF;
            }
            if (sniffFormat$ascii(b, 4, "ftyp")) {
                Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"heic", "heix", "hevc", "hevx", "heim", "heis", "mif1", "msf1"});
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = $this$any$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        it = (String) element$iv;
                    } while (!sniffFormat$ascii(b, 8, it));
                }
                if (z) {
                    return ImageFormat.HEIF;
                }
            }
            if (sniffFormat$ascii(b, 0, "BM")) {
                return ImageFormat.BMP;
            }
            if (sniffFormat$ascii(b, 0, "II*\u0000") || sniffFormat$ascii(b, 0, "MM\u0000*")) {
                return ImageFormat.TIFF;
            }
            return ImageFormat.UNKNOWN;
        }
        return ImageFormat.GIF;
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$UploadImage;", "", "bytes", "", "mimeType", "", "<init>", "([BLjava/lang/String;)V", "getBytes", "()[B", "getMimeType", "()Ljava/lang/String;", "base64", "dataUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UploadImage {
        public static final int $stable = 8;
        private final byte[] bytes;
        private final String mimeType;

        public UploadImage(byte[] bytes, String mimeType) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.bytes = bytes;
            this.mimeType = mimeType;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String base64() {
            String strEncodeToString = Base64.getEncoder().encodeToString(this.bytes);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public final String dataUrl() {
            return "data:" + this.mimeType + ";base64," + base64();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.ImageBudget$prepareForUpload$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<byte[], byte[]> {
        AnonymousClass1(Object obj) {
            super(1, obj, ImageBudget.class, "transcodeCached", "transcodeCached([B)[B", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final byte[] invoke(byte[] p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ImageBudget) this.receiver).transcodeCached(p0);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.ImageBudget$prepareForUpload$2, reason: invalid class name */
    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function1<byte[], byte[]> {
        AnonymousClass2(Object obj) {
            super(1, obj, ImageBudget.class, "compressUnderBudget", "compressUnderBudget([BJ)[B", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final byte[] invoke(byte[] p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ImageBudget.compressUnderBudget$default((ImageBudget) this.receiver, p0, 0L, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.ImageBudget$prepareForUpload$3, reason: invalid class name */
    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<byte[], byte[]> {
        AnonymousClass3(Object obj) {
            super(1, obj, ImageBudget.class, "fitCached", "fitCached([B)[B", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final byte[] invoke(byte[] p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ImageBudget) this.receiver).fitCached(p0);
        }
    }

    public final UploadImage prepareForUpload(byte[] input, String declaredMime) {
        Intrinsics.checkNotNullParameter(input, "input");
        return prepareForUpload$app_githubDebug(input, declaredMime, new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadImage prepareForUpload$app_githubDebug$default(ImageBudget imageBudget, byte[] bArr, String str, Function1 function1, Function1 function2, Function1 function3, int i, Object obj) {
        Function1 function4;
        if ((i & 16) == 0) {
            function4 = function3;
        } else {
            function4 = new Function1() { // from class: com.openminis.app.provider.ImageBudget.prepareForUpload.4
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(byte[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return imageBudget.prepareForUpload$app_githubDebug(bArr, str, function1, function2, function4);
    }

    public final UploadImage prepareForUpload$app_githubDebug(byte[] input, String declaredMime, Function1<? super byte[], byte[]> transcode, Function1<? super byte[], byte[]> budget, Function1<? super byte[], byte[]> fit) {
        byte[] accepted;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(transcode, "transcode");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(fit, "fit");
        if (input.length == 0) {
            return null;
        }
        ImageFormat sourceFormat = sniffFormat(input);
        boolean zIsUploadable = sourceFormat.isUploadable();
        String str = VoiceRole.NONE;
        if (zIsUploadable) {
            accepted = input;
        } else {
            accepted = transcode.invoke(input);
            if (accepted == null) {
                ImageBudget $this$prepareForUpload_u24lambda_u246 = this;
                if (sourceFormat == ImageFormat.UNKNOWN) {
                    AppLogger appLogger = AppLogger.INSTANCE;
                    int length = input.length;
                    if (declaredMime != null) {
                        str = declaredMime;
                    }
                    appLogger.warning(TAG, "[ImageFormat] unrecognized " + length + "B (declared " + str + ") did not decode — sending as declared");
                    byte[] sized = budget.invoke(input);
                    String mime = $this$prepareForUpload_u24lambda_u246.sniffFormat(sized).getMimeType();
                    if (mime == null) {
                        if (declaredMime == null) {
                            mime = ImageFormat.JPEG.getMimeType();
                            Intrinsics.checkNotNull(mime);
                        } else {
                            mime = declaredMime;
                        }
                    }
                    return new UploadImage(sized, mime);
                }
                AppLogger appLogger2 = AppLogger.INSTANCE;
                if (declaredMime != null) {
                    str = declaredMime;
                }
                appLogger2.warning(TAG, "[ImageFormat] " + sourceFormat + " (declared " + str + ReadableCore.listSeparatorKey + input.length + "B) could not be decoded — sending a text placeholder instead");
                return null;
            }
        }
        byte[] it = fit.invoke(accepted);
        if (it != null) {
            AppLogger.INSTANCE.info(TAG, "[ImageFormat] fitted within 2000px: " + accepted.length + "B → " + it.length + "B");
        } else {
            it = accepted;
        }
        byte[] fitted = it;
        byte[] sized2 = budget.invoke(fitted);
        ImageFormat finalFormat = sniffFormat(sized2);
        String mime2 = finalFormat.getMimeType();
        if (mime2 == null) {
            return null;
        }
        if (sourceFormat != finalFormat || !sameMime(declaredMime, mime2)) {
            AppLogger appLogger3 = AppLogger.INSTANCE;
            if (declaredMime != null) {
                str = declaredMime;
            }
            appLogger3.info(TAG, "[ImageFormat] declared=" + str + " source=" + sourceFormat + StringUtils.SPACE + input.length + "B → sending " + mime2 + StringUtils.SPACE + sized2.length + "B");
        }
        return new UploadImage(sized2, mime2);
    }

    private final boolean sameMime(String declared, String actual) {
        String string;
        if (declared != null && (string = StringsKt.trim((CharSequence) declared).toString()) != null) {
            String d = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(d, "toLowerCase(...)");
            if (d != null) {
                return Intrinsics.areEqual(d, actual) || (Intrinsics.areEqual(actual, Utils.MIME_TYPE_JPEG) && Intrinsics.areEqual(d, "image/jpg"));
            }
        }
        return false;
    }

    private final byte[] transcodeToJpeg(byte[] input) {
        byte[] out = compressBytes(input, 2000, 80);
        if (out != input && INSTANCE.sniffFormat(out) == ImageFormat.JPEG) {
            return out;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] fitCached(byte[] input) {
        Object hit;
        synchronized (fitCache) {
            hit = fitCache.get(input);
        }
        if (Intrinsics.areEqual(hit, NO_FIT)) {
            return null;
        }
        if (hit instanceof byte[]) {
            return (byte[]) hit;
        }
        Downscaled downscaledDownscaleForModel$default = downscaleForModel$default(this, input, 0, 2, null);
        byte[] out = downscaledDownscaleForModel$default != null ? downscaledDownscaleForModel$default.getBytes() : null;
        synchronized (fitCache) {
            fitCache.put(input, out == null ? NO_FIT : out);
            Unit unit = Unit.INSTANCE;
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] transcodeCached(byte[] input) {
        byte[] it;
        synchronized (transcodeCache) {
            it = transcodeCache.get(input);
        }
        if (it != null) {
            return it;
        }
        byte[] out = transcodeToJpeg(input);
        if (out == null) {
            return null;
        }
        synchronized (transcodeCache) {
            transcodeCache.put(input, out);
            Unit unit = Unit.INSTANCE;
        }
        return out;
    }

    public static /* synthetic */ byte[] compressUnderBudget$default(ImageBudget imageBudget, byte[] bArr, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = MAX_PER_IMAGE_RAW_BYTES;
        }
        return imageBudget.compressUnderBudget(bArr, j);
    }

    public final byte[] compressUnderBudget(byte[] input, long targetMaxBytes) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length <= targetMaxBytes) {
            return input;
        }
        byte[] best = input;
        int bestSize = input.length;
        for (Pair<Integer, Integer> pair : LADDER) {
            int edge = pair.component1().intValue();
            int q = pair.component2().intValue();
            byte[] candidate = compressBytes(input, edge, q);
            if (candidate.length < bestSize) {
                best = candidate;
                bestSize = candidate.length;
            }
            if (candidate.length <= targetMaxBytes) {
                AppLogger.INSTANCE.info(TAG, "compressUnderBudget hit: " + input.length + "B → " + candidate.length + "B (edge=" + edge + " q=" + q + ")");
                return candidate;
            }
        }
        AppLogger.INSTANCE.warning(TAG, "compressUnderBudget exhausted ladder: " + input.length + "B → " + best.length + "B (target=" + targetMaxBytes + "B)");
        return best;
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$BudgetResult;", "", "keptBytes", "", "", "compressedCount", "", "droppedCount", "totalBytes", "", "<init>", "(Ljava/util/List;IIJ)V", "getKeptBytes", "()Ljava/util/List;", "getCompressedCount", "()I", "getDroppedCount", "getTotalBytes", "()J", "mutated", "", "getMutated", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetResult {
        public static final int $stable = 8;
        private final int compressedCount;
        private final int droppedCount;
        private final List<byte[]> keptBytes;
        private final long totalBytes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BudgetResult copy$default(BudgetResult budgetResult, List list, int i, int i2, long j, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = budgetResult.keptBytes;
            }
            if ((i3 & 2) != 0) {
                i = budgetResult.compressedCount;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                i2 = budgetResult.droppedCount;
            }
            int i5 = i2;
            if ((i3 & 8) != 0) {
                j = budgetResult.totalBytes;
            }
            return budgetResult.copy(list, i4, i5, j);
        }

        public final List<byte[]> component1() {
            return this.keptBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCompressedCount() {
            return this.compressedCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDroppedCount() {
            return this.droppedCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final BudgetResult copy(List<byte[]> keptBytes, int compressedCount, int droppedCount, long totalBytes) {
            Intrinsics.checkNotNullParameter(keptBytes, "keptBytes");
            return new BudgetResult(keptBytes, compressedCount, droppedCount, totalBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BudgetResult)) {
                return false;
            }
            BudgetResult budgetResult = (BudgetResult) other;
            return Intrinsics.areEqual(this.keptBytes, budgetResult.keptBytes) && this.compressedCount == budgetResult.compressedCount && this.droppedCount == budgetResult.droppedCount && this.totalBytes == budgetResult.totalBytes;
        }

        public int hashCode() {
            return (((((this.keptBytes.hashCode() * 31) + Integer.hashCode(this.compressedCount)) * 31) + Integer.hashCode(this.droppedCount)) * 31) + Long.hashCode(this.totalBytes);
        }

        public String toString() {
            return "BudgetResult(keptBytes=" + this.keptBytes + ", compressedCount=" + this.compressedCount + ", droppedCount=" + this.droppedCount + ", totalBytes=" + this.totalBytes + ")";
        }

        public BudgetResult(List<byte[]> keptBytes, int compressedCount, int droppedCount, long totalBytes) {
            Intrinsics.checkNotNullParameter(keptBytes, "keptBytes");
            this.keptBytes = keptBytes;
            this.compressedCount = compressedCount;
            this.droppedCount = droppedCount;
            this.totalBytes = totalBytes;
        }

        public final List<byte[]> getKeptBytes() {
            return this.keptBytes;
        }

        public final int getCompressedCount() {
            return this.compressedCount;
        }

        public final int getDroppedCount() {
            return this.droppedCount;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final boolean getMutated() {
            return this.compressedCount > 0 || this.droppedCount > 0;
        }
    }

    public final BudgetResult applyMessageBudget(List<byte[]> bytesIn) {
        byte[] c;
        Intrinsics.checkNotNullParameter(bytesIn, "bytesIn");
        if (bytesIn.isEmpty()) {
            return new BudgetResult(CollectionsKt.emptyList(), 0, 0, 0L);
        }
        ArrayList kept = new ArrayList(bytesIn.size());
        int compressed = 0;
        int dropped = 0;
        long running = 0;
        for (byte[] part : bytesIn) {
            if (estimatedBase64Length(part.length) > MAX_PER_IMAGE_BYTES) {
                c = compressUnderBudget(part, MAX_PER_IMAGE_RAW_BYTES);
                if (c.length != part.length) {
                    compressed++;
                }
            } else {
                c = part;
            }
            long sizedOnWire = estimatedBase64Length(c.length);
            if (running + sizedOnWire > 26214400) {
                dropped++;
            } else {
                kept.add(c);
                running += sizedOnWire;
            }
        }
        if (dropped > 0 || compressed > 0) {
            AppLogger.INSTANCE.info(TAG, "applyMessageBudget: in=" + bytesIn.size() + " kept=" + kept.size() + " compressed=" + compressed + " dropped=" + dropped + " total=" + running + "B");
        }
        return new BudgetResult(kept, compressed, dropped, running);
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$ImagePartId;", "", "identityHash", "", "constructor-impl", "(I)I", "getIdentityHash", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class ImagePartId {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int identityHash;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ ImagePartId m10118boximpl(int i) {
            return new ImagePartId(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m10119constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m10120equalsimpl(int i, Object obj) {
            return (obj instanceof ImagePartId) && i == ((ImagePartId) obj).m10124unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m10121equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m10122hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m10123toStringimpl(int i) {
            return "ImagePartId(identityHash=" + i + ")";
        }

        public boolean equals(Object obj) {
            return m10120equalsimpl(this.identityHash, obj);
        }

        public int hashCode() {
            return m10122hashCodeimpl(this.identityHash);
        }

        public String toString() {
            return m10123toStringimpl(this.identityHash);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m10124unboximpl() {
            return this.identityHash;
        }

        /* JADX INFO: compiled from: ImageBudget.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$ImagePartId$Companion;", "", "<init>", "()V", "of", "Lcom/openminis/app/provider/ImageBudget$ImagePartId;", "data", "", "of-I-Pgziw", "([B)I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: renamed from: of-I-Pgziw, reason: not valid java name */
            public final int m10125ofIPgziw(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return ImagePartId.m10119constructorimpl(System.identityHashCode(data));
            }
        }

        private /* synthetic */ ImagePartId(int identityHash) {
            this.identityHash = identityHash;
        }

        public final int getIdentityHash() {
            return this.identityHash;
        }
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$BudgetImage;", "", "data", "", "linuxPath", "", "mimeType", "wireBytes", "", "<init>", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getData", "()[B", "getLinuxPath", "()Ljava/lang/String;", "getMimeType", "getWireBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/provider/ImageBudget$BudgetImage;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BudgetImage {
        public static final int $stable = 8;
        private final byte[] data;
        private final String linuxPath;
        private final String mimeType;
        private final Long wireBytes;

        public static /* synthetic */ BudgetImage copy$default(BudgetImage budgetImage, byte[] bArr, String str, String str2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = budgetImage.data;
            }
            if ((i & 2) != 0) {
                str = budgetImage.linuxPath;
            }
            if ((i & 4) != 0) {
                str2 = budgetImage.mimeType;
            }
            if ((i & 8) != 0) {
                l = budgetImage.wireBytes;
            }
            return budgetImage.copy(bArr, str, str2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getWireBytes() {
            return this.wireBytes;
        }

        public final BudgetImage copy(byte[] data, String linuxPath, String mimeType, Long wireBytes) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new BudgetImage(data, linuxPath, mimeType, wireBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BudgetImage)) {
                return false;
            }
            BudgetImage budgetImage = (BudgetImage) other;
            return Intrinsics.areEqual(this.data, budgetImage.data) && Intrinsics.areEqual(this.linuxPath, budgetImage.linuxPath) && Intrinsics.areEqual(this.mimeType, budgetImage.mimeType) && Intrinsics.areEqual(this.wireBytes, budgetImage.wireBytes);
        }

        public int hashCode() {
            return (((((Arrays.hashCode(this.data) * 31) + (this.linuxPath == null ? 0 : this.linuxPath.hashCode())) * 31) + this.mimeType.hashCode()) * 31) + (this.wireBytes != null ? this.wireBytes.hashCode() : 0);
        }

        public String toString() {
            return "BudgetImage(data=" + Arrays.toString(this.data) + ", linuxPath=" + this.linuxPath + ", mimeType=" + this.mimeType + ", wireBytes=" + this.wireBytes + ")";
        }

        public BudgetImage(byte[] data, String linuxPath, String mimeType, Long wireBytes) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.data = data;
            this.linuxPath = linuxPath;
            this.mimeType = mimeType;
            this.wireBytes = wireBytes;
        }

        public /* synthetic */ BudgetImage(byte[] bArr, String str, String str2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, str, str2, (i & 8) != 0 ? null : l);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final Long getWireBytes() {
            return this.wireBytes;
        }
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003Ji\u0010'\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\fHÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "", "droppedIds", "", "Lcom/openminis/app/provider/ImageBudget$ImagePartId;", "droppedPaths", "", "", "keptBytes", "", "elidedBytes", "droppedCount", "", "totalCount", "droppedIndices", "<init>", "(Ljava/util/Set;Ljava/util/Map;JJIILjava/util/Set;)V", "getDroppedIds", "()Ljava/util/Set;", "getDroppedPaths", "()Ljava/util/Map;", "getKeptBytes", "()J", "getElidedBytes", "getDroppedCount", "()I", "getTotalCount", "getDroppedIndices", "mutated", "", "getMutated", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RequestBudgetPlan {
        public static final int $stable = 8;
        private final int droppedCount;
        private final Set<ImagePartId> droppedIds;
        private final Set<Integer> droppedIndices;
        private final Map<ImagePartId, String> droppedPaths;
        private final long elidedBytes;
        private final long keptBytes;
        private final int totalCount;

        public final Set<ImagePartId> component1() {
            return this.droppedIds;
        }

        public final Map<ImagePartId, String> component2() {
            return this.droppedPaths;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getKeptBytes() {
            return this.keptBytes;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getElidedBytes() {
            return this.elidedBytes;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getDroppedCount() {
            return this.droppedCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTotalCount() {
            return this.totalCount;
        }

        public final Set<Integer> component7() {
            return this.droppedIndices;
        }

        public final RequestBudgetPlan copy(Set<ImagePartId> droppedIds, Map<ImagePartId, String> droppedPaths, long keptBytes, long elidedBytes, int droppedCount, int totalCount, Set<Integer> droppedIndices) {
            Intrinsics.checkNotNullParameter(droppedIds, "droppedIds");
            Intrinsics.checkNotNullParameter(droppedPaths, "droppedPaths");
            Intrinsics.checkNotNullParameter(droppedIndices, "droppedIndices");
            return new RequestBudgetPlan(droppedIds, droppedPaths, keptBytes, elidedBytes, droppedCount, totalCount, droppedIndices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBudgetPlan)) {
                return false;
            }
            RequestBudgetPlan requestBudgetPlan = (RequestBudgetPlan) other;
            return Intrinsics.areEqual(this.droppedIds, requestBudgetPlan.droppedIds) && Intrinsics.areEqual(this.droppedPaths, requestBudgetPlan.droppedPaths) && this.keptBytes == requestBudgetPlan.keptBytes && this.elidedBytes == requestBudgetPlan.elidedBytes && this.droppedCount == requestBudgetPlan.droppedCount && this.totalCount == requestBudgetPlan.totalCount && Intrinsics.areEqual(this.droppedIndices, requestBudgetPlan.droppedIndices);
        }

        public int hashCode() {
            return (((((((((((this.droppedIds.hashCode() * 31) + this.droppedPaths.hashCode()) * 31) + Long.hashCode(this.keptBytes)) * 31) + Long.hashCode(this.elidedBytes)) * 31) + Integer.hashCode(this.droppedCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.droppedIndices.hashCode();
        }

        public String toString() {
            return "RequestBudgetPlan(droppedIds=" + this.droppedIds + ", droppedPaths=" + this.droppedPaths + ", keptBytes=" + this.keptBytes + ", elidedBytes=" + this.elidedBytes + ", droppedCount=" + this.droppedCount + ", totalCount=" + this.totalCount + ", droppedIndices=" + this.droppedIndices + ")";
        }

        public RequestBudgetPlan(Set<ImagePartId> droppedIds, Map<ImagePartId, String> droppedPaths, long keptBytes, long elidedBytes, int droppedCount, int totalCount, Set<Integer> droppedIndices) {
            Intrinsics.checkNotNullParameter(droppedIds, "droppedIds");
            Intrinsics.checkNotNullParameter(droppedPaths, "droppedPaths");
            Intrinsics.checkNotNullParameter(droppedIndices, "droppedIndices");
            this.droppedIds = droppedIds;
            this.droppedPaths = droppedPaths;
            this.keptBytes = keptBytes;
            this.elidedBytes = elidedBytes;
            this.droppedCount = droppedCount;
            this.totalCount = totalCount;
            this.droppedIndices = droppedIndices;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RequestBudgetPlan(Set set, Map map, long j, long j2, int i, int i2, Set set2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            Set setEmptySet;
            if ((i3 & 64) == 0) {
                setEmptySet = set2;
            } else {
                setEmptySet = SetsKt.emptySet();
            }
            this(set, map, j, j2, i, i2, setEmptySet);
        }

        public final Set<ImagePartId> getDroppedIds() {
            return this.droppedIds;
        }

        public final Map<ImagePartId, String> getDroppedPaths() {
            return this.droppedPaths;
        }

        public final long getKeptBytes() {
            return this.keptBytes;
        }

        public final long getElidedBytes() {
            return this.elidedBytes;
        }

        public final int getDroppedCount() {
            return this.droppedCount;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }

        public final Set<Integer> getDroppedIndices() {
            return this.droppedIndices;
        }

        public final boolean getMutated() {
            return this.droppedCount > 0;
        }
    }

    public static /* synthetic */ RequestBudgetPlan planRequestBudget$default(ImageBudget imageBudget, List list, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 26214400;
        }
        return imageBudget.planRequestBudget(list, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        r8 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RequestBudgetPlan planRequestBudget(List<BudgetImage> images, long maxBytes) {
        long jMin;
        List<BudgetImage> images2 = images;
        Intrinsics.checkNotNullParameter(images2, "images");
        if (images.isEmpty()) {
            return new RequestBudgetPlan(SetsKt.emptySet(), MapsKt.emptyMap(), 0L, 0L, 0, 0, null, 64, null);
        }
        HashSet dropped = new HashSet();
        HashMap droppedPaths = new HashMap();
        HashSet droppedIndices = new HashSet();
        long kept = 0;
        long effectiveSize = 0;
        int size = images2.size() - 1;
        if (size >= 0) {
            while (true) {
                int index = size;
                size--;
                BudgetImage img = images2.get(index);
                int id = ImagePartId.INSTANCE.m10125ofIPgziw(img.getData());
                Long wireBytes = img.getWireBytes();
                if (wireBytes != null) {
                    jMin = wireBytes.longValue();
                } else {
                    long elided = estimatedBase64Length(img.getData().length);
                    jMin = Math.min(elided, MAX_PER_IMAGE_BYTES);
                }
                long effectiveSize2 = jMin;
                if (kept + effectiveSize2 <= maxBytes) {
                    kept += effectiveSize2;
                } else {
                    dropped.add(ImagePartId.m10118boximpl(id));
                    droppedPaths.put(ImagePartId.m10118boximpl(id), img.getLinuxPath());
                    droppedIndices.add(Integer.valueOf(index));
                    effectiveSize += effectiveSize2;
                }
                if (size < 0) {
                    break;
                }
                effectiveSize = effectiveSize;
                images2 = images;
            }
        }
        if (!dropped.isEmpty()) {
            AppLogger.INSTANCE.info(TAG, "planRequestBudget: in=" + images.size() + " kept=" + (images.size() - dropped.size()) + " dropped=" + dropped.size() + " keptBytes=" + kept + "B elidedBytes=" + effectiveSize + "B cap=" + maxBytes + "B");
        }
        return new RequestBudgetPlan(dropped, droppedPaths, kept, effectiveSize, droppedIndices.size(), images.size(), droppedIndices);
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/provider/ImageBudget$RequestBudgetApplied;", "", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "plan", "Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "<init>", "(Ljava/util/List;Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;)V", "getMessages", "()Ljava/util/List;", "getPlan", "()Lcom/openminis/app/provider/ImageBudget$RequestBudgetPlan;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RequestBudgetApplied {
        public static final int $stable = 8;
        private final List<LLMMessage> messages;
        private final RequestBudgetPlan plan;

        public RequestBudgetApplied(List<LLMMessage> messages, RequestBudgetPlan plan) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            this.messages = messages;
            this.plan = plan;
        }

        public final List<LLMMessage> getMessages() {
            return this.messages;
        }

        public final RequestBudgetPlan getPlan() {
            return this.plan;
        }
    }

    /* JADX INFO: compiled from: ImageBudget.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"com/openminis/app/provider/ImageBudget$applyRequestBudget$ImageRef", "", "msgIdx", "", "partIdx", Verifier.IMAGE, "Lcom/openminis/app/provider/ImageBudget$BudgetImage;", "<init>", "(IILcom/openminis/app/provider/ImageBudget$BudgetImage;)V", "getMsgIdx", "()I", "getPartIdx", "getImage", "()Lcom/openminis/app/provider/ImageBudget$BudgetImage;", "component1", "component2", "component3", "copy", "(IILcom/openminis/app/provider/ImageBudget$BudgetImage;)Lcom/openminis/app/provider/ImageBudget$applyRequestBudget$ImageRef;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImageRef {
        private final BudgetImage image;
        private final int msgIdx;
        private final int partIdx;

        public static /* synthetic */ ImageRef copy$default(ImageRef imageRef, int i, int i2, BudgetImage budgetImage, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = imageRef.msgIdx;
            }
            if ((i3 & 2) != 0) {
                i2 = imageRef.partIdx;
            }
            if ((i3 & 4) != 0) {
                budgetImage = imageRef.image;
            }
            return imageRef.copy(i, i2, budgetImage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMsgIdx() {
            return this.msgIdx;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPartIdx() {
            return this.partIdx;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final BudgetImage getImage() {
            return this.image;
        }

        public final ImageRef copy(int msgIdx, int partIdx, BudgetImage image) {
            Intrinsics.checkNotNullParameter(image, "image");
            return new ImageRef(msgIdx, partIdx, image);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageRef)) {
                return false;
            }
            ImageRef imageRef = (ImageRef) other;
            return this.msgIdx == imageRef.msgIdx && this.partIdx == imageRef.partIdx && Intrinsics.areEqual(this.image, imageRef.image);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.msgIdx) * 31) + Integer.hashCode(this.partIdx)) * 31) + this.image.hashCode();
        }

        public String toString() {
            return "ImageRef(msgIdx=" + this.msgIdx + ", partIdx=" + this.partIdx + ", image=" + this.image + ")";
        }

        public ImageRef(int msgIdx, int partIdx, BudgetImage image) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.msgIdx = msgIdx;
            this.partIdx = partIdx;
            this.image = image;
        }

        public final BudgetImage getImage() {
            return this.image;
        }

        public final int getMsgIdx() {
            return this.msgIdx;
        }

        public final int getPartIdx() {
            return this.partIdx;
        }
    }

    private static final BudgetImage applyRequestBudget$measured(byte[] data, String mime, String path) {
        UploadImage it = INSTANCE.prepareForUpload(data, mime);
        return new BudgetImage(data, path, mime, Long.valueOf(it != null ? INSTANCE.estimatedBase64Length(it.getBytes().length) : 0L));
    }

    public final RequestBudgetApplied applyRequestBudget(List<LLMMessage> messages, Function0<? extends File> resolveAttachmentsRoot) {
        AgentContentPart.ToolResult toolResultCopy$default;
        Object answer$iv$iv$iv;
        int $i$f$forEachIndexed;
        Iterator it;
        Object item$iv;
        byte[] img;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(resolveAttachmentsRoot, "resolveAttachmentsRoot");
        List<ImageRef> images = new ArrayList();
        List<LLMMessage> $this$forEachIndexed$iv = messages;
        int $i$f$forEachIndexed2 = 0;
        int index$iv = 0;
        Iterator it2 = $this$forEachIndexed$iv.iterator();
        while (it2.hasNext()) {
            Object item$iv2 = it2.next();
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int index$iv3 = 0;
            for (Object item$iv3 : ((LLMMessage) item$iv2).getContentParts()) {
                int index$iv4 = index$iv3 + 1;
                if (index$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AgentContentPart part = (AgentContentPart) item$iv3;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                if (part instanceof AgentContentPart.ImageData) {
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it2;
                    item$iv = item$iv2;
                    images.add(new ImageRef(index$iv, index$iv3, applyRequestBudget$measured(((AgentContentPart.ImageData) part).getData(), ((AgentContentPart.ImageData) part).getMimeType(), ((AgentContentPart.ImageData) part).getLinuxPath())));
                } else {
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it2;
                    item$iv = item$iv2;
                    if ((part instanceof AgentContentPart.ToolResult) && (img = ((AgentContentPart.ToolResult) part).getImageData()) != null) {
                        String imageMimeType = ((AgentContentPart.ToolResult) part).getImageMimeType();
                        if (imageMimeType == null) {
                            imageMimeType = Utils.MIME_TYPE_JPEG;
                        }
                        images.add(new ImageRef(index$iv, index$iv3, applyRequestBudget$measured(img, imageMimeType, ((AgentContentPart.ToolResult) part).getImageLinuxPath())));
                    }
                }
                index$iv3 = index$iv4;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                it2 = it;
                item$iv2 = item$iv;
            }
            index$iv = index$iv2;
        }
        if (images.isEmpty()) {
            return new RequestBudgetApplied(messages, null);
        }
        ImageBudget imageBudget = INSTANCE;
        List $this$map$iv = images;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ImageRef it3 = (ImageRef) item$iv$iv;
            destination$iv$iv.add(it3.getImage());
        }
        RequestBudgetPlan plan = planRequestBudget$default(imageBudget, (List) destination$iv$iv, 0L, 2, null);
        if (!plan.getMutated()) {
            return new RequestBudgetApplied(messages, null);
        }
        File attachmentsRoot = resolveAttachmentsRoot.invoke();
        HashMap resolvedPaths = new HashMap();
        int i = 0;
        for (ImageRef ref : images) {
            int id = i;
            i++;
            if (plan.getDroppedIndices().contains(Integer.valueOf(id))) {
                String existing = ref.getImage().getLinuxPath();
                if (existing != null) {
                    resolvedPaths.put(Integer.valueOf(id), existing);
                } else if (attachmentsRoot != null) {
                    resolvedPaths.put(Integer.valueOf(id), INSTANCE.ensureSpillover(attachmentsRoot, ref.getImage().getData(), ref.getImage().getMimeType()));
                } else {
                    resolvedPaths.put(Integer.valueOf(id), null);
                }
            }
        }
        Iterable $this$groupBy$iv = CollectionsKt.withIndex(images);
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            IndexedValue it4 = (IndexedValue) element$iv$iv;
            Integer numValueOf = Integer.valueOf(((ImageRef) it4.getValue()).getMsgIdx());
            Object value$iv$iv$iv = destination$iv$iv2.get(numValueOf);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv2.put(numValueOf, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map byMsg = destination$iv$iv2;
        List mutated = CollectionsKt.toMutableList((Collection) messages);
        for (Map.Entry entry : byMsg.entrySet()) {
            int mi = ((Number) entry.getKey()).intValue();
            List<IndexedValue> refs = (List) entry.getValue();
            LLMMessage msg = (LLMMessage) mutated.get(mi);
            List newParts = CollectionsKt.toMutableList((Collection) msg.getContentParts());
            for (IndexedValue indexedValue : refs) {
                int id2 = indexedValue.getIndex();
                ImageRef ref2 = (ImageRef) indexedValue.component2();
                if (plan.getDroppedIndices().contains(Integer.valueOf(id2))) {
                    String path = (String) resolvedPaths.get(Integer.valueOf(id2));
                    List images2 = images;
                    AgentContentPart.Text placeholder = new AgentContentPart.Text(INSTANCE.elidedImagePlaceholder(path));
                    AgentContentPart originalPart = (AgentContentPart) newParts.get(ref2.getPartIdx());
                    Map byMsg2 = byMsg;
                    int partIdx = ref2.getPartIdx();
                    File attachmentsRoot2 = attachmentsRoot;
                    if (originalPart instanceof AgentContentPart.ImageData) {
                        toolResultCopy$default = placeholder;
                    } else if (originalPart instanceof AgentContentPart.ToolResult) {
                        toolResultCopy$default = AgentContentPart.ToolResult.copy$default((AgentContentPart.ToolResult) originalPart, null, null, ((AgentContentPart.ToolResult) originalPart).getContent() + (((AgentContentPart.ToolResult) originalPart).getContent().length() == 0 ? "" : StringUtils.LF) + INSTANCE.elidedImagePlaceholder(path), false, null, null, null, 75, null);
                    } else {
                        toolResultCopy$default = originalPart;
                    }
                    newParts.set(partIdx, toolResultCopy$default);
                    images = images2;
                    byMsg = byMsg2;
                    attachmentsRoot = attachmentsRoot2;
                    resolvedPaths = resolvedPaths;
                }
            }
            mutated.set(mi, LLMMessage.copy$default(msg, null, null, null, null, newParts, null, null, 111, null));
        }
        return new RequestBudgetApplied(mutated, plan);
    }

    public final String elidedImagePlaceholder(String linuxPath) {
        if (linuxPath != null) {
            return "[image elided to fit 25MB request budget. Original at " + linuxPath + " — re-fetch with `read_image " + linuxPath + "` if you need to see it.]";
        }
        return "[image elided to fit 25MB request budget. Original bytes no longer addressable; ask the user to re-attach if needed.]";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    public final String ensureSpillover(File sessionAttachmentsDir, byte[] data, String mimeType) {
        String ext;
        String string;
        Intrinsics.checkNotNullParameter(sessionAttachmentsDir, "sessionAttachmentsDir");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (data.length == 0) {
            return null;
        }
        String lowerCase = mimeType.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "image/heic":
            case "image/heif":
                ext = "heic";
                break;
            case "image/jpeg":
                ext = "jpg";
                break;
            case "image/webp":
                ext = "webp";
                break;
            case "image/gif":
                ext = "gif";
                break;
            case "image/jpg":
                ext = "jpg";
                break;
            case "image/png":
                ext = "png";
                break;
            default:
                ext = "bin";
                break;
        }
        try {
            MessageDigest md = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            md.update(data);
            byte[] bArrDigest = md.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            string = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.ImageBudget$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageBudget.ensureSpillover$lambda$19(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        } catch (Exception e) {
            string = Integer.toString(System.identityHashCode(data), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        String sha = string;
        File spilloverDir = new File(sessionAttachmentsDir, "spillover");
        if (!spilloverDir.exists()) {
            try {
                spilloverDir.mkdirs();
            } catch (Exception e2) {
                AppLogger.INSTANCE.warning(TAG, "ensureSpillover mkdirs failed: " + e2.getMessage());
                return null;
            }
        }
        File file = new File(spilloverDir, sha + "." + ext);
        if (!file.exists()) {
            try {
                FilesKt.writeBytes(file, data);
            } catch (Exception e3) {
                AppLogger.INSTANCE.warning(TAG, "ensureSpillover write failed: " + e3.getMessage());
                return null;
            }
        }
        return "/var/minis/attachments/spillover/" + sha + "." + ext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ensureSpillover$lambda$19(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
