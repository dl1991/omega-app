package com.openminis.app.ui.settings;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.R;
import com.openminis.app.provider.thinking.ThinkingWireFormat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ThinkingRuleEditor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/settings/FormatChoice;", "", "titleRes", "", "explanationRes", "<init>", "(Ljava/lang/String;III)V", "getTitleRes", "()I", "getExplanationRes", "OMIT", "REASONING_EFFORT", "REASONING_EFFORT_NESTED", "BOOLEAN_TOGGLE", "EXTRA_BODY_TOGGLE", "DEEPSEEK_SIBLING", "QWEN_DUAL", "CUSTOM_PATH", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FormatChoice {
    OMIT(R.string.thinking_fmt_omit_title, R.string.thinking_fmt_omit_desc),
    REASONING_EFFORT(R.string.thinking_fmt_effort_title, R.string.thinking_fmt_effort_desc),
    REASONING_EFFORT_NESTED(R.string.thinking_fmt_effort_nested_title, R.string.thinking_fmt_effort_nested_desc),
    BOOLEAN_TOGGLE(R.string.thinking_fmt_bool_title, R.string.thinking_fmt_bool_desc),
    EXTRA_BODY_TOGGLE(R.string.thinking_fmt_extrabody_title, R.string.thinking_fmt_extrabody_desc),
    DEEPSEEK_SIBLING(R.string.thinking_fmt_deepseek_title, R.string.thinking_fmt_deepseek_desc),
    QWEN_DUAL(R.string.thinking_fmt_qwen_title, R.string.thinking_fmt_qwen_desc),
    CUSTOM_PATH(R.string.thinking_fmt_custom_title, R.string.thinking_fmt_custom_desc);

    private final int explanationRes;
    private final int titleRes;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    FormatChoice(int titleRes, int explanationRes) {
        this.titleRes = titleRes;
        this.explanationRes = explanationRes;
    }

    public final int getExplanationRes() {
        return this.explanationRes;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    /* JADX INFO: compiled from: ThinkingRuleEditor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/settings/FormatChoice$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/ui/settings/FormatChoice;", "fmt", "Lcom/openminis/app/provider/thinking/ThinkingWireFormat;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FormatChoice from(ThinkingWireFormat fmt) {
            if (fmt instanceof ThinkingWireFormat.OmitEverything) {
                return FormatChoice.OMIT;
            }
            if (fmt instanceof ThinkingWireFormat.ReasoningEffort) {
                return FormatChoice.REASONING_EFFORT;
            }
            if (fmt instanceof ThinkingWireFormat.ReasoningEffortNested) {
                return FormatChoice.REASONING_EFFORT_NESTED;
            }
            if (fmt instanceof ThinkingWireFormat.BooleanToggle) {
                return FormatChoice.BOOLEAN_TOGGLE;
            }
            if (fmt instanceof ThinkingWireFormat.ExtraBodyToggle) {
                return FormatChoice.EXTRA_BODY_TOGGLE;
            }
            if (fmt instanceof ThinkingWireFormat.DeepSeekSibling) {
                return FormatChoice.DEEPSEEK_SIBLING;
            }
            if (fmt instanceof ThinkingWireFormat.QwenDual) {
                return FormatChoice.QWEN_DUAL;
            }
            return fmt instanceof ThinkingWireFormat.CustomPath ? FormatChoice.CUSTOM_PATH : FormatChoice.REASONING_EFFORT;
        }
    }

    public static EnumEntries<FormatChoice> getEntries() {
        return $ENTRIES;
    }
}
