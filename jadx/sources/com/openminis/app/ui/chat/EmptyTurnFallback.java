package com.openminis.app.ui.chat;

import com.openminis.app.data.model.FallbackStrategy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyTurnFallback.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnFallback;", "", "<init>", "()V", "route", "Lcom/openminis/app/ui/chat/EmptyTurnFallback$Route;", "strategy", "Lcom/openminis/app/data/model/FallbackStrategy;", "inGroup", "", "reminderDue", "hasNextMember", "movesMember", "trailReason", "", "reasoningOnly", "afterReminder", "Route", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyTurnFallback {
    public static final int $stable = 0;
    public static final EmptyTurnFallback INSTANCE = new EmptyTurnFallback();

    /* JADX INFO: compiled from: EmptyTurnFallback.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FallbackStrategy.values().length];
            try {
                iArr[FallbackStrategy.always.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FallbackStrategy.f142default.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private EmptyTurnFallback() {
    }

    /* JADX INFO: compiled from: EmptyTurnFallback.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnFallback$Route;", "", "<init>", "(Ljava/lang/String;I)V", "SAME_MODEL_REMINDER", "NEXT_MEMBER", "NEXT_MEMBER_WITH_REMINDER", "GIVE_UP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Route {
        SAME_MODEL_REMINDER,
        NEXT_MEMBER,
        NEXT_MEMBER_WITH_REMINDER,
        GIVE_UP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Route> getEntries() {
            return $ENTRIES;
        }
    }

    public final Route route(FallbackStrategy strategy, boolean inGroup, boolean reminderDue, boolean hasNextMember) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (!inGroup || !hasNextMember) {
            return reminderDue ? Route.SAME_MODEL_REMINDER : Route.GIVE_UP;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()]) {
            case 1:
                return reminderDue ? Route.NEXT_MEMBER_WITH_REMINDER : Route.NEXT_MEMBER;
            case 2:
                return reminderDue ? Route.SAME_MODEL_REMINDER : Route.NEXT_MEMBER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean movesMember(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return route == Route.NEXT_MEMBER || route == Route.NEXT_MEMBER_WITH_REMINDER;
    }

    public final String trailReason(boolean reasoningOnly, boolean afterReminder) {
        if (reasoningOnly && afterReminder) {
            return "The model returned only its thinking after a tool result, even after a reminder — no reply and no tool call.";
        }
        if (reasoningOnly) {
            return "The model returned only its thinking — no reply and no tool call.";
        }
        return afterReminder ? "Empty response, even after a reminder" : "Empty response";
    }
}
