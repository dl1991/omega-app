package com.openminis.app.speech.correction;

import android.content.Context;
import android.util.Log;
import com.openminis.app.R;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VocabularyFilter.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0002\u0010\nR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/speech/correction/BackgroundWordFrequency;", "", "ranks", "", "", "", "<init>", "(Ljava/util/Map;)V", "rank", "of", "(Ljava/lang/String;)Ljava/lang/Integer;", "size", "getSize", "()I", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackgroundWordFrequency {
    private static final String TAG = "BackgroundWordFreq";
    private static volatile BackgroundWordFrequency instance;
    private final Map<String, Integer> ranks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ BackgroundWordFrequency(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    private BackgroundWordFrequency(Map<String, Integer> map) {
        this.ranks = map;
    }

    public final Integer rank(String of) {
        Intrinsics.checkNotNullParameter(of, "of");
        return this.ranks.get(of);
    }

    public final int getSize() {
        return this.ranks.size();
    }

    /* JADX INFO: compiled from: VocabularyFilter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J'\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0000¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/BackgroundWordFrequency$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/openminis/app/speech/correction/BackgroundWordFrequency;", "getInstance", "context", "Landroid/content/Context;", "load", "parse", "", "", "lines", "Lkotlin/sequences/Sequence;", "parse$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackgroundWordFrequency getInstance(Context context) {
            BackgroundWordFrequency it;
            Intrinsics.checkNotNullParameter(context, "context");
            BackgroundWordFrequency it2 = BackgroundWordFrequency.instance;
            if (it2 != null) {
                return it2;
            }
            synchronized (this) {
                it = BackgroundWordFrequency.instance;
                if (it == null) {
                    Companion companion = BackgroundWordFrequency.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    it = companion.load(applicationContext);
                    Companion companion2 = BackgroundWordFrequency.INSTANCE;
                    BackgroundWordFrequency.instance = it;
                }
            }
            return it;
        }

        private final BackgroundWordFrequency load(Context context) {
            Object objM13175constructorimpl;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion $this$load_u24lambda_u244 = this;
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.zh_background_wordfreq);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
                Reader $this$useLines$iv = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                BufferedReader bufferedReader = $this$useLines$iv instanceof BufferedReader ? (BufferedReader) $this$useLines$iv : new BufferedReader($this$useLines$iv, 8192);
                try {
                    BufferedReader it$iv = bufferedReader;
                    Map<String, Integer> map = $this$load_u24lambda_u244.parse$app_githubDebug(TextStreamsKt.lineSequence(it$iv));
                    CloseableKt.closeFinally(bufferedReader, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(map);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(BackgroundWordFrequency.TAG, "word-frequency list unavailable — every term scores as rare", it);
                objM13175constructorimpl = MapsKt.emptyMap();
            }
            Map map2 = (Map) objM13175constructorimpl;
            Log.i(BackgroundWordFrequency.TAG, "loaded " + map2.size() + " background terms");
            return new BackgroundWordFrequency(map2, defaultConstructorMarker);
        }

        public final Map<String, Integer> parse$app_githubDebug(Sequence<String> lines) {
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(lines, "lines");
            HashMap out = new HashMap();
            for (String raw : lines) {
                String line = StringsKt.trim((CharSequence) raw).toString();
                if (!(line.length() == 0) && !StringsKt.startsWith$default(line, "#", false, 2, (Object) null)) {
                    Iterable $this$filter$iv = StringsKt.split$default((CharSequence) line, new char[]{' ', '\t'}, false, 0, 6, (Object) null);
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it = (String) element$iv$iv;
                        if (it.length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    List parts = (List) destination$iv$iv;
                    if (parts.size() == 2 && (intOrNull = StringsKt.toIntOrNull((String) parts.get(1))) != null) {
                        int rank = intOrNull.intValue();
                        out.put(parts.get(0), Integer.valueOf(rank));
                    }
                }
            }
            return out;
        }
    }
}
