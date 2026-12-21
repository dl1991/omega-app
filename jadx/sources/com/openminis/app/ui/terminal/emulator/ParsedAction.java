package com.openminis.app.ui.terminal.emulator;

import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnsiParser.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "", "<init>", "()V", "Printable", "ControlChar", "CsiDispatch", "EscDispatch", "OscDispatch", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction$ControlChar;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction$CsiDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction$EscDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction$OscDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction$Printable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ParsedAction {
    public static final int $stable = 0;

    public /* synthetic */ ParsedAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction$Printable;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "codePoint", "", "<init>", "(I)V", "getCodePoint", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Printable extends ParsedAction {
        public static final int $stable = 0;
        private final int codePoint;

        public static /* synthetic */ Printable copy$default(Printable printable, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = printable.codePoint;
            }
            return printable.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCodePoint() {
            return this.codePoint;
        }

        public final Printable copy(int codePoint) {
            return new Printable(codePoint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Printable) && this.codePoint == ((Printable) other).codePoint;
        }

        public int hashCode() {
            return Integer.hashCode(this.codePoint);
        }

        public String toString() {
            return "Printable(codePoint=" + this.codePoint + ")";
        }

        public Printable(int codePoint) {
            super(null);
            this.codePoint = codePoint;
        }

        public final int getCodePoint() {
            return this.codePoint;
        }
    }

    private ParsedAction() {
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction$ControlChar;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "byte", "", "<init>", "(I)V", "getByte", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ControlChar extends ParsedAction {
        public static final int $stable = 0;
        private final int byte;

        public static /* synthetic */ ControlChar copy$default(ControlChar controlChar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = controlChar.byte;
            }
            return controlChar.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getByte() {
            return this.byte;
        }

        public final ControlChar copy(int i) {
            return new ControlChar(i);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ControlChar) && this.byte == ((ControlChar) other).byte;
        }

        public int hashCode() {
            return Integer.hashCode(this.byte);
        }

        public String toString() {
            return "ControlChar(byte=" + this.byte + ")";
        }

        public ControlChar(int i) {
            super(null);
            this.byte = i;
        }

        public final int getByte() {
            return this.byte;
        }
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\f\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction$CsiDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "params", "", "intermediate", "", "finalByte", "<init>", "([ILjava/lang/Character;C)V", "getParams", "()[I", "getIntermediate", "()Ljava/lang/Character;", "Ljava/lang/Character;", "getFinalByte", "()C", "component1", "component2", "component3", "copy", "([ILjava/lang/Character;C)Lcom/openminis/app/ui/terminal/emulator/ParsedAction$CsiDispatch;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CsiDispatch extends ParsedAction {
        public static final int $stable = 8;
        private final char finalByte;
        private final Character intermediate;
        private final int[] params;

        public static /* synthetic */ CsiDispatch copy$default(CsiDispatch csiDispatch, int[] iArr, Character ch, char c, int i, Object obj) {
            if ((i & 1) != 0) {
                iArr = csiDispatch.params;
            }
            if ((i & 2) != 0) {
                ch = csiDispatch.intermediate;
            }
            if ((i & 4) != 0) {
                c = csiDispatch.finalByte;
            }
            return csiDispatch.copy(iArr, ch, c);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int[] getParams() {
            return this.params;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Character getIntermediate() {
            return this.intermediate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final char getFinalByte() {
            return this.finalByte;
        }

        public final CsiDispatch copy(int[] params, Character intermediate, char finalByte) {
            Intrinsics.checkNotNullParameter(params, "params");
            return new CsiDispatch(params, intermediate, finalByte);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CsiDispatch)) {
                return false;
            }
            CsiDispatch csiDispatch = (CsiDispatch) other;
            return Intrinsics.areEqual(this.params, csiDispatch.params) && Intrinsics.areEqual(this.intermediate, csiDispatch.intermediate) && this.finalByte == csiDispatch.finalByte;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.params) * 31) + (this.intermediate == null ? 0 : this.intermediate.hashCode())) * 31) + Character.hashCode(this.finalByte);
        }

        public String toString() {
            return "CsiDispatch(params=" + Arrays.toString(this.params) + ", intermediate=" + this.intermediate + ", finalByte=" + this.finalByte + ")";
        }

        public final int[] getParams() {
            return this.params;
        }

        public final Character getIntermediate() {
            return this.intermediate;
        }

        public final char getFinalByte() {
            return this.finalByte;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CsiDispatch(int[] params, Character intermediate, char finalByte) {
            super(null);
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
            this.intermediate = intermediate;
            this.finalByte = finalByte;
        }
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction$EscDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "char", "", "<init>", "(C)V", "getChar", "()C", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EscDispatch extends ParsedAction {
        public static final int $stable = 0;
        private final char char;

        public static /* synthetic */ EscDispatch copy$default(EscDispatch escDispatch, char c, int i, Object obj) {
            if ((i & 1) != 0) {
                c = escDispatch.char;
            }
            return escDispatch.copy(c);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final char getChar() {
            return this.char;
        }

        public final EscDispatch copy(char c) {
            return new EscDispatch(c);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EscDispatch) && this.char == ((EscDispatch) other).char;
        }

        public int hashCode() {
            return Character.hashCode(this.char);
        }

        public String toString() {
            return "EscDispatch(char=" + this.char + ")";
        }

        public EscDispatch(char c) {
            super(null);
            this.char = c;
        }

        public final char getChar() {
            return this.char;
        }
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/ParsedAction$OscDispatch;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", DshToolRegistry.COMMAND_TOOL, "", "payload", "", "<init>", "(ILjava/lang/String;)V", "getCommand", "()I", "getPayload", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OscDispatch extends ParsedAction {
        public static final int $stable = 0;
        private final int command;
        private final String payload;

        public static /* synthetic */ OscDispatch copy$default(OscDispatch oscDispatch, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oscDispatch.command;
            }
            if ((i2 & 2) != 0) {
                str = oscDispatch.payload;
            }
            return oscDispatch.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCommand() {
            return this.command;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public final OscDispatch copy(int command, String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new OscDispatch(command, payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OscDispatch)) {
                return false;
            }
            OscDispatch oscDispatch = (OscDispatch) other;
            return this.command == oscDispatch.command && Intrinsics.areEqual(this.payload, oscDispatch.payload);
        }

        public int hashCode() {
            return (Integer.hashCode(this.command) * 31) + this.payload.hashCode();
        }

        public String toString() {
            return "OscDispatch(command=" + this.command + ", payload=" + this.payload + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OscDispatch(int command, String payload) {
            super(null);
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.command = command;
            this.payload = payload;
        }

        public final int getCommand() {
            return this.command;
        }

        public final String getPayload() {
            return this.payload;
        }
    }
}
