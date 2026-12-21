package com.openminis.app.ui.terminal.emulator;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.view.MotionEventCompat;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.HandlerStub;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: TerminalEmulator.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010A\u001a\u0002032\u0006\u0010B\u001a\u0002022\b\b\u0002\u0010C\u001a\u00020\u0003J\u0012\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0EJ\u0016\u0010H\u001a\u0002032\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0003J\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030LJ\u0006\u0010M\u001a\u000209J&\u0010R\u001a\u0002032\u0006\u0010S\u001a\u00020\u00032\u0006\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\u00032\u0006\u0010V\u001a\u00020\u0003J\u0006\u0010W\u001a\u000203J&\u0010X\u001a\u00020,2\u0006\u0010S\u001a\u00020\u00032\u0006\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\u00032\u0006\u0010V\u001a\u00020\u0003J\u0006\u0010Y\u001a\u00020,J\u0010\u0010Z\u001a\u0002032\u0006\u0010[\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u0002032\u0006\u0010^\u001a\u00020\u0003H\u0002J'\u0010_\u001a\u0002032\u0006\u0010`\u001a\u00020O2\b\u0010a\u001a\u0004\u0018\u00010b2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0002\u0010dJ\u0018\u0010e\u001a\u0002032\u0006\u0010`\u001a\u00020O2\u0006\u0010f\u001a\u00020\u0015H\u0002J\u0010\u0010g\u001a\u0002032\u0006\u0010`\u001a\u00020OH\u0002J \u0010h\u001a\u00020\u00032\u0006\u0010`\u001a\u00020O2\u0006\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0015H\u0002J\u0010\u0010k\u001a\u0002032\u0006\u0010l\u001a\u00020bH\u0002J\u0018\u0010m\u001a\u0002032\u0006\u0010n\u001a\u00020\u00032\u0006\u0010o\u001a\u00020,H\u0002J\u0010\u0010p\u001a\u0002032\u0006\u0010o\u001a\u00020,H\u0002J\u0010\u0010q\u001a\u0002032\u0006\u0010r\u001a\u00020\u0015H\u0002J\b\u0010s\u001a\u000203H\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001e\u0010 \u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u001e\u0010\"\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u001e\u0010$\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u001e\u0010&\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u001e\u0010)\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020(@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001e\u0010-\u001a\u00020,2\u0006\u0010\u0014\u001a\u00020,@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R(\u00100\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010:\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010<R\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010<R\u0016\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u000b¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\r¨\u0006t"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;", "", "cols", "", "rows", "<init>", "(II)V", "_version", "Landroidx/compose/runtime/MutableState;", "", "version", "Landroidx/compose/runtime/State;", "getVersion", "()Landroidx/compose/runtime/State;", "primaryBuffer", "Lcom/openminis/app/ui/terminal/emulator/TerminalBuffer;", "getPrimaryBuffer", "()Lcom/openminis/app/ui/terminal/emulator/TerminalBuffer;", "alternateBuffer", "getAlternateBuffer", "value", "", "isAlternateActive", "()Z", "activeBuffer", "getActiveBuffer", "parser", "Lcom/openminis/app/ui/terminal/emulator/AnsiParser;", "applicationCursorKeys", "getApplicationCursorKeys", "autoWrap", "getAutoWrap", "cursorVisible", "getCursorVisible", "bracketedPaste", "getBracketedPaste", "applicationKeypad", "getApplicationKeypad", "originMode", "getOriginMode", "Lcom/openminis/app/ui/terminal/emulator/CursorShape;", "cursorShape", "getCursorShape", "()Lcom/openminis/app/ui/terminal/emulator/CursorShape;", "", ChatSearchUnits.TITLE, "getTitle", "()Ljava/lang/String;", "onResponse", "Lkotlin/Function1;", "", "", "getOnResponse", "()Lkotlin/jvm/functions/Function1;", "setOnResponse", "(Lkotlin/jvm/functions/Function1;)V", "cursorStyle", "Lcom/openminis/app/ui/terminal/emulator/CursorStyle;", "scrollOffset", "getScrollOffset", "()I", "setScrollOffset", "(I)V", "getCols", "getRows", "feed", "bytes", "len", "visibleLines", "", "", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "resize", "newCols", "newRows", "cursorPos", "Lkotlin/Pair;", "currentCursorStyle", "_selectionRect", "", "selectionRect", "getSelectionRect", "setSelectionRect", "col1", "row1", "col2", "row2", "clearSelectionRect", "getSelectedText", "copyableText", "handleAction", "action", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "handleControlChar", "byte", "handleCsi", "params", "intermediate", "", "finalByte", "([ILjava/lang/Character;C)V", "handleDecPrivateMode", "set", "handleSgr", "parseSgrColor", "index", "isForeground", "handleEsc", "char", "handleOsc", DshToolRegistry.COMMAND_TOOL, "payload", "handleITermOsc", "switchBuffer", "toAlternate", "resetTerminal", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalEmulator {
    public static final int $stable = 8;
    private final MutableState<int[]> _selectionRect;
    private final MutableState<Long> _version;
    private final TerminalBuffer alternateBuffer;
    private boolean applicationCursorKeys;
    private boolean applicationKeypad;
    private boolean autoWrap;
    private boolean bracketedPaste;
    private int cols;
    private CursorShape cursorShape;
    private final CursorStyle cursorStyle;
    private boolean cursorVisible;
    private boolean isAlternateActive;
    private Function1<? super byte[], Unit> onResponse;
    private boolean originMode;
    private final AnsiParser parser;
    private final TerminalBuffer primaryBuffer;
    private int rows;
    private int scrollOffset;
    private final State<int[]> selectionRect;
    private String title;
    private final State<Long> version;

    /* JADX WARN: Illegal instructions before constructor call */
    public TerminalEmulator() {
        int i = 0;
        this(i, i, 3, null);
    }

    public TerminalEmulator(int cols, int rows) {
        this._version = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
        this.version = this._version;
        this.primaryBuffer = new TerminalBuffer(cols, rows, 2000);
        TerminalBuffer it = new TerminalBuffer(cols, rows, 0);
        it.setScrollbackEnabled(false);
        this.alternateBuffer = it;
        this.parser = new AnsiParser();
        this.autoWrap = true;
        this.cursorVisible = true;
        this.cursorShape = CursorShape.BLOCK;
        this.title = "";
        this.cursorStyle = new CursorStyle(null, null, 0, 7, null);
        this.cols = cols;
        this.rows = rows;
        this._selectionRect = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.selectionRect = this._selectionRect;
    }

    public /* synthetic */ TerminalEmulator(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 80 : i, (i3 & 2) != 0 ? 24 : i2);
    }

    public final State<Long> getVersion() {
        return this.version;
    }

    public final TerminalBuffer getPrimaryBuffer() {
        return this.primaryBuffer;
    }

    public final TerminalBuffer getAlternateBuffer() {
        return this.alternateBuffer;
    }

    /* JADX INFO: renamed from: isAlternateActive, reason: from getter */
    public final boolean getIsAlternateActive() {
        return this.isAlternateActive;
    }

    public final TerminalBuffer getActiveBuffer() {
        return this.isAlternateActive ? this.alternateBuffer : this.primaryBuffer;
    }

    public final boolean getApplicationCursorKeys() {
        return this.applicationCursorKeys;
    }

    public final boolean getAutoWrap() {
        return this.autoWrap;
    }

    public final boolean getCursorVisible() {
        return this.cursorVisible;
    }

    public final boolean getBracketedPaste() {
        return this.bracketedPaste;
    }

    public final boolean getApplicationKeypad() {
        return this.applicationKeypad;
    }

    public final boolean getOriginMode() {
        return this.originMode;
    }

    public final CursorShape getCursorShape() {
        return this.cursorShape;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Function1<byte[], Unit> getOnResponse() {
        return this.onResponse;
    }

    public final void setOnResponse(Function1<? super byte[], Unit> function1) {
        this.onResponse = function1;
    }

    public final int getScrollOffset() {
        return this.scrollOffset;
    }

    public final void setScrollOffset(int value) {
        int clamped = RangesKt.coerceIn(value, 0, getActiveBuffer().getScrollback().size());
        if (this.scrollOffset != clamped) {
            this.scrollOffset = clamped;
            this._version.setValue(Long.valueOf(this._version.getValue().longValue() + 1));
        }
    }

    public final int getCols() {
        return this.cols;
    }

    public final int getRows() {
        return this.rows;
    }

    public static /* synthetic */ void feed$default(TerminalEmulator terminalEmulator, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = bArr.length;
        }
        terminalEmulator.feed(bArr, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit feed$lambda$1(TerminalEmulator this$0, ParsedAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.handleAction(it);
        return Unit.INSTANCE;
    }

    public final void feed(byte[] bytes, int len) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.parser.feed(bytes, len, new Function1() { // from class: com.openminis.app.ui.terminal.emulator.TerminalEmulator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TerminalEmulator.feed$lambda$1(this.f$0, (ParsedAction) obj);
            }
        });
        this._version.setValue(Long.valueOf(this._version.getValue().longValue() + 1));
    }

    public final List<TerminalCell[]> visibleLines() {
        TerminalCell[] terminalCellArr;
        TerminalCell[] terminalCellArr2;
        TerminalBuffer buf = getActiveBuffer();
        if (this.scrollOffset == 0) {
            return ArraysKt.toList(buf.getGrid());
        }
        int scrollbackCount = buf.getScrollback().size();
        int totalLines = buf.getGrid().length + scrollbackCount;
        int viewStart = Math.max(0, (totalLines - this.rows) - this.scrollOffset);
        ArrayList result = new ArrayList(this.rows);
        int i = this.rows + viewStart;
        for (int i2 = viewStart; i2 < i; i2++) {
            if (i2 < scrollbackCount) {
                TerminalCell[] line = buf.getScrollback().get(i2);
                if (line.length < this.cols) {
                    int i3 = this.cols;
                    terminalCellArr2 = new TerminalCell[i3];
                    int i4 = 0;
                    while (i4 < i3) {
                        terminalCellArr2[i4] = i4 < line.length ? line[i4] : TerminalCell.INSTANCE.getBLANK();
                        i4++;
                    }
                } else if (line.length > this.cols) {
                    int i5 = this.cols;
                    terminalCellArr2 = new TerminalCell[i5];
                    for (int i6 = 0; i6 < i5; i6++) {
                        terminalCellArr2[i6] = line[i6];
                    }
                } else {
                    terminalCellArr2 = line;
                }
                TerminalCell[] padded = terminalCellArr2;
                result.add(padded);
            } else {
                int gridRow = i2 - scrollbackCount;
                if (gridRow < buf.getGrid().length) {
                    terminalCellArr = buf.getGrid()[gridRow];
                } else {
                    int i7 = this.cols;
                    TerminalCell[] terminalCellArr3 = new TerminalCell[i7];
                    for (int i8 = 0; i8 < i7; i8++) {
                        terminalCellArr3[i8] = TerminalCell.INSTANCE.getBLANK();
                    }
                    terminalCellArr = terminalCellArr3;
                }
                result.add(terminalCellArr);
            }
        }
        return result;
    }

    public final void resize(int newCols, int newRows) {
        if (newCols <= 0 || newRows <= 0) {
            return;
        }
        if (newCols == this.cols && newRows == this.rows) {
            return;
        }
        this.cols = newCols;
        this.rows = newRows;
        this.primaryBuffer.resize(newCols, newRows);
        this.alternateBuffer.resize(newCols, newRows);
        this._version.setValue(Long.valueOf(this._version.getValue().longValue() + 1));
    }

    public final Pair<Integer, Integer> cursorPos() {
        return TuplesKt.to(Integer.valueOf(getActiveBuffer().getCursorCol()), Integer.valueOf(getActiveBuffer().getCursorRow()));
    }

    public final CursorStyle currentCursorStyle() {
        return CursorStyle.m12662copyKaWz3oE$default(this.cursorStyle, null, null, 0, 7, null);
    }

    public final State<int[]> getSelectionRect() {
        return this.selectionRect;
    }

    public final void setSelectionRect(int col1, int row1, int col2, int row2) {
        this._selectionRect.setValue(new int[]{col1, row1, col2, row2});
        this._version.setValue(Long.valueOf(this._version.getValue().longValue() + 1));
    }

    public final void clearSelectionRect() {
        if (this._selectionRect.getValue() != null) {
            this._selectionRect.setValue(null);
            this._version.setValue(Long.valueOf(this._version.getValue().longValue() + 1));
        }
    }

    public final String getSelectedText(int col1, int row1, int col2, int row2) {
        int[] it;
        int i;
        int iCoerceIn;
        List<TerminalCell[]> listVisibleLines = visibleLines();
        if (listVisibleLines.isEmpty()) {
            return "";
        }
        if (row1 < row2 || (row1 == row2 && col1 <= col2)) {
            it = new int[]{col1, row1, col2, row2};
        } else {
            it = new int[]{col2, row2, col1, row1};
        }
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(it[0]), Integer.valueOf(it[1]), Integer.valueOf(it[2]), Integer.valueOf(it[3])});
        int sx = ((Number) listListOf.get(0)).intValue();
        int sy = ((Number) listListOf.get(1)).intValue();
        int ex = ((Number) listListOf.get(2)).intValue();
        int ey = ((Number) listListOf.get(3)).intValue();
        int maxRow = listVisibleLines.size() - 1;
        int ry1 = RangesKt.coerceIn(sy, 0, maxRow);
        int ry2 = RangesKt.coerceIn(ey, 0, maxRow);
        StringBuilder sb = new StringBuilder();
        int r = ry1;
        if (r <= ry2) {
            while (true) {
                TerminalCell[] row = listVisibleLines.get(r);
                int w = row.length;
                if (r == ry1) {
                    i = 0;
                    iCoerceIn = RangesKt.coerceIn(sx, 0, w);
                } else {
                    i = 0;
                    iCoerceIn = 0;
                }
                int cStart = iCoerceIn;
                int cEnd = r == ry2 ? RangesKt.coerceIn(ex + 1, i, w) : w;
                TerminalBuffer.INSTANCE.appendRowText(sb, row, cStart, cEnd);
                if (r < ry2) {
                    sb.append('\n');
                }
                if (r == ry2) {
                    break;
                }
                r++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String copyableText() {
        return getActiveBuffer().plainText();
    }

    private final void handleAction(ParsedAction action) {
        if (!(action instanceof ParsedAction.Printable)) {
            if (!(action instanceof ParsedAction.ControlChar)) {
                if (!(action instanceof ParsedAction.CsiDispatch)) {
                    if (!(action instanceof ParsedAction.EscDispatch)) {
                        if (!(action instanceof ParsedAction.OscDispatch)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        handleOsc(((ParsedAction.OscDispatch) action).getCommand(), ((ParsedAction.OscDispatch) action).getPayload());
                        return;
                    }
                    handleEsc(((ParsedAction.EscDispatch) action).getChar());
                    return;
                }
                handleCsi(((ParsedAction.CsiDispatch) action).getParams(), ((ParsedAction.CsiDispatch) action).getIntermediate(), ((ParsedAction.CsiDispatch) action).getFinalByte());
                return;
            }
            handleControlChar(((ParsedAction.ControlChar) action).getByte());
            return;
        }
        getActiveBuffer().writeChar(((ParsedAction.Printable) action).getCodePoint(), this.cursorStyle, this.autoWrap);
    }

    private final void handleControlChar(int i) {
        TerminalBuffer buf = getActiveBuffer();
        switch (i) {
            case 8:
                buf.moveCursorBackward(1);
                break;
            case 9:
                buf.tabForward();
                break;
            case 10:
            case 11:
            case 12:
                buf.lineFeed();
                break;
            case 13:
                buf.carriageReturn();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v120 */
    /* JADX WARN: Type inference failed for: r3v122 */
    /* JADX WARN: Type inference failed for: r3v123 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v17 */
    private final void handleCsi(int[] params, Character intermediate, char finalByte) {
        Function1<? super byte[], Unit> function1;
        TerminalBuffer activeBuffer = getActiveBuffer();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        if (intermediate != null && intermediate.charValue() == '?') {
            handleDecPrivateMode(params, finalByte == 'h');
        }
        if (intermediate != null && intermediate.charValue() == '>' && finalByte == 'c') {
            Function1<? super byte[], Unit> function2 = this.onResponse;
            if (function2 != null) {
                Object bytes = "\u001b[>0;0;0c".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                function2.invoke(bytes);
                return;
            }
            return;
        }
        if (intermediate != null && intermediate.charValue() == '>') {
            return;
        }
        switch (finalByte) {
            case '@':
                activeBuffer.insertCharacters(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'A':
                activeBuffer.moveCursorUp(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'B':
                activeBuffer.moveCursorDown(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'C':
                activeBuffer.moveCursorForward(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'D':
                activeBuffer.moveCursorBackward(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case HandlerStub.EXIT_UNAVAILABLE /* 69 */:
                activeBuffer.moveCursorDown(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                activeBuffer.carriageReturn();
                break;
            case 'F':
                activeBuffer.moveCursorUp(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                activeBuffer.carriageReturn();
                break;
            case 'G':
                activeBuffer.moveCursorToColumn(Math.max(1, (params.length > 0) != false ? params[0] : 1) - 1);
                break;
            case 'H':
            case 'f':
                int iMax = Math.max(1, (params.length > 0) != false ? params[0] : 1);
                int iMax2 = Math.max(1, (1 < params.length ? 1 : 0) != 0 ? params[1] : 1);
                if (this.originMode) {
                    activeBuffer.moveCursorTo(iMax2 - 1, (activeBuffer.getScrollTop() + iMax) - 1);
                } else {
                    activeBuffer.moveCursorTo(iMax2 - 1, iMax - 1);
                }
                break;
            case 'I':
                int iMax3 = Math.max(1, (params.length > 0) != false ? params[0] : 1);
                for (int i6 = 0; i6 < iMax3; i6++) {
                    activeBuffer.tabForward();
                }
                break;
            case 'J':
                if ((params.length <= 0 ? 0 : 1) != 0) {
                    i4 = params[0];
                }
                activeBuffer.eraseInDisplay(i4);
                break;
            case 'K':
                if ((params.length <= 0 ? 0 : 1) != 0) {
                    i3 = params[0];
                }
                activeBuffer.eraseInLine(i3);
                break;
            case 'L':
                activeBuffer.insertLines(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'M':
                activeBuffer.deleteLines(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'P':
                activeBuffer.deleteCharacters(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'S':
                activeBuffer.scrollUp(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'T':
                activeBuffer.scrollDown(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'X':
                activeBuffer.eraseCharacters(Math.max(1, (params.length > 0) != false ? params[0] : 1));
                break;
            case 'c':
                if ((params.length <= 0 ? 0 : 1) != 0) {
                    i2 = params[0];
                }
                if (i2 == 0 && (function1 = this.onResponse) != null) {
                    Object bytes2 = "\u001b[?62;22c".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    function1.invoke(bytes2);
                    break;
                }
                break;
            case 'd':
                activeBuffer.moveCursorTo(activeBuffer.getCursorCol(), Math.max(1, (params.length > 0) != false ? params[0] : 1) - 1);
                break;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                handleSgr((params.length == 0) != false ? new int[]{0} : params);
                break;
            case 'n':
                if ((params.length > 0) != false) {
                    i = params[0];
                }
                switch (i) {
                    case 5:
                        Function1<? super byte[], Unit> function3 = this.onResponse;
                        if (function3 != null) {
                            Object bytes3 = "\u001b[0n".getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                            function3.invoke(bytes3);
                        }
                        break;
                    case 6:
                        int cursorRow = activeBuffer.getCursorRow() + 1;
                        int cursorCol = activeBuffer.getCursorCol() + 1;
                        Function1<? super byte[], Unit> function4 = this.onResponse;
                        if (function4 != null) {
                            Object bytes4 = ("\u001b[" + cursorRow + ";" + cursorCol + "R").getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                            function4.invoke(bytes4);
                        }
                        break;
                }
                break;
            case 'q':
                if (intermediate != null && intermediate.charValue() == ' ') {
                    if ((params.length > 0) != false) {
                        i5 = params[0];
                    }
                    switch (i5) {
                        case 0:
                        case 1:
                        case 2:
                            this.cursorShape = CursorShape.BLOCK;
                            break;
                        case 3:
                        case 4:
                            this.cursorShape = CursorShape.UNDERLINE;
                            break;
                        case 5:
                        case 6:
                            this.cursorShape = CursorShape.BAR;
                            break;
                    }
                }
                break;
            case 'r':
                activeBuffer.setScrollRegion((params.length > 0) != false ? params[0] : 1, (1 < params.length) != false ? params[1] : this.rows);
                if (this.originMode) {
                    activeBuffer.moveCursorTo(0, activeBuffer.getScrollTop());
                } else {
                    activeBuffer.moveCursorTo(0, 0);
                }
                break;
            case 's':
                activeBuffer.saveCursor(this.cursorStyle);
                break;
            case 'u':
                this.cursorStyle.copyFrom(activeBuffer.restoreCursor());
                break;
        }
    }

    private final void handleDecPrivateMode(int[] params, boolean set) {
        for (int p : params) {
            switch (p) {
                case 1:
                    this.applicationCursorKeys = set;
                    break;
                case 6:
                    this.originMode = set;
                    if (set) {
                        getActiveBuffer().moveCursorTo(0, getActiveBuffer().getScrollTop());
                    } else {
                        getActiveBuffer().moveCursorTo(0, 0);
                    }
                    break;
                case 7:
                    this.autoWrap = set;
                    break;
                case 25:
                    this.cursorVisible = set;
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 1047:
                    switchBuffer(set);
                    break;
                case 1048:
                    if (set) {
                        getActiveBuffer().saveCursor(this.cursorStyle);
                    } else {
                        this.cursorStyle.copyFrom(getActiveBuffer().restoreCursor());
                    }
                    break;
                case 1049:
                    if (set) {
                        this.primaryBuffer.saveCursor(this.cursorStyle);
                        switchBuffer(true);
                        getActiveBuffer().eraseInDisplay(2);
                    } else {
                        switchBuffer(false);
                        this.cursorStyle.copyFrom(this.primaryBuffer.restoreCursor());
                    }
                    break;
                case 2004:
                    this.bracketedPaste = set;
                    break;
            }
        }
    }

    private final void handleSgr(int[] params) {
        int i = 0;
        while (i < params.length) {
            int p = params[i];
            boolean z = false;
            if (p == 0) {
                this.cursorStyle.setForeground(TerminalColor.Default.INSTANCE);
                this.cursorStyle.setBackground(TerminalColor.Default.INSTANCE);
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12678constructorimpl$default(0, 1, null));
            } else if (p == 1) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 1));
            } else if (p == 2) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 2));
            } else if (p == 3) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 4));
            } else if (p == 4 || p == 21) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 8));
            } else if (p == 5) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 16));
            } else if (p == 7) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 32));
            } else if (p == 8) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 64));
            } else if (p == 9) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12684withLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 128));
            } else if (p == 22) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 1), 2));
            } else if (p == 23) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 4));
            } else if (p == 24) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 8));
            } else if (p == 25) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 16));
            } else if (p == 27) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 32));
            } else if (p == 28) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 64));
            } else if (p == 29) {
                this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12685withoutLeUj5AM(this.cursorStyle.m12665getAttributes7VLhiaI(), 128));
            } else {
                if (30 <= p && p < 38) {
                    this.cursorStyle.setForeground(new TerminalColor.Indexed(p - 30));
                } else if (p == 38) {
                    i = parseSgrColor(params, i, true);
                } else if (p == 39) {
                    this.cursorStyle.setForeground(TerminalColor.Default.INSTANCE);
                } else {
                    if (40 <= p && p < 48) {
                        this.cursorStyle.setBackground(new TerminalColor.Indexed(p - 40));
                    } else if (p == 48) {
                        i = parseSgrColor(params, i, false);
                    } else if (p == 49) {
                        this.cursorStyle.setBackground(TerminalColor.Default.INSTANCE);
                    } else {
                        if (90 <= p && p < 98) {
                            this.cursorStyle.setForeground(new TerminalColor.Indexed((p - 90) + 8));
                        } else {
                            if (100 <= p && p < 108) {
                                z = true;
                            }
                            if (z) {
                                this.cursorStyle.setBackground(new TerminalColor.Indexed((p - 100) + 8));
                            }
                        }
                    }
                }
            }
            i++;
        }
    }

    private final int parseSgrColor(int[] params, int index, boolean isForeground) {
        if (index + 1 >= params.length) {
            return index;
        }
        switch (params[index + 1]) {
            case 2:
                if (index + 4 >= params.length) {
                    return index + 1;
                }
                TerminalColor.Rgb c = new TerminalColor.Rgb(RangesKt.coerceIn(params[index + 2], 0, 255), RangesKt.coerceIn(params[index + 3], 0, 255), RangesKt.coerceIn(params[index + 4], 0, 255));
                CursorStyle cursorStyle = this.cursorStyle;
                TerminalColor.Rgb rgb = c;
                if (isForeground) {
                    cursorStyle.setForeground(rgb);
                } else {
                    cursorStyle.setBackground(rgb);
                }
                return index + 4;
            case 5:
                if (index + 2 >= params.length) {
                    return index + 1;
                }
                TerminalColor.Indexed c2 = new TerminalColor.Indexed(RangesKt.coerceIn(params[index + 2], 0, 255));
                CursorStyle cursorStyle2 = this.cursorStyle;
                TerminalColor.Indexed indexed = c2;
                if (isForeground) {
                    cursorStyle2.setForeground(indexed);
                } else {
                    cursorStyle2.setBackground(indexed);
                }
                return index + 2;
            default:
                return index;
        }
    }

    private final void handleEsc(char c) {
        switch (c) {
            case '7':
                getActiveBuffer().saveCursor(this.cursorStyle);
                break;
            case '8':
                this.cursorStyle.copyFrom(getActiveBuffer().restoreCursor());
                break;
            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                this.applicationKeypad = true;
                break;
            case '>':
                this.applicationKeypad = false;
                break;
            case 'D':
                getActiveBuffer().lineFeed();
                break;
            case HandlerStub.EXIT_UNAVAILABLE /* 69 */:
                getActiveBuffer().carriageReturn();
                getActiveBuffer().lineFeed();
                break;
            case 'M':
                getActiveBuffer().reverseIndex();
                break;
            case 'c':
                resetTerminal();
                break;
        }
    }

    private final void handleOsc(int command, String payload) {
        switch (command) {
            case 0:
            case 2:
                this.title = payload;
                break;
            case 1337:
                handleITermOsc(payload);
                break;
        }
    }

    private final void handleITermOsc(String payload) {
        int eq = StringsKt.indexOf$default((CharSequence) payload, '=', 0, false, 6, (Object) null);
        if (eq > 0) {
            String strSubstring = payload.substring(0, eq);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!Intrinsics.areEqual(strSubstring, "MinisOpenURL")) {
                return;
            }
            String urlString = payload.substring(eq + 1);
            Intrinsics.checkNotNullExpressionValue(urlString, "substring(...)");
            if (urlString.length() == 0) {
                return;
            }
            MinisOpenUrlBroker.INSTANCE.offer(urlString);
        }
    }

    private final void switchBuffer(boolean toAlternate) {
        if (toAlternate && !this.isAlternateActive) {
            this.isAlternateActive = true;
            this.alternateBuffer.resize(this.cols, this.rows);
            this.alternateBuffer.moveCursorTo(0, 0);
        } else if (!toAlternate && this.isAlternateActive) {
            this.isAlternateActive = false;
        }
    }

    private final void resetTerminal() {
        this.cursorStyle.setForeground(TerminalColor.Default.INSTANCE);
        this.cursorStyle.setBackground(TerminalColor.Default.INSTANCE);
        this.cursorStyle.m12666setAttributesQquC2Yk(TextAttributes.m12678constructorimpl$default(0, 1, null));
        this.applicationCursorKeys = false;
        this.autoWrap = true;
        this.cursorVisible = true;
        this.bracketedPaste = false;
        this.applicationKeypad = false;
        this.originMode = false;
        this.cursorShape = CursorShape.BLOCK;
        this.primaryBuffer.resize(this.cols, this.rows);
        this.primaryBuffer.eraseInDisplay(3);
        this.primaryBuffer.moveCursorTo(0, 0);
        this.alternateBuffer.resize(this.cols, this.rows);
        this.alternateBuffer.eraseInDisplay(3);
        this.alternateBuffer.moveCursorTo(0, 0);
        this.isAlternateActive = false;
        setScrollOffset(0);
    }
}
