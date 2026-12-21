package com.mibot.cap.phone.shell;

import androidx.webkit.Profile;
import com.mibot.core.cap.phone.AppAfterTask;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.VoiceRole;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AppsAfterTask.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003/01B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\u000eJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u001d\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0011J&\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0005R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/mibot/cap/phone/shell/AppsAfterTask;", "", "<init>", "()V", "keyOf", "", "packageName", "userId", "", "myUser", "normalize", "", "keys", "", "([Ljava/lang/String;I)Ljava/util/Set;", "decide", "", "Lcom/mibot/cap/phone/shell/AppsAfterTask$Fate;", "tasks", "Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "keep", AppAfterTask.CLOSE, "recheck", "fate", "playingNow", "", "(Lcom/mibot/cap/phone/shell/AppsAfterTask$Fate;Ljava/lang/Boolean;)Lcom/mibot/cap/phone/shell/AppsAfterTask$Fate;", "playingUids", "dumpsys", "closedEntry", "f", "diagnosticsLine", AppsAfterTask.KEY_KEPT, AppsAfterTask.KEY_CLOSED, AppsAfterTask.KEY_NOTE, "KEY_KEPT", "KEY_CLOSED", "KEY_NOTE", "NOTE_MOVE_UNSUPPORTED", "NOTE_PLAYBACK_UNKNOWN", "NOTE_STILL_IN_FRONT", "NOTE_LEFT_HIDDEN", "NOTE_SETTLE_UNKNOWN", "PLAYER_STATE_STARTED", "PLAYBACK_SECTION", "PLAYER", "Lkotlin/text/Regex;", "Why", "Task", "Fate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppsAfterTask {
    public static final String KEY_CLOSED = "closed";
    public static final String KEY_KEPT = "kept";
    public static final String KEY_NOTE = "note";
    public static final String NOTE_LEFT_HIDDEN = "left hidden on main";
    public static final String NOTE_MOVE_UNSUPPORTED = "move not supported";
    public static final String NOTE_PLAYBACK_UNKNOWN = "playback unknown";
    public static final String NOTE_SETTLE_UNKNOWN = "behind check unavailable";
    public static final String NOTE_STILL_IN_FRONT = "still visible on main, closed";
    private static final String PLAYBACK_SECTION = "PlaybackActivityMonitor";
    public static final int PLAYER_STATE_STARTED = 2;
    public static final AppsAfterTask INSTANCE = new AppsAfterTask();
    private static final Regex PLAYER = new Regex("u/pid:(-?\\d+)/-?\\d+\\s+state:(\\w+)");
    public static final int $stable = 8;

    private AppsAfterTask() {
    }

    /* JADX INFO: compiled from: AppsAfterTask.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/shell/AppsAfterTask$Why;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Marked", "Playing", "PlaybackUnknown", Profile.DEFAULT_PROFILE_NAME, "Own", "NotApp", "MoveUnsupported", "StillInFront", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Why {
        Marked("marked"),
        Playing("playing"),
        PlaybackUnknown("playback_unknown"),
        Default("default"),
        Own("mika"),
        NotApp("not_app"),
        MoveUnsupported("move_not_supported"),
        StillInFront("still_in_front");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Why(String wire) {
            this.wire = wire;
        }

        public final String getWire() {
            return this.wire;
        }

        public static EnumEntries<Why> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AppsAfterTask.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001e\u001a\u00020\bHÆ\u0003JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006%"}, d2 = {"Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "", "id", "", "keys", "", "", MainScreenWatch.KEY_STANDARD, "", "own", "playing", "muted", "<init>", "(ILjava/util/List;ZZLjava/lang/Boolean;Z)V", "getId", "()I", "getKeys", "()Ljava/util/List;", "getStandard", "()Z", "getOwn", "getPlaying", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMuted", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/util/List;ZZLjava/lang/Boolean;Z)Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task {
        public static final int $stable = 8;
        private final int id;
        private final List<String> keys;
        private final boolean muted;
        private final boolean own;
        private final Boolean playing;
        private final boolean standard;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Task copy$default(Task task, int i, List list, boolean z, boolean z2, Boolean bool, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = task.id;
            }
            if ((i2 & 2) != 0) {
                list = task.keys;
            }
            List list2 = list;
            if ((i2 & 4) != 0) {
                z = task.standard;
            }
            boolean z4 = z;
            if ((i2 & 8) != 0) {
                z2 = task.own;
            }
            boolean z5 = z2;
            if ((i2 & 16) != 0) {
                bool = task.playing;
            }
            Boolean bool2 = bool;
            if ((i2 & 32) != 0) {
                z3 = task.muted;
            }
            return task.copy(i, list2, z4, z5, bool2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final List<String> component2() {
            return this.keys;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getStandard() {
            return this.standard;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getOwn() {
            return this.own;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getPlaying() {
            return this.playing;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getMuted() {
            return this.muted;
        }

        public final Task copy(int id, List<String> keys, boolean standard, boolean own, Boolean playing, boolean muted) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            return new Task(id, keys, standard, own, playing, muted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return this.id == task.id && Intrinsics.areEqual(this.keys, task.keys) && this.standard == task.standard && this.own == task.own && Intrinsics.areEqual(this.playing, task.playing) && this.muted == task.muted;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + this.keys.hashCode()) * 31) + Boolean.hashCode(this.standard)) * 31) + Boolean.hashCode(this.own)) * 31) + (this.playing == null ? 0 : this.playing.hashCode())) * 31) + Boolean.hashCode(this.muted);
        }

        public String toString() {
            return "Task(id=" + this.id + ", keys=" + this.keys + ", standard=" + this.standard + ", own=" + this.own + ", playing=" + this.playing + ", muted=" + this.muted + ")";
        }

        public Task(int id, List<String> keys, boolean standard, boolean own, Boolean playing, boolean muted) {
            Intrinsics.checkNotNullParameter(keys, "keys");
            this.id = id;
            this.keys = keys;
            this.standard = standard;
            this.own = own;
            this.playing = playing;
            this.muted = muted;
        }

        public /* synthetic */ Task(int i, List list, boolean z, boolean z2, Boolean bool, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, list, z, z2, bool, (i2 & 32) != 0 ? false : z3);
        }

        public final int getId() {
            return this.id;
        }

        public final List<String> getKeys() {
            return this.keys;
        }

        public final boolean getMuted() {
            return this.muted;
        }

        public final boolean getOwn() {
            return this.own;
        }

        public final Boolean getPlaying() {
            return this.playing;
        }

        public final boolean getStandard() {
            return this.standard;
        }
    }

    /* JADX INFO: compiled from: AppsAfterTask.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/mibot/cap/phone/shell/AppsAfterTask$Fate;", "", MainScreenWatch.KEY_TASK, "Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "keep", "", "why", "Lcom/mibot/cap/phone/shell/AppsAfterTask$Why;", "<init>", "(Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;ZLcom/mibot/cap/phone/shell/AppsAfterTask$Why;)V", "getTask", "()Lcom/mibot/cap/phone/shell/AppsAfterTask$Task;", "getKeep", "()Z", "getWhy", "()Lcom/mibot/cap/phone/shell/AppsAfterTask$Why;", "key", "", "getKey", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Fate {
        public static final int $stable = 8;
        private final boolean keep;
        private final Task task;
        private final Why why;

        public static /* synthetic */ Fate copy$default(Fate fate, Task task, boolean z, Why why, int i, Object obj) {
            if ((i & 1) != 0) {
                task = fate.task;
            }
            if ((i & 2) != 0) {
                z = fate.keep;
            }
            if ((i & 4) != 0) {
                why = fate.why;
            }
            return fate.copy(task, z, why);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Task getTask() {
            return this.task;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getKeep() {
            return this.keep;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Why getWhy() {
            return this.why;
        }

        public final Fate copy(Task task, boolean keep, Why why) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(why, "why");
            return new Fate(task, keep, why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fate)) {
                return false;
            }
            Fate fate = (Fate) other;
            return Intrinsics.areEqual(this.task, fate.task) && this.keep == fate.keep && this.why == fate.why;
        }

        public int hashCode() {
            return (((this.task.hashCode() * 31) + Boolean.hashCode(this.keep)) * 31) + this.why.hashCode();
        }

        public String toString() {
            return "Fate(task=" + this.task + ", keep=" + this.keep + ", why=" + this.why + ")";
        }

        public Fate(Task task, boolean keep, Why why) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(why, "why");
            this.task = task;
            this.keep = keep;
            this.why = why;
        }

        public final boolean getKeep() {
            return this.keep;
        }

        public final Task getTask() {
            return this.task;
        }

        public final Why getWhy() {
            return this.why;
        }

        public final String getKey() {
            String str = (String) CollectionsKt.firstOrNull((List) this.task.getKeys());
            return str == null ? "" : str;
        }
    }

    public final String keyOf(String packageName, int userId, int myUser) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        AppAudioKey appAudioKey = AppAudioKey.INSTANCE;
        Integer numValueOf = Integer.valueOf(userId);
        int it = numValueOf.intValue();
        if (!(it != myUser && it >= 0)) {
            numValueOf = null;
        }
        return appAudioKey.of(packageName, numValueOf);
    }

    public final Set<String> normalize(String[] keys, int myUser) {
        int $i$f$mapNotNull;
        String[] strArr;
        Integer num;
        String[] strArr2 = keys;
        if (strArr2 == null) {
            strArr2 = new String[0];
        }
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        String[] strArr3 = strArr2;
        int length = strArr3.length;
        int i = 0;
        while (i < length) {
            Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(strArr3[i]);
            String strOf = null;
            if (pair != null) {
                String pkg = pair.component1();
                Integer user = pair.component2();
                AppAudioKey appAudioKey = AppAudioKey.INSTANCE;
                if (user != null) {
                    int it = user.intValue();
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    strArr = strArr3;
                    if (it != myUser) {
                        num = user;
                    }
                    strOf = appAudioKey.of(pkg, num);
                } else {
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    strArr = strArr3;
                }
                num = null;
                strOf = appAudioKey.of(pkg, num);
            } else {
                $i$f$mapNotNull = $i$f$mapNotNull2;
                strArr = strArr3;
            }
            if (strOf != null) {
                destination$iv$iv.add(strOf);
            }
            i++;
            strArr2 = strArr2;
            strArr3 = strArr;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public final List<Fate> decide(List<Task> tasks, Set<String> keep, Set<String> close) {
        boolean z;
        boolean z2;
        Fate fate;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(keep, "keep");
        Intrinsics.checkNotNullParameter(close, "close");
        List<Task> $this$map$iv = tasks;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Task t = (Task) item$iv$iv;
            if (t.getOwn()) {
                fate = new Fate(t, false, Why.Own);
            } else if (t.getStandard()) {
                Iterable $this$any$iv = t.getKeys();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (close.contains(it2)) {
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
                    fate = new Fate(t, false, Why.Marked);
                } else {
                    Iterable $this$any$iv2 = t.getKeys();
                    if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                        Iterator it3 = $this$any$iv2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object element$iv2 = it3.next();
                                String it4 = (String) element$iv2;
                                if (keep.contains(it4)) {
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
                        fate = new Fate(t, true, Why.Marked);
                    } else if (Intrinsics.areEqual((Object) t.getPlaying(), (Object) true)) {
                        fate = new Fate(t, false, Why.Playing);
                    } else if (t.getPlaying() == null && t.getMuted()) {
                        fate = new Fate(t, false, Why.PlaybackUnknown);
                    } else {
                        fate = new Fate(t, true, Why.Default);
                    }
                }
            } else {
                fate = new Fate(t, false, Why.NotApp);
            }
            destination$iv$iv.add(fate);
        }
        return (List) destination$iv$iv;
    }

    public final Fate recheck(Fate fate, Boolean playingNow) {
        Intrinsics.checkNotNullParameter(fate, "fate");
        return (fate.getKeep() && fate.getWhy() != Why.Marked && Intrinsics.areEqual((Object) playingNow, (Object) true)) ? Fate.copy$default(fate, null, false, Why.Playing, 1, null) : fate;
    }

    public final Set<Integer> playingUids(String dumpsys) {
        Intrinsics.checkNotNullParameter(dumpsys, "dumpsys");
        if (StringsKt.contains$default((CharSequence) dumpsys, (CharSequence) PLAYBACK_SECTION, false, 2, (Object) null)) {
            return SequencesKt.toSet(SequencesKt.filter(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.mapNotNull(SequencesKt.filter(StringsKt.lineSequence(dumpsys), new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AppsAfterTask.playingUids$lambda$7((String) obj));
                }
            }), new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppsAfterTask.playingUids$lambda$8((String) obj);
                }
            }), new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AppsAfterTask.playingUids$lambda$9((MatchResult) obj));
                }
            }), new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppsAfterTask.playingUids$lambda$10((MatchResult) obj);
                }
            }), new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AppsAfterTask.playingUids$lambda$11(((Integer) obj).intValue()));
                }
            }));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playingUids$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) "AudioPlaybackConfiguration", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MatchResult playingUids$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Regex.find$default(PLAYER, it, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playingUids$lambda$9(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getGroupValues().get(2), "started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer playingUids$lambda$10(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.toIntOrNull(it.getGroupValues().get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playingUids$lambda$11(int it) {
        return it >= 0;
    }

    public final String closedEntry(Fate f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.getKey() + ":" + f.getWhy().getWire();
    }

    public final String diagnosticsLine(int kept, List<String> closed, String note) {
        String str;
        String it;
        String string;
        Intrinsics.checkNotNullParameter(closed, "closed");
        if (kept == 0 && closed.isEmpty()) {
            return (note == null || (string = new StringBuilder().append("none (").append(note).append(")").toString()) == null) ? VoiceRole.NONE : string;
        }
        List<String> $this$map$iv = closed;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator it2 = $this$map$iv.iterator();
        while (true) {
            str = null;
            if (!it2.hasNext()) {
                break;
            }
            Object item$iv$iv = it2.next();
            destination$iv$iv.add(StringsKt.substringAfterLast$default((String) item$iv$iv, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null));
        }
        final Iterable $this$groupingBy$iv = (List) destination$iv$iv;
        Iterable $this$sortedBy$iv = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$diagnosticsLine$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                String it3 = element;
                return it3;
            }
        }).entrySet();
        String reasons = CollectionsKt.joinToString$default(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$diagnosticsLine$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it3 = (Map.Entry) t;
                String str2 = (String) it3.getKey();
                Map.Entry it4 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(str2, (String) it4.getKey());
            }
        }), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.cap.phone.shell.AppsAfterTask$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppsAfterTask.diagnosticsLine$lambda$16((Map.Entry) obj);
            }
        }, 30, null);
        String[] strArr = new String[2];
        String str2 = "kept " + kept;
        if (!(kept > 0)) {
            str2 = null;
        }
        strArr[0] = str2;
        String str3 = "";
        if (!closed.isEmpty()) {
            str = "closed " + closed.size() + (reasons.length() == 0 ? "" : " (" + reasons + ")");
        }
        strArr[1] = str;
        List parts = CollectionsKt.listOfNotNull((Object[]) strArr);
        String strJoinToString$default = CollectionsKt.joinToString$default(parts, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        if (note != null && (it = ReadableCore.clauseSeparatorKey + note) != null) {
            str3 = it;
        }
        return strJoinToString$default + str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence diagnosticsLine$lambda$16(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.replace$default((String) it.getKey(), '_', ' ', false, 4, (Object) null) + StringUtils.SPACE + it.getValue();
    }
}
