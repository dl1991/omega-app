package com.openminis.app.ui.terminal.canvas;

import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: TerminalKeyMapper.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/terminal/canvas/TerminalKeyMapper;", "", "<init>", "()V", "controlCode", "", "ch", "", "(C)Ljava/lang/Byte;", "arrow", "", "dir", "applicationCursorKeys", "", "shift", "alt", "ctrl", "functionKey", "n", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalKeyMapper {
    public static final int $stable = 0;
    public static final TerminalKeyMapper INSTANCE = new TerminalKeyMapper();

    private TerminalKeyMapper() {
    }

    public final Byte controlCode(char ch) {
        if (!('a' <= ch && ch < '{')) {
            if (!('A' <= ch && ch < '[')) {
                if (ch == '@' || ch == '2') {
                    return (byte) 0;
                }
                if (ch == '[' || ch == '3') {
                    return Byte.valueOf(Ascii.ESC);
                }
                if (ch == '\\' || ch == '4') {
                    return Byte.valueOf(Ascii.FS);
                }
                if (ch == ']' || ch == '5') {
                    return Byte.valueOf(Ascii.GS);
                }
                if (ch == '^' || ch == '6') {
                    return Byte.valueOf(Ascii.RS);
                }
                if (ch == '_' || ch == '-' || ch == '/' || ch == '7') {
                    return Byte.valueOf(Ascii.US);
                }
                if (ch == '?' || ch == '8') {
                    return (byte) 127;
                }
                return null;
            }
        }
        return Byte.valueOf((byte) (ch & 31));
    }

    public final byte[] arrow(char dir, boolean applicationCursorKeys, boolean shift, boolean alt, boolean ctrl) {
        int mod = shift ? 1 + 1 : 1;
        if (alt) {
            mod += 2;
        }
        if (ctrl) {
            mod += 4;
        }
        if (mod == 1) {
            char intro = applicationCursorKeys ? 'O' : AbstractJsonLexerKt.BEGIN_LIST;
            return new byte[]{Ascii.ESC, (byte) intro, (byte) dir};
        }
        byte[] bytes = ("\u001b[1;" + mod + dir).getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final byte[] functionKey(int n) {
        String seq;
        switch (n) {
            case 1:
                seq = "\u001bOP";
                break;
            case 2:
                seq = "\u001bOQ";
                break;
            case 3:
                seq = "\u001bOR";
                break;
            case 4:
                seq = "\u001bOS";
                break;
            case 5:
                seq = "\u001b[15~";
                break;
            case 6:
                seq = "\u001b[17~";
                break;
            case 7:
                seq = "\u001b[18~";
                break;
            case 8:
                seq = "\u001b[19~";
                break;
            case 9:
                seq = "\u001b[20~";
                break;
            case 10:
                seq = "\u001b[21~";
                break;
            case 11:
                seq = "\u001b[23~";
                break;
            case 12:
                seq = "\u001b[24~";
                break;
            default:
                return null;
        }
        byte[] bytes = seq.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }
}
