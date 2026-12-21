package com.openminis.app.shared;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextSegmenter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nJ \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000e0\t2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/shared/TextSegmenter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "jieba", "Lcom/openminis/app/shared/JiebaEngine;", "segment", "", "", "text", "segmentForSearch", "posTag", "Lkotlin/Pair;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextSegmenter {
    public static final double CHINESE_THRESHOLD = 0.5d;
    public static final int KANA_RANGE_END = 12543;
    public static final int KANA_RANGE_START = 12352;
    public static final int SAMPLE_WINDOW = 200;
    private static volatile TextSegmenter instance;
    private final JiebaEngine jieba;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ TextSegmenter(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private TextSegmenter(Context context) {
        this.jieba = new JiebaEngine(context);
    }

    public final List<String> segment(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return CollectionsKt.emptyList();
        }
        if (INSTANCE.isMajorityChinese$app_githubDebug(text)) {
            List<String> listSegment = this.jieba.segment(text);
            if (listSegment.isEmpty()) {
                listSegment = SystemSegmentEngine.INSTANCE.segment(text);
            }
            return listSegment;
        }
        return SystemSegmentEngine.INSTANCE.segment(text);
    }

    public final List<String> segmentForSearch(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return CollectionsKt.emptyList();
        }
        if (INSTANCE.isMajorityChinese$app_githubDebug(text)) {
            List<String> listSegmentForSearch = this.jieba.segmentForSearch(text);
            if (listSegmentForSearch.isEmpty()) {
                listSegmentForSearch = SystemSegmentEngine.INSTANCE.segmentForSearch(text);
            }
            return listSegmentForSearch;
        }
        return SystemSegmentEngine.INSTANCE.segmentForSearch(text);
    }

    public final List<Pair<String, String>> posTag(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text) || !INSTANCE.isMajorityChinese$app_githubDebug(text)) {
            return CollectionsKt.emptyList();
        }
        return this.jieba.posTag(text);
    }

    /* JADX INFO: compiled from: TextSegmenter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/shared/TextSegmenter$Companion;", "", "<init>", "()V", "SAMPLE_WINDOW", "", "CHINESE_THRESHOLD", "", "KANA_RANGE_START", "KANA_RANGE_END", "instance", "Lcom/openminis/app/shared/TextSegmenter;", "getInstance", "context", "Landroid/content/Context;", "isMajorityChinese", "", "text", "", "isMajorityChinese$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TextSegmenter getInstance(Context context) {
            TextSegmenter it;
            Intrinsics.checkNotNullParameter(context, "context");
            TextSegmenter textSegmenter = TextSegmenter.instance;
            if (textSegmenter == null) {
                synchronized (this) {
                    it = TextSegmenter.instance;
                    if (it == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        it = new TextSegmenter(applicationContext, null);
                        Companion companion = TextSegmenter.INSTANCE;
                        TextSegmenter.instance = it;
                    }
                }
                return it;
            }
            return textSegmenter;
        }

        public final boolean isMajorityChinese$app_githubDebug(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            int hanCount = 0;
            int nonSpaceCount = 0;
            int seen = 0;
            int length = text.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                char ch = text.charAt(i);
                if (seen >= 200) {
                    break;
                }
                seen++;
                if (12352 <= ch && ch < 12544) {
                    return false;
                }
                if (!CharsKt.isWhitespace(ch)) {
                    nonSpaceCount++;
                    if (19968 <= ch && ch < 40960) {
                        hanCount++;
                    }
                }
                i++;
            }
            return nonSpaceCount != 0 && ((double) hanCount) / ((double) nonSpaceCount) >= 0.5d;
        }
    }
}
