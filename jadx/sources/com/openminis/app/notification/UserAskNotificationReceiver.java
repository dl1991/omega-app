package com.openminis.app.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.RemoteInput;
import com.openminis.app.agent.userask.UserAskCenter;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskNotificationReceiver.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/openminis/app/notification/UserAskNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskNotificationReceiver extends BroadcastReceiver {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: UserAskNotificationReceiver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskNotificationPlan.Outcome.values().length];
            try {
                iArr[UserAskNotificationPlan.Outcome.ADVANCED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskNotificationPlan.Outcome.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskNotificationPlan.Outcome.REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskNotificationPlan.Outcome.STALE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[UserAskNotificationPlan.Outcome.NOT_FOUND.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String requestId = intent.getStringExtra(UserAskNotifier.EXTRA_REQUEST_ID);
        if (requestId == null) {
            return;
        }
        int index = intent.getIntExtra(UserAskNotifier.EXTRA_INDEX, -1);
        String action = intent.getStringExtra(UserAskNotifier.EXTRA_ACTION);
        if (action == null) {
            return;
        }
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        String text = (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence(UserAskNotifier.REMOTE_INPUT_KEY)) == null) ? null : charSequence.toString();
        UserAskNotificationPlan.Outcome outcome = UserAskCenter.INSTANCE.answerFromNotification(requestId, index, action, text);
        if (Intrinsics.areEqual(action, "other")) {
            UserAskNotifier.INSTANCE.endReply(UserAskNotificationPlan.INSTANCE.tag(requestId, index));
        }
        switch (WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()]) {
            case 1:
            case 2:
                return;
            case 3:
            case 4:
                UserAskNotifier.INSTANCE.repost(requestId);
                return;
            case 5:
                UserAskNotifier.INSTANCE.cancel(UserAskNotificationPlan.INSTANCE.tag(requestId, index));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
