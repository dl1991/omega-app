package com.mibot.core.cap.web;

import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.web.WebScreen;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: BrowserScript.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"SCRIPT_CODE_MAX_CHARS", "", "SCRIPT_DEFAULT_TIMEOUT_MS", "SCRIPT_MAX_TIMEOUT_MS", "SCRIPT_MAX_ACTIONS", "SCRIPT_MAX_NAVIGATIONS", "SCRIPT_MAX_READS", "MAX_LOGS", "MAX_LOG_CHARS", "READ_DEFAULT_CHARS", "PAGE_READS", "", "", "QUERY_FIELDS", "SELECTOR_MAX_CHARS", "QUERY_MAX_ITEMS", "QUERY_DEFAULT_ITEMS", "FIELD_MAX_CHARS", "FIELD_DEFAULT_CHARS", "TEXT_MAX_CHARS", "TEXT_DEFAULT_CHARS", "WAIT_DEFAULT_MS", "FATAL", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserScriptKt {
    private static final int FIELD_DEFAULT_CHARS = 500;
    private static final int FIELD_MAX_CHARS = 4000;
    private static final int MAX_LOGS = 50;
    private static final int MAX_LOG_CHARS = 500;
    private static final int QUERY_DEFAULT_ITEMS = 50;
    public static final int QUERY_MAX_ITEMS = 200;
    private static final int READ_DEFAULT_CHARS = 4000;
    public static final int SCRIPT_CODE_MAX_CHARS = 8000;
    public static final int SCRIPT_DEFAULT_TIMEOUT_MS = 30000;
    public static final int SCRIPT_MAX_ACTIONS = 20;
    public static final int SCRIPT_MAX_NAVIGATIONS = 3;
    public static final int SCRIPT_MAX_READS = 40;
    public static final int SCRIPT_MAX_TIMEOUT_MS = 60000;
    private static final int SELECTOR_MAX_CHARS = 500;
    private static final int TEXT_DEFAULT_CHARS = 4000;
    private static final int TEXT_MAX_CHARS = 30000;
    private static final int WAIT_DEFAULT_MS = 5000;
    private static final Set<String> PAGE_READS = SetsKt.setOf((Object[]) new String[]{SearchIntents.EXTRA_QUERY, "queryAll", "text"});
    private static final Set<String> QUERY_FIELDS = SetsKt.setOf((Object[]) new String[]{"text", "attrs", "value", "box", "count"});
    private static final Set<String> FATAL = SetsKt.setOf((Object[]) new String[]{"confirmation_required", "guard_stopped", WebScreen.HANDED_OVER, WebScreen.TAB_CRASHED, "no_tab_open"});
}
