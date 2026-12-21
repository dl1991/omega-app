package com.openminis.app.ui.components;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafePickerLaunch.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b\u001a8\u0010\f\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¨\u0006\u0013"}, d2 = {"safeLaunchPicker", "", "I", "Landroidx/activity/result/ActivityResultLauncher;", "input", "context", "Landroid/content/Context;", "tag", "", "message", "", "(Landroidx/activity/result/ActivityResultLauncher;Ljava/lang/Object;Landroid/content/Context;Ljava/lang/String;I)Z", "launchPickerSafely", "launch", "Lkotlin/Function0;", "", "log", "Lkotlin/Function1;", "notify", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SafePickerLaunchKt {
    public static /* synthetic */ boolean safeLaunchPicker$default(ActivityResultLauncher activityResultLauncher, Object obj, Context context, String str, int i, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            i = R.string.picker_unavailable;
        }
        return safeLaunchPicker(activityResultLauncher, obj, context, str, i);
    }

    public static final <I> boolean safeLaunchPicker(final ActivityResultLauncher<I> activityResultLauncher, final I i, final Context context, final String tag, final int message) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return launchPickerSafely(new Function0() { // from class: com.openminis.app.ui.components.SafePickerLaunchKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SafePickerLaunchKt.safeLaunchPicker$lambda$0(activityResultLauncher, i);
            }
        }, new Function1() { // from class: com.openminis.app.ui.components.SafePickerLaunchKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SafePickerLaunchKt.safeLaunchPicker$lambda$1(tag, (String) obj);
            }
        }, new Function0() { // from class: com.openminis.app.ui.components.SafePickerLaunchKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SafePickerLaunchKt.safeLaunchPicker$lambda$2(context, message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeLaunchPicker$lambda$0(ActivityResultLauncher $this_safeLaunchPicker, Object $input) {
        $this_safeLaunchPicker.launch($input);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeLaunchPicker$lambda$1(String $tag, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.warning($tag, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeLaunchPicker$lambda$2(Context $context, int $message) {
        Toast.makeText($context, $context.getString($message), 1).show();
        return Unit.INSTANCE;
    }

    public static final boolean launchPickerSafely(Function0<Unit> launch, Function1<? super String, Unit> log, Function0<Unit> notify) {
        Intrinsics.checkNotNullParameter(launch, "launch");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(notify, "notify");
        try {
            launch.invoke();
            return true;
        } catch (ActivityNotFoundException e) {
            log.invoke("picker unavailable: " + e.getMessage());
            notify.invoke();
            return false;
        }
    }
}
