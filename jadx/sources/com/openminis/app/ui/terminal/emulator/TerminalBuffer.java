package com.openminis.app.ui.terminal.emulator;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalBuffer.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b&\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J)\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00102\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003H\u0002¢\u0006\u0002\u00106J\u0013\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003J\u000e\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0003J\u000e\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010@\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010A\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010B\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010C\u001a\u00020:2\u0006\u0010D\u001a\u00020)J\u0006\u0010E\u001a\u00020)J\u001e\u0010F\u001a\u00020:2\u0006\u0010G\u001a\u00020\u00032\u0006\u0010D\u001a\u00020)2\u0006\u0010H\u001a\u00020\u001bJ\u0006\u0010I\u001a\u00020:J\u0006\u0010J\u001a\u00020:J\u0006\u0010K\u001a\u00020:J\u000e\u0010L\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010M\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010N\u001a\u00020:2\u0006\u0010O\u001a\u00020\u0003J\u000e\u0010P\u001a\u00020:2\u0006\u0010O\u001a\u00020\u0003J\u000e\u0010Q\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010R\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010S\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010T\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u000e\u0010U\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0003J\u0016\u0010V\u001a\u00020:2\u0006\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u0003J\u0006\u0010Y\u001a\u00020:J\u0016\u0010Z\u001a\u00020:2\u0006\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020\u0003J\u0006\u0010]\u001a\u00020:J\u0010\u0010^\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0003H\u0002J\u0010\u0010_\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003H\u0002J\u0006\u0010`\u001a\u00020aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR8\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00102\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0010@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u000bR\u001a\u0010#\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u000bR\u000e\u0010&\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR\u001a\u0010-\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR\u001a\u00100\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000b¨\u0006c"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalBuffer;", "", "cols", "", "rows", "maxScrollback", "<init>", "(III)V", "getCols", "()I", "setCols", "(I)V", "getRows", "setRows", "getMaxScrollback", "value", "", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "grid", "getGrid", "()[[Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "[[Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "scrollback", "Lkotlin/collections/ArrayDeque;", "getScrollback", "()Lkotlin/collections/ArrayDeque;", "scrollbackEnabled", "", "getScrollbackEnabled", "()Z", "setScrollbackEnabled", "(Z)V", "cursorCol", "getCursorCol", "setCursorCol", "cursorRow", "getCursorRow", "setCursorRow", "savedCursorCol", "savedCursorRow", "savedCursorStyle", "Lcom/openminis/app/ui/terminal/emulator/CursorStyle;", "wrapPending", "getWrapPending", "setWrapPending", "scrollTop", "getScrollTop", "setScrollTop", "scrollBottom", "getScrollBottom", "setScrollBottom", "makeGrid", "c", "r", "(II)[[Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "blankLine", "()[Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "moveCursorTo", "", "col", "row", "moveCursorToColumn", "moveCursorUp", "n", "moveCursorDown", "moveCursorForward", "moveCursorBackward", "saveCursor", "style", "restoreCursor", "writeChar", "codePoint", "autoWrap", "carriageReturn", "lineFeed", "reverseIndex", "scrollUp", "scrollDown", "eraseInDisplay", "mode", "eraseInLine", "eraseCharacters", "insertLines", "deleteLines", "insertCharacters", "deleteCharacters", "setScrollRegion", "top", "bottom", "resetScrollRegion", "resize", "newCols", "newRows", "tabForward", "clampCol", "clampRow", "plainText", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalBuffer {
    private int cols;
    private int cursorCol;
    private int cursorRow;
    private TerminalCell[][] grid;
    private final int maxScrollback;
    private int rows;
    private int savedCursorCol;
    private int savedCursorRow;
    private CursorStyle savedCursorStyle;
    private int scrollBottom;
    private int scrollTop;
    private final ArrayDeque<TerminalCell[]> scrollback;
    private boolean scrollbackEnabled;
    private boolean wrapPending;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TerminalBuffer(int cols, int rows, int maxScrollback) {
        this.cols = cols;
        this.rows = rows;
        this.maxScrollback = maxScrollback;
        this.grid = makeGrid(this.cols, this.rows);
        this.scrollback = new ArrayDeque<>();
        this.scrollbackEnabled = true;
        this.savedCursorStyle = new CursorStyle(null, null, 0, 7, null);
        this.scrollBottom = this.rows - 1;
    }

    public /* synthetic */ TerminalBuffer(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? 2000 : i3);
    }

    public final int getCols() {
        return this.cols;
    }

    public final void setCols(int i) {
        this.cols = i;
    }

    public final int getRows() {
        return this.rows;
    }

    public final void setRows(int i) {
        this.rows = i;
    }

    public final int getMaxScrollback() {
        return this.maxScrollback;
    }

    public final TerminalCell[][] getGrid() {
        return this.grid;
    }

    public final ArrayDeque<TerminalCell[]> getScrollback() {
        return this.scrollback;
    }

    public final boolean getScrollbackEnabled() {
        return this.scrollbackEnabled;
    }

    public final void setScrollbackEnabled(boolean z) {
        this.scrollbackEnabled = z;
    }

    public final int getCursorCol() {
        return this.cursorCol;
    }

    public final void setCursorCol(int i) {
        this.cursorCol = i;
    }

    public final int getCursorRow() {
        return this.cursorRow;
    }

    public final void setCursorRow(int i) {
        this.cursorRow = i;
    }

    public final boolean getWrapPending() {
        return this.wrapPending;
    }

    public final void setWrapPending(boolean z) {
        this.wrapPending = z;
    }

    public final int getScrollTop() {
        return this.scrollTop;
    }

    public final void setScrollTop(int i) {
        this.scrollTop = i;
    }

    public final int getScrollBottom() {
        return this.scrollBottom;
    }

    public final void setScrollBottom(int i) {
        this.scrollBottom = i;
    }

    private final TerminalCell[][] makeGrid(int c, int r) {
        TerminalCell[][] terminalCellArr = new TerminalCell[r][];
        for (int i = 0; i < r; i++) {
            TerminalCell[] terminalCellArr2 = new TerminalCell[c];
            for (int i2 = 0; i2 < c; i2++) {
                terminalCellArr2[i2] = TerminalCell.INSTANCE.getBLANK();
            }
            terminalCellArr[i] = terminalCellArr2;
        }
        return terminalCellArr;
    }

    private final TerminalCell[] blankLine() {
        int i = this.cols;
        TerminalCell[] terminalCellArr = new TerminalCell[i];
        for (int i2 = 0; i2 < i; i2++) {
            terminalCellArr[i2] = TerminalCell.INSTANCE.getBLANK();
        }
        return terminalCellArr;
    }

    public final void moveCursorTo(int col, int row) {
        this.cursorCol = clampCol(col);
        this.cursorRow = clampRow(row);
        this.wrapPending = false;
    }

    public final void moveCursorToColumn(int col) {
        this.cursorCol = clampCol(col);
        this.wrapPending = false;
    }

    public final void moveCursorUp(int n) {
        this.cursorRow = Math.max(this.scrollTop, this.cursorRow - n);
        this.wrapPending = false;
    }

    public final void moveCursorDown(int n) {
        this.cursorRow = Math.min(this.scrollBottom, this.cursorRow + n);
        this.wrapPending = false;
    }

    public final void moveCursorForward(int n) {
        this.cursorCol = Math.min(this.cols - 1, this.cursorCol + n);
        this.wrapPending = false;
    }

    public final void moveCursorBackward(int n) {
        this.cursorCol = Math.max(0, this.cursorCol - n);
        this.wrapPending = false;
    }

    public final void saveCursor(CursorStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.savedCursorCol = this.cursorCol;
        this.savedCursorRow = this.cursorRow;
        this.savedCursorStyle = CursorStyle.m12662copyKaWz3oE$default(style, null, null, 0, 7, null);
    }

    public final CursorStyle restoreCursor() {
        this.cursorCol = clampCol(this.savedCursorCol);
        this.cursorRow = clampRow(this.savedCursorRow);
        this.wrapPending = false;
        return CursorStyle.m12662copyKaWz3oE$default(this.savedCursorStyle, null, null, 0, 7, null);
    }

    public final void writeChar(int codePoint, CursorStyle style, boolean autoWrap) {
        Intrinsics.checkNotNullParameter(style, "style");
        int width = INSTANCE.characterWidth(codePoint);
        boolean z = false;
        if (this.wrapPending) {
            if (autoWrap) {
                carriageReturn();
                lineFeed();
            }
            this.wrapPending = false;
        }
        if (width == 2 && this.cursorCol >= this.cols - 1) {
            if (autoWrap) {
                carriageReturn();
                lineFeed();
                this.wrapPending = false;
            } else {
                this.cursorCol = this.cols - 2;
            }
        }
        int i = this.rows;
        int i2 = this.cursorRow;
        if (i2 >= 0 && i2 < i) {
            int i3 = this.cols;
            int i4 = this.cursorCol;
            if (i4 >= 0 && i4 < i3) {
                z = true;
            }
            if (z) {
                this.grid[this.cursorRow][this.cursorCol] = style.makeCell(codePoint, width);
                if (width == 2 && this.cursorCol + 1 < this.cols) {
                    this.grid[this.cursorRow][this.cursorCol + 1] = new TerminalCell(32, style.getForeground(), style.getBackground(), style.m12665getAttributes7VLhiaI(), 1, true, null);
                }
            }
        }
        this.cursorCol += width;
        if (this.cursorCol >= this.cols) {
            this.cursorCol = this.cols - 1;
            this.wrapPending = true;
        }
    }

    public final void carriageReturn() {
        this.cursorCol = 0;
        this.wrapPending = false;
    }

    public final void lineFeed() {
        if (this.cursorRow == this.scrollBottom) {
            scrollUp(1);
        } else if (this.cursorRow < this.rows - 1) {
            this.cursorRow++;
        }
        this.wrapPending = false;
    }

    public final void reverseIndex() {
        if (this.cursorRow == this.scrollTop) {
            scrollDown(1);
        } else if (this.cursorRow > 0) {
            this.cursorRow--;
        }
        this.wrapPending = false;
    }

    public final void scrollUp(int n) {
        for (int i = 0; i < n; i++) {
            if (this.scrollbackEnabled) {
                this.scrollback.addLast(this.grid[this.scrollTop]);
                while (this.scrollback.size() > this.maxScrollback) {
                    this.scrollback.removeFirst();
                }
            }
            int i2 = this.scrollBottom;
            for (int r = this.scrollTop; r < i2; r++) {
                this.grid[r] = this.grid[r + 1];
            }
            this.grid[this.scrollBottom] = blankLine();
        }
    }

    public final void scrollDown(int n) {
        for (int i = 0; i < n; i++) {
            int r = this.scrollBottom;
            int i2 = this.scrollTop + 1;
            if (i2 <= r) {
                while (true) {
                    this.grid[r] = this.grid[r - 1];
                    if (r != i2) {
                        r--;
                    }
                }
            }
            this.grid[this.scrollTop] = blankLine();
        }
    }

    public final void eraseInDisplay(int mode) {
        switch (mode) {
            case 0:
                eraseInLine(0);
                int i = this.rows;
                for (int r = this.cursorRow + 1; r < i; r++) {
                    this.grid[r] = blankLine();
                }
                break;
            case 1:
                eraseInLine(1);
                int i2 = this.cursorRow;
                for (int r2 = 0; r2 < i2; r2++) {
                    this.grid[r2] = blankLine();
                }
                break;
            case 2:
                int i3 = this.rows;
                for (int r3 = 0; r3 < i3; r3++) {
                    this.grid[r3] = blankLine();
                }
                break;
            case 3:
                int i4 = this.rows;
                for (int r4 = 0; r4 < i4; r4++) {
                    this.grid[r4] = blankLine();
                }
                this.scrollback.clear();
                break;
        }
    }

    public final void eraseInLine(int mode) {
        int i = this.rows;
        int i2 = this.cursorRow;
        boolean z = false;
        if (i2 >= 0 && i2 < i) {
            z = true;
        }
        if (z) {
            switch (mode) {
                case 0:
                    int i3 = this.cols;
                    for (int c = this.cursorCol; c < i3; c++) {
                        this.grid[this.cursorRow][c] = TerminalCell.INSTANCE.getBLANK();
                    }
                    break;
                case 1:
                    int c2 = 0;
                    int iMin = Math.min(this.cursorCol, this.cols - 1);
                    if (0 <= iMin) {
                        while (true) {
                            this.grid[this.cursorRow][c2] = TerminalCell.INSTANCE.getBLANK();
                            if (c2 != iMin) {
                                c2++;
                            }
                        }
                    }
                    break;
                case 2:
                    this.grid[this.cursorRow] = blankLine();
                    break;
            }
        }
    }

    public final void eraseCharacters(int n) {
        int i = this.rows;
        int i2 = this.cursorRow;
        boolean z = false;
        if (i2 >= 0 && i2 < i) {
            z = true;
        }
        if (z) {
            int end = Math.min(this.cursorCol + n, this.cols);
            for (int c = this.cursorCol; c < end; c++) {
                this.grid[this.cursorRow][c] = TerminalCell.INSTANCE.getBLANK();
            }
        }
    }

    public final void insertLines(int n) {
        int i = this.scrollTop;
        int i2 = this.scrollBottom;
        int i3 = this.cursorRow;
        if (i <= i3 && i3 <= i2) {
            int count = Math.min(n, (this.scrollBottom - this.cursorRow) + 1);
            for (int i4 = 0; i4 < count; i4++) {
                int r = this.scrollBottom;
                int i5 = this.cursorRow + 1;
                if (i5 <= r) {
                    while (true) {
                        this.grid[r] = this.grid[r - 1];
                        if (r != i5) {
                            r--;
                        }
                    }
                }
                this.grid[this.cursorRow] = blankLine();
            }
        }
    }

    public final void deleteLines(int n) {
        int i = this.scrollTop;
        int i2 = this.scrollBottom;
        int i3 = this.cursorRow;
        if (i <= i3 && i3 <= i2) {
            int count = Math.min(n, (this.scrollBottom - this.cursorRow) + 1);
            for (int i4 = 0; i4 < count; i4++) {
                int i5 = this.scrollBottom;
                for (int r = this.cursorRow; r < i5; r++) {
                    this.grid[r] = this.grid[r + 1];
                }
                this.grid[this.scrollBottom] = blankLine();
            }
        }
    }

    public final void insertCharacters(int n) {
        int i = this.rows;
        int i2 = this.cursorRow;
        if (i2 >= 0 && i2 < i) {
            int count = Math.min(n, this.cols - this.cursorCol);
            TerminalCell[] row = this.grid[this.cursorRow];
            for (int i3 = 0; i3 < count; i3++) {
                int c = this.cols - 1;
                int i4 = this.cursorCol + 1;
                if (i4 <= c) {
                    while (true) {
                        row[c] = row[c - 1];
                        if (c != i4) {
                            c--;
                        }
                    }
                }
                row[this.cursorCol] = TerminalCell.INSTANCE.getBLANK();
            }
        }
    }

    public final void deleteCharacters(int n) {
        int i = this.rows;
        int i2 = this.cursorRow;
        if (i2 >= 0 && i2 < i) {
            int count = Math.min(n, this.cols - this.cursorCol);
            TerminalCell[] row = this.grid[this.cursorRow];
            for (int i3 = 0; i3 < count; i3++) {
                int i4 = this.cols - 1;
                for (int c = this.cursorCol; c < i4; c++) {
                    row[c] = row[c + 1];
                }
                int c2 = this.cols;
                row[c2 - 1] = TerminalCell.INSTANCE.getBLANK();
            }
        }
    }

    public final void setScrollRegion(int top, int bottom) {
        int t = Math.max(0, top - 1);
        int b = Math.min(this.rows - 1, bottom - 1);
        if (t >= b) {
            return;
        }
        this.scrollTop = t;
        this.scrollBottom = b;
    }

    public final void resetScrollRegion() {
        this.scrollTop = 0;
        this.scrollBottom = this.rows - 1;
    }

    public final void resize(int newCols, int newRows) {
        if (newCols <= 0 || newRows <= 0) {
            return;
        }
        TerminalCell[][] newGrid = new TerminalCell[newRows][];
        int i = 0;
        while (i < newRows) {
            TerminalCell[] terminalCellArr = new TerminalCell[newCols];
            int i2 = 0;
            while (i2 < newCols) {
                terminalCellArr[i2] = (i >= this.rows || i2 >= this.cols) ? TerminalCell.INSTANCE.getBLANK() : this.grid[i][i2];
                i2++;
            }
            newGrid[i] = terminalCellArr;
            i++;
        }
        this.grid = newGrid;
        this.cols = newCols;
        this.rows = newRows;
        this.scrollTop = 0;
        this.scrollBottom = newRows - 1;
        this.cursorCol = Math.min(this.cursorCol, newCols - 1);
        this.cursorRow = Math.min(this.cursorRow, newRows - 1);
        this.wrapPending = false;
    }

    public final void tabForward() {
        int next = ((this.cursorCol / 8) + 1) * 8;
        this.cursorCol = Math.min(next, this.cols - 1);
        this.wrapPending = false;
    }

    private final int clampCol(int c) {
        return Math.max(0, Math.min(c, this.cols - 1));
    }

    private final int clampRow(int r) {
        return Math.max(0, Math.min(r, this.rows - 1));
    }

    public final String plainText() {
        StringBuilder sb = new StringBuilder((this.scrollback.size() + this.rows) * ((this.cols / 2) + 1));
        for (TerminalCell[] row : this.scrollback) {
            Companion.appendRowText$default(INSTANCE, sb, row, 0, 0, 12, null);
            sb.append('\n');
        }
        for (TerminalCell[] row2 : this.grid) {
            Companion.appendRowText$default(INSTANCE, sb, row2, 0, 0, 12, null);
            sb.append('\n');
        }
        int end = sb.length();
        while (end > 0 && sb.charAt(end - 1) == '\n') {
            end--;
        }
        sb.setLength(end);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: compiled from: TerminalBuffer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalBuffer$Companion;", "", "<init>", "()V", "appendRowText", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "row", "", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", MainScreenWatch.KEY_FROM, "", "to", "(Ljava/lang/StringBuilder;[Lcom/openminis/app/ui/terminal/emulator/TerminalCell;II)V", "characterWidth", "cp", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void appendRowText$default(Companion companion, StringBuilder sb, TerminalCell[] terminalCellArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = terminalCellArr.length;
            }
            companion.appendRowText(sb, terminalCellArr, i, i2);
        }

        public final void appendRowText(StringBuilder sb, TerminalCell[] row, int from, int to) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            Intrinsics.checkNotNullParameter(row, "row");
            int start = sb.length();
            for (int c = from; c < to; c++) {
                TerminalCell cell = row[c];
                if (!cell.isWideTrailer() && cell.getChar() != 0) {
                    sb.appendCodePoint(cell.getChar());
                }
            }
            int end = sb.length();
            while (end > start && sb.charAt(end - 1) == ' ') {
                end--;
            }
            sb.setLength(end);
        }

        public final int characterWidth(int cp) {
            boolean z = false;
            if (126976 <= cp && cp < 129792) {
                return 2;
            }
            if (9728 <= cp && cp < 10176) {
                return 2;
            }
            if (11008 <= cp && cp < 11264) {
                return 2;
            }
            if (4352 <= cp && cp < 4448) {
                return 2;
            }
            switch (cp) {
                case 9001:
                case 9002:
                    return 2;
                default:
                    if (11904 <= cp && cp < 12351) {
                        return 2;
                    }
                    if (12352 <= cp && cp < 13248) {
                        return 2;
                    }
                    if (13312 <= cp && cp < 19904) {
                        return 2;
                    }
                    if (19968 <= cp && cp < 40960) {
                        return 2;
                    }
                    if (40960 <= cp && cp < 42192) {
                        return 2;
                    }
                    if (44032 <= cp && cp < 55216) {
                        return 2;
                    }
                    if (63744 <= cp && cp < 64256) {
                        return 2;
                    }
                    if (65040 <= cp && cp < 65136) {
                        return 2;
                    }
                    if (65281 <= cp && cp < 65377) {
                        return 2;
                    }
                    if (65504 <= cp && cp < 65511) {
                        return 2;
                    }
                    if (131072 <= cp && cp < 196608) {
                        return 2;
                    }
                    if (196608 <= cp && cp < 262144) {
                        z = true;
                    }
                    return z ? 2 : 1;
            }
        }
    }
}
