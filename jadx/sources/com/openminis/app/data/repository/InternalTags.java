package com.openminis.app.data.repository;

import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: InternalTags.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ,\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/repository/InternalTags;", "", "<init>", "()V", "SYSTEM_REMINDER", "Lkotlin/text/Regex;", "ATTACHED_FILES", "STRAY_CLOSERS", "ATTACHMENT_MARKERS", "", "SCHEDULED_OPENER", "stripSystemReminders", "", "raw", "stripForPreview", "scheduledPreviewLine", "text", "noun", "clean", "Lkotlin/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternalTags {
    public static final InternalTags INSTANCE = new InternalTags();
    private static final Regex SYSTEM_REMINDER = new Regex("<system-reminder\\b[^>]*>.*?(?:</system-reminder\\s*>|\\z)", (Set<? extends RegexOption>) SetsKt.setOf((Object[]) new RegexOption[]{RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL}));
    private static final Regex ATTACHED_FILES = new Regex("<user-attached-files\\b[^>]*>.*?(?:</user-attached-files\\s*>|\\z)", (Set<? extends RegexOption>) SetsKt.setOf((Object[]) new RegexOption[]{RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL}));
    private static final Regex STRAY_CLOSERS = new Regex("</(?:system-reminder|user-attached-files|scheduled_task)\\s*>", RegexOption.IGNORE_CASE);
    private static final List<Regex> ATTACHMENT_MARKERS = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("\\[attached [A-Za-z]+:[^\\]]*]"), new Regex("\\[image omitted to save context[^\\]]*]")});
    private static final Regex SCHEDULED_OPENER = new Regex("^\\s*<scheduled_task\\b", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    private InternalTags() {
    }

    public final String stripSystemReminders(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return StringsKt.trim((CharSequence) SYSTEM_REMINDER.replace(raw, "")).toString();
    }

    public final String stripForPreview(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String s = SYSTEM_REMINDER.replace(raw, "");
        String s2 = STRAY_CLOSERS.replace(ATTACHED_FILES.replace(s, ""), "");
        if (StringsKt.contains$default((CharSequence) s2, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null)) {
            for (Regex re : ATTACHMENT_MARKERS) {
                s2 = re.replace(s2, "");
            }
        }
        return StringsKt.trim((CharSequence) s2).toString();
    }

    public final String scheduledPreviewLine(String text, String noun, Function1<? super String, String> clean) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(noun, "noun");
        Intrinsics.checkNotNullParameter(clean, "clean");
        String bare = stripSystemReminders(text);
        if (!SCHEDULED_OPENER.containsMatchIn(bare)) {
            return null;
        }
        ScheduledTaskMarker marker = ScheduledTaskMarker.INSTANCE.parse(bare);
        if (marker == null) {
            return noun;
        }
        String string = StringsKt.trim((CharSequence) marker.getLabel()).toString();
        if (string.length() == 0) {
            string = clean.invoke(marker.getPrompt());
        }
        String name = StringsKt.trim((CharSequence) string).toString();
        return name.length() == 0 ? noun : noun + ScheduledTaskDetailModel.CARD_SEPARATOR + name;
    }
}
