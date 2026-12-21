package com.openminis.app.ui.terminal.emulator;

import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalTypes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JL\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "", "char", "", "foreground", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", Routes.BACKGROUND, "attributes", "Lcom/openminis/app/ui/terminal/emulator/TextAttributes;", "width", "isWideTrailer", "", "<init>", "(ILcom/openminis/app/ui/terminal/emulator/TerminalColor;Lcom/openminis/app/ui/terminal/emulator/TerminalColor;IIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getChar", "()I", "getForeground", "()Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "getBackground", "getAttributes-7VLhiaI", "I", "getWidth", "()Z", "component1", "component2", "component3", "component4", "component4-7VLhiaI", "component5", "component6", "copy", "copy-vOMO-X0", "(ILcom/openminis/app/ui/terminal/emulator/TerminalColor;Lcom/openminis/app/ui/terminal/emulator/TerminalColor;IIZ)Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "equals", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TerminalCell {
    public static final int $stable = 0;
    private final int attributes;
    private final TerminalColor background;
    private final int char;
    private final TerminalColor foreground;
    private final boolean isWideTrailer;
    private final int width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TerminalCell BLANK = new TerminalCell(0, null, null, 0, 0, false, 63, null);

    public /* synthetic */ TerminalCell(int i, TerminalColor terminalColor, TerminalColor terminalColor2, int i2, int i3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, terminalColor, terminalColor2, i2, i3, z);
    }

    /* JADX INFO: renamed from: copy-vOMO-X0$default, reason: not valid java name */
    public static /* synthetic */ TerminalCell m12667copyvOMOX0$default(TerminalCell terminalCell, int i, TerminalColor terminalColor, TerminalColor terminalColor2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = terminalCell.char;
        }
        if ((i4 & 2) != 0) {
            terminalColor = terminalCell.foreground;
        }
        TerminalColor terminalColor3 = terminalColor;
        if ((i4 & 4) != 0) {
            terminalColor2 = terminalCell.background;
        }
        TerminalColor terminalColor4 = terminalColor2;
        if ((i4 & 8) != 0) {
            i2 = terminalCell.attributes;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = terminalCell.width;
        }
        int i6 = i3;
        if ((i4 & 32) != 0) {
            z = terminalCell.isWideTrailer;
        }
        return terminalCell.m12669copyvOMOX0(i, terminalColor3, terminalColor4, i5, i6, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChar() {
        return this.char;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TerminalColor getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TerminalColor getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4-7VLhiaI, reason: not valid java name and from getter */
    public final int getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsWideTrailer() {
        return this.isWideTrailer;
    }

    /* JADX INFO: renamed from: copy-vOMO-X0, reason: not valid java name */
    public final TerminalCell m12669copyvOMOX0(int i, TerminalColor foreground, TerminalColor background, int attributes, int width, boolean isWideTrailer) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        return new TerminalCell(i, foreground, background, attributes, width, isWideTrailer, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TerminalCell)) {
            return false;
        }
        TerminalCell terminalCell = (TerminalCell) other;
        return this.char == terminalCell.char && Intrinsics.areEqual(this.foreground, terminalCell.foreground) && Intrinsics.areEqual(this.background, terminalCell.background) && TextAttributes.m12680equalsimpl0(this.attributes, terminalCell.attributes) && this.width == terminalCell.width && this.isWideTrailer == terminalCell.isWideTrailer;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.char) * 31) + this.foreground.hashCode()) * 31) + this.background.hashCode()) * 31) + TextAttributes.m12682hashCodeimpl(this.attributes)) * 31) + Integer.hashCode(this.width)) * 31) + Boolean.hashCode(this.isWideTrailer);
    }

    public String toString() {
        return "TerminalCell(char=" + this.char + ", foreground=" + this.foreground + ", background=" + this.background + ", attributes=" + TextAttributes.m12683toStringimpl(this.attributes) + ", width=" + this.width + ", isWideTrailer=" + this.isWideTrailer + ")";
    }

    private TerminalCell(int i, TerminalColor foreground, TerminalColor background, int attributes, int width, boolean isWideTrailer) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        this.char = i;
        this.foreground = foreground;
        this.background = background;
        this.attributes = attributes;
        this.width = width;
        this.isWideTrailer = isWideTrailer;
    }

    public /* synthetic */ TerminalCell(int i, TerminalColor terminalColor, TerminalColor terminalColor2, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 32 : i, (i4 & 2) != 0 ? TerminalColor.Default.INSTANCE : terminalColor, (i4 & 4) != 0 ? TerminalColor.Default.INSTANCE : terminalColor2, (i4 & 8) != 0 ? TextAttributes.m12678constructorimpl$default(0, 1, null) : i2, (i4 & 16) == 0 ? i3 : 1, (32 & i4) == 0 ? z : false, null);
    }

    public final int getChar() {
        return this.char;
    }

    public final TerminalColor getForeground() {
        return this.foreground;
    }

    public final TerminalColor getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: getAttributes-7VLhiaI, reason: not valid java name */
    public final int m12670getAttributes7VLhiaI() {
        return this.attributes;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isWideTrailer() {
        return this.isWideTrailer;
    }

    /* JADX INFO: compiled from: TerminalTypes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalCell$Companion;", "", "<init>", "()V", "BLANK", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "getBLANK", "()Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TerminalCell getBLANK() {
            return TerminalCell.BLANK;
        }
    }
}
