package com.openminis.app.ui.terminal.emulator;

import androidx.webkit.Profile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TerminalTypes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "", "<init>", "()V", Profile.DEFAULT_PROFILE_NAME, "Indexed", "Rgb", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Default;", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Indexed;", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Rgb;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TerminalColor {
    public static final int $stable = 0;

    public /* synthetic */ TerminalColor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: TerminalTypes.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Default;", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Default extends TerminalColor {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }
    }

    private TerminalColor() {
    }

    /* JADX INFO: compiled from: TerminalTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Indexed;", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Indexed extends TerminalColor {
        public static final int $stable = 0;
        private final int index;

        public static /* synthetic */ Indexed copy$default(Indexed indexed, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = indexed.index;
            }
            return indexed.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final Indexed copy(int index) {
            return new Indexed(index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Indexed) && this.index == ((Indexed) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return "Indexed(index=" + this.index + ")";
        }

        public Indexed(int index) {
            super(null);
            this.index = index;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: compiled from: TerminalTypes.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalColor$Rgb;", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "r", "", "g", "b", "<init>", "(III)V", "getR", "()I", "getG", "getB", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rgb extends TerminalColor {
        public static final int $stable = 0;
        private final int b;
        private final int g;
        private final int r;

        public static /* synthetic */ Rgb copy$default(Rgb rgb, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = rgb.r;
            }
            if ((i4 & 2) != 0) {
                i2 = rgb.g;
            }
            if ((i4 & 4) != 0) {
                i3 = rgb.b;
            }
            return rgb.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getR() {
            return this.r;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getG() {
            return this.g;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final Rgb copy(int r, int g, int b) {
            return new Rgb(r, g, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rgb)) {
                return false;
            }
            Rgb rgb = (Rgb) other;
            return this.r == rgb.r && this.g == rgb.g && this.b == rgb.b;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.r) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.b);
        }

        public String toString() {
            return "Rgb(r=" + this.r + ", g=" + this.g + ", b=" + this.b + ")";
        }

        public Rgb(int r, int g, int b) {
            super(null);
            this.r = r;
            this.g = g;
            this.b = b;
        }

        public final int getB() {
            return this.b;
        }

        public final int getG() {
            return this.g;
        }

        public final int getR() {
            return this.r;
        }
    }
}
