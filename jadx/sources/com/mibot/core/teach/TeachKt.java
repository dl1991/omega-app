package com.mibot.core.teach;

import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n\u001a\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002\u001a\u001e\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002\u001a\u0014\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0002\u001a\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018\u001a\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u001a\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"TEACH_MAIN_DISPLAY", "", "MAX_STEPS", "CLICK_DEDUP_MS", "", "SCROLL_MERGE_MS", "TYPE_MERGE_MS", "WINDOW_MERGE_MS", "GENERIC_CLASS", "", "", "teachGoalAccepted", "", "goal", "cleanNote", "Lcom/mibot/core/teach/Note;", "raw", "keep", "value", "secret", "specificClass", "className", "teachLine", "step", "Lcom/mibot/core/teach/TeachStep;", "plain", "s", "yaml", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TeachKt {
    private static final long CLICK_DEDUP_MS = 400;
    private static final Set<String> GENERIC_CLASS = SetsKt.setOf((Object[]) new String[]{"FrameLayout", "LinearLayout", "RelativeLayout", "View", "ViewGroup", "DecorView", "PopupDecorView"});
    private static final int MAX_STEPS = 24;
    private static final long SCROLL_MERGE_MS = 1000;
    public static final int TEACH_MAIN_DISPLAY = 0;
    private static final long TYPE_MERGE_MS = 2000;
    private static final long WINDOW_MERGE_MS = 800;

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TeachKind.values().length];
            try {
                iArr[TeachKind.Click.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TeachKind.LongClick.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TeachKind.Type.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[TeachKind.Scroll.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[TeachKind.Window.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean teachGoalAccepted(String goal) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        String t = StringsKt.trim((CharSequence) goal).toString();
        return (t.length() > 0) && t.length() <= 200 && SensitiveFilter.INSTANCE.hit(t) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Note cleanNote(String raw) {
        String it;
        if (raw != null && (it = StringsKt.trim((CharSequence) raw).toString()) != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                String t = it;
                return SensitiveFilter.INSTANCE.hit(t) != null ? Note.Secret.INSTANCE : new Note.Ok(StringsKt.take(t, 200));
            }
        }
        return new Note.Ok(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String keep(String value, String secret) {
        String string;
        String strReplace$default;
        String v;
        if (value != null && (string = StringsKt.trim((CharSequence) value).toString()) != null && (strReplace$default = StringsKt.replace$default(string, '\n', ' ', false, 4, (Object) null)) != null && (v = StringsKt.take(strReplace$default, 80)) != null) {
            if (!(v.length() > 0)) {
                v = null;
            }
            if (v != null) {
                if ((secret != null && secret.length() >= 4 && StringsKt.contains$default((CharSequence) v, (CharSequence) secret, false, 2, (Object) null)) || SensitiveFilter.INSTANCE.hit(v) != null) {
                    return null;
                }
                return v;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String specificClass(String className) {
        String simple;
        if (className != null && (simple = StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null)) != null) {
            if (!(simple.length() > 0)) {
                simple = null;
            }
            if (simple == null || GENERIC_CLASS.contains(simple)) {
                return null;
            }
            return simple;
        }
        return null;
    }

    public static final String teachLine(TeachStep step) {
        String observed;
        String place;
        Intrinsics.checkNotNullParameter(step, "step");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{step.getWindow(), step.getPackageName()}), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "未知界面";
        }
        String where = strJoinToString$default;
        String target = step.getNodeName();
        if (target == null) {
            target = step.getViewId();
        }
        switch (WhenMappings.$EnumSwitchMapping$0[step.getKind().ordinal()]) {
            case 1:
                observed = target == null ? "点了一下，没有可靠的界面节点" : "点了「" + target + "」";
                break;
            case 2:
                observed = target == null ? "长按了一下，没有可靠的界面节点" : "长按了「" + target + "」";
                break;
            case 3:
                if (!step.getSensitiveOmitted()) {
                    observed = target == null ? "在没有名字的输入位置输入了文字（文字未保存）" : "在「" + target + "」输入了文字（文字未保存）";
                } else {
                    observed = "在受保护的输入位置输入了内容（未保存）";
                }
                break;
            case 4:
                observed = "滚动";
                break;
            case 5:
                observed = step.getWindow() == null ? "切换了界面，没有可靠的窗口信息" : "切到「" + step.getWindow() + "」";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (step.getKind() == TeachKind.Window) {
            place = step.getPackageName();
            if (place == null) {
                place = "";
            }
        } else {
            place = where;
        }
        StringBuilder $this$teachLine_u24lambda_u246 = new StringBuilder();
        $this$teachLine_u24lambda_u246.append("[观察到] ").append(observed);
        if (!StringsKt.isBlank(place) && step.getKind() != TeachKind.Window) {
            $this$teachLine_u24lambda_u246.append("（").append(place).append("）");
        }
        if (step.getKind() == TeachKind.Window && !StringsKt.isBlank(place)) {
            $this$teachLine_u24lambda_u246.append("（").append(place).append("）");
        }
        if (step.getInsufficient()) {
            $this$teachLine_u24lambda_u246.append("。信息不足，不能写成坐标操作");
        }
        String it = step.getCorrection();
        if (it != null) {
            $this$teachLine_u24lambda_u246.append("。[你改成] ").append(it);
        }
        String it2 = step.getExplanation();
        if (it2 != null) {
            $this$teachLine_u24lambda_u246.append("。[你说明的] ").append(it2);
        }
        return $this$teachLine_u24lambda_u246.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String plain(String s) {
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(StringsKt.replace$default(s, '`', '\'', false, 4, (Object) null), StringUtils.SPACE)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String yaml(String s) {
        return "\"" + StringsKt.replace$default(StringsKt.replace$default(plain(s), "\\", "\\\\", false, 4, (Object) null), "\"", "'", false, 4, (Object) null) + "\"";
    }
}
