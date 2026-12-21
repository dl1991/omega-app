package com.omegabot.core;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/omegabot/core/ProactiveReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveReceiver extends BroadcastReceiver {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String id = intent.getStringExtra("id");
        if (id == null) {
        }
        ProactiveEngine.INSTANCE.init(context);
        String stringExtra = intent.getStringExtra("op");
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1423461112:
                    if (stringExtra.equals("accept")) {
                        ProactiveEngine.INSTANCE.accept(context, id, intent.getIntExtra("idx", 0));
                    }
                    break;
                case 3540994:
                    if (stringExtra.equals("stop")) {
                        OmegaEngine.INSTANCE.stopAll(context);
                        break;
                    }
                    break;
                case 1671672458:
                    if (stringExtra.equals("dismiss")) {
                        ProactiveEngine.INSTANCE.dismiss(context, id);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: ProactiveEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/omegabot/core/ProactiveReceiver$Companion;", "", "<init>", "()V", "pi", "Landroid/app/PendingIntent;", "ctx", "Landroid/content/Context;", "id", "", "op", "idx", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PendingIntent pi(Context ctx, String id, String op, int idx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(op, "op");
            PendingIntent broadcast = PendingIntent.getBroadcast(ctx, (id + op + idx).hashCode(), new Intent(ctx, (Class<?>) ProactiveReceiver.class).putExtra("id", id).putExtra("op", op).putExtra("idx", idx), 201326592);
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            return broadcast;
        }
    }
}
