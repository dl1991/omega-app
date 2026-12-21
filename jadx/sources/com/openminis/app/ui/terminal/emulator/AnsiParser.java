package com.openminis.app.ui.terminal.emulator;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;

/* JADX INFO: compiled from: AnsiParser.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cJ\u0006\u0010\u001e\u001a\u00020\u0018J$\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010#\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010&\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010'\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J$\u0010(\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00180\u001cH\u0002J\u0018\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/AnsiParser;", "", "<init>", "()V", "state", "Lcom/openminis/app/ui/terminal/emulator/AnsiParser$State;", "csiParams", "", "", "currentParam", "hasParam", "", "csiIntermediate", "", "Ljava/lang/Character;", "oscCommand", "oscPayload", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "utf8Buffer", "", "utf8Len", "utf8Remaining", "feed", "", "bytes", "len", "action", "Lkotlin/Function1;", "Lcom/openminis/app/ui/terminal/emulator/ParsedAction;", "reset", "processByte", "byte", "processGround", "processEscape", "processEscapeIntermediate", "processCsiEntry", "processCsiParam", "processCsiIntermediate", "processOscParam", "processOscString", "decodeUtf8", "buf", "State", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnsiParser {
    public static final int $stable = 8;
    private Character csiIntermediate;
    private int currentParam;
    private boolean hasParam;
    private int oscCommand;
    private int utf8Len;
    private int utf8Remaining;
    private State state = State.GROUND;
    private final List<Integer> csiParams = new ArrayList();
    private StringBuilder oscPayload = new StringBuilder();
    private final byte[] utf8Buffer = new byte[4];

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.GROUND.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[State.ESCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[State.ESCAPE_INTERMEDIATE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[State.CSI_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[State.CSI_PARAM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[State.CSI_INTERMEDIATE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[State.OSC_PARAM.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[State.OSC_STRING.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: AnsiParser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/AnsiParser$State;", "", "<init>", "(Ljava/lang/String;I)V", "GROUND", "ESCAPE", "ESCAPE_INTERMEDIATE", "CSI_ENTRY", "CSI_PARAM", "CSI_INTERMEDIATE", "OSC_PARAM", "OSC_STRING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum State {
        GROUND,
        ESCAPE,
        ESCAPE_INTERMEDIATE,
        CSI_ENTRY,
        CSI_PARAM,
        CSI_INTERMEDIATE,
        OSC_PARAM,
        OSC_STRING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public final void feed(byte[] bytes, int len, Function1<? super ParsedAction, Unit> action) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(action, "action");
        for (int i = 0; i < len; i++) {
            processByte(bytes[i] & 255, action);
        }
    }

    public final void reset() {
        this.state = State.GROUND;
        this.csiParams.clear();
        this.currentParam = 0;
        this.hasParam = false;
        this.csiIntermediate = null;
        this.oscCommand = 0;
        this.oscPayload.setLength(0);
        this.utf8Len = 0;
        this.utf8Remaining = 0;
    }

    private final void processByte(int i, Function1<? super ParsedAction, Unit> action) {
        if (this.utf8Remaining > 0) {
            if ((i & 192) == 128) {
                byte[] bArr = this.utf8Buffer;
                int i2 = this.utf8Len;
                this.utf8Len = i2 + 1;
                bArr[i2] = (byte) i;
                this.utf8Remaining--;
                if (this.utf8Remaining == 0) {
                    int cp = decodeUtf8(this.utf8Buffer, this.utf8Len);
                    this.utf8Len = 0;
                    if (cp >= 0) {
                        action.invoke(new ParsedAction.Printable(cp));
                        return;
                    }
                    return;
                }
                return;
            }
            this.utf8Len = 0;
            this.utf8Remaining = 0;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
            case 1:
                processGround(i, action);
                return;
            case 2:
                processEscape(i, action);
                return;
            case 3:
                processEscapeIntermediate(i, action);
                return;
            case 4:
                processCsiEntry(i, action);
                return;
            case 5:
                processCsiParam(i, action);
                return;
            case 6:
                processCsiIntermediate(i, action);
                return;
            case 7:
                processOscParam(i, action);
                return;
            case 8:
                processOscString(i, action);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void processGround(int i, Function1<? super ParsedAction, Unit> action) {
        if (i != 27) {
            if (!(i >= 0 && i < 27)) {
                if (!(28 <= i && i < 32)) {
                    if (!(32 <= i && i < 127)) {
                        if (i != 127) {
                            if (192 <= i && i < 224) {
                                this.utf8Buffer[0] = (byte) i;
                                this.utf8Len = 1;
                                this.utf8Remaining = 1;
                                return;
                            }
                            if (224 <= i && i < 240) {
                                this.utf8Buffer[0] = (byte) i;
                                this.utf8Len = 1;
                                this.utf8Remaining = 2;
                                return;
                            } else {
                                if (240 <= i && i < 248) {
                                    this.utf8Buffer[0] = (byte) i;
                                    this.utf8Len = 1;
                                    this.utf8Remaining = 3;
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    action.invoke(new ParsedAction.Printable(i));
                    return;
                }
            }
            action.invoke(new ParsedAction.ControlChar(i));
            return;
        }
        this.state = State.ESCAPE;
    }

    private final void processEscape(int i, Function1<? super ParsedAction, Unit> action) {
        boolean z = false;
        if (i == 91) {
            this.state = State.CSI_ENTRY;
            this.csiParams.clear();
            this.currentParam = 0;
            this.hasParam = false;
            this.csiIntermediate = null;
            return;
        }
        if (i == 93) {
            this.state = State.OSC_PARAM;
            this.oscCommand = 0;
            this.oscPayload.setLength(0);
            return;
        }
        if (32 <= i && i < 48) {
            this.state = State.ESCAPE_INTERMEDIATE;
            return;
        }
        if (48 <= i && i < 127) {
            z = true;
        }
        if (z) {
            action.invoke(new ParsedAction.EscDispatch((char) i));
            this.state = State.GROUND;
        } else if (i != 27) {
            this.state = State.GROUND;
        }
    }

    private final void processEscapeIntermediate(int i, Function1<? super ParsedAction, Unit> action) {
        if (!(32 <= i && i < 48)) {
            if (48 <= i && i < 127) {
                action.invoke(new ParsedAction.EscDispatch((char) i));
                this.state = State.GROUND;
            } else if (i != 27) {
                this.state = State.GROUND;
            } else {
                this.state = State.ESCAPE;
            }
        }
    }

    private final void processCsiEntry(int i, Function1<? super ParsedAction, Unit> action) {
        if (48 <= i && i < 58) {
            this.currentParam = i - 48;
            this.hasParam = true;
            this.state = State.CSI_PARAM;
            return;
        }
        if (i == 59) {
            this.csiParams.add(0);
            this.state = State.CSI_PARAM;
            return;
        }
        if (60 <= i && i < 64) {
            this.csiIntermediate = Character.valueOf((char) i);
            this.state = State.CSI_PARAM;
            return;
        }
        if (32 <= i && i < 48) {
            this.csiIntermediate = Character.valueOf((char) i);
            this.state = State.CSI_INTERMEDIATE;
            return;
        }
        if (64 <= i && i < 127) {
            action.invoke(new ParsedAction.CsiDispatch(new int[0], null, (char) i));
            this.state = State.GROUND;
        } else if (i != 27) {
            this.state = State.GROUND;
        } else {
            this.state = State.ESCAPE;
        }
    }

    private final void processCsiParam(int i, Function1<? super ParsedAction, Unit> action) {
        if (48 <= i && i < 58) {
            this.currentParam = (this.currentParam * 10) + (i - 48);
            this.hasParam = true;
            return;
        }
        if (i == 59) {
            this.csiParams.add(Integer.valueOf(this.hasParam ? this.currentParam : 0));
            this.currentParam = 0;
            this.hasParam = false;
            return;
        }
        if (60 <= i && i < 64) {
            if (this.csiIntermediate == null) {
                this.csiIntermediate = Character.valueOf((char) i);
                return;
            }
            return;
        }
        if (32 <= i && i < 48) {
            if (this.hasParam) {
                this.csiParams.add(Integer.valueOf(this.currentParam));
                this.currentParam = 0;
                this.hasParam = false;
            }
            if (this.csiIntermediate == null) {
                this.csiIntermediate = Character.valueOf((char) i);
            }
            this.state = State.CSI_INTERMEDIATE;
            return;
        }
        if (64 <= i && i < 127) {
            if (this.hasParam) {
                this.csiParams.add(Integer.valueOf(this.currentParam));
            }
            action.invoke(new ParsedAction.CsiDispatch(CollectionsKt.toIntArray(this.csiParams), this.csiIntermediate, (char) i));
            this.state = State.GROUND;
            return;
        }
        if (i != 27) {
            this.state = State.GROUND;
        } else {
            this.state = State.ESCAPE;
        }
    }

    private final void processCsiIntermediate(int i, Function1<? super ParsedAction, Unit> action) {
        if (!(32 <= i && i < 48)) {
            if (64 <= i && i < 127) {
                if (this.hasParam) {
                    this.csiParams.add(Integer.valueOf(this.currentParam));
                }
                action.invoke(new ParsedAction.CsiDispatch(CollectionsKt.toIntArray(this.csiParams), this.csiIntermediate, (char) i));
                this.state = State.GROUND;
                return;
            }
            if (i != 27) {
                this.state = State.GROUND;
            } else {
                this.state = State.ESCAPE;
            }
        }
    }

    private final void processOscParam(int i, Function1<? super ParsedAction, Unit> action) {
        boolean z = false;
        if (48 <= i && i < 58) {
            z = true;
        }
        if (z) {
            this.oscCommand = (this.oscCommand * 10) + (i - 48);
            return;
        }
        if (i != 59) {
            if (i == 7) {
                int i2 = this.oscCommand;
                String string = this.oscPayload.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                action.invoke(new ParsedAction.OscDispatch(i2, string));
                this.state = State.GROUND;
                return;
            }
            if (i == 27) {
                int i3 = this.oscCommand;
                String string2 = this.oscPayload.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                action.invoke(new ParsedAction.OscDispatch(i3, string2));
                this.state = State.ESCAPE;
                return;
            }
            this.state = State.GROUND;
            return;
        }
        this.state = State.OSC_STRING;
    }

    private final void processOscString(int i, Function1<? super ParsedAction, Unit> action) {
        if (i == 7) {
            int i2 = this.oscCommand;
            String string = this.oscPayload.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            action.invoke(new ParsedAction.OscDispatch(i2, string));
            this.state = State.GROUND;
            return;
        }
        if (i == 27) {
            int i3 = this.oscCommand;
            String string2 = this.oscPayload.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            action.invoke(new ParsedAction.OscDispatch(i3, string2));
            this.state = State.ESCAPE;
            return;
        }
        if (!(32 <= i && i < 127)) {
            if (!(128 <= i && i < 256)) {
                return;
            }
        }
        this.oscPayload.append((char) i);
    }

    private final int decodeUtf8(byte[] buf, int len) {
        int b0 = buf[0] & 255;
        switch (len) {
            case 2:
                return ((b0 & 31) << 6) | (buf[1] & Utf8.REPLACEMENT_BYTE);
            case 3:
                int i = (buf[1] & Utf8.REPLACEMENT_BYTE) << 6;
                return (buf[2] & Utf8.REPLACEMENT_BYTE) | i | ((b0 & 15) << 12);
            case 4:
                int i2 = (buf[1] & Utf8.REPLACEMENT_BYTE) << 12;
                return ((buf[2] & Utf8.REPLACEMENT_BYTE) << 6) | i2 | ((b0 & 7) << 18) | (buf[3] & Utf8.REPLACEMENT_BYTE);
            default:
                return -1;
        }
    }
}
