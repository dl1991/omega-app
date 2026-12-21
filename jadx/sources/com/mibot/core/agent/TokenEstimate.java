package com.mibot.core.agent;

import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.verify.Verifier;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TokenEstimate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ%\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0018J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010 0 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mibot/core/agent/TokenEstimate;", "", "<init>", "()V", "IMAGE_TOKENS", "", "PIXELS_PER_TOKEN", "", Verifier.IMAGE, "width", "height", "of", "messages", "", "Lcom/mibot/core/model/Message;", "calibrated", "previous", "estimated", "actual", "(Ljava/lang/Double;II)D", "MIN_SCALE", "MAX_SCALE", "SMOOTHING", "text", "", "clip", "maxTokens", "hint", "WIDE_SCRIPTS", "", "Ljava/lang/Character$UnicodeScript;", "WIDE_BLOCKS", "Ljava/lang/Character$UnicodeBlock;", "kotlin.jvm.PlatformType", "wide", "", "cp", "chars", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenEstimate {
    private static final int IMAGE_TOKENS = 1000;
    public static final double MAX_SCALE = 3.0d;
    public static final double MIN_SCALE = 0.5d;
    public static final double PIXELS_PER_TOKEN = 750.0d;
    private static final double SMOOTHING = 0.3d;
    public static final TokenEstimate INSTANCE = new TokenEstimate();
    private static final Set<Character.UnicodeScript> WIDE_SCRIPTS = SetsKt.setOf((Object[]) new Character.UnicodeScript[]{Character.UnicodeScript.HAN, Character.UnicodeScript.HIRAGANA, Character.UnicodeScript.KATAKANA, Character.UnicodeScript.HANGUL});
    private static final Set<Character.UnicodeBlock> WIDE_BLOCKS = SetsKt.setOf((Object[]) new Character.UnicodeBlock[]{Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS});

    private TokenEstimate() {
    }

    public final int image(int width, int height) {
        if (width <= 0 || height <= 0) {
            return 1000;
        }
        return (int) Math.ceil((((long) width) * ((long) height)) / 750.0d);
    }

    public final int of(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        int images = 0;
        double text = 0.0d;
        for (Message m : messages) {
            for (Part p : m.getParts()) {
                if (p instanceof Part.Image) {
                    images += image(((Part.Image) p).getWidth(), ((Part.Image) p).getHeight());
                } else if (p instanceof Part.Text) {
                    text += chars(((Part.Text) p).getText());
                } else if (p instanceof Part.Thinking) {
                    text += chars(((Part.Thinking) p).getText());
                } else if (p instanceof Part.ToolCall) {
                    text += chars(((Part.ToolCall) p).getName()) + chars(((Part.ToolCall) p).getArgsJson());
                } else {
                    if (!(p instanceof Part.ToolResult)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    text += chars(((Part.ToolResult) p).getContent());
                }
            }
        }
        return ((int) Math.ceil(text)) + images;
    }

    public final double calibrated(Double previous, int estimated, int actual) {
        if (estimated <= 0 || actual <= 0) {
            if (previous != null) {
                return previous.doubleValue();
            }
            return 1.0d;
        }
        double ratio = ((double) actual) / ((double) estimated);
        double next = previous == null ? ratio : (previous.doubleValue() * 0.7d) + (0.3d * ratio);
        return RangesKt.coerceIn(next, 0.5d, 3.0d);
    }

    public final int of(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return (int) Math.ceil(chars(text));
    }

    public static /* synthetic */ String clip$default(TokenEstimate tokenEstimate, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = ToolTextTail.ELLIPSIS;
        }
        return tokenEstimate.clip(str, i, str2);
    }

    public final String clip(String text, int maxTokens, String hint) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (maxTokens <= 0) {
            return "";
        }
        if (text.length() == 0) {
            return "";
        }
        if (of(text) <= maxTokens) {
            return text;
        }
        int room = maxTokens - of(hint);
        if (room <= 0) {
            return hint;
        }
        int lo = 0;
        int hi = text.length();
        while (lo < hi) {
            int mid = ((lo + hi) + 1) / 2;
            String strSubstring = text.substring(0, mid);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (of(strSubstring) <= room) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        if ((1 <= lo && lo < text.length()) && Character.isHighSurrogate(text.charAt(lo - 1)) && Character.isLowSurrogate(text.charAt(lo))) {
            lo--;
        }
        String strSubstring2 = text.substring(0, lo);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2 + hint;
    }

    private final boolean wide(int cp) {
        return WIDE_SCRIPTS.contains(Character.UnicodeScript.of(cp)) || WIDE_BLOCKS.contains(Character.UnicodeBlock.of(cp));
    }

    private final double chars(String s) {
        int han = 0;
        int other = 0;
        int i = 0;
        while (i < s.length()) {
            int cp = s.codePointAt(i);
            if (wide(cp)) {
                han++;
            } else {
                other++;
            }
            i += Character.charCount(cp);
        }
        return (((double) han) * 0.75d) + (((double) other) / 4.0d);
    }
}
