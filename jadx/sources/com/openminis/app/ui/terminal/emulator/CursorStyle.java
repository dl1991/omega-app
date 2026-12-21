package com.openminis.app.ui.terminal.emulator;

import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalTypes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0010J.\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0017HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/CursorStyle;", "", "foreground", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", Routes.BACKGROUND, "attributes", "Lcom/openminis/app/ui/terminal/emulator/TextAttributes;", "<init>", "(Lcom/openminis/app/ui/terminal/emulator/TerminalColor;Lcom/openminis/app/ui/terminal/emulator/TerminalColor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getForeground", "()Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "setForeground", "(Lcom/openminis/app/ui/terminal/emulator/TerminalColor;)V", "getBackground", "setBackground", "getAttributes-7VLhiaI", "()I", "setAttributes-QquC2Yk", "(I)V", "I", "makeCell", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "char", "", "width", "copyFrom", "", "other", "component1", "component2", "component3", "component3-7VLhiaI", "copy", "copy-KaWz3oE", "(Lcom/openminis/app/ui/terminal/emulator/TerminalColor;Lcom/openminis/app/ui/terminal/emulator/TerminalColor;I)Lcom/openminis/app/ui/terminal/emulator/CursorStyle;", "equals", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CursorStyle {
    public static final int $stable = 8;
    private int attributes;
    private TerminalColor background;
    private TerminalColor foreground;

    public /* synthetic */ CursorStyle(TerminalColor terminalColor, TerminalColor terminalColor2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(terminalColor, terminalColor2, i);
    }

    /* JADX INFO: renamed from: copy-KaWz3oE$default, reason: not valid java name */
    public static /* synthetic */ CursorStyle m12662copyKaWz3oE$default(CursorStyle cursorStyle, TerminalColor terminalColor, TerminalColor terminalColor2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            terminalColor = cursorStyle.foreground;
        }
        if ((i2 & 2) != 0) {
            terminalColor2 = cursorStyle.background;
        }
        if ((i2 & 4) != 0) {
            i = cursorStyle.attributes;
        }
        return cursorStyle.m12664copyKaWz3oE(terminalColor, terminalColor2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TerminalColor getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TerminalColor getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component3-7VLhiaI, reason: not valid java name and from getter */
    public final int getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: copy-KaWz3oE, reason: not valid java name */
    public final CursorStyle m12664copyKaWz3oE(TerminalColor foreground, TerminalColor background, int attributes) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        return new CursorStyle(foreground, background, attributes, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CursorStyle)) {
            return false;
        }
        CursorStyle cursorStyle = (CursorStyle) other;
        return Intrinsics.areEqual(this.foreground, cursorStyle.foreground) && Intrinsics.areEqual(this.background, cursorStyle.background) && TextAttributes.m12680equalsimpl0(this.attributes, cursorStyle.attributes);
    }

    public int hashCode() {
        return (((this.foreground.hashCode() * 31) + this.background.hashCode()) * 31) + TextAttributes.m12682hashCodeimpl(this.attributes);
    }

    public String toString() {
        return "CursorStyle(foreground=" + this.foreground + ", background=" + this.background + ", attributes=" + TextAttributes.m12683toStringimpl(this.attributes) + ")";
    }

    private CursorStyle(TerminalColor foreground, TerminalColor background, int attributes) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        this.foreground = foreground;
        this.background = background;
        this.attributes = attributes;
    }

    public /* synthetic */ CursorStyle(TerminalColor.Default r1, TerminalColor.Default r2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? TerminalColor.Default.INSTANCE : r1, (i2 & 2) != 0 ? TerminalColor.Default.INSTANCE : r2, (i2 & 4) != 0 ? TextAttributes.m12678constructorimpl$default(0, 1, null) : i, null);
    }

    public final TerminalColor getForeground() {
        return this.foreground;
    }

    public final void setForeground(TerminalColor terminalColor) {
        Intrinsics.checkNotNullParameter(terminalColor, "<set-?>");
        this.foreground = terminalColor;
    }

    public final TerminalColor getBackground() {
        return this.background;
    }

    public final void setBackground(TerminalColor terminalColor) {
        Intrinsics.checkNotNullParameter(terminalColor, "<set-?>");
        this.background = terminalColor;
    }

    /* JADX INFO: renamed from: getAttributes-7VLhiaI, reason: not valid java name */
    public final int m12665getAttributes7VLhiaI() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: setAttributes-QquC2Yk, reason: not valid java name */
    public final void m12666setAttributesQquC2Yk(int i) {
        this.attributes = i;
    }

    public static /* synthetic */ TerminalCell makeCell$default(CursorStyle cursorStyle, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return cursorStyle.makeCell(i, i2);
    }

    public final TerminalCell makeCell(int i, int width) {
        return new TerminalCell(i, this.foreground, this.background, this.attributes, width, false, 32, null);
    }

    public final void copyFrom(CursorStyle other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.foreground = other.foreground;
        this.background = other.background;
        this.attributes = other.attributes;
    }
}
