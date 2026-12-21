package com.openminis.app.service;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.graphics.ColorKt;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.agent.SoulIcon;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.ui.chat.ChatToolFormattingKt;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.chat.SessionEnteringDots;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolOverlayController.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\r\b\u0007\u0018\u0000 l2\u00020\u0001:\u0005lmnopB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010:\u001a\u00020\u0019J\u0090\u0001\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010\u00172\u0006\u0010=\u001a\u00020\u00172\b\b\u0002\u0010>\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010D\u001a\u00020\u00192\b\b\u0002\u0010E\u001a\u00020\u00192\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010G\u001a\u00020*2\b\b\u0002\u0010H\u001a\u00020*2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010JJ\u0006\u0010K\u001a\u000202J\b\u0010L\u001a\u000202H\u0002J\b\u0010M\u001a\u00020\u0010H\u0002Jt\u0010N\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010\u00172\u0006\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u00172\b\u0010C\u001a\u0004\u0018\u00010\u00172\u0006\u0010D\u001a\u00020\u00192\u0006\u0010E\u001a\u00020\u00192\b\u0010F\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020*2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010JH\u0002J\b\u0010O\u001a\u000202H\u0002J\u0012\u0010P\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010\u0017H\u0002J\u0017\u0010Q\u001a\u0002022\b\u0010R\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010SJ\u0010\u0010T\u001a\u0002022\u0006\u0010U\u001a\u00020\u0012H\u0002J\u0010\u0010V\u001a\u0002022\u0006\u0010U\u001a\u00020\u0012H\u0002J\b\u0010W\u001a\u00020\u0019H\u0002J\u001a\u0010X\u001a\u0004\u0018\u00010+2\u0006\u0010Y\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020*H\u0002J\u0010\u0010[\u001a\u0002022\u0006\u0010\\\u001a\u00020\u0010H\u0002J\u0018\u0010]\u001a\u0002022\u0006\u0010\\\u001a\u00020\u00102\u0006\u0010^\u001a\u00020.H\u0002J\b\u0010_\u001a\u000202H\u0002J\b\u0010`\u001a\u000202H\u0002J\b\u0010a\u001a\u00020*H\u0002J\u0006\u0010b\u001a\u000202J\b\u0010c\u001a\u00020dH\u0002J\u0018\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020*2\u0006\u0010h\u001a\u00020*H\u0002J\b\u0010i\u001a\u00020*H\u0002J\u0010\u0010j\u001a\u00020*2\u0006\u0010k\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010(\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020*0)\u0012\u0004\u0012\u00020+\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00108\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006q"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "windowManager", "Landroid/view/WindowManager;", "mainHandler", "Landroid/os/Handler;", "backgroundRepo", "Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "positionStore", "com/openminis/app/service/ToolOverlayController$positionStore$1", "Lcom/openminis/app/service/ToolOverlayController$positionStore$1;", "view", "Landroid/view/View;", "logoView", "Landroid/widget/ImageView;", "plateView", "ringView", "Lcom/openminis/app/service/ToolOverlayController$RotatingRingView;", "lastLogoToolName", "", "logoAppliedNight", "", "ringAnimator", "Landroid/animation/ObjectAnimator;", "labelView", "Landroid/widget/TextView;", "statusView", "taskIndexView", "rightColumnViews", "", "elapsedView", "Landroid/widget/Chronometer;", "statusRowView", "Landroid/widget/LinearLayout;", "replyGlyphView", "Lcom/openminis/app/service/ToolOverlayController$StatusGlyphView;", "cachedEmojiBitmap", "Lkotlin/Pair;", "", "Landroid/graphics/Bitmap;", "closeView", "layoutParams", "Landroid/view/WindowManager$LayoutParams;", "pendingSessionId", "onDismissByUser", "Lkotlin/Function0;", "", "getOnDismissByUser", "()Lkotlin/jvm/functions/Function0;", "setOnDismissByUser", "(Lkotlin/jvm/functions/Function0;)V", "value", "isShown", "()Z", "hasOverlayPermission", "show", "toolName", "statusText", "isRunning", "outcome", "Lcom/openminis/app/service/ToolOutcome;", "replyExcerpt", "targetSessionId", "toolTitle", "isToolRunning", "isThinking", "sessionTitle", "taskIndex", "taskTotal", "waiting", "Lcom/openminis/app/service/ToolOverlayController$Waiting;", "hide", "attach", "buildView", "updateContent", "equaliseRightColumn", "applyLogoFor", "applyPlate", "color", "(Ljava/lang/Integer;)V", "applySoulIdentityIcon", "iv", "applyLauncherMark", "isNightNow", "emojiBitmap", "glyph", "sizePx", "startRingAnimation", "target", "attachTouchListener", "params", "onTap", "onUserDismiss", "fixedCapsuleWidthPx", "onConfigurationChanged", "defaultPosition", "Lcom/openminis/app/service/OverlayPosition$Point;", "systemBarAvoidance", "Lcom/openminis/app/service/OverlayPosition$Avoid;", "screenW", "screenH", "statusBarTop", "dpToPx", "dp", "Companion", "Waiting", "RotatingRingView", "CloseGlyphView", "StatusGlyphView", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ToolOverlayController {
    private static final int CAPSULE_HEIGHT_DP = 46;
    private static final int CAPSULE_NON_TEXT_DP = 70;
    private static final int CAPSULE_PADDING_START_DP = 10;
    private static final int CAPSULE_WIDTH_CAP_DP = 240;
    private static final float CAPSULE_WIDTH_CAP_FRACTION = 0.7f;
    private static final int CAPSULE_WIDTH_FLOOR_DP = 180;
    private static final float CAPSULE_WIDTH_FRACTION = 0.5f;
    private static final float DRAG_SLOP_DP = 8.0f;
    private static final int EDGE_PADDING_DP = 10;
    private static final float GLYPH_INSET_FRACTION = 0.26f;
    private static final int LOGO_SIZE_DP = 26;
    private static final int PLATE_ALPHA = 38;
    private static final float RING_GAP_DP = 0.0f;
    private static final float RING_STROKE_DP = 1.5f;
    private static final String TAG = "ToolOverlayController";
    private static final int TASK_PILL_HEIGHT_DP = 16;
    private static final int TOOL_ICON_SIZE_DP = 13;
    private final BackgroundSettingsRepository backgroundRepo;
    private Pair<Pair<String, Integer>, Bitmap> cachedEmojiBitmap;
    private View closeView;
    private final Context context;
    private Chronometer elapsedView;
    private volatile boolean isShown;
    private TextView labelView;
    private String lastLogoToolName;
    private WindowManager.LayoutParams layoutParams;
    private boolean logoAppliedNight;
    private ImageView logoView;
    private final Handler mainHandler;
    private Function0<Unit> onDismissByUser;
    private String pendingSessionId;
    private View plateView;
    private final ToolOverlayController$positionStore$1 positionStore;
    private StatusGlyphView replyGlyphView;
    private List<? extends View> rightColumnViews;
    private ObjectAnimator ringAnimator;
    private RotatingRingView ringView;
    private LinearLayout statusRowView;
    private TextView statusView;
    private TextView taskIndexView;
    private View view;
    private final WindowManager windowManager;
    public static final int $stable = 8;
    private static final int RING_COLOR = Color.argb(230, SessionEnteringDots.ENTER_DELAY_MS, 200, 255);
    private static final int RING_TRACK_COLOR = Color.argb(77, SessionEnteringDots.ENTER_DELAY_MS, 200, 255);
    private static final int LOGO_DISC_COLOR = ColorKt.toArgb-8_81llA(ChatColorsKt.getDarkChatPalette().getSheetHeaderBg-0d7_KjU());
    private static final int SUCCESS_COLOR = Color.parseColor("#4CAF50");
    private static final int FAILURE_COLOR = Color.parseColor("#E53935");

    /* JADX INFO: compiled from: ToolOverlayController.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToolOutcome.values().length];
            try {
                iArr[ToolOutcome.Success.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolOutcome.Error.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolOutcome.Timeout.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ToolOutcome.Cancelled.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ToolOutcome.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.openminis.app.service.ToolOverlayController$positionStore$1] */
    public ToolOverlayController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = this.context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.mainHandler = new Handler(Looper.getMainLooper());
        MinisApp applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
        this.backgroundRepo = applicationContext.getBackgroundSettingsRepository();
        this.positionStore = new OverlayPosition.Store() { // from class: com.openminis.app.service.ToolOverlayController$positionStore$1
            @Override // com.openminis.app.service.OverlayPosition.Store
            public OverlayPosition.Point get(OverlayPosition.Orientation orientation) {
                Intrinsics.checkNotNullParameter(orientation, "orientation");
                Pair it = this.this$0.backgroundRepo.getOverlayPosition(orientation == OverlayPosition.Orientation.LANDSCAPE);
                if (it != null) {
                    return new OverlayPosition.Point(((Number) it.getFirst()).intValue(), ((Number) it.getSecond()).intValue());
                }
                return null;
            }

            @Override // com.openminis.app.service.OverlayPosition.Store
            public void set(OverlayPosition.Orientation orientation, OverlayPosition.Point point) {
                Intrinsics.checkNotNullParameter(orientation, "orientation");
                Intrinsics.checkNotNullParameter(point, "point");
                this.this$0.backgroundRepo.setOverlayPosition(point.getX(), point.getY(), orientation == OverlayPosition.Orientation.LANDSCAPE);
            }
        };
        this.rightColumnViews = CollectionsKt.emptyList();
    }

    public final Function0<Unit> getOnDismissByUser() {
        return this.onDismissByUser;
    }

    public final void setOnDismissByUser(Function0<Unit> function0) {
        this.onDismissByUser = function0;
    }

    /* JADX INFO: renamed from: isShown, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    public final boolean hasOverlayPermission() {
        return Settings.canDrawOverlays(this.context);
    }

    /* JADX INFO: compiled from: ToolOverlayController.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController$Waiting;", "", "statusText", "", "nextRunElapsedMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getStatusText", "()Ljava/lang/String;", "getNextRunElapsedMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/service/ToolOverlayController$Waiting;", "equals", "", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class Waiting {
        public static final int $stable = 0;
        private final Long nextRunElapsedMs;
        private final String statusText;

        public static /* synthetic */ Waiting copy$default(Waiting waiting, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waiting.statusText;
            }
            if ((i & 2) != 0) {
                l = waiting.nextRunElapsedMs;
            }
            return waiting.copy(str, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatusText() {
            return this.statusText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getNextRunElapsedMs() {
            return this.nextRunElapsedMs;
        }

        public final Waiting copy(String statusText, Long nextRunElapsedMs) {
            Intrinsics.checkNotNullParameter(statusText, "statusText");
            return new Waiting(statusText, nextRunElapsedMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Waiting)) {
                return false;
            }
            Waiting waiting = (Waiting) other;
            return Intrinsics.areEqual(this.statusText, waiting.statusText) && Intrinsics.areEqual(this.nextRunElapsedMs, waiting.nextRunElapsedMs);
        }

        public int hashCode() {
            return (this.statusText.hashCode() * 31) + (this.nextRunElapsedMs == null ? 0 : this.nextRunElapsedMs.hashCode());
        }

        public String toString() {
            return "Waiting(statusText=" + this.statusText + ", nextRunElapsedMs=" + this.nextRunElapsedMs + ")";
        }

        public Waiting(String statusText, Long nextRunElapsedMs) {
            Intrinsics.checkNotNullParameter(statusText, "statusText");
            this.statusText = statusText;
            this.nextRunElapsedMs = nextRunElapsedMs;
        }

        public final Long getNextRunElapsedMs() {
            return this.nextRunElapsedMs;
        }

        public final String getStatusText() {
            return this.statusText;
        }
    }

    public static /* synthetic */ void show$default(ToolOverlayController toolOverlayController, String str, String str2, boolean z, ToolOutcome toolOutcome, String str3, String str4, String str5, boolean z2, boolean z3, String str6, int i, int i2, Waiting waiting, int i3, Object obj) {
        boolean z4 = (i3 & 4) != 0 ? true : z;
        toolOverlayController.show(str, str2, z4, (i3 & 8) != 0 ? ToolOutcome.Unknown : toolOutcome, (i3 & TASK_PILL_HEIGHT_DP) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? z4 : z2, (i3 & 256) != 0 ? false : z3, (i3 & 512) != 0 ? null : str6, (i3 & 1024) != 0 ? 0 : i, (i3 & 2048) != 0 ? 0 : i2, (i3 & 4096) != 0 ? null : waiting);
    }

    public final void show(final String toolName, final String statusText, final boolean isRunning, final ToolOutcome outcome, final String replyExcerpt, final String targetSessionId, final String toolTitle, final boolean isToolRunning, final boolean isThinking, final String sessionTitle, final int taskIndex, final int taskTotal, final Waiting waiting) {
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Log.d(TAG, "show() waiting=" + (waiting != null) + " toolName=" + toolName + " toolTitle=" + (toolTitle != null ? StringsKt.take(toolTitle, 40) : null) + " status=" + StringsKt.take(statusText, 40) + " running=" + isRunning + " toolRunning=" + isToolRunning + " thinking=" + isThinking + " outcome=" + outcome + " reply=" + (replyExcerpt != null ? StringsKt.take(replyExcerpt, 20) : null) + " sessionTitle=" + (sessionTitle != null ? StringsKt.take(sessionTitle, 24) : null) + " task=" + taskIndex + "/" + taskTotal + " session=" + targetSessionId + " perm=" + hasOverlayPermission());
        if (!hasOverlayPermission()) {
            if (this.isShown) {
                hide();
                return;
            }
            return;
        }
        MinisApp applicationContext = this.context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null && minisApp.isAppForeground()) {
            if (this.isShown) {
                hide();
                return;
            }
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                ToolOverlayController.show$lambda$0(this.f$0, targetSessionId, toolName, statusText, isRunning, outcome, replyExcerpt, toolTitle, isToolRunning, isThinking, sessionTitle, taskIndex, taskTotal, waiting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(ToolOverlayController this$0, String $targetSessionId, String $toolName, String $statusText, boolean $isRunning, ToolOutcome $outcome, String $replyExcerpt, String $toolTitle, boolean $isToolRunning, boolean $isThinking, String $sessionTitle, int $taskIndex, int $taskTotal, Waiting $waiting) {
        try {
            this$0.pendingSessionId = $targetSessionId;
            if (this$0.view == null) {
                Log.d(TAG, "show() attach() — view was null");
                this$0.attach();
            }
            this$0.updateContent($toolName, $statusText, $isRunning, $outcome, $replyExcerpt, $toolTitle, $isToolRunning, $isThinking, $sessionTitle, $taskIndex, $taskTotal, $waiting);
        } catch (Throwable e) {
            Log.w(TAG, "show failed: " + e.getMessage(), e);
        }
    }

    public final void hide() {
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ToolOverlayController.hide$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hide$lambda$1(ToolOverlayController this$0) {
        View v = this$0.view;
        if (v == null) {
            return;
        }
        try {
            ObjectAnimator objectAnimator = this$0.ringAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this$0.ringAnimator = null;
            this$0.windowManager.removeView(v);
        } catch (Throwable e) {
            Log.w(TAG, "removeView failed: " + e.getMessage());
        }
        Chronometer chronometer = this$0.elapsedView;
        if (chronometer != null) {
            chronometer.stop();
        }
        this$0.elapsedView = null;
        this$0.view = null;
        this$0.logoView = null;
        this$0.plateView = null;
        this$0.ringView = null;
        this$0.labelView = null;
        this$0.statusView = null;
        this$0.statusRowView = null;
        this$0.replyGlyphView = null;
        this$0.closeView = null;
        this$0.layoutParams = null;
        this$0.isShown = false;
    }

    private final void attach() {
        View container = buildView();
        WindowManager.LayoutParams $this$attach_u24lambda_u242 = new WindowManager.LayoutParams(fixedCapsuleWidthPx(), dpToPx(CAPSULE_HEIGHT_DP), 2038, 552, -3);
        $this$attach_u24lambda_u242.gravity = 8388659;
        DisplayMetrics metrics = this.context.getResources().getDisplayMetrics();
        OverlayPosition.Point at = OverlayPosition.INSTANCE.displayed(this.positionStore, defaultPosition(), metrics.widthPixels, metrics.heightPixels, $this$attach_u24lambda_u242.width, $this$attach_u24lambda_u242.height, systemBarAvoidance(metrics.widthPixels, metrics.heightPixels));
        $this$attach_u24lambda_u242.x = at.getX();
        $this$attach_u24lambda_u242.y = at.getY();
        this.layoutParams = $this$attach_u24lambda_u242;
        attachTouchListener(container, $this$attach_u24lambda_u242);
        this.windowManager.addView(container, $this$attach_u24lambda_u242);
        this.view = container;
        this.isShown = true;
    }

    private final View buildView() {
        float density = this.context.getResources().getDisplayMetrics().density;
        LinearLayout container = new LinearLayout(this.context);
        container.setOrientation(0);
        container.setLayoutDirection(0);
        container.setPadding(dpToPx(10), dpToPx(6), dpToPx(14), dpToPx(6));
        GradientDrawable $this$buildView_u24lambda_u244_u24lambda_u243 = new GradientDrawable();
        $this$buildView_u24lambda_u244_u24lambda_u243.setShape(0);
        $this$buildView_u24lambda_u244_u24lambda_u243.setCornerRadius(23.0f * density);
        $this$buildView_u24lambda_u244_u24lambda_u243.setColor(Color.argb(230, 28, 28, 30));
        $this$buildView_u24lambda_u244_u24lambda_u243.setStroke(dpToPx(1), Color.argb(40, 255, 255, 255));
        container.setBackground($this$buildView_u24lambda_u244_u24lambda_u243);
        container.setElevation(density * 8.0f);
        container.setGravity(TASK_PILL_HEIGHT_DP);
        container.setMinimumWidth(dpToPx(SessionEnteringDots.ENTER_DELAY_MS));
        int logoSize = dpToPx(LOGO_SIZE_DP);
        float ringStrokePx = 1.5f * density;
        float ringGapPx = RING_GAP_DP * density;
        int ringTotal = OverlayRingGeometry.INSTANCE.ringBoxPx(logoSize, ringGapPx, ringStrokePx);
        FrameLayout $this$buildView_u24lambda_u246 = new FrameLayout(this.context);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u246_u24lambda_u245 = new LinearLayout.LayoutParams(logoSize, logoSize);
        $this$buildView_u24lambda_u246_u24lambda_u245.gravity = TASK_PILL_HEIGHT_DP;
        $this$buildView_u24lambda_u246_u24lambda_u245.rightMargin = dpToPx(6);
        $this$buildView_u24lambda_u246.setLayoutParams($this$buildView_u24lambda_u246_u24lambda_u245);
        $this$buildView_u24lambda_u246.setClipChildren(false);
        container.setClipChildren(false);
        container.setClipToPadding(false);
        View plate = new View(this.context);
        FrameLayout.LayoutParams $this$buildView_u24lambda_u249_u24lambda_u247 = new FrameLayout.LayoutParams(logoSize, logoSize);
        $this$buildView_u24lambda_u249_u24lambda_u247.gravity = 17;
        plate.setLayoutParams($this$buildView_u24lambda_u249_u24lambda_u247);
        GradientDrawable $this$buildView_u24lambda_u249_u24lambda_u248 = new GradientDrawable();
        $this$buildView_u24lambda_u249_u24lambda_u248.setShape(1);
        $this$buildView_u24lambda_u249_u24lambda_u248.setColor(0);
        plate.setBackground($this$buildView_u24lambda_u249_u24lambda_u248);
        plate.setVisibility(8);
        this.plateView = plate;
        $this$buildView_u24lambda_u246.addView(plate);
        ImageView $this$buildView_u24lambda_u2411 = new ImageView(this.context);
        FrameLayout.LayoutParams $this$buildView_u24lambda_u2411_u24lambda_u2410 = new FrameLayout.LayoutParams(logoSize, logoSize);
        $this$buildView_u24lambda_u2411_u24lambda_u2410.gravity = 17;
        $this$buildView_u24lambda_u2411.setLayoutParams($this$buildView_u24lambda_u2411_u24lambda_u2410);
        $this$buildView_u24lambda_u2411.setImageResource(R.mipmap.ic_launcher);
        $this$buildView_u24lambda_u2411.setScaleType(ImageView.ScaleType.CENTER_CROP);
        $this$buildView_u24lambda_u2411.setOutlineProvider(new ViewOutlineProvider() { // from class: com.openminis.app.service.ToolOverlayController$buildView$logo$1$2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View v, Outline outline) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setOval(0, 0, v.getWidth(), v.getHeight());
            }
        });
        $this$buildView_u24lambda_u2411.setClipToOutline(true);
        this.logoView = $this$buildView_u24lambda_u2411;
        $this$buildView_u24lambda_u246.addView($this$buildView_u24lambda_u2411);
        RotatingRingView $this$buildView_u24lambda_u2413 = new RotatingRingView(this.context, ringStrokePx, OverlayRingGeometry.INSTANCE.arcCentreRadiusPx(logoSize, ringGapPx, ringStrokePx), RING_COLOR, RING_TRACK_COLOR);
        FrameLayout.LayoutParams $this$buildView_u24lambda_u2413_u24lambda_u2412 = new FrameLayout.LayoutParams(ringTotal, ringTotal);
        $this$buildView_u24lambda_u2413_u24lambda_u2412.gravity = 17;
        $this$buildView_u24lambda_u2413.setLayoutParams($this$buildView_u24lambda_u2413_u24lambda_u2412);
        $this$buildView_u24lambda_u2413.setVisibility(8);
        this.ringView = $this$buildView_u24lambda_u2413;
        $this$buildView_u24lambda_u246.addView($this$buildView_u24lambda_u2413);
        container.addView($this$buildView_u24lambda_u246);
        LinearLayout $this$buildView_u24lambda_u2415 = new LinearLayout(this.context);
        $this$buildView_u24lambda_u2415.setOrientation(1);
        $this$buildView_u24lambda_u2415.setClipToPadding(true);
        $this$buildView_u24lambda_u2415.setClipChildren(true);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u2415_u24lambda_u2414 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$buildView_u24lambda_u2415_u24lambda_u2414.gravity = TASK_PILL_HEIGHT_DP;
        $this$buildView_u24lambda_u2415.setLayoutParams($this$buildView_u24lambda_u2415_u24lambda_u2414);
        LinearLayout labelRow = new LinearLayout(this.context);
        labelRow.setOrientation(0);
        TextView label = new TextView(this.context);
        label.setTextColor(-1);
        label.setTextSize(2, 12.0f);
        label.setText("");
        label.setMaxLines(1);
        label.setEllipsize(TextUtils.TruncateAt.END);
        this.labelView = label;
        labelRow.addView(label, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Chronometer elapsed = new Chronometer(this.context);
        elapsed.setTextColor(Color.argb(200, 220, 220, 220));
        elapsed.setTextSize(2, 10.0f);
        elapsed.setMaxLines(1);
        elapsed.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u2419_u24lambda_u2418 = new LinearLayout.LayoutParams(-2, -2);
        $this$buildView_u24lambda_u2419_u24lambda_u2418.leftMargin = dpToPx(6);
        elapsed.setLayoutParams($this$buildView_u24lambda_u2419_u24lambda_u2418);
        elapsed.setVisibility(8);
        this.elapsedView = elapsed;
        TextView $this$buildView_u24lambda_u2422 = new TextView(this.context);
        $this$buildView_u24lambda_u2422.setTextColor(Color.argb(200, 220, 220, 220));
        $this$buildView_u24lambda_u2422.setTextSize(2, 10.0f);
        $this$buildView_u24lambda_u2422.setText("");
        $this$buildView_u24lambda_u2422.setMaxLines(1);
        int vPad = dpToPx(1);
        int hPad = dpToPx(6);
        $this$buildView_u24lambda_u2422.setPadding(hPad, vPad, hPad, vPad);
        GradientDrawable $this$buildView_u24lambda_u2422_u24lambda_u2420 = new GradientDrawable();
        $this$buildView_u24lambda_u2422_u24lambda_u2420.setShape(0);
        $this$buildView_u24lambda_u2422_u24lambda_u2420.setCornerRadius(density * 8.0f);
        $this$buildView_u24lambda_u2422_u24lambda_u2420.setColor(0);
        $this$buildView_u24lambda_u2422_u24lambda_u2420.setStroke(dpToPx(1), Color.argb(CAPSULE_NON_TEXT_DP, 255, 255, 255));
        $this$buildView_u24lambda_u2422.setBackground($this$buildView_u24lambda_u2422_u24lambda_u2420);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u2422_u24lambda_u2421 = new LinearLayout.LayoutParams(-2, -2);
        $this$buildView_u24lambda_u2422_u24lambda_u2421.leftMargin = dpToPx(6);
        $this$buildView_u24lambda_u2422.setLayoutParams($this$buildView_u24lambda_u2422_u24lambda_u2421);
        $this$buildView_u24lambda_u2422.setVisibility(8);
        this.taskIndexView = $this$buildView_u24lambda_u2422;
        labelRow.addView($this$buildView_u24lambda_u2422);
        $this$buildView_u24lambda_u2415.addView(labelRow);
        LinearLayout statusRow = new LinearLayout(this.context);
        statusRow.setOrientation(0);
        statusRow.setGravity(TASK_PILL_HEIGHT_DP);
        StatusGlyphView $this$buildView_u24lambda_u2425 = new StatusGlyphView(this.context);
        int s = dpToPx(TOOL_ICON_SIZE_DP);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u2425_u24lambda_u2424 = new LinearLayout.LayoutParams(s, s);
        $this$buildView_u24lambda_u2425_u24lambda_u2424.rightMargin = dpToPx(4);
        $this$buildView_u24lambda_u2425_u24lambda_u2424.gravity = TASK_PILL_HEIGHT_DP;
        $this$buildView_u24lambda_u2425.setLayoutParams($this$buildView_u24lambda_u2425_u24lambda_u2424);
        $this$buildView_u24lambda_u2425.setVisibility(8);
        this.replyGlyphView = $this$buildView_u24lambda_u2425;
        statusRow.addView($this$buildView_u24lambda_u2425);
        TextView status = new TextView(this.context);
        status.setTextColor(Color.argb(200, 220, 220, 220));
        status.setTextSize(2, 10.0f);
        status.setText("");
        status.setMaxLines(1);
        status.setEllipsize(TextUtils.TruncateAt.END);
        this.statusView = status;
        statusRow.addView(status, new LinearLayout.LayoutParams(0, -2, 1.0f));
        elapsed.setGravity(1);
        statusRow.addView(elapsed);
        TextView textView = this.taskIndexView;
        if (textView != null) {
            textView.setGravity(1);
        }
        this.rightColumnViews = CollectionsKt.listOf(new TextView[]{$this$buildView_u24lambda_u2422, elapsed});
        this.statusRowView = statusRow;
        $this$buildView_u24lambda_u2415.addView(statusRow);
        container.addView($this$buildView_u24lambda_u2415);
        CloseGlyphView $this$buildView_u24lambda_u2429 = new CloseGlyphView(this.context);
        int s2 = dpToPx(14);
        LinearLayout.LayoutParams $this$buildView_u24lambda_u2429_u24lambda_u2427 = new LinearLayout.LayoutParams(s2, s2);
        $this$buildView_u24lambda_u2429_u24lambda_u2427.leftMargin = dpToPx(10);
        $this$buildView_u24lambda_u2429_u24lambda_u2427.gravity = TASK_PILL_HEIGHT_DP;
        $this$buildView_u24lambda_u2429.setLayoutParams($this$buildView_u24lambda_u2429_u24lambda_u2427);
        $this$buildView_u24lambda_u2429.setOnClickListener(new View.OnClickListener() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onUserDismiss();
            }
        });
        $this$buildView_u24lambda_u2429.setContentDescription($this$buildView_u24lambda_u2429.getContext().getString(R.string.overlay_dismiss));
        this.closeView = $this$buildView_u24lambda_u2429;
        container.addView($this$buildView_u24lambda_u2429);
        return container;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void updateContent$default(ToolOverlayController toolOverlayController, String str, String str2, boolean z, ToolOutcome toolOutcome, String str3, String str4, boolean z2, boolean z3, String str5, int i, int i2, Waiting waiting, int i3, Object obj) throws NoWhenBranchMatchedException {
        Waiting waiting2;
        if ((i3 & 2048) == 0) {
            waiting2 = waiting;
        } else {
            waiting2 = null;
        }
        toolOverlayController.updateContent(str, str2, z, toolOutcome, str3, str4, z2, z3, str5, i, i2, waiting2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    private final void updateContent(String toolName, String statusText, boolean isRunning, ToolOutcome outcome, String replyExcerpt, String toolTitle, boolean isToolRunning, boolean isThinking, String sessionTitle, int taskIndex, int taskTotal, Waiting waiting) throws NoWhenBranchMatchedException {
        String completionWord;
        String rowTitle;
        Pair replyGlyphState;
        boolean z;
        String labelText;
        boolean isWaiting = (waiting == null || isRunning) ? false : true;
        String str = toolTitle;
        boolean hasToolIdentity = ((str == null || StringsKt.isBlank(str)) && toolName == null) ? false : true;
        boolean showStatusRow = isRunning || (hasToolIdentity && !StringsKt.equals(statusText, "Idle", true));
        if (!isRunning && !isWaiting) {
            switch (WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    completionWord = this.context.getString(R.string.overlay_completion_completed);
                    break;
                case 2:
                    completionWord = this.context.getString(R.string.overlay_completion_failed);
                    break;
                case 3:
                    completionWord = this.context.getString(R.string.overlay_completion_timeout);
                    break;
                case 4:
                    completionWord = this.context.getString(R.string.overlay_completion_cancelled);
                    break;
                case 5:
                    completionWord = null;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            completionWord = null;
        }
        TextView lv = this.labelView;
        if (lv != null) {
            String name = ((SoulMetadata) SoulStore.INSTANCE.getCachedMetadata().getValue()).getName();
            if (StringsKt.isBlank(name)) {
                name = SoulMetadata.Companion.getDEFAULT().getName();
            }
            String identityName = name;
            if (sessionTitle != null) {
                labelText = !StringsKt.isBlank(sessionTitle) ? sessionTitle : null;
                if (labelText == null) {
                    if (completionWord == null) {
                        labelText = identityName;
                    } else {
                        labelText = completionWord;
                    }
                }
            } else if (completionWord == null) {
                labelText = identityName;
            } else {
                labelText = completionWord;
            }
            if (labelText != null) {
                lv.setText(labelText);
                lv.setVisibility(0);
            } else {
                lv.setText("");
                lv.setVisibility(8);
            }
        }
        TextView tv = this.taskIndexView;
        if (tv != null) {
            if (taskTotal >= 2 && taskIndex >= 1) {
                tv.setText(this.context.getString(R.string.overlay_task_index, Integer.valueOf(taskIndex), Integer.valueOf(taskTotal)));
                tv.setVisibility(0);
            } else {
                tv.setText("");
                tv.setVisibility(8);
            }
        }
        String replyText = (replyExcerpt == null || StringsKt.isBlank(replyExcerpt)) ? null : replyExcerpt;
        boolean showReplyVariant = (isRunning || replyText == null) ? false : true;
        boolean showStreamingVariant = isRunning && !isToolRunning;
        applyLogoFor(isToolRunning ? toolName : null);
        if (isWaiting) {
            Intrinsics.checkNotNull(waiting);
            rowTitle = waiting.getStatusText();
        } else if (showReplyVariant) {
            rowTitle = replyText;
        } else if (showStreamingVariant) {
            rowTitle = this.context.getString(isThinking ? R.string.overlay_thinking : R.string.overlay_streaming);
        } else if (showStatusRow) {
            String str2 = toolTitle;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                rowTitle = toolTitle;
            } else if (toolName != null) {
                rowTitle = ChatToolFormattingKt.friendlyToolTitleFor(toolName);
            } else {
                rowTitle = null;
            }
        } else {
            rowTitle = null;
        }
        if (!showReplyVariant || isWaiting) {
            replyGlyphState = null;
        } else {
            switch (WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    replyGlyphState = TuplesKt.to(StatusGlyphView.State.Success, Integer.valueOf(SUCCESS_COLOR));
                    break;
                case 2:
                case 3:
                    replyGlyphState = TuplesKt.to(StatusGlyphView.State.Error, Integer.valueOf(FAILURE_COLOR));
                    break;
                case 4:
                case 5:
                    replyGlyphState = null;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        boolean showToolRow = rowTitle != null;
        LinearLayout linearLayout = this.statusRowView;
        if (linearLayout != null) {
            linearLayout.setVisibility(showToolRow ? 0 : 8);
        }
        TextView sv = this.statusView;
        if (sv != null) {
            if (showToolRow) {
                sv.setText(rowTitle);
                sv.setVisibility(0);
            } else {
                sv.setText("");
                sv.setVisibility(8);
            }
        }
        StatusGlyphView gv = this.replyGlyphView;
        if (gv != null) {
            Pair st = replyGlyphState;
            if (showToolRow && st != null) {
                gv.setState((StatusGlyphView.State) st.getFirst(), ((Number) st.getSecond()).intValue());
                gv.setVisibility(0);
            } else {
                gv.setVisibility(8);
            }
        }
        int maxW = RangesKt.coerceAtLeast(fixedCapsuleWidthPx() - dpToPx(80), dpToPx(80));
        TextView textView = this.labelView;
        if (textView != null) {
            textView.setMaxWidth(maxW);
        }
        TextView textView2 = this.statusView;
        if (textView2 != null) {
            textView2.setMaxWidth(maxW);
        }
        View view = this.closeView;
        if (view != null) {
            view.setVisibility(isRunning ? 8 : 0);
        }
        Chronometer elapsed = this.elapsedView;
        if (elapsed != null && isWaiting) {
            Intrinsics.checkNotNull(waiting);
            Long next = waiting.getNextRunElapsedMs();
            if (next != null && next.longValue() > SystemClock.elapsedRealtime()) {
                elapsed.setCountDown(true);
                if (elapsed.getBase() != next.longValue()) {
                    elapsed.setBase(next.longValue());
                }
                elapsed.setOnChronometerTickListener(new Chronometer.OnChronometerTickListener() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda5
                    @Override // android.widget.Chronometer.OnChronometerTickListener
                    public final void onChronometerTick(Chronometer chronometer) {
                        ToolOverlayController.updateContent$lambda$37(chronometer);
                    }
                });
                elapsed.setVisibility(0);
                elapsed.start();
            } else {
                elapsed.stop();
                elapsed.setVisibility(8);
            }
        } else if (elapsed != null) {
            if (elapsed.isCountDown()) {
                elapsed.setCountDown(false);
                elapsed.setOnChronometerTickListener(null);
            }
            Long runStart = (Long) SessionActivityTracker.INSTANCE.getCurrentRunStartedAtMs().getValue();
            if (runStart != null) {
                if (isRunning) {
                    if (elapsed.getBase() != runStart.longValue()) {
                        elapsed.setBase(runStart.longValue());
                    }
                    elapsed.setVisibility(0);
                    elapsed.start();
                } else {
                    elapsed.stop();
                    elapsed.setVisibility(OverlayClock.INSTANCE.completedShowsClock(elapsed.getBase(), SystemClock.elapsedRealtime()) ? 0 : 8);
                }
            } else {
                elapsed.stop();
                elapsed.setVisibility(8);
            }
        }
        RotatingRingView ring = this.ringView;
        if (ring != null) {
            if (isRunning) {
                if (ring.getVisibility() != 0) {
                    z = false;
                    ring.setVisibility(0);
                } else {
                    z = false;
                }
                ObjectAnimator objectAnimator = this.ringAnimator;
                if (objectAnimator != null && objectAnimator.isStarted()) {
                    z = true;
                }
                if (!z) {
                    startRingAnimation(ring);
                }
            } else {
                if (ring.getVisibility() != 8) {
                    ring.setVisibility(8);
                }
                ObjectAnimator objectAnimator2 = this.ringAnimator;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                this.ringAnimator = null;
            }
        }
        equaliseRightColumn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateContent$lambda$37(Chronometer c) {
        if (!c.isCountDown() || c.getBase() > SystemClock.elapsedRealtime()) {
            return;
        }
        c.stop();
    }

    private final void equaliseRightColumn() {
        Iterable $this$filter$iv = this.rightColumnViews;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            View it2 = (View) element$iv$iv;
            if (it2.getVisibility() == 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<View> views = (List) destination$iv$iv;
        if (views.size() < 2) {
            Iterable $this$forEach$iv = this.rightColumnViews;
            for (Object element$iv : $this$forEach$iv) {
                View v = (View) element$iv;
                ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                if (!(layoutParams != null && layoutParams.width == -2)) {
                    ViewGroup.LayoutParams layoutParams2 = v.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams $this$equaliseRightColumn_u24lambda_u2440_u24lambda_u2439 = (LinearLayout.LayoutParams) layoutParams2;
                    $this$equaliseRightColumn_u24lambda_u2440_u24lambda_u2439.width = -2;
                    v.setLayoutParams($this$equaliseRightColumn_u24lambda_u2440_u24lambda_u2439);
                }
            }
            return;
        }
        int unspec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int widest = 0;
        for (View v2 : views) {
            ViewGroup.LayoutParams layoutParams3 = v2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) layoutParams3;
            if (lp.width != -2) {
                lp.width = -2;
                v2.setLayoutParams(lp);
            }
            v2.measure(unspec, unspec);
            if (v2.getMeasuredWidth() > widest) {
                widest = v2.getMeasuredWidth();
            }
        }
        if (widest <= 0) {
            return;
        }
        for (View v3 : views) {
            ViewGroup.LayoutParams layoutParams4 = v3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams lp2 = (LinearLayout.LayoutParams) layoutParams4;
            if (lp2.width != widest) {
                lp2.width = widest;
                v3.setLayoutParams(lp2);
            }
        }
    }

    private final void applyLogoFor(String toolName) {
        ImageView iv = this.logoView;
        if (iv == null) {
            return;
        }
        this.lastLogoToolName = toolName;
        this.logoAppliedNight = isNightNow();
        if (toolName == null) {
            iv.setPadding(0, 0, 0, 0);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.clearColorFilter();
            applySoulIdentityIcon(iv);
            return;
        }
        int inset = (int) (dpToPx(LOGO_SIZE_DP) * GLYPH_INSET_FRACTION);
        iv.setPadding(inset, inset, inset, inset);
        iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int accent = ChatToolFormattingKt.toolAccentColorInt(toolName);
        iv.setImageResource(ChatToolFormattingKt.toolIconResFor(toolName));
        iv.setColorFilter(accent);
        applyPlate(Integer.valueOf(Color.argb(PLATE_ALPHA, Color.red(accent), Color.green(accent), Color.blue(accent))));
    }

    private final void applyPlate(Integer color) {
        View pv = this.plateView;
        if (pv == null) {
            return;
        }
        if (color == null) {
            pv.setVisibility(8);
            return;
        }
        Drawable background = pv.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color.intValue());
        }
        pv.setVisibility(0);
    }

    private final void applySoulIdentityIcon(ImageView iv) {
        String icon = ((SoulMetadata) SoulStore.INSTANCE.getCachedMetadata().getValue()).getIcon();
        if (StringsKt.isBlank(icon)) {
            applyLauncherMark(iv);
            return;
        }
        Bitmap bmp = SoulIcon.INSTANCE.decode(icon);
        if (bmp != null) {
            iv.setPadding(0, 0, 0, 0);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.clearColorFilter();
            iv.setImageBitmap(bmp);
            applyPlate(Integer.valueOf(LOGO_DISC_COLOR));
            return;
        }
        int px = dpToPx(LOGO_SIZE_DP);
        Bitmap it = emojiBitmap(icon, px);
        if (it != null) {
            iv.setPadding(0, 0, 0, 0);
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            iv.clearColorFilter();
            iv.setImageBitmap(it);
            applyPlate(Integer.valueOf(LOGO_DISC_COLOR));
            return;
        }
        applyLauncherMark(iv);
    }

    private final void applyLauncherMark(ImageView iv) {
        iv.setPadding(0, 0, 0, 0);
        iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
        iv.clearColorFilter();
        iv.setImageResource(R.mipmap.ic_launcher);
        applyPlate(null);
    }

    private final boolean isNightNow() {
        return (this.context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private final Bitmap emojiBitmap(String glyph, int sizePx) {
        Object obj;
        if (sizePx <= 0) {
            return null;
        }
        Pair<Pair<String, Integer>, Bitmap> pair = this.cachedEmojiBitmap;
        if (pair != null) {
            Pair key = (Pair) pair.component1();
            Bitmap bmp = (Bitmap) pair.component2();
            if (Intrinsics.areEqual(key, TuplesKt.to(glyph, Integer.valueOf(sizePx)))) {
                return bmp;
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            ToolOverlayController $this$emojiBitmap_u24lambda_u2445 = this;
            Bitmap bmp2 = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bmp2, "createBitmap(...)");
            Canvas canvas = new Canvas(bmp2);
            Paint paint = new Paint(1);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(sizePx * 0.72f);
            Paint.FontMetrics fm = paint.getFontMetrics();
            float baseline = (sizePx / 2.0f) - ((fm.ascent + fm.descent) / 2.0f);
            canvas.drawText(glyph, sizePx / 2.0f, baseline, paint);
            $this$emojiBitmap_u24lambda_u2445.cachedEmojiBitmap = TuplesKt.to(TuplesKt.to(glyph, Integer.valueOf(sizePx)), bmp2);
            obj = Result.constructor-impl(bmp2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final void startRingAnimation(View target) {
        ObjectAnimator objectAnimator = this.ringAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator $this$startRingAnimation_u24lambda_u2446 = ObjectAnimator.ofFloat(target, (Property<View, Float>) View.ROTATION, RING_GAP_DP, 360.0f);
        $this$startRingAnimation_u24lambda_u2446.setDuration(1100L);
        $this$startRingAnimation_u24lambda_u2446.setRepeatCount(-1);
        $this$startRingAnimation_u24lambda_u2446.setRepeatMode(1);
        $this$startRingAnimation_u24lambda_u2446.setInterpolator(new LinearInterpolator());
        $this$startRingAnimation_u24lambda_u2446.start();
        this.ringAnimator = $this$startRingAnimation_u24lambda_u2446;
    }

    private final void attachTouchListener(final View target, final WindowManager.LayoutParams params) {
        final int slopPx = (int) (this.context.getResources().getDisplayMetrics().density * 8.0f);
        final Ref.FloatRef downX = new Ref.FloatRef();
        final Ref.FloatRef downY = new Ref.FloatRef();
        final Ref.IntRef startParamX = new Ref.IntRef();
        final Ref.IntRef startParamY = new Ref.IntRef();
        final Ref.BooleanRef dragging = new Ref.BooleanRef();
        target.setOnTouchListener(new View.OnTouchListener() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ToolOverlayController.attachTouchListener$lambda$47(downX, downY, startParamX, params, startParamY, dragging, slopPx, this, target, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachTouchListener$lambda$47(Ref.FloatRef $downX, Ref.FloatRef $downY, Ref.IntRef $startParamX, WindowManager.LayoutParams $params, Ref.IntRef $startParamY, Ref.BooleanRef $dragging, int $slopPx, ToolOverlayController this$0, View $target, View view, MotionEvent ev) {
        switch (ev.getAction()) {
            case 0:
                $downX.element = ev.getRawX();
                $downY.element = ev.getRawY();
                $startParamX.element = $params.x;
                $startParamY.element = $params.y;
                $dragging.element = false;
                return true;
            case SendReturnMode.PREF_SEND /* 1 */:
                if ($dragging.element) {
                    DisplayMetrics dm = this$0.context.getResources().getDisplayMetrics();
                    OverlayPosition.INSTANCE.dragEnded(this$0.positionStore, dm.widthPixels, dm.heightPixels, new OverlayPosition.Point($params.x, $params.y));
                    OverlayPosition.Point at = OverlayPosition.INSTANCE.displayed(this$0.positionStore, this$0.defaultPosition(), dm.widthPixels, dm.heightPixels, this$0.fixedCapsuleWidthPx(), this$0.dpToPx(CAPSULE_HEIGHT_DP), this$0.systemBarAvoidance(dm.widthPixels, dm.heightPixels));
                    if (at.getX() != $params.x || at.getY() != $params.y) {
                        $params.x = at.getX();
                        $params.y = at.getY();
                        try {
                            this$0.windowManager.updateViewLayout($target, $params);
                        } catch (Throwable e) {
                            Log.w(TAG, "drag snap relayout failed: " + e.getMessage());
                        }
                    }
                    break;
                } else {
                    this$0.onTap();
                }
                return true;
            case 2:
                int dx = (int) (ev.getRawX() - $downX.element);
                int dy = (int) (ev.getRawY() - $downY.element);
                if (!$dragging.element && (Math.abs(dx) > $slopPx || Math.abs(dy) > $slopPx)) {
                    $dragging.element = true;
                }
                if ($dragging.element) {
                    $params.x = $startParamX.element + dx;
                    $params.y = $startParamY.element + dy;
                    try {
                        this$0.windowManager.updateViewLayout($target, $params);
                    } catch (Throwable e2) {
                        Log.w(TAG, "updateViewLayout failed: " + e2.getMessage());
                    }
                    break;
                }
                return true;
            case 3:
                $dragging.element = false;
                return true;
            default:
                return false;
        }
    }

    private final void onTap() {
        try {
            String sid = this.pendingSessionId;
            Intent launchIntent = new Intent(this.context, Class.forName("com.openminis.app.MainActivity"));
            String str = sid;
            if (!(str == null || StringsKt.isBlank(str))) {
                launchIntent.setData(Uri.parse("minis://session/" + sid));
            }
            launchIntent.setFlags(872415232);
            this.context.startActivity(launchIntent);
        } catch (Throwable e) {
            Log.w(TAG, "tap-to-foreground failed: " + e.getMessage());
        }
        onUserDismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserDismiss() {
        try {
            Function0<Unit> function0 = this.onDismissByUser;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
        }
        hide();
    }

    private final int fixedCapsuleWidthPx() {
        DisplayMetrics dm = this.context.getResources().getDisplayMetrics();
        int cap = Math.min((int) (dm.widthPixels * 0.7f), dpToPx(CAPSULE_WIDTH_CAP_DP));
        return RangesKt.coerceAtLeast(RangesKt.coerceAtMost((int) (dm.widthPixels * CAPSULE_WIDTH_FRACTION), cap), dpToPx(CAPSULE_WIDTH_FLOOR_DP));
    }

    public final void onConfigurationChanged() {
        this.mainHandler.post(new Runnable() { // from class: com.openminis.app.service.ToolOverlayController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ToolOverlayController.onConfigurationChanged$lambda$49(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigurationChanged$lambda$49(ToolOverlayController this$0) {
        View v = this$0.view;
        if (v == null) {
            return;
        }
        if (this$0.isNightNow() != this$0.logoAppliedNight) {
            this$0.applyLogoFor(this$0.lastLogoToolName);
        }
        WindowManager.LayoutParams params = this$0.layoutParams;
        if (params == null) {
            return;
        }
        DisplayMetrics dm = this$0.context.getResources().getDisplayMetrics();
        int width = this$0.fixedCapsuleWidthPx();
        int height = this$0.dpToPx(CAPSULE_HEIGHT_DP);
        OverlayPosition.Point at = OverlayPosition.INSTANCE.displayed(this$0.positionStore, this$0.defaultPosition(), dm.widthPixels, dm.heightPixels, width, height, this$0.systemBarAvoidance(dm.widthPixels, dm.heightPixels));
        if (params.width == width && params.x == at.getX() && params.y == at.getY()) {
            return;
        }
        params.width = width;
        params.x = at.getX();
        params.y = at.getY();
        try {
            this$0.windowManager.updateViewLayout(v, params);
        } catch (Throwable e) {
            Log.w(TAG, "onConfigurationChanged relayout failed: " + e.getMessage());
        }
    }

    private final OverlayPosition.Point defaultPosition() {
        DisplayMetrics metrics = this.context.getResources().getDisplayMetrics();
        int padding = dpToPx(10);
        int approxOverlayHeight = dpToPx(42);
        int approxNavBar = dpToPx(48);
        return new OverlayPosition.Point(padding, ((metrics.heightPixels - approxOverlayHeight) - approxNavBar) - padding);
    }

    private final OverlayPosition.Avoid systemBarAvoidance(int screenW, int screenH) {
        Object obj;
        OverlayPosition.Orientation orientation = OverlayPosition.Orientation.INSTANCE.of(screenW, screenH);
        int top = statusBarTop();
        if (orientation == OverlayPosition.Orientation.LANDSCAPE && Build.VERSION.SDK_INT >= 30) {
            try {
                Result.Companion companion = Result.Companion;
                ToolOverlayController $this$systemBarAvoidance_u24lambda_u2450 = this;
                obj = Result.constructor-impl($this$systemBarAvoidance_u24lambda_u2450.windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.mandatorySystemGestures()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                Log.w(TAG, "system bar insets unavailable: " + it.getMessage());
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Insets insets = (Insets) obj;
            return insets == null ? OverlayPosition.INSTANCE.avoidFor(orientation, 0, 0, 0, top) : OverlayPosition.INSTANCE.avoidFor(orientation, insets.left, insets.right, insets.bottom, top);
        }
        return OverlayPosition.INSTANCE.avoidFor(orientation, 0, 0, 0, top);
    }

    private final int statusBarTop() {
        Object obj;
        Object obj2;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Result.Companion companion = Result.Companion;
                ToolOverlayController $this$statusBarTop_u24lambda_u2452 = this;
                obj = Result.constructor-impl(Integer.valueOf($this$statusBarTop_u24lambda_u2452.windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout()).top));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                Log.w(TAG, "status bar inset unavailable: " + it.getMessage());
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                return RangesKt.coerceAtLeast(num.intValue(), 0);
            }
        }
        int id = this.context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (id == 0) {
            return 0;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            ToolOverlayController $this$statusBarTop_u24lambda_u2455 = this;
            obj2 = Result.constructor-impl(Integer.valueOf($this$statusBarTop_u24lambda_u2455.context.getResources().getDimensionPixelSize(id)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = 0;
        }
        return RangesKt.coerceAtLeast(((Number) obj2).intValue(), 0);
    }

    private final int dpToPx(int dp) {
        return (int) ((dp * this.context.getResources().getDisplayMetrics().density) + CAPSULE_WIDTH_FRACTION);
    }

    /* JADX INFO: compiled from: ToolOverlayController.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController$RotatingRingView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "strokeWidthPx", "", "centreRadiusPx", "ringColor", "", "trackColor", "<init>", "(Landroid/content/Context;FFII)V", "trackPaint", "Landroid/graphics/Paint;", "arcPaint", "rect", "Landroid/graphics/RectF;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final class RotatingRingView extends View {
        private final Paint arcPaint;
        private final float centreRadiusPx;
        private final RectF rect;
        private final float strokeWidthPx;
        private final Paint trackPaint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotatingRingView(Context context, float strokeWidthPx, float centreRadiusPx, int ringColor, int trackColor) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.strokeWidthPx = strokeWidthPx;
            this.centreRadiusPx = centreRadiusPx;
            Paint $this$trackPaint_u24lambda_u240 = new Paint(1);
            $this$trackPaint_u24lambda_u240.setStyle(Paint.Style.STROKE);
            $this$trackPaint_u24lambda_u240.setStrokeCap(Paint.Cap.BUTT);
            $this$trackPaint_u24lambda_u240.setColor(trackColor);
            $this$trackPaint_u24lambda_u240.setStrokeWidth(this.strokeWidthPx);
            this.trackPaint = $this$trackPaint_u24lambda_u240;
            Paint $this$arcPaint_u24lambda_u241 = new Paint(1);
            $this$arcPaint_u24lambda_u241.setStyle(Paint.Style.STROKE);
            $this$arcPaint_u24lambda_u241.setStrokeCap(Paint.Cap.ROUND);
            $this$arcPaint_u24lambda_u241.setColor(ringColor);
            $this$arcPaint_u24lambda_u241.setStrokeWidth(this.strokeWidthPx);
            this.arcPaint = $this$arcPaint_u24lambda_u241;
            this.rect = new RectF();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float cx = getWidth() / 2.0f;
            float cy = getHeight() / 2.0f;
            this.rect.set(cx - this.centreRadiusPx, cy - this.centreRadiusPx, this.centreRadiusPx + cx, this.centreRadiusPx + cy);
            canvas.drawArc(this.rect, ToolOverlayController.RING_GAP_DP, 360.0f, false, this.trackPaint);
            canvas.drawArc(this.rect, -90.0f, 100.0f, false, this.arcPaint);
        }
    }

    /* JADX INFO: compiled from: ToolOverlayController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController$CloseGlyphView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final class CloseGlyphView extends View {
        private final Paint paint;
        private final Path path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CloseGlyphView(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Paint $this$paint_u24lambda_u240 = new Paint(1);
            $this$paint_u24lambda_u240.setStyle(Paint.Style.STROKE);
            $this$paint_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
            $this$paint_u24lambda_u240.setColor(Color.argb(220, 200, 200, 200));
            this.paint = $this$paint_u24lambda_u240;
            this.path = new Path();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float w = getWidth();
            float h = getHeight();
            if (w <= ToolOverlayController.RING_GAP_DP || h <= ToolOverlayController.RING_GAP_DP) {
                return;
            }
            this.paint.setStrokeWidth(RangesKt.coerceAtLeast(0.14f * w, 2.0f));
            this.path.reset();
            this.path.moveTo(w * 0.25f, h * 0.25f);
            this.path.lineTo(w * 0.75f, h * 0.75f);
            this.path.moveTo(w * 0.75f, h * 0.25f);
            this.path.lineTo(0.25f * w, 0.75f * h);
            canvas.drawPath(this.path, this.paint);
        }
    }

    /* JADX INFO: compiled from: ToolOverlayController.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController$StatusGlyphView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "state", "Lcom/openminis/app/service/ToolOverlayController$StatusGlyphView$State;", "paint", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "setState", "", "newState", "color", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "State", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    private static final class StatusGlyphView extends View {
        private final Paint paint;
        private final Path path;
        private State state;

        /* JADX INFO: compiled from: ToolOverlayController.kt */
        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[State.values().length];
                try {
                    iArr[State.Success.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[State.Error.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusGlyphView(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.state = State.Success;
            Paint $this$paint_u24lambda_u240 = new Paint(1);
            $this$paint_u24lambda_u240.setStyle(Paint.Style.STROKE);
            $this$paint_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
            $this$paint_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
            $this$paint_u24lambda_u240.setColor(Color.parseColor("#4CAF50"));
            this.paint = $this$paint_u24lambda_u240;
            this.path = new Path();
        }

        /* JADX INFO: compiled from: ToolOverlayController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/service/ToolOverlayController$StatusGlyphView$State;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Error", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        public enum State {
            Success,
            Error;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }
        }

        public final void setState(State newState, int color) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            this.state = newState;
            this.paint.setColor(color);
            invalidate();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.view.View
        protected void onDraw(Canvas canvas) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float w = getWidth();
            float h = getHeight();
            if (w <= ToolOverlayController.RING_GAP_DP || h <= ToolOverlayController.RING_GAP_DP) {
                return;
            }
            this.paint.setStrokeWidth(RangesKt.coerceAtLeast(0.16f * w, 2.0f));
            this.path.reset();
            switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    this.path.moveTo(0.18f * w, 0.52f * h);
                    this.path.lineTo(0.42f * w, 0.74f * h);
                    this.path.lineTo(0.82f * w, 0.3f * h);
                    break;
                case 2:
                    this.path.moveTo(w * 0.22f, h * 0.22f);
                    this.path.lineTo(w * 0.78f, h * 0.78f);
                    this.path.moveTo(w * 0.78f, h * 0.22f);
                    this.path.lineTo(0.22f * w, 0.78f * h);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            canvas.drawPath(this.path, this.paint);
        }
    }
}
