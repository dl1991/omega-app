package com.openminis.app.scheduled;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.ContextOffload;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScheduledTaskMarker.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J~\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\rHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013R\u0011\u0010\"\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010\u0013¨\u00065"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "", "taskId", "", "label", "nextFireAtMs", "", PageDialog.PROMPT, "prefilledTool", "insertedMidTask", "", "firedAtMs", "fireIndex", "", "remaining", "triggerLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getLabel", "getNextFireAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPrompt", "getPrefilledTool", "getInsertedMidTask", "()Z", "getFiredAtMs", "getFireIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemaining", "getTriggerLabel", "xml", "getXml", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledTaskMarker {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PREFILL_NOTE_HEAD = "[This task's first step already ran for you:";
    public static final String TAG = "scheduled_task";
    private final Integer fireIndex;
    private final Long firedAtMs;
    private final boolean insertedMidTask;
    private final String label;
    private final Long nextFireAtMs;
    private final String prefilledTool;
    private final String prompt;
    private final Integer remaining;
    private final String taskId;
    private final String triggerLabel;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTriggerLabel() {
        return this.triggerLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getNextFireAtMs() {
        return this.nextFireAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrefilledTool() {
        return this.prefilledTool;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getInsertedMidTask() {
        return this.insertedMidTask;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getFiredAtMs() {
        return this.firedAtMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getFireIndex() {
        return this.fireIndex;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getRemaining() {
        return this.remaining;
    }

    public final ScheduledTaskMarker copy(String taskId, String label, Long nextFireAtMs, String prompt, String prefilledTool, boolean insertedMidTask, Long firedAtMs, Integer fireIndex, Integer remaining, String triggerLabel) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return new ScheduledTaskMarker(taskId, label, nextFireAtMs, prompt, prefilledTool, insertedMidTask, firedAtMs, fireIndex, remaining, triggerLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledTaskMarker)) {
            return false;
        }
        ScheduledTaskMarker scheduledTaskMarker = (ScheduledTaskMarker) other;
        return Intrinsics.areEqual(this.taskId, scheduledTaskMarker.taskId) && Intrinsics.areEqual(this.label, scheduledTaskMarker.label) && Intrinsics.areEqual(this.nextFireAtMs, scheduledTaskMarker.nextFireAtMs) && Intrinsics.areEqual(this.prompt, scheduledTaskMarker.prompt) && Intrinsics.areEqual(this.prefilledTool, scheduledTaskMarker.prefilledTool) && this.insertedMidTask == scheduledTaskMarker.insertedMidTask && Intrinsics.areEqual(this.firedAtMs, scheduledTaskMarker.firedAtMs) && Intrinsics.areEqual(this.fireIndex, scheduledTaskMarker.fireIndex) && Intrinsics.areEqual(this.remaining, scheduledTaskMarker.remaining) && Intrinsics.areEqual(this.triggerLabel, scheduledTaskMarker.triggerLabel);
    }

    public int hashCode() {
        return (((((((((((((((((this.taskId.hashCode() * 31) + this.label.hashCode()) * 31) + (this.nextFireAtMs == null ? 0 : this.nextFireAtMs.hashCode())) * 31) + this.prompt.hashCode()) * 31) + (this.prefilledTool == null ? 0 : this.prefilledTool.hashCode())) * 31) + Boolean.hashCode(this.insertedMidTask)) * 31) + (this.firedAtMs == null ? 0 : this.firedAtMs.hashCode())) * 31) + (this.fireIndex == null ? 0 : this.fireIndex.hashCode())) * 31) + (this.remaining == null ? 0 : this.remaining.hashCode())) * 31) + (this.triggerLabel != null ? this.triggerLabel.hashCode() : 0);
    }

    public String toString() {
        return "ScheduledTaskMarker(taskId=" + this.taskId + ", label=" + this.label + ", nextFireAtMs=" + this.nextFireAtMs + ", prompt=" + this.prompt + ", prefilledTool=" + this.prefilledTool + ", insertedMidTask=" + this.insertedMidTask + ", firedAtMs=" + this.firedAtMs + ", fireIndex=" + this.fireIndex + ", remaining=" + this.remaining + ", triggerLabel=" + this.triggerLabel + ")";
    }

    public ScheduledTaskMarker(String taskId, String label, Long nextFireAtMs, String prompt, String prefilledTool, boolean insertedMidTask, Long firedAtMs, Integer fireIndex, Integer remaining, String triggerLabel) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.taskId = taskId;
        this.label = label;
        this.nextFireAtMs = nextFireAtMs;
        this.prompt = prompt;
        this.prefilledTool = prefilledTool;
        this.insertedMidTask = insertedMidTask;
        this.firedAtMs = firedAtMs;
        this.fireIndex = fireIndex;
        this.remaining = remaining;
        this.triggerLabel = triggerLabel;
    }

    public /* synthetic */ ScheduledTaskMarker(String str, String str2, Long l, String str3, String str4, boolean z, Long l2, Integer num, Integer num2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, l, str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : str5);
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Long getNextFireAtMs() {
        return this.nextFireAtMs;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final String getPrefilledTool() {
        return this.prefilledTool;
    }

    public final boolean getInsertedMidTask() {
        return this.insertedMidTask;
    }

    public final Long getFiredAtMs() {
        return this.firedAtMs;
    }

    public final Integer getFireIndex() {
        return this.fireIndex;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final String getTriggerLabel() {
        return this.triggerLabel;
    }

    public final String getXml() {
        String note;
        StringBuilder $this$_get_xml__u24lambda_u249 = new StringBuilder();
        $this$_get_xml__u24lambda_u249.append("id=\"").append(INSTANCE.escapeAttr(this.taskId)).append('\"');
        $this$_get_xml__u24lambda_u249.append(" label=\"").append(INSTANCE.escapeAttr(this.label)).append('\"');
        Long l = this.nextFireAtMs;
        if (l != null) {
            $this$_get_xml__u24lambda_u249.append(" next=\"").append(l.longValue()).append('\"');
        }
        Long l2 = this.firedAtMs;
        if (l2 != null) {
            $this$_get_xml__u24lambda_u249.append(" fired=\"").append(l2.longValue()).append('\"');
        }
        Integer num = this.fireIndex;
        if (num != null) {
            if ((num.intValue() > 0 ? 1 : 0) == 0) {
                num = null;
            }
            if (num != null) {
                $this$_get_xml__u24lambda_u249.append(" fire=\"").append(num.intValue()).append('\"');
            }
        }
        Integer num2 = this.remaining;
        if (num2 != null) {
            if ((num2.intValue() >= 0 ? 1 : 0) == 0) {
                num2 = null;
            }
            if (num2 != null) {
                $this$_get_xml__u24lambda_u249.append(" remaining=\"").append(num2.intValue()).append('\"');
            }
        }
        String it = this.triggerLabel;
        if (it != null) {
            String it2 = it.length() > 0 ? it : null;
            if (it2 != null) {
                $this$_get_xml__u24lambda_u249.append(" trigger=\"").append(INSTANCE.escapeAttr(it2)).append('\"');
            }
        }
        String it3 = this.prefilledTool;
        if (it3 != null) {
            $this$_get_xml__u24lambda_u249.append(" prefilled=\"").append(INSTANCE.escapeAttr(it3)).append('\"');
        }
        if (this.insertedMidTask) {
            $this$_get_xml__u24lambda_u249.append(" inserted=\"1\"");
        }
        String attrs = $this$_get_xml__u24lambda_u249.toString();
        if (this.insertedMidTask) {
            note = INSTANCE.insertionReminder(this.label, this.prefilledTool) + StringUtils.LF;
        } else {
            note = this.prefilledTool != null ? INSTANCE.prefillNote(this.prefilledTool) + StringUtils.LF : "";
        }
        return "<scheduled_task " + attrs + ">\n" + note + this.prompt + "\n</scheduled_task>";
    }

    /* JADX INFO: compiled from: ScheduledTaskMarker.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0005J9\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fH\u0002J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010!\u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskMarker$Companion;", "", "<init>", "()V", "TAG", "", "prefillNote", "tool", "insertionReminder", "label", "prefilledTool", "isMarkerText", "", "text", "parse", "Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "forFire", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", "firedAtMs", "", "scheduledFire", "nextFireAtMs", "(Lcom/openminis/app/scheduled/ScheduledTask;JZLjava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "triggerLabel", "stripLegacyPreamble", ChatSearchUnits.BODY, "inserted", "prefilled", "PREFILL_NOTE_HEAD", "stripMarker", "parseAttributes", "", "s", "escapeAttr", "unescapeAttr", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ScheduledTaskMarker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[ScheduledRepeatMode.values().length];
                try {
                    iArr[ScheduledRepeatMode.ONCE.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ScheduledRepeatMode.DAILY.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ScheduledRepeatMode.WEEKDAYS.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ScheduledRepeatMode.CUSTOM.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[ScheduledTriggerKind.values().length];
                try {
                    iArr2[ScheduledTriggerKind.AFTER.ordinal()] = 1;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr2[ScheduledTriggerKind.INTERVAL.ordinal()] = 2;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr2[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 3;
                } catch (NoSuchFieldError e7) {
                }
                try {
                    iArr2[ScheduledTriggerKind.CALENDAR.ordinal()] = 4;
                } catch (NoSuchFieldError e8) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String prefillNote(String tool) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            return "[This task's first step already ran for you: " + tool + " — its call and output follow. Work from that output; re-run only if it failed.]";
        }

        public final String insertionReminder(String label, String prefilledTool) {
            String it;
            Intrinsics.checkNotNullParameter(label, "label");
            String string = StringsKt.trim((CharSequence) StringsKt.replace$default(label, StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null)).toString();
            if (string.length() == 0) {
                string = null;
            }
            String it2 = string;
            if (it2 == null || (it = "Scheduled task \"" + it2 + "\"") == null) {
                it = "A scheduled task";
            }
            String preset = prefilledTool != null ? " Preset command already ran; read the result below, don't re-run it." : "";
            return ContextOffload.SYSTEM_REMINDER_OPEN + it + " fired and was inserted here — not your last tool result, not a user request." + preset + " Handle briefly, then resume your unfinished prior task.</system-reminder>";
        }

        public final boolean isMarkerText(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return StringsKt.startsWith$default(text, "<scheduled_task ", false, 2, (Object) null) || StringsKt.startsWith$default(text, "<scheduled_task>", false, 2, (Object) null);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:73:0x015c  */
        /* JADX WARN: Code duplicated, block: B:84:0x0185  */
        /* JADX WARN: Code duplicated, block: B:93:0x01a9  */
        public final ScheduledTaskMarker parse(String text) {
            String strSubstring;
            String note;
            String prompt;
            Integer num;
            Integer num2;
            String str;
            Integer intOrNull;
            Integer intOrNull2;
            Intrinsics.checkNotNullParameter(text, "text");
            if (!isMarkerText(text)) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text, '>', 0, false, 6, (Object) null));
            int it = numValueOf.intValue();
            int it2 = it >= 0 ? 1 : 0;
            if (it2 == 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            int openEnd = numValueOf.intValue();
            int attrStart = RangesKt.coerceAtMost(15, openEnd);
            String strSubstring2 = text.substring(attrStart, openEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            Map<String, String> attributes = parseAttributes(strSubstring2);
            String it3 = attributes.get("id");
            if (it3 != null) {
                String id = it3.length() > 0 ? it3 : null;
                if (id != null) {
                    String after = text.substring(openEnd + 1);
                    Intrinsics.checkNotNullExpressionValue(after, "substring(...)");
                    int close = StringsKt.lastIndexOf$default((CharSequence) after, "</scheduled_task>", 0, false, 6, (Object) null);
                    if (close >= 0) {
                        strSubstring = after.substring(0, close);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = after;
                    }
                    String body = StringsKt.trim((CharSequence) strSubstring).toString();
                    String prefilled = attributes.get("prefilled");
                    if (prefilled == null) {
                        prefilled = null;
                    } else {
                        if (!(prefilled.length() > 0)) {
                            prefilled = null;
                        }
                    }
                    boolean inserted = Intrinsics.areEqual(attributes.get("inserted"), "1");
                    String str2 = attributes.get("label");
                    if (str2 == null) {
                        str2 = "";
                    }
                    String label = str2;
                    if (inserted) {
                        note = insertionReminder(label, prefilled);
                    } else {
                        note = prefilled != null ? prefillNote(prefilled) : null;
                    }
                    if (note == null || !StringsKt.startsWith$default(body, note, false, 2, (Object) null)) {
                        prompt = stripLegacyPreamble(body, inserted, prefilled != null);
                    } else {
                        prompt = StringsKt.trimStart((CharSequence) StringsKt.removePrefix(body, (CharSequence) note)).toString();
                    }
                    String str3 = attributes.get(HelperHandoff.KEY_NEXT);
                    Long longOrNull = str3 != null ? StringsKt.toLongOrNull(str3) : null;
                    String str4 = attributes.get("fired");
                    Long longOrNull2 = str4 != null ? StringsKt.toLongOrNull(str4) : null;
                    String str5 = attributes.get("fire");
                    if (str5 == null || (intOrNull2 = StringsKt.toIntOrNull(str5)) == null) {
                        num = null;
                    } else {
                        int it4 = intOrNull2.intValue();
                        int it5 = it4 > 0 ? 1 : 0;
                        if (it5 != 0) {
                            num = intOrNull2;
                        } else {
                            num = null;
                        }
                    }
                    String str6 = attributes.get("remaining");
                    if (str6 == null || (intOrNull = StringsKt.toIntOrNull(str6)) == null) {
                        num2 = null;
                    } else {
                        int it6 = intOrNull.intValue();
                        int it7 = it6 >= 0 ? 1 : 0;
                        if (it7 != 0) {
                            num2 = intOrNull;
                        } else {
                            num2 = null;
                        }
                    }
                    String it8 = attributes.get("trigger");
                    if (it8 == null) {
                        str = null;
                    } else {
                        if (it8.length() > 0) {
                            str = it8;
                        } else {
                            str = null;
                        }
                    }
                    return new ScheduledTaskMarker(id, label, longOrNull, prompt, prefilled, inserted, longOrNull2, num, num2, str);
                }
            }
            return null;
        }

        public static /* synthetic */ ScheduledTaskMarker forFire$default(Companion companion, ScheduledTask scheduledTask, long j, boolean z, String str, Long l, int i, Object obj) {
            Long lNextTriggerMs$default;
            if ((i & 16) == 0) {
                lNextTriggerMs$default = l;
            } else {
                lNextTriggerMs$default = ScheduledTask.nextTriggerMs$default(scheduledTask, 0L, 1, null);
            }
            return companion.forFire(scheduledTask, j, z, str, lNextTriggerMs$default);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0048  */
        public final ScheduledTaskMarker forFire(ScheduledTask task, long firedAtMs, boolean scheduledFire, String prefilledTool, Long nextFireAtMs) {
            Integer fireIndex;
            Intrinsics.checkNotNullParameter(task, "task");
            boolean repeating = task.getTriggerKind() == ScheduledTriggerKind.INTERVAL || (task.isCalendar() && task.getRepeatMode() != ScheduledRepeatMode.ONCE);
            if (!scheduledFire || !repeating) {
                fireIndex = null;
            } else if (task.getTriggerKind() == ScheduledTriggerKind.INTERVAL) {
                Integer triggeredCount = task.getTriggeredCount();
                if (triggeredCount == null) {
                    fireIndex = null;
                } else {
                    int it = triggeredCount.intValue();
                    if (it > 0) {
                        fireIndex = triggeredCount;
                    } else {
                        fireIndex = null;
                    }
                }
            } else {
                fireIndex = Integer.valueOf(task.getFiresSoFar() + 1);
            }
            return new ScheduledTaskMarker(task.getId(), task.getLabel(), nextFireAtMs, task.getPrompt(), prefilledTool, false, Long.valueOf(firedAtMs), fireIndex, scheduledFire ? task.getRemainingFires() : null, triggerLabel(task), 32, null);
        }

        public final String triggerLabel(ScheduledTask task) {
            String string;
            List days;
            Intrinsics.checkNotNullParameter(task, "task");
            switch (WhenMappings.$EnumSwitchMapping$1[task.getTriggerKind().ordinal()]) {
                case 1:
                    Long delaySec = task.getDelaySec();
                    return "once(+" + (delaySec != null ? delaySec.longValue() : 0L) + "s)";
                case 2:
                    Long intervalSec = task.getIntervalSec();
                    long jLongValue = intervalSec != null ? intervalSec.longValue() : 0L;
                    Integer maxFires = task.getMaxFires();
                    if (maxFires == null || (string = maxFires.toString()) == null) {
                        string = "∞";
                    }
                    return "loop(" + jLongValue + "s×" + string + ")";
                case 3:
                    String onCompletionOf = task.getOnCompletionOf();
                    if (onCompletionOf == null) {
                        onCompletionOf = "";
                    }
                    return "onCompletion(" + StringsKt.take(onCompletionOf, 8) + ")";
                case 4:
                    switch (WhenMappings.$EnumSwitchMapping$0[task.getRepeatMode().ordinal()]) {
                        case 1:
                            days = null;
                            break;
                        case 2:
                            days = CollectionsKt.toList(new IntRange(1, 7));
                            break;
                        case 3:
                            days = CollectionsKt.toList(new IntRange(2, 6));
                            break;
                        case 4:
                            days = CollectionsKt.sorted(task.getCustomDays());
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (days == null) {
                        return "once";
                    }
                    int timeOfDayHour = task.getTimeOfDayHour();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Locale.ROOT, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(task.getTimeOfDayMinute())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return "cron(" + timeOfDayHour + ":" + str + " days=" + CollectionsKt.joinToString$default(days, ReadableCore.listSeparatorKey, "[", "]", 0, null, null, 56, null) + ")";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private final String stripLegacyPreamble(String body, boolean inserted, boolean prefilled) {
            int nl;
            int end;
            if (inserted && StringsKt.startsWith$default(body, ContextOffload.SYSTEM_REMINDER_OPEN, false, 2, (Object) null) && (end = StringsKt.indexOf$default((CharSequence) body, "</system-reminder>", 0, false, 6, (Object) null)) >= 0) {
                String strSubstring = body.substring(end + 18);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return StringsKt.trimStart((CharSequence) strSubstring).toString();
            }
            if (prefilled && StringsKt.startsWith$default(body, ScheduledTaskMarker.PREFILL_NOTE_HEAD, false, 2, (Object) null) && (nl = StringsKt.indexOf$default((CharSequence) body, '\n', 0, false, 6, (Object) null)) >= 0) {
                String strSubstring2 = body.substring(nl + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return StringsKt.trimStart((CharSequence) strSubstring2).toString();
            }
            return body;
        }

        public final String stripMarker(String text) {
            String prompt;
            Intrinsics.checkNotNullParameter(text, "text");
            ScheduledTaskMarker scheduledTaskMarker = parse(text);
            return (scheduledTaskMarker == null || (prompt = scheduledTaskMarker.getPrompt()) == null) ? text : prompt;
        }

        private final Map<String, String> parseAttributes(String s) {
            Map out = new LinkedHashMap();
            String rest = s;
            while (true) {
                Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) rest, '=', 0, false, 6, (Object) null));
                int it = numValueOf.intValue();
                int it2 = it >= 0 ? 1 : 0;
                if (it2 == 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    break;
                }
                int eq = numValueOf.intValue();
                String strSubstring = rest.substring(0, eq);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String key = StringsKt.trim((CharSequence) strSubstring).toString();
                String afterEq = rest.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(afterEq, "substring(...)");
                Integer numValueOf2 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) afterEq, '\"', 0, false, 6, (Object) null));
                int it3 = numValueOf2.intValue();
                int it4 = it3 >= 0 ? 1 : 0;
                if (it4 == 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 == null) {
                    break;
                }
                int q = numValueOf2.intValue();
                Integer numValueOf3 = Integer.valueOf(StringsKt.indexOf$default((CharSequence) afterEq, '\"', q + 1, false, 4, (Object) null));
                int it5 = numValueOf3.intValue();
                int it6 = it5 >= 0 ? 1 : 0;
                Integer num = it6 != 0 ? numValueOf3 : null;
                if (num == null) {
                    break;
                }
                int endQ = num.intValue();
                if (key.length() > 0) {
                    String strSubstring2 = afterEq.substring(q + 1, endQ);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    out.put(key, unescapeAttr(strSubstring2));
                }
                String strSubstring3 = afterEq.substring(endQ + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                rest = strSubstring3;
            }
            return out;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String escapeAttr(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
        }

        private final String unescapeAttr(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&quot;", "\"", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null);
        }
    }
}
