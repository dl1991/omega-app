package com.openminis.app.terminal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MinisUrlMarker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u00072\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/terminal/MinisUrlMarker;", "", "<init>", "()V", "PATTERN", "Lkotlin/text/Regex;", "extract", "Lkotlin/Pair;", "", "", "text", "stripMarkers", "extractUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisUrlMarker {
    public static final MinisUrlMarker INSTANCE = new MinisUrlMarker();
    private static final Regex PATTERN = new Regex("\u001b]1337;MinisOpenURL=([^\u0007\u001b]*)(?:\u0007|\u001b\\\\)");
    public static final int $stable = 8;

    private MinisUrlMarker() {
    }

    public final Pair<String, List<String>> extract(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "MinisOpenURL=", false, 2, (Object) null)) {
            return TuplesKt.to(text, CollectionsKt.emptyList());
        }
        List matches = SequencesKt.toList(Regex.findAll$default(PATTERN, text, 0, 2, null));
        if (matches.isEmpty()) {
            return TuplesKt.to(text, CollectionsKt.emptyList());
        }
        List $this$map$iv = matches;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MatchResult it = (MatchResult) item$iv$iv;
            destination$iv$iv.add(it.getGroupValues().get(1));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List urls = (List) destination$iv$iv2;
        String cleaned = PATTERN.replace(text, "");
        return TuplesKt.to(cleaned, urls);
    }

    public final String stripMarkers(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return !StringsKt.contains$default((CharSequence) text, (CharSequence) "MinisOpenURL=", false, 2, (Object) null) ? text : PATTERN.replace(text, "");
    }

    public final String extractUrl(String text) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String it;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "MinisOpenURL=", false, 2, (Object) null) || (matchResultFind$default = Regex.find$default(PATTERN, text, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (it = (String) CollectionsKt.getOrNull(groupValues, 1)) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }
}
