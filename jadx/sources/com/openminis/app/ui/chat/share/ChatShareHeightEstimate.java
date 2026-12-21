package com.openminis.app.ui.chat.share;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareHeightEstimate;", "", "<init>", "()V", "FONT_SIZE", "", "lineHeight", "getLineHeight", "()F", "HEADER_HEIGHT", "PER_CELL_GAP", "points", "inputs", "", "Lcom/openminis/app/ui/chat/share/ChatShareEstimateInput;", "width", "tooTallForImage", "", "height", "input", "contentWidth", "wrappedHeight", "text", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareHeightEstimate {
    public static final int $stable = 0;
    public static final float FONT_SIZE = 16.5f;
    public static final float HEADER_HEIGHT = 80.0f;
    public static final ChatShareHeightEstimate INSTANCE = new ChatShareHeightEstimate();
    public static final float PER_CELL_GAP = 10.0f;

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatShareCell.Kind.values().length];
            try {
                iArr[ChatShareCell.Kind.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareCell.Kind.CALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatShareCell.Kind.TOOL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChatShareCell.Kind.THINKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ChatShareCell.Kind.NOTE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ChatShareCell.Kind.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ChatShareHeightEstimate() {
    }

    public final float getLineHeight() {
        return 23.925001f;
    }

    public final float points(List<ChatShareEstimateInput> inputs, float width) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        float content = Math.max(width - 32.0f, 100.0f);
        List<ChatShareEstimateInput> $this$fold$iv = inputs;
        float accumulator$iv = 80.0f;
        for (Object element$iv : $this$fold$iv) {
            ChatShareEstimateInput input = (ChatShareEstimateInput) element$iv;
            float total = accumulator$iv;
            accumulator$iv = 10.0f + total + INSTANCE.height(input, content);
        }
        return accumulator$iv;
    }

    public final boolean tooTallForImage(float points) {
        return 3.0f * points > 50000.0f;
    }

    public final float height(ChatShareEstimateInput input, float contentWidth) {
        Intrinsics.checkNotNullParameter(input, "input");
        switch (WhenMappings.$EnumSwitchMapping$0[input.getKind().ordinal()]) {
            case 1:
                return wrappedHeight(input.getText(), (0.8f * contentWidth) - 28.0f) + 20.0f;
            case 2:
                return 72.0f;
            case 3:
                return 36.0f;
            case 4:
                return 40.0f;
            case 5:
                return 30.0f;
            case 6:
                float total = 0.0f;
                boolean inFence = false;
                for (String line : StringsKt.split$default((CharSequence) input.getText(), new String[]{StringUtils.LF}, false, 0, 6, (Object) null)) {
                    String trimmed = StringsKt.trim(line, ' ', '\t');
                    if (StringsKt.startsWith$default(trimmed, "```", false, 2, (Object) null) || StringsKt.startsWith$default(trimmed, "~~~", false, 2, (Object) null)) {
                        inFence = !inFence;
                        total += 12.0f;
                    } else if (inFence) {
                        total += 20.0f;
                    } else if (trimmed.length() == 0) {
                        total += 8.0f;
                    } else if (StringsKt.startsWith$default(trimmed, "|", false, 2, (Object) null) || (StringsKt.contains$default((CharSequence) trimmed, (CharSequence) "|", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) trimmed, (CharSequence) "---", false, 2, (Object) null))) {
                        total += StringsKt.contains$default((CharSequence) trimmed, (CharSequence) "---", false, 2, (Object) null) ? 0.0f : 44.0f;
                    } else {
                        total += wrappedHeight(trimmed, contentWidth) * (StringsKt.startsWith$default(trimmed, "#", false, 2, (Object) null) ? 1.3f : 1.0f);
                    }
                }
                return total;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final float wrappedHeight(String text, float width) {
        Intrinsics.checkNotNullParameter(text, "text");
        float lines = 0.0f;
        for (String paragraph : StringsKt.split$default((CharSequence) text, new String[]{StringUtils.LF}, false, 0, 6, (Object) null)) {
            float visual = 0.0f;
            int i = 0;
            while (i < paragraph.length()) {
                int cp = paragraph.codePointAt(i);
                visual += cp >= 11904 ? 16.5f : 9.075f;
                i += Character.charCount(cp);
            }
            lines += Math.max(1.0f, (float) Math.ceil(visual / Math.max(width, 1.0f)));
        }
        return Math.max(1.0f, lines) * getLineHeight();
    }
}
