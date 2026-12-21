package com.openminis.app.shared;

import android.icu.text.BreakIterator;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemSegmentEngine.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¨\u0006\f"}, d2 = {"Lcom/openminis/app/shared/SystemSegmentEngine;", "", "<init>", "()V", "segment", "", "", "text", "segmentForSearch", "isMeaningfulToken", "", HelperHandoff.KEY_TOKEN, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSegmentEngine {
    public static final int $stable = 0;
    public static final SystemSegmentEngine INSTANCE = new SystemSegmentEngine();

    private SystemSegmentEngine() {
    }

    public final List<String> segment(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return CollectionsKt.emptyList();
        }
        BreakIterator iterator = BreakIterator.getWordInstance(Locale.getDefault());
        iterator.setText(text);
        ArrayList result = new ArrayList();
        int start = iterator.first();
        for (int end = iterator.next(); end != -1; end = iterator.next()) {
            String token = text.substring(start, end);
            Intrinsics.checkNotNullExpressionValue(token, "substring(...)");
            if (isMeaningfulToken(token)) {
                result.add(token);
            }
            start = end;
        }
        return result;
    }

    public final List<String> segmentForSearch(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return segment(text);
    }

    private final boolean isMeaningfulToken(String token) {
        if (StringsKt.isBlank(token)) {
            return false;
        }
        String $this$any$iv = token;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            if (Character.isLetterOrDigit(element$iv)) {
                return true;
            }
        }
        return false;
    }
}
