package com.mibot.core.uistate;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppCopies.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003)*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u001c\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\u001c\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\rJN\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0&0\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020'0\u00182\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mibot/core/uistate/AppCopies;", "", "<init>", "()V", "FLAG_GUEST", "", "FLAG_DISABLED", "FLAG_QUIET_MODE", "FLAG_EPHEMERAL", "FLAG_DEMO", "EXCLUDED_FLAGS", "EXCLUDED_NAMES", "", "", "NO_PROFILE_GROUP", "TYPE_MANAGED", "verdict", "Lcom/mibot/core/uistate/AppCopies$Verdict;", "u", "Lcom/mibot/core/uistate/AppCopies$User;", "current", "group", "groupOf", ShellService.KEY_COPY_USERS, "", "usable", ShellService.KEY_COPY_SUMMARY, "DUMP_USER", "Lkotlin/text/Regex;", "DUMP_PARENT", "DUMP_FLAGS", "parseDumpsys", "", "Lcom/mibot/core/uistate/AppCopies$Dumped;", "output", "copies", "Lcom/mibot/core/uistate/AppCopy;", "apps", "Lkotlin/Pair;", "Lcom/mibot/core/uistate/UserProfile;", "packages", "User", "Verdict", "Dumped", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCopies {
    private static final int EXCLUDED_FLAGS = 836;
    public static final int FLAG_DEMO = 512;
    public static final int FLAG_DISABLED = 64;
    public static final int FLAG_EPHEMERAL = 256;
    public static final int FLAG_GUEST = 4;
    public static final int FLAG_QUIET_MODE = 128;
    public static final int NO_PROFILE_GROUP = -10000;
    public static final String TYPE_MANAGED = "android.os.usertype.profile.MANAGED";
    public static final AppCopies INSTANCE = new AppCopies();
    private static final Set<String> EXCLUDED_NAMES = SetsKt.setOf((Object[]) new String[]{"GUEST", "DEMO", "EPHEMERAL", "DISABLED"});
    private static final Regex DUMP_USER = new Regex("UserInfo\\{(\\d+):");
    private static final Regex DUMP_PARENT = new Regex("parentId=(-?\\d+)");
    private static final Regex DUMP_FLAGS = new Regex("^\\s*Flags:\\s*-?\\d+\\s*\\(([^)]*)\\)");

    private AppCopies() {
    }

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u008c\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/mibot/core/uistate/AppCopies$User;", "", "id", "", "flags", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "profileGroupId", "running", "", "unlocked", "quiet", "mediaShared", "hidden", "flagNames", "", "parentId", "<init>", "(IILjava/lang/String;IZZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "getId", "()I", "getFlags", "getType", "()Ljava/lang/String;", "getProfileGroupId", "getRunning", "()Z", "getUnlocked", "getQuiet", "getMediaShared", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHidden", "getFlagNames", "()Ljava/util/List;", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IILjava/lang/String;IZZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)Lcom/mibot/core/uistate/AppCopies$User;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class User {
        private final List<String> flagNames;
        private final int flags;
        private final Boolean hidden;
        private final int id;
        private final Boolean mediaShared;
        private final Integer parentId;
        private final int profileGroupId;
        private final boolean quiet;
        private final boolean running;
        private final String type;
        private final boolean unlocked;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final List<String> component10() {
            return this.flagNames;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getParentId() {
            return this.parentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getProfileGroupId() {
            return this.profileGroupId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getRunning() {
            return this.running;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getUnlocked() {
            return this.unlocked;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getQuiet() {
            return this.quiet;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getMediaShared() {
            return this.mediaShared;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Boolean getHidden() {
            return this.hidden;
        }

        public final User copy(int id, int flags, String type, int profileGroupId, boolean running, boolean unlocked, boolean quiet, Boolean mediaShared, Boolean hidden, List<String> flagNames, Integer parentId) {
            return new User(id, flags, type, profileGroupId, running, unlocked, quiet, mediaShared, hidden, flagNames, parentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return this.id == user.id && this.flags == user.flags && Intrinsics.areEqual(this.type, user.type) && this.profileGroupId == user.profileGroupId && this.running == user.running && this.unlocked == user.unlocked && this.quiet == user.quiet && Intrinsics.areEqual(this.mediaShared, user.mediaShared) && Intrinsics.areEqual(this.hidden, user.hidden) && Intrinsics.areEqual(this.flagNames, user.flagNames) && Intrinsics.areEqual(this.parentId, user.parentId);
        }

        public int hashCode() {
            return (((((((((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.flags)) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + Integer.hashCode(this.profileGroupId)) * 31) + Boolean.hashCode(this.running)) * 31) + Boolean.hashCode(this.unlocked)) * 31) + Boolean.hashCode(this.quiet)) * 31) + (this.mediaShared == null ? 0 : this.mediaShared.hashCode())) * 31) + (this.hidden == null ? 0 : this.hidden.hashCode())) * 31) + (this.flagNames == null ? 0 : this.flagNames.hashCode())) * 31) + (this.parentId != null ? this.parentId.hashCode() : 0);
        }

        public String toString() {
            return "User(id=" + this.id + ", flags=" + this.flags + ", type=" + this.type + ", profileGroupId=" + this.profileGroupId + ", running=" + this.running + ", unlocked=" + this.unlocked + ", quiet=" + this.quiet + ", mediaShared=" + this.mediaShared + ", hidden=" + this.hidden + ", flagNames=" + this.flagNames + ", parentId=" + this.parentId + ")";
        }

        public User(int id, int flags, String type, int profileGroupId, boolean running, boolean unlocked, boolean quiet, Boolean mediaShared, Boolean hidden, List<String> list, Integer parentId) {
            this.id = id;
            this.flags = flags;
            this.type = type;
            this.profileGroupId = profileGroupId;
            this.running = running;
            this.unlocked = unlocked;
            this.quiet = quiet;
            this.mediaShared = mediaShared;
            this.hidden = hidden;
            this.flagNames = list;
            this.parentId = parentId;
        }

        public /* synthetic */ User(int i, int i2, String str, int i3, boolean z, boolean z2, boolean z3, Boolean bool, Boolean bool2, List list, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, str, i3, z, (i4 & 32) != 0 ? z : z2, (i4 & 64) != 0 ? false : z3, (i4 & 128) != 0 ? null : bool, (i4 & 256) != 0 ? null : bool2, (i4 & 512) != 0 ? null : list, (i4 & 1024) != 0 ? null : num);
        }

        public final int getId() {
            return this.id;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getType() {
            return this.type;
        }

        public final int getProfileGroupId() {
            return this.profileGroupId;
        }

        public final boolean getRunning() {
            return this.running;
        }

        public final boolean getUnlocked() {
            return this.unlocked;
        }

        public final boolean getQuiet() {
            return this.quiet;
        }

        public final Boolean getMediaShared() {
            return this.mediaShared;
        }

        public final Boolean getHidden() {
            return this.hidden;
        }

        public final List<String> getFlagNames() {
            return this.flagNames;
        }

        public final Integer getParentId() {
            return this.parentId;
        }
    }

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/uistate/AppCopies$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "Copy", "Self", "Private", "Flags", "Stopped", "Locked", "Quiet", "NotLinked", "NotCopy", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Verdict {
        Copy,
        Self,
        Private,
        Flags,
        Stopped,
        Locked,
        Quiet,
        NotLinked,
        NotCopy;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    public final Verdict verdict(User u, int current, int group) {
        boolean z;
        boolean z2;
        Integer parentId;
        Intrinsics.checkNotNullParameter(u, "u");
        String type = u.getType();
        if (type == null) {
            type = "";
        }
        Iterable flagNames = u.getFlagNames();
        if (flagNames == null) {
            flagNames = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = flagNames;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String upperCase = ((String) item$iv$iv).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            destination$iv$iv.add(upperCase);
        }
        List names = (List) destination$iv$iv;
        if (u.getId() == current) {
            return Verdict.Self;
        }
        if (!StringsKt.contains((CharSequence) type, (CharSequence) "private", true) && !Intrinsics.areEqual((Object) u.getHidden(), (Object) true)) {
            List $this$any$iv = names;
            boolean z3 = false;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) it2, (CharSequence) "HIDDEN", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it2, (CharSequence) "PRIVATE", false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                if (u.getFlagNames() != null) {
                    List $this$any$iv2 = names;
                    if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                        Iterator it3 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it3.next();
                            if (EXCLUDED_NAMES.contains((String) element$iv2)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = (u.getFlags() & EXCLUDED_FLAGS) != 0;
                }
                if (z2) {
                    return Verdict.Flags;
                }
                if (!u.getRunning()) {
                    return Verdict.Stopped;
                }
                if (!u.getUnlocked()) {
                    return Verdict.Locked;
                }
                if (u.getQuiet() || (u.getFlags() & 128) != 0 || names.contains("QUIET_MODE")) {
                    return Verdict.Quiet;
                }
                if ((u.getProfileGroupId() != group || group == -10000) && ((parentId = u.getParentId()) == null || parentId.intValue() != current)) {
                    return Verdict.NotLinked;
                }
                if (!StringsKt.contains((CharSequence) type, (CharSequence) "clone", true)) {
                    List $this$any$iv3 = names;
                    if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                        for (Object element$iv3 : $this$any$iv3) {
                            if (StringsKt.contains$default((CharSequence) element$iv3, (CharSequence) "CLONE", false, 2, (Object) null)) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    if (!z3 && !Intrinsics.areEqual((Object) u.getMediaShared(), (Object) true) && !Intrinsics.areEqual(type, TYPE_MANAGED)) {
                        return Verdict.NotCopy;
                    }
                }
                return Verdict.Copy;
            }
        }
        return Verdict.Private;
    }

    public final int groupOf(int current, List<User> users) {
        Object element$iv;
        User it;
        Intrinsics.checkNotNullParameter(users, "users");
        List<User> $this$firstOrNull$iv = users;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (User) element$iv;
        } while (!(it.getId() == current));
        User user = (User) element$iv;
        if (user != null) {
            Integer numValueOf = Integer.valueOf(user.getProfileGroupId());
            int it3 = numValueOf.intValue();
            Integer num = it3 != -10000 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return current;
    }

    public final List<Integer> usable(int current, List<User> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        int group = groupOf(current, users);
        List<User> $this$filter$iv = users;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            User it = (User) element$iv$iv;
            if (INSTANCE.verdict(it, current, group) == Verdict.Copy) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            User it2 = (User) item$iv$iv;
            destination$iv$iv2.add(Integer.valueOf(it2.getId()));
        }
        return (List) destination$iv$iv2;
    }

    public final String summary(final int current, List<User> users) {
        int i;
        Intrinsics.checkNotNullParameter(users, "users");
        final int group = groupOf(current, users);
        List<User> $this$filter$iv = users;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            User it2 = (User) element$iv$iv;
            if (it2.getId() != current) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List others = (List) destination$iv$iv;
        List $this$count$iv = others;
        if (!($this$count$iv instanceof Collection) || !$this$count$iv.isEmpty()) {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                User it3 = (User) element$iv;
                if ((INSTANCE.verdict(it3, current, group) == Verdict.Copy) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv;
        }
        int usable = i;
        if (others.isEmpty()) {
            return "no other users";
        }
        return others.size() + " other, " + usable + " usable: " + CollectionsKt.joinToString$default(others, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.uistate.AppCopies$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppCopies.summary$lambda$12(current, group, (AppCopies.User) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x004b  */
    public static final CharSequence summary$lambda$12(int $current, int $group, User u) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(u, "u");
        int id = u.getId();
        String hexString = Integer.toHexString(u.getFlags());
        List<String> flagNames = u.getFlagNames();
        String str3 = "";
        if (flagNames != null) {
            str = " (" + CollectionsKt.joinToString$default(flagNames, "|", null, null, 0, null, null, 62, null) + ")";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String type = u.getType();
        if (type == null) {
            type = "?";
        }
        int profileGroupId = u.getProfileGroupId();
        Integer parentId = u.getParentId();
        if (parentId != null) {
            int it = parentId.intValue();
            String str4 = " parent=" + it;
            if (str4 != null) {
                str3 = str4;
            }
        }
        if (u.getRunning()) {
            str2 = u.getUnlocked() ? " unlocked" : " locked";
        } else {
            str2 = " stopped";
        }
        String lowerCase = INSTANCE.verdict(u, $current, $group).name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return id + " flags=0x" + hexString + str + " type=" + type + " group=" + profileGroupId + str3 + str2 + " -> " + lowerCase;
    }

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/AppCopies$Dumped;", "", "flagNames", "", "", "parentId", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;)V", "getFlagNames", "()Ljava/util/List;", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Integer;)Lcom/mibot/core/uistate/AppCopies$Dumped;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dumped {
        private final List<String> flagNames;
        private final Integer parentId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Dumped copy$default(Dumped dumped, List list, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                list = dumped.flagNames;
            }
            if ((i & 2) != 0) {
                num = dumped.parentId;
            }
            return dumped.copy(list, num);
        }

        public final List<String> component1() {
            return this.flagNames;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getParentId() {
            return this.parentId;
        }

        public final Dumped copy(List<String> flagNames, Integer parentId) {
            return new Dumped(flagNames, parentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dumped)) {
                return false;
            }
            Dumped dumped = (Dumped) other;
            return Intrinsics.areEqual(this.flagNames, dumped.flagNames) && Intrinsics.areEqual(this.parentId, dumped.parentId);
        }

        public int hashCode() {
            return ((this.flagNames == null ? 0 : this.flagNames.hashCode()) * 31) + (this.parentId != null ? this.parentId.hashCode() : 0);
        }

        public String toString() {
            return "Dumped(flagNames=" + this.flagNames + ", parentId=" + this.parentId + ")";
        }

        public Dumped(List<String> list, Integer parentId) {
            this.flagNames = list;
            this.parentId = parentId;
        }

        public final List<String> getFlagNames() {
            return this.flagNames;
        }

        public final Integer getParentId() {
            return this.parentId;
        }
    }

    public final Map<Integer, Dumped> parseDumpsys(String output) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(output, "output");
        LinkedHashMap out = new LinkedHashMap();
        Integer id = null;
        for (String line : StringsKt.lineSequence(output)) {
            MatchResult user = Regex.find$default(DUMP_USER, line, 0, 2, null);
            if (user != null) {
                int u = Integer.parseInt(user.getGroupValues().get(1));
                id = Integer.valueOf(u);
                LinkedHashMap linkedHashMap = out;
                Integer numValueOf = Integer.valueOf(u);
                MatchResult matchResultFind$default = Regex.find$default(DUMP_PARENT, line, 0, 2, null);
                linkedHashMap.put(numValueOf, new Dumped(null, (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : Integer.valueOf(Integer.parseInt(str))));
            } else if (id != null) {
                int u2 = id.intValue();
                MatchResult flags = Regex.find$default(DUMP_FLAGS, line, 0, 2, null);
                if (flags != null) {
                    LinkedHashMap linkedHashMap2 = out;
                    Integer numValueOf2 = Integer.valueOf(u2);
                    Dumped dumped = (Dumped) MapsKt.getValue(out, Integer.valueOf(u2));
                    Iterable $this$map$iv = StringsKt.split$default((CharSequence) flags.getGroupValues().get(1), new char[]{'|'}, false, 0, 6, (Object) null);
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String p0 = (String) item$iv$iv;
                        destination$iv$iv.add(StringsKt.trim((CharSequence) p0).toString());
                    }
                    Iterable $this$filter$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String p1 = (String) element$iv$iv;
                        if (p1.length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    linkedHashMap2.put(numValueOf2, Dumped.copy$default(dumped, (List) destination$iv$iv2, null, 2, null));
                }
            }
        }
        return out;
    }

    public final List<AppCopy> copies(List<Pair<String, String>> apps, List<UserProfile> users, Map<Integer, ? extends Set<String>> packages) {
        Iterable users2 = users;
        Map<Integer, ? extends Set<String>> packages2 = packages;
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(users2, "users");
        Intrinsics.checkNotNullParameter(packages2, "packages");
        List<Pair<String, String>> $this$flatMap$iv = apps;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$flatMap$iv.iterator();
        while (it.hasNext()) {
            String pkg = (String) ((Pair) it.next()).component1();
            Iterable $this$filter$iv = users2;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Set<String> setEmptySet = packages2.get(Integer.valueOf(((UserProfile) element$iv$iv).getId()));
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (setEmptySet.contains(pkg)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv2;
            int $i$f$map = 0;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UserProfile it2 = (UserProfile) item$iv$iv;
                int $i$f$map2 = $i$f$map;
                int $i$f$map3 = it2.getId();
                destination$iv$iv3.add(new AppCopy(pkg, $i$f$map3, it2.getName()));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map2;
            }
            Iterable list$iv$iv = (List) destination$iv$iv3;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            users2 = users;
            packages2 = packages;
        }
        return (List) destination$iv$iv;
    }
}
