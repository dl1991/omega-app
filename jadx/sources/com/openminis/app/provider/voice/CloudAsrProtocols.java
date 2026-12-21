package com.openminis.app.provider.voice;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CloudAsrProtocols.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u0007J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eJ\u0010\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eJ \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u000eJ\u0010\u0010!\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007J*\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/provider/voice/CloudAsrProtocols;", "", "<init>", "()V", "PCM_RATE", "", "pcm16kMono", "", "wav", "XUNFEI_SEGMENT_BYTES", "XUNFEI_CHUNK_BYTES", "XUNFEI_CHUNK_INTERVAL_MS", "", "xunfeiLanguage", "", "tag", "xunfeiSegments", "", "pcm", "xunfeiFrames", "appId", "language", "BAILIAN_ASR_MODEL", "bailianModel", "requested", "bailianBody", "Lorg/json/JSONObject;", "model", "bailianParse", "Lkotlin/Pair;", "", ChatSearchUnits.BODY, "DOUBAO_FLASH_RESOURCE", "doubaoResource", "doubaoBody", "doubaoFailure", "statusCode", "message", "httpCode", "resource", "XunfeiResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudAsrProtocols {
    public static final int $stable = 0;
    public static final String BAILIAN_ASR_MODEL = "qwen3-asr-flash";
    public static final String DOUBAO_FLASH_RESOURCE = "volc.bigasr.auc_turbo";
    public static final CloudAsrProtocols INSTANCE = new CloudAsrProtocols();
    public static final int PCM_RATE = 16000;
    public static final int XUNFEI_CHUNK_BYTES = 2560;
    public static final long XUNFEI_CHUNK_INTERVAL_MS = 40;
    public static final int XUNFEI_SEGMENT_BYTES = 1760000;

    private CloudAsrProtocols() {
    }

    public final byte[] pcm16kMono(byte[] wav) {
        float f;
        Intrinsics.checkNotNullParameter(wav, "wav");
        byte[] bArr = null;
        if (wav.length >= 12) {
            int i = 4;
            if (Intrinsics.areEqual(new String(wav, 0, 4, Charsets.US_ASCII), "RIFF")) {
                if (!Intrinsics.areEqual(new String(wav, 8, 4, Charsets.US_ASCII), "WAVE")) {
                    return null;
                }
                ByteBuffer buf = ByteBuffer.wrap(wav).order(ByteOrder.LITTLE_ENDIAN);
                int format = 0;
                int rate = 0;
                int bits = 0;
                int bits2 = 0;
                int dataStart = -1;
                int dataLen = 0;
                int pos = 12;
                while (true) {
                    if (pos + 8 > wav.length) {
                        break;
                    }
                    String id = new String(wav, pos, i, Charsets.US_ASCII);
                    int len = buf.getInt(pos + 4);
                    int body = pos + 8;
                    if (len < 0) {
                        return bArr;
                    }
                    if (Intrinsics.areEqual(id, "fmt ") && body + 16 <= wav.length) {
                        format = buf.getShort(body) & 65535;
                        int channels = buf.getShort(body + 2) & UShort.MAX_VALUE;
                        int rate2 = buf.getInt(body + 4);
                        int rate3 = body + 14;
                        int bits3 = buf.getShort(rate3) & UShort.MAX_VALUE;
                        if (format == 65534 && len >= 26 && body + 26 <= wav.length) {
                            format = buf.getShort(body + 24) & 65535;
                            bits2 = bits3;
                            bits = rate2;
                            rate = channels;
                        } else {
                            bits2 = bits3;
                            bits = rate2;
                            rate = channels;
                        }
                    } else if (Intrinsics.areEqual(id, "data")) {
                        Long lValueOf = Long.valueOf(len);
                        long it = lValueOf.longValue();
                        if ((it > 0 ? 1 : 0) == 0) {
                            lValueOf = null;
                        }
                        dataLen = (int) Math.min(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE, wav.length - body);
                        dataStart = body;
                        break;
                    }
                    pos = body + len + (len & 1);
                    dataLen = dataLen;
                    bArr = null;
                    i = 4;
                }
                boolean isInt16 = format == 1 && bits2 == 16;
                boolean isFloat32 = format == 3 && bits2 == 32;
                if (dataStart < 0 || rate <= 0 || bits <= 0) {
                    return null;
                }
                if (!isInt16 && !isFloat32) {
                    return null;
                }
                int frameBytes = (rate * bits2) / 8;
                int frames = dataLen / frameBytes;
                float[] mono = new float[frames];
                for (int f2 = 0; f2 < frames; f2++) {
                    float sum = 0.0f;
                    int c = 0;
                    while (c < rate) {
                        int at = dataStart + (f2 * frameBytes) + ((c * bits2) / 8);
                        if (isInt16) {
                            int format2 = buf.getShort(at);
                            f = format2 / 32768.0f;
                        } else {
                            f = buf.getFloat(at);
                        }
                        sum += f;
                        c++;
                        format = format;
                    }
                    mono[f2] = sum / rate;
                }
                int outFrames = bits == 16000 ? frames : (int) ((((long) frames) * ((long) 16000)) / ((long) bits));
                ByteBuffer out = ByteBuffer.allocate(outFrames * 2).order(ByteOrder.LITTLE_ENDIAN);
                double step = ((double) bits) / ((double) 16000);
                int i2 = 0;
                while (i2 < outFrames) {
                    double x = ((double) i2) * step;
                    double step2 = step;
                    int i0 = RangesKt.coerceAtMost((int) x, frames - 1);
                    boolean isFloat33 = isFloat32;
                    int i1 = RangesKt.coerceAtMost(i0 + 1, frames - 1);
                    int rate4 = bits;
                    float v = mono[i0] + ((mono[i1] - mono[i0]) * ((float) (x - ((double) i0))));
                    out.putShort((short) (RangesKt.coerceIn(v, -1.0f, 1.0f) * 32767.0f));
                    i2++;
                    outFrames = outFrames;
                    step = step2;
                    isFloat32 = isFloat33;
                    bits = rate4;
                    frameBytes = frameBytes;
                }
                return out.array();
            }
        }
        return null;
    }

    public final String xunfeiLanguage(String tag) {
        return Intrinsics.areEqual(VoiceProvider.INSTANCE.iso6391(tag), "en") ? "en_us" : "zh_cn";
    }

    public final List<byte[]> xunfeiSegments(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        if (pcm.length == 0) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.step(ArraysKt.getIndices(pcm), XUNFEI_SEGMENT_BYTES);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(ArraysKt.copyOfRange(pcm, item$iv$iv, Math.min(item$iv$iv + XUNFEI_SEGMENT_BYTES, pcm.length)));
        }
        return (List) destination$iv$iv;
    }

    public final List<String> xunfeiFrames(byte[] pcm, String appId, String language) throws JSONException {
        List chunks;
        String appId2 = appId;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        Intrinsics.checkNotNullParameter(appId2, "appId");
        Intrinsics.checkNotNullParameter(language, "language");
        Base64.Encoder enc = Base64.getEncoder();
        if (pcm.length == 0) {
            chunks = CollectionsKt.listOf(new byte[0]);
        } else {
            Iterable $this$map$iv = RangesKt.step(ArraysKt.getIndices(pcm), XUNFEI_CHUNK_BYTES);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(ArraysKt.copyOfRange(pcm, item$iv$iv, Math.min(item$iv$iv + XUNFEI_CHUNK_BYTES, pcm.length)));
            }
            chunks = (List) destination$iv$iv;
        }
        ArrayList out = new ArrayList(chunks.size() + 1);
        Iterable $this$forEachIndexed$iv = chunks;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            byte[] chunk = (byte[]) item$iv;
            List chunks2 = chunks;
            JSONObject data = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, index$iv == 0 ? 0 : 1).put("format", "audio/L16;rate=16000").put("encoding", "raw").put("audio", enc.encodeToString(chunk));
            JSONObject msg = new JSONObject();
            if (index$iv == 0) {
                msg.put("common", new JSONObject().put("app_id", appId2));
                msg.put("business", new JSONObject().put("language", language).put("domain", "iat").put("accent", "mandarin").put("eos", 10000));
            }
            out.add(msg.put("data", data).toString());
            appId2 = appId;
            index$iv = index$iv2;
            chunks = chunks2;
            enc = enc;
        }
        out.add(new JSONObject().put("data", new JSONObject().put(NotificationCompat.CATEGORY_STATUS, 2)).toString());
        return out;
    }

    /* JADX INFO: compiled from: CloudAsrProtocols.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/voice/CloudAsrProtocols$XunfeiResult;", "", "<init>", "()V", "pieces", "Ljava/util/SortedMap;", "", "", "accept", "", "message", "text", "getText", "()Ljava/lang/String;", "words", "ws", "Lorg/json/JSONArray;", "Failure", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class XunfeiResult {
        public static final int $stable = 8;
        private final SortedMap<Integer, String> pieces = MapsKt.sortedMapOf(new Pair[0]);

        /* JADX INFO: compiled from: CloudAsrProtocols.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/provider/voice/CloudAsrProtocols$XunfeiResult$Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failure extends Exception {
            public static final int $stable = 0;
            private final int code;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(int code, String message) {
                super("iFlytek error " + code + ": " + message);
                Intrinsics.checkNotNullParameter(message, "message");
                this.code = code;
            }

            public final int getCode() {
                return this.code;
            }
        }

        public final boolean accept(String message) throws Failure {
            Object objM13175constructorimpl;
            JSONArray rg;
            int k;
            int iOptInt;
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                Result.Companion companion = Result.INSTANCE;
                XunfeiResult xunfeiResult = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(message));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject json = (JSONObject) objM13175constructorimpl;
            if (json == null) {
                return false;
            }
            int code = json.optInt("code", 0);
            if (code != 0) {
                String strOptString = json.optString("message");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                throw new Failure(code, strOptString);
            }
            JSONObject data = json.optJSONObject("data");
            if (data == null) {
                return false;
            }
            JSONObject result = data.optJSONObject("result");
            if (result != null) {
                int sn = result.optInt("sn", this.pieces.size() + 1);
                if (Intrinsics.areEqual(result.optString("pgs"), "rpl") && (rg = result.optJSONArray("rg")) != null && rg.length() == 2 && (k = rg.optInt(0)) <= (iOptInt = rg.optInt(1))) {
                    while (true) {
                        this.pieces.remove(Integer.valueOf(k));
                        if (k == iOptInt) {
                            break;
                        }
                        k++;
                    }
                }
                this.pieces.put(Integer.valueOf(sn), words(result.optJSONArray("ws")));
            }
            return data.optInt(NotificationCompat.CATEGORY_STATUS, 0) == 2;
        }

        public final String getText() {
            Collection<String> collectionValues = this.pieces.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.joinToString$default(collectionValues, "", null, null, 0, null, null, 62, null);
        }

        private final String words(JSONArray ws) {
            JSONArray jSONArrayOptJSONArray;
            JSONObject jSONObjectOptJSONObject;
            String p0;
            if (ws == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            int length = ws.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject2 = ws.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("cw")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (p0 = jSONObjectOptJSONObject.optString("w")) != null) {
                    sb.append(p0);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    public final String bailianModel(String requested) {
        String id = requested != null ? StringsKt.trim((CharSequence) requested).toString() : null;
        if (id == null) {
            id = "";
        }
        String lowerCase = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, "qwen", false, 2, (Object) null)) {
            String lowerCase2 = id.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "asr", false, 2, (Object) null)) {
                return id;
            }
        }
        return BAILIAN_ASR_MODEL;
    }

    public final JSONObject bailianBody(String model, byte[] wav, String language) throws JSONException {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(wav, "wav");
        JSONObject audio = new JSONObject().put("data", "data:audio/wav;base64," + Base64.getEncoder().encodeToString(wav));
        JSONObject user = new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "input_audio").put("input_audio", audio)));
        JSONObject options = new JSONObject().put("enable_itn", false);
        String it = VoiceProvider.INSTANCE.iso6391(language);
        if (it != null) {
            options.put("language", it);
        }
        JSONObject jSONObjectPut = new JSONObject().put("model", model).put("messages", new JSONArray().put(user)).put("stream", false).put("asr_options", options);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final Pair<String, Double> bailianParse(String body) {
        Object objM13175constructorimpl;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject message;
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            CloudAsrProtocols cloudAsrProtocols = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(body));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Double seconds = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject json = (JSONObject) objM13175constructorimpl;
        if (json == null || (jSONArrayOptJSONArray = json.optJSONArray("choices")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (message = jSONObjectOptJSONObject.optJSONObject("message")) == null || !message.has("content")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("usage");
        if (jSONObjectOptJSONObject2 != null) {
            Double dValueOf = Double.valueOf(jSONObjectOptJSONObject2.optDouble("seconds"));
            double it = dValueOf.doubleValue();
            if (!Double.isNaN(it)) {
                seconds = dValueOf;
            }
        }
        return TuplesKt.to(message.optString("content"), seconds);
    }

    public final String doubaoResource(String model) {
        String it;
        if (model != null && (it = StringsKt.trim((CharSequence) model).toString()) != null) {
            if (!StringsKt.startsWith$default(it, "volc.", false, 2, (Object) null)) {
                it = null;
            }
            if (it != null) {
                return it;
            }
        }
        return DOUBAO_FLASH_RESOURCE;
    }

    public final JSONObject doubaoBody(byte[] wav) throws JSONException {
        Intrinsics.checkNotNullParameter(wav, "wav");
        JSONObject jSONObjectPut = new JSONObject().put("user", new JSONObject().put(HelperHandoff.KEY_UID, "minis_user")).put("audio", new JSONObject().put("data", Base64.getEncoder().encodeToString(wav))).put("request", new JSONObject().put("model_name", "bigmodel").put("enable_itn", true).put("enable_punc", true));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    public final String doubaoFailure(String statusCode, String message, int httpCode, String resource) {
        String it;
        String it2;
        Intrinsics.checkNotNullParameter(resource, "resource");
        String detail = null;
        String code = (statusCode == null || StringsKt.isBlank(statusCode)) ? null : statusCode;
        if (message != null && !StringsKt.isBlank(message)) {
            detail = message;
        }
        if (code != null) {
            String it3 = code;
            it = " (" + it3 + ")";
            if (it == null) {
                it = " (HTTP " + httpCode + ")";
            }
        } else {
            it = " (HTTP " + httpCode + ")";
        }
        if (detail != null) {
            String it4 = detail;
            it2 = ": " + it4;
            if (it2 == null) {
                it2 = "";
            }
        } else {
            it2 = "";
        }
        String head = "Doubao ASR failed" + it + it2;
        if (Intrinsics.areEqual(code, "45000010") || httpCode == 401) {
            return head + ". Check the API Key (Volcengine new console).";
        }
        if (httpCode != 403) {
            boolean z = false;
            if (!(detail != null && StringsKt.contains((CharSequence) detail, (CharSequence) "resource", true))) {
                if (detail != null && StringsKt.contains((CharSequence) detail, (CharSequence) "grant", true)) {
                    z = true;
                }
                if (!z) {
                    return Intrinsics.areEqual(code, "20000003") ? head + ". No speech was detected." : head;
                }
            }
        }
        return head + ". The account may not have the \"" + resource + "\" resource enabled: enable recording file recognition (flash) in the Volcengine console, or enter the resource id you were granted as the model.";
    }
}
