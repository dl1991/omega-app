package com.mibot.core.uistate;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemAction.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/uistate/SystemAction;", "", NotificationCompat.GROUP_KEY_SILENT, "", "getSilent", "()Z", "SetAlarm", "SetTimer", "ShowAlarms", "AddCalendarEvent", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "Lcom/mibot/core/uistate/SystemAction$SetAlarm;", "Lcom/mibot/core/uistate/SystemAction$SetTimer;", "Lcom/mibot/core/uistate/SystemAction$ShowAlarms;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SystemAction {
    boolean getSilent();

    /* JADX INFO: compiled from: SystemAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JJ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/mibot/core/uistate/SystemAction$SetAlarm;", "Lcom/mibot/core/uistate/SystemAction;", "hour", "", "minute", "label", "", "days", "", "vibrate", "", "<init>", "(IILjava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "getHour", "()I", "getMinute", "getLabel", "()Ljava/lang/String;", "getDays", "()Ljava/util/List;", "getVibrate", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(IILjava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/mibot/core/uistate/SystemAction$SetAlarm;", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetAlarm implements SystemAction {
        private final List<Integer> days;
        private final int hour;
        private final String label;
        private final int minute;
        private final Boolean vibrate;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SetAlarm copy$default(SetAlarm setAlarm, int i, int i2, String str, List list, Boolean bool, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = setAlarm.hour;
            }
            if ((i3 & 2) != 0) {
                i2 = setAlarm.minute;
            }
            int i4 = i2;
            if ((i3 & 4) != 0) {
                str = setAlarm.label;
            }
            String str2 = str;
            if ((i3 & 8) != 0) {
                list = setAlarm.days;
            }
            List list2 = list;
            if ((i3 & 16) != 0) {
                bool = setAlarm.vibrate;
            }
            return setAlarm.copy(i, i4, str2, list2, bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHour() {
            return this.hour;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMinute() {
            return this.minute;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final List<Integer> component4() {
            return this.days;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getVibrate() {
            return this.vibrate;
        }

        public final SetAlarm copy(int hour, int minute, String label, List<Integer> days, Boolean vibrate) {
            Intrinsics.checkNotNullParameter(days, "days");
            return new SetAlarm(hour, minute, label, days, vibrate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetAlarm)) {
                return false;
            }
            SetAlarm setAlarm = (SetAlarm) other;
            return this.hour == setAlarm.hour && this.minute == setAlarm.minute && Intrinsics.areEqual(this.label, setAlarm.label) && Intrinsics.areEqual(this.days, setAlarm.days) && Intrinsics.areEqual(this.vibrate, setAlarm.vibrate);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.hour) * 31) + Integer.hashCode(this.minute)) * 31) + (this.label == null ? 0 : this.label.hashCode())) * 31) + this.days.hashCode()) * 31) + (this.vibrate != null ? this.vibrate.hashCode() : 0);
        }

        public String toString() {
            return "SetAlarm(hour=" + this.hour + ", minute=" + this.minute + ", label=" + this.label + ", days=" + this.days + ", vibrate=" + this.vibrate + ")";
        }

        public SetAlarm(int hour, int minute, String label, List<Integer> days, Boolean vibrate) {
            Intrinsics.checkNotNullParameter(days, "days");
            this.hour = hour;
            this.minute = minute;
            this.label = label;
            this.days = days;
            this.vibrate = vibrate;
        }

        public /* synthetic */ SetAlarm(int i, int i2, String str, List list, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list, (i3 & 16) != 0 ? null : bool);
        }

        public final List<Integer> getDays() {
            return this.days;
        }

        public final int getHour() {
            return this.hour;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getMinute() {
            return this.minute;
        }

        @Override // com.mibot.core.uistate.SystemAction
        public boolean getSilent() {
            return DefaultImpls.getSilent(this);
        }

        public final Boolean getVibrate() {
            return this.vibrate;
        }
    }

    /* JADX INFO: compiled from: SystemAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/uistate/SystemAction$SetTimer;", "Lcom/mibot/core/uistate/SystemAction;", "seconds", "", "label", "", "<init>", "(ILjava/lang/String;)V", "getSeconds", "()I", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetTimer implements SystemAction {
        private final String label;
        private final int seconds;

        public static /* synthetic */ SetTimer copy$default(SetTimer setTimer, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = setTimer.seconds;
            }
            if ((i2 & 2) != 0) {
                str = setTimer.label;
            }
            return setTimer.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSeconds() {
            return this.seconds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final SetTimer copy(int seconds, String label) {
            return new SetTimer(seconds, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetTimer)) {
                return false;
            }
            SetTimer setTimer = (SetTimer) other;
            return this.seconds == setTimer.seconds && Intrinsics.areEqual(this.label, setTimer.label);
        }

        public int hashCode() {
            return (Integer.hashCode(this.seconds) * 31) + (this.label == null ? 0 : this.label.hashCode());
        }

        public String toString() {
            return "SetTimer(seconds=" + this.seconds + ", label=" + this.label + ")";
        }

        public SetTimer(int seconds, String label) {
            this.seconds = seconds;
            this.label = label;
        }

        public /* synthetic */ SetTimer(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : str);
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getSeconds() {
            return this.seconds;
        }

        @Override // com.mibot.core.uistate.SystemAction
        public boolean getSilent() {
            return DefaultImpls.getSilent(this);
        }
    }

    /* JADX INFO: compiled from: SystemAction.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/uistate/SystemAction$ShowAlarms;", "Lcom/mibot/core/uistate/SystemAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowAlarms implements SystemAction {
        public static final ShowAlarms INSTANCE = new ShowAlarms();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowAlarms)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2037782296;
        }

        public String toString() {
            return "ShowAlarms";
        }

        private ShowAlarms() {
        }

        @Override // com.mibot.core.uistate.SystemAction
        public boolean getSilent() {
            return DefaultImpls.getSilent(this);
        }
    }

    /* JADX INFO: compiled from: SystemAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JP\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006&"}, d2 = {"Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "Lcom/mibot/core/uistate/SystemAction;", ChatSearchUnits.TITLE, "", "beginMs", "", "endMs", "allDay", "", "location", "description", "<init>", "(Ljava/lang/String;JLjava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBeginMs", "()J", "getEndMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAllDay", "()Z", "getLocation", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;JLjava/lang/Long;ZLjava/lang/String;Ljava/lang/String;)Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddCalendarEvent implements SystemAction {
        private final boolean allDay;
        private final long beginMs;
        private final String description;
        private final Long endMs;
        private final String location;
        private final String title;

        public static /* synthetic */ AddCalendarEvent copy$default(AddCalendarEvent addCalendarEvent, String str, long j, Long l, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = addCalendarEvent.title;
            }
            if ((i & 2) != 0) {
                j = addCalendarEvent.beginMs;
            }
            long j2 = j;
            if ((i & 4) != 0) {
                l = addCalendarEvent.endMs;
            }
            Long l2 = l;
            if ((i & 8) != 0) {
                z = addCalendarEvent.allDay;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                str2 = addCalendarEvent.location;
            }
            String str4 = str2;
            if ((i & 32) != 0) {
                str3 = addCalendarEvent.description;
            }
            return addCalendarEvent.copy(str, j2, l2, z2, str4, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBeginMs() {
            return this.beginMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getEndMs() {
            return this.endMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAllDay() {
            return this.allDay;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final AddCalendarEvent copy(String title, long beginMs, Long endMs, boolean allDay, String location, String description) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new AddCalendarEvent(title, beginMs, endMs, allDay, location, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddCalendarEvent)) {
                return false;
            }
            AddCalendarEvent addCalendarEvent = (AddCalendarEvent) other;
            return Intrinsics.areEqual(this.title, addCalendarEvent.title) && this.beginMs == addCalendarEvent.beginMs && Intrinsics.areEqual(this.endMs, addCalendarEvent.endMs) && this.allDay == addCalendarEvent.allDay && Intrinsics.areEqual(this.location, addCalendarEvent.location) && Intrinsics.areEqual(this.description, addCalendarEvent.description);
        }

        public int hashCode() {
            return (((((((((this.title.hashCode() * 31) + Long.hashCode(this.beginMs)) * 31) + (this.endMs == null ? 0 : this.endMs.hashCode())) * 31) + Boolean.hashCode(this.allDay)) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.description != null ? this.description.hashCode() : 0);
        }

        public String toString() {
            return "AddCalendarEvent(title=" + this.title + ", beginMs=" + this.beginMs + ", endMs=" + this.endMs + ", allDay=" + this.allDay + ", location=" + this.location + ", description=" + this.description + ")";
        }

        public AddCalendarEvent(String title, long beginMs, Long endMs, boolean allDay, String location, String description) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.beginMs = beginMs;
            this.endMs = endMs;
            this.allDay = allDay;
            this.location = location;
            this.description = description;
        }

        public /* synthetic */ AddCalendarEvent(String str, long j, Long l, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, (i & 4) != 0 ? null : l, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
        }

        @Override // com.mibot.core.uistate.SystemAction
        public boolean getSilent() {
            return DefaultImpls.getSilent(this);
        }

        public final boolean getAllDay() {
            return this.allDay;
        }

        public final long getBeginMs() {
            return this.beginMs;
        }

        public final Long getEndMs() {
            return this.endMs;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getLocation() {
            return this.location;
        }
    }

    /* JADX INFO: compiled from: SystemAction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getSilent(SystemAction $this) {
            return ($this instanceof SetAlarm) || ($this instanceof SetTimer);
        }
    }
}
