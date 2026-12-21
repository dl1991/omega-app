package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebLimits.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"READ_PAGE_DEFAULT_CHARS", "", "READ_PAGE_MAX_CHARS", "EVAL_SCRIPT_MAX_CHARS", "EVAL_RESULT_MAX_CHARS", "UPLOAD_MAX_FILES", "WORKSPACE_PREFIX", "", "DRAG_STEPS_DEFAULT", "DRAG_STEPS_MAX", "CAPTURE_LIST_MAX", "CAPTURE_BODY_DEFAULT_CHARS", "CAPTURE_BODY_MAX_CHARS", "WAIT_MAX_SECONDS", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebLimitsKt {
    public static final int CAPTURE_BODY_DEFAULT_CHARS = 20000;
    public static final int CAPTURE_BODY_MAX_CHARS = 60000;
    public static final int CAPTURE_LIST_MAX = 50;
    public static final int DRAG_STEPS_DEFAULT = 10;
    public static final int DRAG_STEPS_MAX = 50;
    public static final int EVAL_RESULT_MAX_CHARS = 20000;
    public static final int EVAL_SCRIPT_MAX_CHARS = 4000;
    public static final int READ_PAGE_DEFAULT_CHARS = 12000;
    public static final int READ_PAGE_MAX_CHARS = 30000;
    public static final int UPLOAD_MAX_FILES = 10;
    public static final int WAIT_MAX_SECONDS = 15;
    public static final String WORKSPACE_PREFIX = "/workspace/";
}
