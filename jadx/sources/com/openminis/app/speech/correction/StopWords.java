package com.openminis.app.speech.correction;

import androidx.core.text.util.LocalePreferences;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.navigation.Routes;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Languages;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: compiled from: VocabularyFilter.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/speech/correction/StopWords;", "", "<init>", "()V", LocalePreferences.CalendarType.CHINESE, "", "", "getChinese", "()Ljava/util/Set;", "english", "getEnglish", "contains", "", "term", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopWords {
    public static final StopWords INSTANCE = new StopWords();
    private static final Set<String> chinese = SetsKt.setOf((Object[]) new String[]{"的", "了", "是", "我", "你", "他", "她", "它", "我们", "你们", "他们", "这", "那", "这个", "那个", "什么", "怎么", "为什么", "哪里", "谁", "有", "没有", "不", "也", "都", "很", "太", "就", "还", "又", "再", "才", "只", "可以", "能", "会", "要", "想", "需要", "应该", "可能", "或者", "但是", "因为", "所以", "然后", "而且", "不过", "虽然", "如果", "继续", "好的", "嗯", "就是", "其实", "反正", "一下", "一点", "一样", "一起", "现在", "今天", "明天", "昨天", "说", "讲", "看", "听", "做", "用", "给", "让", "把", "被", "在", "和", "与", "对"});
    private static final Set<String> english = SetsKt.setOf((Object[]) new String[]{"the", "a", "an", "and", "or", "but", "if", "then", "than", "that", "this", "these", "those", "is", "are", "was", "were", "be", "been", "being", "am", "do", "does", "did", "done", "have", "has", "had", "can", "could", "will", "would", "shall", "should", "may", "might", "must", "i", "you", "he", "she", "it", "we", "they", "me", "him", "her", "us", "them", "my", "your", "his", "its", "our", "their", "to", "of", "in", "on", MainScreenWatch.KEY_AT, "by", "for", "with", MainScreenWatch.KEY_FROM, "into", Routes.ABOUT, "as", "not", BooleanUtils.NO, BooleanUtils.YES, "ok", "okay", "so", "just", "very", "too", "also", "only", "what", "which", "who", "when", "where", "why", "how", "there", "here", "some", Languages.ANY, "all", "more", "most", "one", "two", "get", "got", "let", "make", "made", "use", "used", "like", "want", "need", "please", "thanks", "thank", "hi", "hello", MainScreenWatch.KEY_NOW, "still", "even", "up", "out", "over"});
    public static final int $stable = 8;

    private StopWords() {
    }

    public final Set<String> getChinese() {
        return chinese;
    }

    public final Set<String> getEnglish() {
        return english;
    }

    public final boolean contains(String term) {
        Intrinsics.checkNotNullParameter(term, "term");
        if (!chinese.contains(term)) {
            Set<String> set = english;
            String lowerCase = term.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }
}
