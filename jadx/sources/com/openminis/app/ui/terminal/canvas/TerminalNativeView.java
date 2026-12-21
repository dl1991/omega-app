package com.openminis.app.ui.terminal.canvas;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.ActionMode;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.openminis.app.ui.terminal.emulator.CursorShape;
import com.openminis.app.ui.terminal.emulator.TerminalCell;
import com.openminis.app.ui.terminal.emulator.TerminalEmulator;
import com.openminis.app.ui.terminal.emulator.TerminalPalette;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TerminalNativeView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u001d,\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010#\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0017J\b\u0010&\u001a\u00020\u0011H\u0002J\b\u0010'\u001a\u00020\u0011H\u0014J\b\u0010(\u001a\u00020\u0011H\u0014J(\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH\u0014J\u0010\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u000207H\u0016J\u0018\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u0017H\u0002J$\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0<2\u0006\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002J\b\u0010?\u001a\u00020\u0011H\u0002J\u0010\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020BH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\n\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/openminis/app/ui/terminal/canvas/TerminalNativeView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "typeface", "Landroid/graphics/Typeface;", "<init>", "(Landroid/content/Context;Landroid/graphics/Typeface;)V", "emulator", "Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;", "onResize", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "cols", "rows", "", "onTap", "Lkotlin/Function0;", "basePaint", "Landroid/graphics/Paint;", "cellWidth", "", "cellHeight", "baselineOffset", "cursorVisible", "", "blinkRunnable", "com/openminis/app/ui/terminal/canvas/TerminalNativeView$blinkRunnable$1", "Lcom/openminis/app/ui/terminal/canvas/TerminalNativeView$blinkRunnable$1;", "actionMode", "Landroid/view/ActionMode;", "lastSelEndX", "lastSelEndY", "attachEmulator", "setFontSizeSp", "sp", "recomputeMetrics", "onAttachedToWindow", "onDetachedFromWindow", "lastEmulatorVersion", "", "emulatorTick", "com/openminis/app/ui/terminal/canvas/TerminalNativeView$emulatorTick$1", "Lcom/openminis/app/ui/terminal/canvas/TerminalNativeView$emulatorTick$1;", "onSizeChanged", "w", "h", "oldw", "oldh", "gestureDetector", "Landroid/view/GestureDetector;", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "startSelectionAt", "px", "py", "wordExpand", "Lkotlin/Pair;", "col", "row", "startActionModeFloating", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalNativeView extends View {
    private static final int MENU_COPY = 1;
    private static final int MENU_SELECT_ALL = 2;
    private ActionMode actionMode;
    private final Paint basePaint;
    private float baselineOffset;
    private final TerminalNativeView$blinkRunnable$1 blinkRunnable;
    private float cellHeight;
    private float cellWidth;
    private int cols;
    private boolean cursorVisible;
    private TerminalEmulator emulator;
    private final TerminalNativeView$emulatorTick$1 emulatorTick;
    private final GestureDetector gestureDetector;
    private long lastEmulatorVersion;
    private int lastSelEndX;
    private int lastSelEndY;
    private Function2<? super Integer, ? super Integer, Unit> onResize;
    private Function0<Unit> onTap;
    private int rows;
    private final Typeface typeface;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TerminalNativeView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CursorShape.values().length];
            try {
                iArr[CursorShape.BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[CursorShape.UNDERLINE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[CursorShape.BAR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TerminalNativeView(Context context, Typeface typeface, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? Typeface.MONOSPACE : typeface);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TerminalNativeView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.openminis.app.ui.terminal.canvas.TerminalNativeView$blinkRunnable$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.openminis.app.ui.terminal.canvas.TerminalNativeView$emulatorTick$1] */
    public TerminalNativeView(Context context, Typeface typeface) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.typeface = typeface;
        this.onResize = new Function2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TerminalNativeView.onResize$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        };
        this.onTap = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        Paint $this$basePaint_u24lambda_u242 = new Paint();
        $this$basePaint_u24lambda_u242.setTypeface(this.typeface);
        $this$basePaint_u24lambda_u242.setTextSize(getResources().getDisplayMetrics().scaledDensity * 13.0f);
        $this$basePaint_u24lambda_u242.setAntiAlias(true);
        $this$basePaint_u24lambda_u242.setSubpixelText(true);
        this.basePaint = $this$basePaint_u24lambda_u242;
        this.cols = 80;
        this.rows = 24;
        this.cursorVisible = true;
        this.blinkRunnable = new Runnable() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$blinkRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                this.this$0.cursorVisible = !this.this$0.cursorVisible;
                this.this$0.invalidate();
                this.this$0.postDelayed(this, 500L);
            }
        };
        setFocusable(true);
        setClickable(true);
        recomputeMetrics();
        this.lastEmulatorVersion = -1L;
        this.emulatorTick = new Runnable() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$emulatorTick$1
            @Override // java.lang.Runnable
            public void run() {
                State<Long> version;
                TerminalEmulator terminalEmulator = this.this$0.emulator;
                long v = (terminalEmulator == null || (version = terminalEmulator.getVersion()) == null) ? -1L : version.getValue().longValue();
                if (v != this.this$0.lastEmulatorVersion) {
                    this.this$0.lastEmulatorVersion = v;
                    this.this$0.invalidate();
                }
                this.this$0.postDelayed(this, 16L);
            }
        };
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent e) {
                State<int[]> selectionRect;
                Intrinsics.checkNotNullParameter(e, "e");
                TerminalEmulator terminalEmulator = this.this$0.emulator;
                if (((terminalEmulator == null || (selectionRect = terminalEmulator.getSelectionRect()) == null) ? null : selectionRect.getValue()) != null) {
                    TerminalEmulator terminalEmulator2 = this.this$0.emulator;
                    if (terminalEmulator2 != null) {
                        terminalEmulator2.clearSelectionRect();
                    }
                    ActionMode actionMode = this.this$0.actionMode;
                    if (actionMode != null) {
                        actionMode.finish();
                    }
                    return true;
                }
                this.this$0.onTap.invoke();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.this$0.startSelectionAt(e.getX(), e.getY());
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                TerminalEmulator em = this.this$0.emulator;
                if (em == null) {
                    return false;
                }
                int rowDelta = (int) ((-distanceY) / this.this$0.cellHeight);
                if (rowDelta != 0) {
                    em.setScrollOffset(RangesKt.coerceAtLeast(em.getScrollOffset() + rowDelta, 0));
                    return true;
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResize$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    public final void attachEmulator(TerminalEmulator emulator, Function2<? super Integer, ? super Integer, Unit> onResize, Function0<Unit> onTap) {
        Intrinsics.checkNotNullParameter(emulator, "emulator");
        Intrinsics.checkNotNullParameter(onResize, "onResize");
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        this.emulator = emulator;
        this.onResize = onResize;
        this.onTap = onTap;
        invalidate();
    }

    public final void setFontSizeSp(float sp) {
        this.basePaint.setTextSize(getResources().getDisplayMetrics().scaledDensity * sp);
        recomputeMetrics();
        requestLayout();
        invalidate();
    }

    private final void recomputeMetrics() {
        this.cellWidth = this.basePaint.measureText("M");
        Paint.FontMetrics fm = this.basePaint.getFontMetrics();
        this.cellHeight = fm.bottom - fm.top;
        this.baselineOffset = -fm.top;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this.blinkRunnable);
        post(this.emulatorTick);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.blinkRunnable);
        removeCallbacks(this.emulatorTick);
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        int newCols = Math.max(1, (int) (w / this.cellWidth));
        int newRows = Math.max(1, (int) (h / this.cellHeight));
        if (newCols != this.cols || newRows != this.rows) {
            this.cols = newCols;
            this.rows = newRows;
            this.onResize.invoke(Integer.valueOf(newCols), Integer.valueOf(newRows));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.gestureDetector.onTouchEvent(event) || super.onTouchEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSelectionAt(float px, float py) {
        TerminalEmulator em = this.emulator;
        if (em == null || this.cellWidth <= 0.0f || this.cellHeight <= 0.0f) {
            return;
        }
        int col = RangesKt.coerceIn((int) (px / this.cellWidth), 0, this.cols - 1);
        int row = RangesKt.coerceIn((int) (py / this.cellHeight), 0, this.rows - 1);
        Pair<Integer, Integer> pairWordExpand = wordExpand(col, row);
        int sx = pairWordExpand.component1().intValue();
        int ex = pairWordExpand.component2().intValue();
        em.setSelectionRect(sx, row, ex, row);
        this.lastSelEndX = (int) ((ex + 1) * this.cellWidth);
        this.lastSelEndY = (int) ((row + 1) * this.cellHeight);
        performHapticFeedback(0);
        startActionModeFloating();
    }

    private final Pair<Integer, Integer> wordExpand(int col, int row) {
        TerminalEmulator em = this.emulator;
        if (em == null) {
            return TuplesKt.to(Integer.valueOf(col), Integer.valueOf(col));
        }
        List<TerminalCell[]> listVisibleLines = em.visibleLines();
        boolean z = false;
        if (!(row >= 0 && row < listVisibleLines.size())) {
            return TuplesKt.to(Integer.valueOf(col), Integer.valueOf(col));
        }
        TerminalCell[] line = listVisibleLines.get(row);
        if (col >= 0 && col < line.length) {
            z = true;
        }
        if (z && wordExpand$isWordChar(line[col].getChar())) {
            int sx = col;
            int ex = col;
            while (sx > 0 && wordExpand$isWordChar(line[sx - 1].getChar())) {
                sx--;
            }
            while (ex < line.length - 1 && wordExpand$isWordChar(line[ex + 1].getChar())) {
                ex++;
            }
            return TuplesKt.to(Integer.valueOf(sx), Integer.valueOf(ex));
        }
        return TuplesKt.to(Integer.valueOf(col), Integer.valueOf(col));
    }

    private static final boolean wordExpand$isWordChar(int c) {
        char ch = (char) c;
        return Character.isLetterOrDigit(ch) || ch == '_' || ch == '-' || ch == '.' || ch == '/' || ch == ':' || ch == '?' || ch == '&' || ch == '=' || ch == '+' || ch == '%' || ch == '#' || ch == '~' || ch == '@';
    }

    private final void startActionModeFloating() {
        if (this.actionMode != null) {
            return;
        }
        this.actionMode = startActionMode(new ActionMode.Callback2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeView$startActionModeFloating$callback$1
            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(menu, "menu");
                menu.add(0, 1, 0, R.string.copy).setShowAsAction(2);
                menu.add(0, 2, 1, R.string.selectAll).setShowAsAction(1);
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(menu, "menu");
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(item, "item");
                TerminalEmulator em = this.this$0.emulator;
                if (em == null) {
                    return false;
                }
                switch (item.getItemId()) {
                    case 1:
                        int[] sel = em.getSelectionRect().getValue();
                        if (sel != null) {
                            String text = em.getSelectedText(sel[0], sel[1], sel[2], sel[3]);
                            if (text.length() > 0) {
                                Object systemService = this.this$0.getContext().getSystemService("clipboard");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                ClipboardManager cb = (ClipboardManager) systemService;
                                cb.setPrimaryClip(ClipData.newPlainText("Omega Shell", text));
                            }
                        }
                        mode.finish();
                        return true;
                    case 2:
                        em.setSelectionRect(0, 0, this.this$0.cols - 1, this.this$0.rows - 1);
                        this.this$0.lastSelEndX = (int) (this.this$0.cols * this.this$0.cellWidth);
                        this.this$0.lastSelEndY = (int) (this.this$0.rows * this.this$0.cellHeight);
                        return true;
                    default:
                        return false;
                }
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                this.this$0.actionMode = null;
                TerminalEmulator terminalEmulator = this.this$0.emulator;
                if (terminalEmulator != null) {
                    terminalEmulator.clearSelectionRect();
                }
            }

            @Override // android.view.ActionMode.Callback2
            public void onGetContentRect(ActionMode mode, View view, Rect outRect) {
                int[] it;
                State<int[]> selectionRect;
                Intrinsics.checkNotNullParameter(mode, "mode");
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                TerminalEmulator em = this.this$0.emulator;
                int[] sel = (em == null || (selectionRect = em.getSelectionRect()) == null) ? null : selectionRect.getValue();
                if (sel == null) {
                    super.onGetContentRect(mode, view, outRect);
                    return;
                }
                if (sel[1] < sel[3] || (sel[1] == sel[3] && sel[0] <= sel[2])) {
                    it = new int[]{sel[0], sel[1], sel[2], sel[3]};
                } else {
                    it = new int[]{sel[2], sel[3], sel[0], sel[1]};
                }
                List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(it[0]), Integer.valueOf(it[1]), Integer.valueOf(it[2]), Integer.valueOf(it[3])});
                int sx = ((Number) listListOf.get(0)).intValue();
                int sy = ((Number) listListOf.get(1)).intValue();
                int ex = ((Number) listListOf.get(2)).intValue();
                int ey = ((Number) listListOf.get(3)).intValue();
                outRect.set((int) (sx * this.this$0.cellWidth), (int) (sy * this.this$0.cellHeight), (int) ((ex + 1) * this.this$0.cellWidth), (int) ((ey + 1) * this.this$0.cellHeight));
            }
        }, 1);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int[] it;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        TerminalEmulator em = this.emulator;
        if (em == null) {
            return;
        }
        List<TerminalCell[]> listVisibleLines = em.visibleLines();
        canvas.drawColor(TerminalNativeViewKt.m12661toArgbInt8_81llA(TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU()));
        int size = listVisibleLines.size();
        for (int r = 0; r < size; r++) {
            TerminalCell[] row = listVisibleLines.get(r);
            float y = r * this.cellHeight;
            int c = 0;
            for (int length = row.length; c < length; length = length) {
                TerminalCell cell = row[c];
                if (!cell.isWideTrailer()) {
                    TerminalNativeViewKt.drawCellNative(canvas, this.basePaint, cell, c * this.cellWidth, y, this.cellWidth, this.cellHeight, this.baselineOffset);
                }
                c++;
            }
        }
        int[] sel = em.getSelectionRect().getValue();
        int i = 0;
        if (sel != null) {
            if (sel[1] < sel[3] || (sel[1] == sel[3] && sel[0] <= sel[2])) {
                it = new int[]{sel[0], sel[1], sel[2], sel[3]};
            } else {
                it = new int[]{sel[2], sel[3], sel[0], sel[1]};
            }
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(it[0]), Integer.valueOf(it[1]), Integer.valueOf(it[2]), Integer.valueOf(it[3])});
            int sx = ((Number) listListOf.get(0)).intValue();
            int sy = ((Number) listListOf.get(1)).intValue();
            int ex = ((Number) listListOf.get(2)).intValue();
            int ey = ((Number) listListOf.get(3)).intValue();
            Paint selPaint = new Paint();
            selPaint.setColor(Color.argb(102, 51, 153, 255));
            selPaint.setStyle(Paint.Style.FILL);
            if (sy <= ey) {
                int r2 = sy;
                while (true) {
                    if (((r2 < 0 || r2 >= this.rows) ? i : 1) != 0) {
                        int cStart = r2 == sy ? sx : i;
                        int cEnd = r2 == ey ? ex + 1 : this.cols;
                        if (cEnd > cStart) {
                            canvas.drawRect(this.cellWidth * cStart, this.cellHeight * r2, this.cellWidth * cEnd, (r2 + 1) * this.cellHeight, selPaint);
                        }
                    }
                    if (r2 == ey) {
                        break;
                    }
                    r2++;
                    i = 0;
                }
            }
        }
        if (em.getCursorVisible() && this.cursorVisible && em.getScrollOffset() == 0) {
            Pair<Integer, Integer> pairCursorPos = em.cursorPos();
            int cc = pairCursorPos.component1().intValue();
            int cr = pairCursorPos.component2().intValue();
            if (cr >= 0 && cr < this.rows) {
                if (cc >= 0 && cc < this.cols) {
                    float cx = cc * this.cellWidth;
                    float cy = cr * this.cellHeight;
                    Paint cursorPaint = new Paint();
                    cursorPaint.setColor(TerminalNativeViewKt.m12661toArgbInt8_81llA(TerminalPalette.INSTANCE.m12674getDefaultForeground0d7_KjU()));
                    cursorPaint.setStyle(Paint.Style.FILL);
                    switch (WhenMappings.$EnumSwitchMapping$0[em.getCursorShape().ordinal()]) {
                        case 1:
                            canvas.drawRect(cx, cy, cx + this.cellWidth, cy + this.cellHeight, cursorPaint);
                            TerminalCell[] terminalCellArr = (TerminalCell[]) CollectionsKt.getOrNull(listVisibleLines, cr);
                            TerminalCell cell2 = terminalCellArr != null ? (TerminalCell) ArraysKt.getOrNull(terminalCellArr, cc) : null;
                            if (cell2 != null && cell2.getChar() != 32) {
                                Paint textPaint = new Paint(this.basePaint);
                                textPaint.setColor(TerminalNativeViewKt.m12661toArgbInt8_81llA(TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU()));
                                canvas.drawText(new String(new int[]{cell2.getChar()}, 0, 1), cx, cy + this.baselineOffset, textPaint);
                                return;
                            }
                            return;
                        case 2:
                            canvas.drawRect(cx, (cy + this.cellHeight) - 2.0f, this.cellWidth + cx, cy + this.cellHeight, cursorPaint);
                            return;
                        case 3:
                            canvas.drawRect(cx, cy, cx + 2.0f, cy + this.cellHeight, cursorPaint);
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
    }
}
