package com.openminis.app.backup;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupLogRules.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/backup/BackupLogRules;", "", "<init>", "()V", "append", "", "log", "", "Lcom/openminis/app/backup/BackupHistory$LogEntry;", "entry", "MAX_LOG_LINES", "", "OMITTED_MARKER_PREFIX", "", "PROGRESS_LINE", "Lkotlin/text/Regex;", "isProgress", "e", "omittedCount", "(Lcom/openminis/app/backup/BackupHistory$LogEntry;)Ljava/lang/Integer;", "sanitize", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupLogRules {
    public static final int MAX_LOG_LINES = 200;
    public static final String OMITTED_MARKER_PREFIX = "[omitted-earlier-lines]:";
    public static final BackupLogRules INSTANCE = new BackupLogRules();
    private static final Regex PROGRESS_LINE = new Regex("^(Saving|Sending) to .+… \\d{1,3}%$");
    public static final int $stable = 8;

    private BackupLogRules() {
    }

    public final boolean append(List<BackupHistory.LogEntry> log, BackupHistory.LogEntry entry) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(entry, "entry");
        BackupHistory.LogEntry last = (BackupHistory.LogEntry) CollectionsKt.lastOrNull((List) log);
        boolean z = false;
        if (Intrinsics.areEqual(last != null ? last.getMessage() : null, entry.getMessage())) {
            return false;
        }
        if (last != null && last.isTransient()) {
            z = true;
        }
        if (z) {
            log.remove(CollectionsKt.getLastIndex(log));
        }
        log.add(entry);
        return true;
    }

    private final boolean isProgress(BackupHistory.LogEntry e) {
        return e.isTransient() || PROGRESS_LINE.matches(e.getMessage());
    }

    public final Integer omittedCount(BackupHistory.LogEntry e) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(e, "e");
        String it = e.getMessage();
        if (!StringsKt.startsWith$default(it, OMITTED_MARKER_PREFIX, false, 2, (Object) null)) {
            it = null;
        }
        if (it == null || (strRemovePrefix = StringsKt.removePrefix(it, (CharSequence) OMITTED_MARKER_PREFIX)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(strRemovePrefix);
    }

    public final List<BackupHistory.LogEntry> sanitize(List<BackupHistory.LogEntry> log) {
        Intrinsics.checkNotNullParameter(log, "log");
        ArrayList merged = new ArrayList(Math.min(log.size(), 1024));
        for (BackupHistory.LogEntry e : log) {
            if (!isProgress(e)) {
                merged.add(e);
            } else {
                BackupHistory.LogEntry line = e.isTransient() ? e : BackupHistory.LogEntry.copy$default(e, 0L, null, false, true, 7, null);
                if (merged.isEmpty() || !isProgress((BackupHistory.LogEntry) CollectionsKt.last((List) merged))) {
                    merged.add(line);
                } else {
                    merged.set(CollectionsKt.getLastIndex(merged), line);
                }
            }
        }
        BackupHistory.LogEntry p0 = (BackupHistory.LogEntry) CollectionsKt.firstOrNull((List) merged);
        Integer earlier = p0 != null ? omittedCount(p0) : null;
        ArrayList body = earlier != null ? merged.subList(1, merged.size()) : merged;
        Intrinsics.checkNotNull(body);
        if (body.size() <= 200) {
            return merged;
        }
        int dropped = body.size() - 200;
        List kept = body.subList(dropped, body.size());
        BackupHistory.LogEntry note = new BackupHistory.LogEntry(((BackupHistory.LogEntry) CollectionsKt.first(kept)).getAt(), OMITTED_MARKER_PREFIX + ((earlier != null ? earlier.intValue() : 0) + dropped), false, false, 12, (DefaultConstructorMarker) null);
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(note), (Iterable) kept);
    }
}
