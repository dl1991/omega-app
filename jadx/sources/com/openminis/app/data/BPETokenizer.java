package com.openminis.app.data;

import android.content.Context;
import android.util.Base64;
import com.openminis.app.provider.ImageBudget;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BPETokenizer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0011J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u001c\u001a\u00020\u00142\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u00050\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/data/BPETokenizer;", "", "<init>", "()V", "TOKENS_PER_MESSAGE", "", "TOKENS_PER_REPLY", "IMAGE_GRID", "IMAGE_MAX_EDGE", "IMAGE_MIN_TOKENS", "IMAGE_FAILURE_FALLBACK", "encoder", "", "", "", "countTokens", "text", "", "countImageTokens", "data", "", "loadVocabularyFromAssets", "", "context", "Landroid/content/Context;", "fileName", "heuristicTokenCount", "bpeEncode", "bytes", "vocab", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BPETokenizer {
    private static final int IMAGE_FAILURE_FALLBACK = 1000;
    private static final int IMAGE_GRID = 32;
    private static final int IMAGE_MAX_EDGE = 2048;
    private static final int IMAGE_MIN_TOKENS = 85;
    public static final int TOKENS_PER_MESSAGE = 3;
    public static final int TOKENS_PER_REPLY = 3;
    private static volatile Map<List<Byte>, Integer> encoder;
    public static final BPETokenizer INSTANCE = new BPETokenizer();
    public static final int $stable = 8;

    private BPETokenizer() {
    }

    public final int countTokens(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return 0;
        }
        Map<List<Byte>, Integer> map = encoder;
        if (map == null) {
            return heuristicTokenCount(text);
        }
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bpeEncode(bytes, map).size();
    }

    public final int countImageTokens(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length == 0) {
            return 0;
        }
        Pair<Integer, Integer> pairBounds = ImageBudget.INSTANCE.getCodec$app_githubDebug().bounds(data);
        int outWidth = pairBounds.component1().intValue();
        int outHeight = pairBounds.component2().intValue();
        float w = outWidth;
        float h = outHeight;
        if (w <= 0.0f || h <= 0.0f) {
            return 1000;
        }
        float longEdge = Math.max(w, h);
        float scale = longEdge > 2048.0f ? 2048 / longEdge : 1.0f;
        float scaledW = w * scale;
        float scaledH = h * scale;
        float f = 32;
        int tokens = (int) (((float) Math.ceil(scaledW / f)) * ((float) Math.ceil(scaledH / f)));
        return Math.max(85, tokens);
    }

    public static /* synthetic */ boolean loadVocabularyFromAssets$default(BPETokenizer bPETokenizer, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "cl100k_base.tiktoken";
        }
        return bPETokenizer.loadVocabularyFromAssets(context, str);
    }

    public final boolean loadVocabularyFromAssets(Context context, String fileName) {
        boolean z;
        Object objM13175constructorimpl;
        String str = "substring(...)";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (encoder != null) {
            return true;
        }
        int rank = 0;
        try {
            HashMap dict = new HashMap(100300);
            InputStream inputStreamOpen = context.getAssets().open(fileName);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            Reader $this$useLines$iv = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            BufferedReader bufferedReader = $this$useLines$iv instanceof BufferedReader ? (BufferedReader) $this$useLines$iv : new BufferedReader($this$useLines$iv, 8192);
            try {
                BufferedReader it$iv = bufferedReader;
                for (String line : TextStreamsKt.lineSequence(it$iv)) {
                    int space = StringsKt.indexOf$default((CharSequence) line, ' ', 0, false, 6, (Object) null);
                    if (space > 0) {
                        BPETokenizer bPETokenizer = INSTANCE;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            String strSubstring = line.substring(rank, space);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, str);
                            objM13175constructorimpl = Result.m13175constructorimpl(Base64.decode(strSubstring, 2));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        byte[] decoded = (byte[]) objM13175constructorimpl;
                        if (decoded == null) {
                            rank = 0;
                        } else {
                            String strSubstring2 = line.substring(space + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, str);
                            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) strSubstring2).toString());
                            if (intOrNull != null) {
                                int rank2 = intOrNull.intValue();
                                dict.put(ArraysKt.toList(decoded), Integer.valueOf(rank2));
                                str = str;
                                rank = 0;
                            } else {
                                rank = 0;
                            }
                        }
                    } else {
                        rank = 0;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                if (dict.isEmpty()) {
                    z = false;
                } else {
                    encoder = dict;
                    z = true;
                }
                return z;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception e) {
            return false;
        }
    }

    private final int heuristicTokenCount(String text) {
        int cp = 0;
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i < text.length()) {
                cp++;
                if (Character.isHighSurrogate(text.charAt(i)) && i + 1 < text.length()) {
                    i2 = 2;
                }
                i += i2;
            } else {
                return Math.max(1, cp / 3);
            }
        }
    }

    private final List<Integer> bpeEncode(byte[] bytes, Map<List<Byte>, Integer> vocab) {
        int rank;
        char c = 0;
        if (bytes.length == 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList segments = new ArrayList(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            segments.add(new int[]{i, i + 1});
        }
        while (i > 1) {
            int minRank = Integer.MAX_VALUE;
            int minIdx = -1;
            int size = segments.size() - 1;
            for (int i2 = 0; i2 < size; i2++) {
                int start = ((int[]) segments.get(i2))[0];
                int end = ((int[]) segments.get(i2 + 1))[1];
                Integer num = vocab.get(ArraysKt.toList(ArraysKt.sliceArray(bytes, RangesKt.until(start, end))));
                if (num != null && (rank = num.intValue()) < minRank) {
                    minRank = rank;
                    minIdx = i2;
                }
            }
            if (minIdx < 0) {
                break;
            }
            segments.set(minIdx, new int[]{((int[]) segments.get(minIdx))[0], ((int[]) segments.get(minIdx + 1))[1]});
            segments.remove(minIdx + 1);
        }
        ArrayList $this$mapNotNull$iv = segments;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            int[] seg = (int[]) element$iv$iv$iv;
            ArrayList segments2 = segments;
            Integer num2 = vocab.get(ArraysKt.toList(ArraysKt.sliceArray(bytes, RangesKt.until(seg[c], seg[1]))));
            if (num2 != null) {
                destination$iv$iv.add(num2);
            }
            segments = segments2;
            c = 0;
        }
        return (List) destination$iv$iv;
    }
}
