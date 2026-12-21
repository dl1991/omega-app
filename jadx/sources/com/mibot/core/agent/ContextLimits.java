package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ContextLimits.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/ContextLimits;", "", "window", "", "usable", "trigger", "margin", "target", "minTrigger", "<init>", "(IIIIII)V", "getWindow", "()I", "getUsable", "getTrigger", "getMargin", "getTarget", "getMinTrigger", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextLimits {
    public static final double AFTER_COMPACTION = 0.5d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MARGIN_TOKENS = 13000;
    public static final int MAX_OUTPUT_RESERVE = 20000;
    public static final double MIN_TRIGGER_SHARE = 0.5d;
    private final int margin;
    private final int minTrigger;
    private final int target;
    private final int trigger;
    private final int usable;
    private final int window;

    public /* synthetic */ ContextLimits(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6);
    }

    private ContextLimits(int window, int usable, int trigger, int margin, int target, int minTrigger) {
        this.window = window;
        this.usable = usable;
        this.trigger = trigger;
        this.margin = margin;
        this.target = target;
        this.minTrigger = minTrigger;
    }

    public final int getMargin() {
        return this.margin;
    }

    public final int getTarget() {
        return this.target;
    }

    public final int getTrigger() {
        return this.trigger;
    }

    public final int getUsable() {
        return this.usable;
    }

    public final int getWindow() {
        return this.window;
    }

    public final int getMinTrigger() {
        return this.minTrigger;
    }

    /* JADX INFO: compiled from: ContextLimits.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/agent/ContextLimits$Companion;", "", "<init>", "()V", "MAX_OUTPUT_RESERVE", "", "MARGIN_TOKENS", "AFTER_COMPACTION", "", "MIN_TRIGGER_SHARE", "of", "Lcom/mibot/core/agent/ContextLimits;", "window", "triggerOverride", "(ILjava/lang/Integer;)Lcom/mibot/core/agent/ContextLimits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ContextLimits of$default(Companion companion, int i, Integer num, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                num = null;
            }
            return companion.of(i, num);
        }

        public final ContextLimits of(int window, Integer triggerOverride) {
            int w = RangesKt.coerceAtLeast(window, 0);
            int usable = w - Math.min(20000, w / 4);
            int margin = Math.min(13000, usable / 4);
            int floor = Math.min((int) (((double) w) * 0.5d), usable);
            int trigger = RangesKt.coerceIn(triggerOverride != null ? triggerOverride.intValue() : usable - margin, floor, usable);
            int target = RangesKt.coerceAtLeast(Math.min((int) (((double) usable) * 0.5d), trigger - margin), 0);
            return new ContextLimits(w, usable, trigger, margin, target, floor, null);
        }
    }
}
