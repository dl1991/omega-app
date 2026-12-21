package com.openminis.app.sandbox.offload;

import androidx.autofill.HintConstants;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionsUpdateRules.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005&'()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J4\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00052\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010!0 J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules;", "", "<init>", "()V", "ICON_NAMES", "", "", "getICON_NAMES", "()Ljava/util/List;", "INVALID_ARGUMENTS", "INVALID_ICON", "SESSION_NOT_FOUND", "NOT_ALLOWED", "TITLE_AUTO_FAILED", "validate", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Failure;", "r", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Request;", "normalizedIcon", "raw", "normalizedTitle", "s", "normalizedGroup", "groupNameMatches", "", "stored", "wanted", "pickFolder", HintConstants.AUTOFILL_HINT_NAME, "among", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$FolderRef;", "lastActivity", "", "", "changedFields", "before", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;", "after", "Request", "Failure", "FolderRef", "Snapshot", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionsUpdateRules {
    public static final String INVALID_ARGUMENTS = "invalid_arguments";
    public static final String INVALID_ICON = "invalid_icon";
    public static final String NOT_ALLOWED = "not_allowed";
    public static final String SESSION_NOT_FOUND = "session_not_found";
    public static final String TITLE_AUTO_FAILED = "title_auto_failed";
    public static final SessionsUpdateRules INSTANCE = new SessionsUpdateRules();
    private static final List<String> ICON_NAMES = CollectionsKt.listOf((Object[]) new String[]{"code", "writing", "research", "analysis", "creative", "chat", "math", "translation", "health", "finance", "travel", "education", "design", "productivity", "support", "other"});
    public static final int $stable = 8;

    private SessionsUpdateRules() {
    }

    public final List<String> getICON_NAMES() {
        return ICON_NAMES;
    }

    /* JADX INFO: compiled from: SessionsUpdateRules.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Request;", "", ChatSearchUnits.TITLE, "", "titleAuto", "", "group", "icon", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAuto", "()Z", "getGroup", "getIcon", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Request {
        public static final int $stable = 0;
        private final String group;
        private final String icon;
        private final String title;
        private final boolean titleAuto;

        public Request() {
            this(null, false, null, null, 15, null);
        }

        public static /* synthetic */ Request copy$default(Request request, String str, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = request.title;
            }
            if ((i & 2) != 0) {
                z = request.titleAuto;
            }
            if ((i & 4) != 0) {
                str2 = request.group;
            }
            if ((i & 8) != 0) {
                str3 = request.icon;
            }
            return request.copy(str, z, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTitleAuto() {
            return this.titleAuto;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        public final Request copy(String title, boolean titleAuto, String group, String icon) {
            return new Request(title, titleAuto, group, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.title, request.title) && this.titleAuto == request.titleAuto && Intrinsics.areEqual(this.group, request.group) && Intrinsics.areEqual(this.icon, request.icon);
        }

        public int hashCode() {
            return ((((((this.title == null ? 0 : this.title.hashCode()) * 31) + Boolean.hashCode(this.titleAuto)) * 31) + (this.group == null ? 0 : this.group.hashCode())) * 31) + (this.icon != null ? this.icon.hashCode() : 0);
        }

        public String toString() {
            return "Request(title=" + this.title + ", titleAuto=" + this.titleAuto + ", group=" + this.group + ", icon=" + this.icon + ")";
        }

        public Request(String title, boolean titleAuto, String group, String icon) {
            this.title = title;
            this.titleAuto = titleAuto;
            this.group = group;
            this.icon = icon;
        }

        public /* synthetic */ Request(String str, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getTitleAuto() {
            return this.titleAuto;
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getIcon() {
            return this.icon;
        }
    }

    /* JADX INFO: compiled from: SessionsUpdateRules.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Failure;", "", "code", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure {
        public static final int $stable = 0;
        private final String code;
        private final String message;

        public static /* synthetic */ Failure copy$default(Failure failure, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failure.code;
            }
            if ((i & 2) != 0) {
                str2 = failure.message;
            }
            return failure.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failure copy(String code, String message) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Failure(code, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.code, failure.code) && Intrinsics.areEqual(this.message, failure.message);
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Failure(code=" + this.code + ", message=" + this.message + ")";
        }

        public Failure(String code, String message) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = code;
            this.message = message;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    public final Failure validate(Request r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r.getTitle() == null && !r.getTitleAuto() && r.getGroup() == null && r.getIcon() == null) {
            return new Failure(INVALID_ARGUMENTS, "update needs at least one of --title, --title-auto, --group, --icon.");
        }
        if (r.getTitle() != null && r.getTitleAuto()) {
            return new Failure(INVALID_ARGUMENTS, "--title and --title-auto cannot be used together.");
        }
        if (r.getTitle() != null) {
            if (normalizedTitle(r.getTitle()).length() == 0) {
                return new Failure(INVALID_ARGUMENTS, "--title cannot be empty. Use --title-auto to regenerate the title automatically.");
            }
        }
        if (r.getIcon() != null && normalizedIcon(r.getIcon()) == null) {
            return new Failure(INVALID_ICON, "Unknown icon '" + r.getIcon() + "'. Valid icons: " + CollectionsKt.joinToString$default(ICON_NAMES, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + ", or \"\" for the default icon.");
        }
        return null;
    }

    public final String normalizedIcon(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String v = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(v, "toLowerCase(...)");
        if ((v.length() == 0) || ICON_NAMES.contains(v)) {
            return v;
        }
        return null;
    }

    public final String normalizedTitle(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.trim((CharSequence) s).toString();
    }

    public final String normalizedGroup(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.trim((CharSequence) s).toString();
    }

    public final boolean groupNameMatches(String stored, String wanted) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        Intrinsics.checkNotNullParameter(wanted, "wanted");
        return Intrinsics.areEqual(normalizedGroup(stored), wanted);
    }

    /* JADX INFO: compiled from: SessionsUpdateRules.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$FolderRef;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getName", "getCreatedAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FolderRef {
        public static final int $stable = 0;
        private final long createdAt;
        private final String id;
        private final String name;

        public static /* synthetic */ FolderRef copy$default(FolderRef folderRef, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = folderRef.id;
            }
            if ((i & 2) != 0) {
                str2 = folderRef.name;
            }
            if ((i & 4) != 0) {
                j = folderRef.createdAt;
            }
            return folderRef.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final FolderRef copy(String id, String name, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new FolderRef(id, name, createdAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FolderRef)) {
                return false;
            }
            FolderRef folderRef = (FolderRef) other;
            return Intrinsics.areEqual(this.id, folderRef.id) && Intrinsics.areEqual(this.name, folderRef.name) && this.createdAt == folderRef.createdAt;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "FolderRef(id=" + this.id + ", name=" + this.name + ", createdAt=" + this.createdAt + ")";
        }

        public FolderRef(String id, String name, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
            this.createdAt = createdAt;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final String pickFolder(String name, List<FolderRef> among, final Map<String, Long> lastActivity) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(among, "among");
        Intrinsics.checkNotNullParameter(lastActivity, "lastActivity");
        List<FolderRef> $this$filter$iv = among;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            FolderRef it = (FolderRef) element$iv$iv;
            if (INSTANCE.groupNameMatches(it.getName(), name)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List matches = (List) destination$iv$iv;
        if (matches.size() <= 1) {
            FolderRef folderRef = (FolderRef) CollectionsKt.firstOrNull(matches);
            if (folderRef != null) {
                return folderRef.getId();
            }
            return null;
        }
        List list = matches;
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsUpdateRules$pickFolder$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SessionsUpdateRules.FolderRef it2 = (SessionsUpdateRules.FolderRef) t2;
                Boolean boolValueOf = Boolean.valueOf(lastActivity.get(it2.getId()) != null);
                SessionsUpdateRules.FolderRef it3 = (SessionsUpdateRules.FolderRef) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(lastActivity.get(it3.getId()) != null));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsUpdateRules$pickFolder$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SessionsUpdateRules.FolderRef it2 = (SessionsUpdateRules.FolderRef) t2;
                long j = (Long) lastActivity.get(it2.getId());
                if (j == null) {
                    j = Long.MIN_VALUE;
                }
                Long l = j;
                SessionsUpdateRules.FolderRef it3 = (SessionsUpdateRules.FolderRef) t;
                Long l2 = (Long) lastActivity.get(it3.getId());
                return ComparisonsKt.compareValues(l, l2 != null ? l2 : (Comparable) Long.MIN_VALUE);
            }
        };
        return ((FolderRef) CollectionsKt.first(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsUpdateRules$pickFolder$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SessionsUpdateRules.FolderRef it2 = (SessionsUpdateRules.FolderRef) t;
                Long lValueOf = Long.valueOf(it2.getCreatedAt());
                SessionsUpdateRules.FolderRef it3 = (SessionsUpdateRules.FolderRef) t2;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it3.getCreatedAt()));
            }
        }))).getId();
    }

    /* JADX INFO: compiled from: SessionsUpdateRules.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;", "", ChatSearchUnits.TITLE, "", "group", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getGroup", "getIcon", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 0;
        private final String group;
        private final String icon;
        private final String title;

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = snapshot.title;
            }
            if ((i & 2) != 0) {
                str2 = snapshot.group;
            }
            if ((i & 4) != 0) {
                str3 = snapshot.icon;
            }
            return snapshot.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        public final Snapshot copy(String title, String group, String icon) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new Snapshot(title, group, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.title, snapshot.title) && Intrinsics.areEqual(this.group, snapshot.group) && Intrinsics.areEqual(this.icon, snapshot.icon);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.group.hashCode()) * 31) + this.icon.hashCode();
        }

        public String toString() {
            return "Snapshot(title=" + this.title + ", group=" + this.group + ", icon=" + this.icon + ")";
        }

        public Snapshot(String title, String group, String icon) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.title = title;
            this.group = group;
            this.icon = icon;
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final List<String> changedFields(Snapshot before, Snapshot after) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        List $this$changedFields_u24lambda_u244 = CollectionsKt.createListBuilder();
        if (!Intrinsics.areEqual(before.getTitle(), after.getTitle())) {
            $this$changedFields_u24lambda_u244.add(ChatSearchUnits.TITLE);
        }
        if (!Intrinsics.areEqual(before.getGroup(), after.getGroup())) {
            $this$changedFields_u24lambda_u244.add("group");
        }
        if (!Intrinsics.areEqual(before.getIcon(), after.getIcon())) {
            $this$changedFields_u24lambda_u244.add("icon");
        }
        return CollectionsKt.build($this$changedFields_u24lambda_u244);
    }

    /* JADX INFO: compiled from: SessionsUpdateRules.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome;", "", "<init>", "()V", "Done", "Failed", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome$Done;", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome$Failed;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Outcome {
        public static final int $stable = 0;

        public /* synthetic */ Outcome(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SessionsUpdateRules.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome$Done;", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome;", "after", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;", "changed", "", "", "<init>", "(Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;Ljava/util/List;)V", "getAfter", "()Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;", "getChanged", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done extends Outcome {
            public static final int $stable = 8;
            private final Snapshot after;
            private final List<String> changed;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Done copy$default(Done done, Snapshot snapshot, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    snapshot = done.after;
                }
                if ((i & 2) != 0) {
                    list = done.changed;
                }
                return done.copy(snapshot, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Snapshot getAfter() {
                return this.after;
            }

            public final List<String> component2() {
                return this.changed;
            }

            public final Done copy(Snapshot after, List<String> changed) {
                Intrinsics.checkNotNullParameter(after, "after");
                Intrinsics.checkNotNullParameter(changed, "changed");
                return new Done(after, changed);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                Done done = (Done) other;
                return Intrinsics.areEqual(this.after, done.after) && Intrinsics.areEqual(this.changed, done.changed);
            }

            public int hashCode() {
                return (this.after.hashCode() * 31) + this.changed.hashCode();
            }

            public String toString() {
                return "Done(after=" + this.after + ", changed=" + this.changed + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Done(Snapshot after, List<String> changed) {
                super(null);
                Intrinsics.checkNotNullParameter(after, "after");
                Intrinsics.checkNotNullParameter(changed, "changed");
                this.after = after;
                this.changed = changed;
            }

            public final Snapshot getAfter() {
                return this.after;
            }

            public final List<String> getChanged() {
                return this.changed;
            }
        }

        private Outcome() {
        }

        /* JADX INFO: compiled from: SessionsUpdateRules.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome$Failed;", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome;", "code", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Outcome {
            public static final int $stable = 0;
            private final String code;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.code;
                }
                if ((i & 2) != 0) {
                    str2 = failed.message;
                }
                return failed.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String code, String message) {
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(code, message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                Failed failed = (Failed) other;
                return Intrinsics.areEqual(this.code, failed.code) && Intrinsics.areEqual(this.message, failed.message);
            }

            public int hashCode() {
                return (this.code.hashCode() * 31) + this.message.hashCode();
            }

            public String toString() {
                return "Failed(code=" + this.code + ", message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String code, String message) {
                super(null);
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(message, "message");
                this.code = code;
                this.message = message;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }
}
