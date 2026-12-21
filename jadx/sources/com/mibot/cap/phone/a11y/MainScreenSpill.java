package com.mibot.cap.phone.a11y;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainScreenSpill.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\bÁ\u0002\u0018\u00002\u00020\u0001:\u0006./0123B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J^\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bJ\\\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u001e\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bJ$\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010*\u001a\u00020\bJT\u0010+\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill;", "", "<init>", "()V", "MAIN", "", "NEW", "isUserTap", "", "eventType", "decide", "", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Verdict;", "arrivals", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "since", "", "windowMs", "topBefore", "excluded", "", "", "userTaps", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Tap;", "homePackages", "handling", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Handling;", "systemPackage", "systemPicker", "optionsMatch", "picked", "chooserTask", "gone", "slackMs", "waitMs", "needsUser", "passwordField", "readable", "secureWindow", "authenticatorUi", "pkg", "authenticators", "hasLauncher", "verdict", "a", "homeReturns", "Arrival", "Tap", "Verdict", "PullBack", "InUse", "Handling", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainScreenSpill {
    public static final int $stable = 0;
    public static final MainScreenSpill INSTANCE = new MainScreenSpill();
    public static final int MAIN = 0;
    public static final int NEW = -1;

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$Verdict;", "", "arrival", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "getArrival", "()Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$InUse;", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$PullBack;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Verdict {
        Arrival getArrival();
    }

    private MainScreenSpill() {
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jg\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006,"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "", "taskId", "", "packageName", "", "userId", MainScreenWatch.KEY_AT, "", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_SAME_TASK, "", MainScreenWatch.KEY_STANDARD, MainScreenWatch.KEY_NOW, "topActivity", "<init>", "(ILjava/lang/String;IJIZZILjava/lang/String;)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getUserId", "getAt", "()J", "getFrom", "getSameTask", "()Z", "getStandard", "getNow", "getTopActivity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arrival {
        public static final int $stable = 0;
        private final long at;
        private final int from;
        private final int now;
        private final String packageName;
        private final boolean sameTask;
        private final boolean standard;
        private final int taskId;
        private final String topActivity;
        private final int userId;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSameTask() {
            return this.sameTask;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getStandard() {
            return this.standard;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getNow() {
            return this.now;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTopActivity() {
            return this.topActivity;
        }

        public final Arrival copy(int taskId, String packageName, int userId, long at, int from, boolean sameTask, boolean standard, int now, String topActivity) {
            return new Arrival(taskId, packageName, userId, at, from, sameTask, standard, now, topActivity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arrival)) {
                return false;
            }
            Arrival arrival = (Arrival) other;
            return this.taskId == arrival.taskId && Intrinsics.areEqual(this.packageName, arrival.packageName) && this.userId == arrival.userId && this.at == arrival.at && this.from == arrival.from && this.sameTask == arrival.sameTask && this.standard == arrival.standard && this.now == arrival.now && Intrinsics.areEqual(this.topActivity, arrival.topActivity);
        }

        public int hashCode() {
            return (((((((((((((((Integer.hashCode(this.taskId) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + Integer.hashCode(this.userId)) * 31) + Long.hashCode(this.at)) * 31) + Integer.hashCode(this.from)) * 31) + Boolean.hashCode(this.sameTask)) * 31) + Boolean.hashCode(this.standard)) * 31) + Integer.hashCode(this.now)) * 31) + (this.topActivity != null ? this.topActivity.hashCode() : 0);
        }

        public String toString() {
            return "Arrival(taskId=" + this.taskId + ", packageName=" + this.packageName + ", userId=" + this.userId + ", at=" + this.at + ", from=" + this.from + ", sameTask=" + this.sameTask + ", standard=" + this.standard + ", now=" + this.now + ", topActivity=" + this.topActivity + ")";
        }

        public Arrival(int taskId, String packageName, int userId, long at, int from, boolean sameTask, boolean standard, int now, String topActivity) {
            this.taskId = taskId;
            this.packageName = packageName;
            this.userId = userId;
            this.at = at;
            this.from = from;
            this.sameTask = sameTask;
            this.standard = standard;
            this.now = now;
            this.topActivity = topActivity;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Arrival(int i, String str, int i2, long j, int i3, boolean z, boolean z2, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            if ((i5 & 256) == 0) {
                str3 = str2;
            } else {
                str3 = null;
            }
            this(i, str, i2, j, i3, z, z2, i4, str3);
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final long getAt() {
            return this.at;
        }

        public final int getFrom() {
            return this.from;
        }

        public final boolean getSameTask() {
            return this.sameTask;
        }

        public final boolean getStandard() {
            return this.standard;
        }

        public final int getNow() {
            return this.now;
        }

        public final String getTopActivity() {
            return this.topActivity;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$Tap;", "", MainScreenWatch.KEY_AT, "", "packageName", "", "<init>", "(JLjava/lang/String;)V", "getAt", "()J", "getPackageName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tap {
        public static final int $stable = 0;
        private final long at;
        private final String packageName;

        public static /* synthetic */ Tap copy$default(Tap tap, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = tap.at;
            }
            if ((i & 2) != 0) {
                str = tap.packageName;
            }
            return tap.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final Tap copy(long at, String packageName) {
            return new Tap(at, packageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tap)) {
                return false;
            }
            Tap tap = (Tap) other;
            return this.at == tap.at && Intrinsics.areEqual(this.packageName, tap.packageName);
        }

        public int hashCode() {
            return (Long.hashCode(this.at) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode());
        }

        public String toString() {
            return "Tap(at=" + this.at + ", packageName=" + this.packageName + ")";
        }

        public Tap(long at, String packageName) {
            this.at = at;
            this.packageName = packageName;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$PullBack;", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Verdict;", "arrival", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "<init>", "(Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;)V", "getArrival", "()Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PullBack implements Verdict {
        public static final int $stable = 0;
        private final Arrival arrival;

        public static /* synthetic */ PullBack copy$default(PullBack pullBack, Arrival arrival, int i, Object obj) {
            if ((i & 1) != 0) {
                arrival = pullBack.arrival;
            }
            return pullBack.copy(arrival);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Arrival getArrival() {
            return this.arrival;
        }

        public final PullBack copy(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            return new PullBack(arrival);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PullBack) && Intrinsics.areEqual(this.arrival, ((PullBack) other).arrival);
        }

        public int hashCode() {
            return this.arrival.hashCode();
        }

        public String toString() {
            return "PullBack(arrival=" + this.arrival + ")";
        }

        public PullBack(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            this.arrival = arrival;
        }

        @Override // com.mibot.cap.phone.a11y.MainScreenSpill.Verdict
        public Arrival getArrival() {
            return this.arrival;
        }
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$InUse;", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Verdict;", "arrival", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "<init>", "(Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;)V", "getArrival", "()Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InUse implements Verdict {
        public static final int $stable = 0;
        private final Arrival arrival;

        public static /* synthetic */ InUse copy$default(InUse inUse, Arrival arrival, int i, Object obj) {
            if ((i & 1) != 0) {
                arrival = inUse.arrival;
            }
            return inUse.copy(arrival);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Arrival getArrival() {
            return this.arrival;
        }

        public final InUse copy(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            return new InUse(arrival);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InUse) && Intrinsics.areEqual(this.arrival, ((InUse) other).arrival);
        }

        public int hashCode() {
            return this.arrival.hashCode();
        }

        public String toString() {
            return "InUse(arrival=" + this.arrival + ")";
        }

        public InUse(Arrival arrival) {
            Intrinsics.checkNotNullParameter(arrival, "arrival");
            this.arrival = arrival;
        }

        @Override // com.mibot.cap.phone.a11y.MainScreenSpill.Verdict
        public Arrival getArrival() {
            return this.arrival;
        }
    }

    public final boolean isUserTap(int eventType) {
        switch (eventType) {
            case 1:
            case 2:
            case 1048576:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List decide$default(MainScreenSpill mainScreenSpill, List list, long j, long j2, int i, Set set, List list2, Set set2, int i2, Object obj) {
        Set setEmptySet;
        if ((i2 & 64) == 0) {
            setEmptySet = set2;
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        return mainScreenSpill.decide(list, j, j2, i, set, list2, setEmptySet);
    }

    public final List<Verdict> decide(List<Arrival> arrivals, long since, long windowMs, int topBefore, Set<String> excluded, List<Tap> userTaps, Set<String> homePackages) {
        Intrinsics.checkNotNullParameter(arrivals, "arrivals");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        Intrinsics.checkNotNullParameter(userTaps, "userTaps");
        Intrinsics.checkNotNullParameter(homePackages, "homePackages");
        List<Arrival> $this$sortedBy$iv = arrivals;
        List<Arrival> ordered = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.MainScreenSpill$decide$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MainScreenSpill.Arrival it = (MainScreenSpill.Arrival) t;
                MainScreenSpill.Arrival it2 = (MainScreenSpill.Arrival) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getAt()), Long.valueOf(it2.getAt()));
            }
        });
        List $this$filter$iv = ordered;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Arrival it = (Arrival) element$iv$iv;
            if (CollectionsKt.contains(homePackages, it.getPackageName())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Arrival it2 = (Arrival) item$iv$iv;
            destination$iv$iv2.add(Long.valueOf(it2.getAt()));
        }
        List homeReturns = (List) destination$iv$iv2;
        LinkedHashMap out = new LinkedHashMap();
        for (Arrival a : ordered) {
            Verdict v = verdict(a, since, windowMs, topBefore, excluded, userTaps, homeReturns);
            if (v != null) {
                out.remove(Integer.valueOf(a.getTaskId()));
                out.put(Integer.valueOf(a.getTaskId()), v);
            }
        }
        Collection collectionValues = out.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    /* JADX INFO: compiled from: MainScreenSpill.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenSpill$Handling;", "", "<init>", "(Ljava/lang/String;I)V", "Move", "LeaveForUser", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Handling {
        Move,
        LeaveForUser;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Handling> getEntries() {
            return $ENTRIES;
        }
    }

    public final Handling handling(boolean systemPackage, boolean systemPicker, boolean optionsMatch) {
        return (systemPackage && (systemPicker || optionsMatch)) ? Handling.LeaveForUser : Handling.Move;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Arrival picked$default(MainScreenSpill mainScreenSpill, List list, int i, long j, long j2, long j3, int i2, Set set, Set set2, int i3, Object obj) {
        Set setEmptySet;
        if ((i3 & 128) == 0) {
            setEmptySet = set2;
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        return mainScreenSpill.picked(list, i, j, j2, j3, i2, set, setEmptySet);
    }

    public final Arrival picked(List<Arrival> arrivals, int chooserTask, long gone, long slackMs, long waitMs, int topBefore, Set<String> excluded, Set<String> homePackages) {
        Intrinsics.checkNotNullParameter(arrivals, "arrivals");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        Intrinsics.checkNotNullParameter(homePackages, "homePackages");
        List<Arrival> $this$filter$iv = arrivals;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Arrival it = (Arrival) element$iv$iv;
            if (it.getTaskId() != chooserTask) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$filterIsInstance$iv = decide((List) destination$iv$iv, gone - slackMs, waitMs + slackMs, topBefore, excluded, CollectionsKt.emptyList(), homePackages);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterIsInstance$iv) {
            if (element$iv$iv2 instanceof PullBack) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        PullBack pullBack = (PullBack) CollectionsKt.lastOrNull((List) destination$iv$iv2);
        if (pullBack != null) {
            return pullBack.getArrival();
        }
        return null;
    }

    public final boolean needsUser(boolean passwordField, boolean readable, boolean secureWindow) {
        return passwordField || (!readable && secureWindow);
    }

    public final boolean authenticatorUi(String pkg, Set<String> authenticators, boolean hasLauncher) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(authenticators, "authenticators");
        return authenticators.contains(pkg) && !hasLauncher;
    }

    private final Verdict verdict(Arrival a, long since, long windowMs, int topBefore, Set<String> excluded, List<Tap> userTaps, List<Long> homeReturns) {
        String pkg;
        boolean z;
        boolean z2;
        Tap it;
        if (a.getAt() >= since && a.getAt() <= since + windowMs && (pkg = a.getPackageName()) != null && a.getStandard() && !excluded.contains(pkg)) {
            if ((a.getFrom() != -1 && a.getFrom() != 0) || a.getNow() != 0) {
                return null;
            }
            List<Long> $this$any$iv = homeReturns;
            boolean z3 = true;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        long it3 = ((Number) element$iv).longValue();
                        if (since <= it3 && it3 <= a.getAt()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            List<Tap> $this$any$iv2 = userTaps;
            if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                Iterator it4 = $this$any$iv2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object element$iv2 = it4.next();
                        long at = a.getAt();
                        long at2 = ((Tap) element$iv2).getAt();
                        if (since <= at2 && at2 <= at) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (z2) {
                return null;
            }
            List<Tap> $this$any$iv3 = userTaps;
            if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                Iterator it5 = $this$any$iv3.iterator();
                do {
                    if (!it5.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv3 = it5.next();
                    it = (Tap) element$iv3;
                } while (!(it.getAt() >= a.getAt() && Intrinsics.areEqual(it.getPackageName(), pkg)));
            } else {
                z3 = false;
            }
            if (z3) {
                return new InUse(a);
            }
            if (a.getTaskId() != topBefore) {
                return new PullBack(a);
            }
            if (a.getSameTask()) {
                return new InUse(a);
            }
            return null;
        }
        return null;
    }
}
