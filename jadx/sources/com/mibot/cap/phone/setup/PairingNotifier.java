package com.mibot.cap.phone.setup;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.mibot.setup.PairingCodeReceiver;
import com.mibot.ui.PhoneSetupCopy;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.MainActivity;
import com.openminis.app.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotifier;", "", "<init>", "()V", "KEY_CODE", "", "EXTRA_PORT", "ID", "", "DONE_TIMEOUT_MS", "", "INPUT_TIMEOUT_MS", "TAG", "QUIET_GROUP", "ensureChannel", "Lcom/mibot/cap/phone/setup/ChannelPlan;", "context", "Landroid/content/Context;", "show", "", "notice", "Lcom/mibot/cap/phone/setup/PairingNotice;", "cancel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingNotifier {
    public static final int $stable = 0;
    private static final long DONE_TIMEOUT_MS = 8000;
    public static final String EXTRA_PORT = "pairing_port";
    private static final int ID = 4401;
    private static final long INPUT_TIMEOUT_MS = 600000;
    public static final PairingNotifier INSTANCE = new PairingNotifier();
    public static final String KEY_CODE = "pairing_code";
    private static final String QUIET_GROUP = "pairing_quiet";
    private static final String TAG = "MikaPairing";

    private PairingNotifier() {
    }

    public final ChannelPlan ensureChannel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
        Iterable $this$mapNotNull$iv = PairingChannel.INSTANCE.getIDS();
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String id = (String) element$iv$iv$iv;
            NotificationChannel it = nm.getNotificationChannel(id);
            ChannelSnapshot channelSnapshot = it != null ? new ChannelSnapshot(id, it.getImportance(), it.hasUserSetImportance()) : null;
            if (channelSnapshot != null) {
                destination$iv$iv.add(channelSnapshot);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        List existing = (List) destination$iv$iv;
        ChannelPlan plan = PairingChannel.INSTANCE.plan(existing);
        if (plan instanceof ChannelPlan.Create) {
            NotificationChannel $this$ensureChannel_u24lambda_u242 = new NotificationChannel(((ChannelPlan.Create) plan).getId(), PhoneSetupCopy.INSTANCE.getCHANNEL_NAME(), 4);
            $this$ensureChannel_u24lambda_u242.enableVibration(true);
            $this$ensureChannel_u24lambda_u242.setShowBadge(false);
            nm.createNotificationChannel($this$ensureChannel_u24lambda_u242);
        }
        Iterable $this$filter$iv = CollectionsKt.plus((Collection<? extends String>) PairingChannel.INSTANCE.getIDS(), PairingChannel.LEGACY);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!Intrinsics.areEqual((String) element$iv$iv, plan.getId())) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv2;
        for (Object element$iv : $this$forEach$iv) {
            String id2 = (String) element$iv;
            if (nm.getNotificationChannel(id2) != null) {
                nm.deleteNotificationChannel(id2);
            }
        }
        return plan;
    }

    public final void show(Context context, PairingNotice notice) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notice, "notice");
        NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
        String channel = ensureChannel(context).getId();
        PendingIntent open = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        Notification.Builder b = new Notification.Builder(context, channel).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_hourglass).setCategory(NotificationCompat.CATEGORY_STATUS).setContentIntent(open);
        Intrinsics.checkNotNullExpressionValue(b, "setContentIntent(...)");
        if (notice instanceof PairingNotice.EnterCode) {
            RemoteInput input = new RemoteInput.Builder(KEY_CODE).setLabel(PhoneSetupCopy.INSTANCE.getNOTIFY_INPUT_LABEL()).setAllowFreeFormInput(true).build();
            Intrinsics.checkNotNullExpressionValue(input, "build(...)");
            Intent $this$show_u24lambda_u246 = new Intent(context, (Class<?>) PairingCodeReceiver.class);
            Integer port = ((PairingNotice.EnterCode) notice).getPort();
            if (port != null) {
                $this$show_u24lambda_u246.putExtra(EXTRA_PORT, port.intValue());
            }
            Unit unit = Unit.INSTANCE;
            PendingIntent reply = PendingIntent.getBroadcast(context, 1, $this$show_u24lambda_u246, 167772160);
            Notification.Action.Builder action = new Notification.Action.Builder((Icon) null, PhoneSetupCopy.INSTANCE.getNOTIFY_ACTION(), reply).addRemoteInput(input).setAllowGeneratedReplies(false).setSemanticAction(1);
            Intrinsics.checkNotNullExpressionValue(action, "setSemanticAction(...)");
            if (Build.VERSION.SDK_INT >= 31) {
                action.setAuthenticationRequired(false);
            }
            String text = ((PairingNotice.EnterCode) notice).getError();
            if (text == null) {
                text = PhoneSetupCopy.INSTANCE.getNOTIFY_ENTER_TEXT();
            }
            b.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_ENTER_TITLE()).setContentText(text).setStyle(new Notification.BigTextStyle().bigText(text)).setOngoing(true).setOnlyAlertOnce(false).setTimeoutAfter(600000L).addAction(action.build());
            if (((PairingNotice.EnterCode) notice).getPort() != null) {
                b.setSubText(PhoneSetupCopy.INSTANCE.getNOTIFY_WINDOW_FOUND());
            }
            Unit unit2 = Unit.INSTANCE;
        } else if (Intrinsics.areEqual(notice, PairingNotice.Working.INSTANCE)) {
            Intrinsics.checkNotNullExpressionValue(b.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_WORKING()).setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true), "setProgress(...)");
        } else if (Intrinsics.areEqual(notice, PairingNotice.Done.INSTANCE)) {
            Intrinsics.checkNotNullExpressionValue(b.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_DONE_TITLE()).setContentText(PhoneSetupCopy.INSTANCE.getNOTIFY_DONE_TEXT()).setAutoCancel(true).setOnlyAlertOnce(true).setTimeoutAfter(8000L), "setTimeoutAfter(...)");
        } else {
            if (!(notice instanceof PairingNotice.Problem)) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNullExpressionValue(b.setContentTitle(((PairingNotice.Problem) notice).getTitle()).setContentText(PhoneSetupCopy.INSTANCE.getNOTIFY_PROBLEM_TEXT()).setAutoCancel(true), "setAutoCancel(...)");
        }
        if ((notice instanceof PairingNotice.EnterCode) && ((PairingNotice.EnterCode) notice).getQuiet()) {
            b.setOnlyAlertOnce(true).setGroup(QUIET_GROUP).setGroupAlertBehavior(1);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PairingNotifier pairingNotifier = this;
            nm.notify(ID, b.build());
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w("MikaPairing", "pairing notification not posted", it);
        }
        if (!nm.areNotificationsEnabled()) {
            Log.w("MikaPairing", "notifications are off for Mika; the pairing notice is dropped");
            return;
        }
        NotificationChannel it2 = nm.getNotificationChannel(channel);
        if (it2 == null || it2.getImportance() >= 4) {
            return;
        }
        Log.i("MikaPairing", "pairing channel importance " + it2.getImportance() + "; it won't pop up");
    }

    public final void cancel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).cancel(ID);
    }
}
