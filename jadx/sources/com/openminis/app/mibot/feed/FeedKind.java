package com.openminis.app.mibot.feed;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: FeedStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/feed/FeedKind;", "", "<init>", "()V", "TASK_RESULT", "", "KEY_ACQUIRED", "PLUGIN_EVENT", "FEIYU_DIARY", "GROUP_SUMMARY", Rule.ALL, "", "getALL", "()Ljava/util/Set;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeedKind {
    public static final FeedKind INSTANCE = new FeedKind();
    public static final String TASK_RESULT = "task_result";
    public static final String KEY_ACQUIRED = "key_acquired";
    public static final String PLUGIN_EVENT = "plugin_event";
    public static final String FEIYU_DIARY = "feiyu_diary";
    public static final String GROUP_SUMMARY = "group_summary";
    private static final Set<String> ALL = SetsKt.setOf((Object[]) new String[]{TASK_RESULT, KEY_ACQUIRED, PLUGIN_EVENT, FEIYU_DIARY, GROUP_SUMMARY});
    public static final int $stable = 8;

    private FeedKind() {
    }

    public final Set<String> getALL() {
        return ALL;
    }
}
