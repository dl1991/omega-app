package com.mibot.cap.phone.setup;

import androidx.core.app.NotificationCompat;
import com.mibot.core.shell.BuiltinShellFix;
import com.mibot.core.shell.BuiltinShellStatus;
import com.mibot.core.shell.PairingDiscovery;
import com.mibot.core.shell.PhoneSetupFlow;
import com.mibot.ui.PhoneSetupCopy;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00062\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice;", "", "EnterCode", "Working", "Done", "Problem", "Companion", "Lcom/mibot/cap/phone/setup/PairingNotice$Done;", "Lcom/mibot/cap/phone/setup/PairingNotice$EnterCode;", "Lcom/mibot/cap/phone/setup/PairingNotice$Problem;", "Lcom/mibot/cap/phone/setup/PairingNotice$Working;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PairingNotice {
    public static final long AUTO_READ_GRACE_MS = 5000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice$EnterCode;", "Lcom/mibot/cap/phone/setup/PairingNotice;", "port", "", "error", "", "quiet", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Z)V", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "()Ljava/lang/String;", "getQuiet", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/mibot/cap/phone/setup/PairingNotice$EnterCode;", "equals", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnterCode implements PairingNotice {
        public static final int $stable = 0;
        private final String error;
        private final Integer port;
        private final boolean quiet;

        public static /* synthetic */ EnterCode copy$default(EnterCode enterCode, Integer num, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                num = enterCode.port;
            }
            if ((i & 2) != 0) {
                str = enterCode.error;
            }
            if ((i & 4) != 0) {
                z = enterCode.quiet;
            }
            return enterCode.copy(num, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getQuiet() {
            return this.quiet;
        }

        public final EnterCode copy(Integer port, String error, boolean quiet) {
            return new EnterCode(port, error, quiet);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnterCode)) {
                return false;
            }
            EnterCode enterCode = (EnterCode) other;
            return Intrinsics.areEqual(this.port, enterCode.port) && Intrinsics.areEqual(this.error, enterCode.error) && this.quiet == enterCode.quiet;
        }

        public int hashCode() {
            return ((((this.port == null ? 0 : this.port.hashCode()) * 31) + (this.error != null ? this.error.hashCode() : 0)) * 31) + Boolean.hashCode(this.quiet);
        }

        public String toString() {
            return "EnterCode(port=" + this.port + ", error=" + this.error + ", quiet=" + this.quiet + ")";
        }

        public EnterCode(Integer port, String error, boolean quiet) {
            this.port = port;
            this.error = error;
            this.quiet = quiet;
        }

        public /* synthetic */ EnterCode(Integer num, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
        }

        public final String getError() {
            return this.error;
        }

        public final Integer getPort() {
            return this.port;
        }

        public final boolean getQuiet() {
            return this.quiet;
        }
    }

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice$Working;", "Lcom/mibot/cap/phone/setup/PairingNotice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Working implements PairingNotice {
        public static final int $stable = 0;
        public static final Working INSTANCE = new Working();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Working)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1840555898;
        }

        public String toString() {
            return "Working";
        }

        private Working() {
        }
    }

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice$Done;", "Lcom/mibot/cap/phone/setup/PairingNotice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Done implements PairingNotice {
        public static final int $stable = 0;
        public static final Done INSTANCE = new Done();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Done)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1661075021;
        }

        public String toString() {
            return "Done";
        }

        private Done() {
        }
    }

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice$Problem;", "Lcom/mibot/cap/phone/setup/PairingNotice;", ChatSearchUnits.TITLE, "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Problem implements PairingNotice {
        public static final int $stable = 0;
        private final String title;

        public static /* synthetic */ Problem copy$default(Problem problem, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = problem.title;
            }
            return problem.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Problem copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new Problem(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Problem) && Intrinsics.areEqual(this.title, ((Problem) other).title);
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return "Problem(title=" + this.title + ")";
        }

        public Problem(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: PairingNotifier.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0002\u0010\u001aJ4\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00170\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingNotice$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/cap/phone/setup/PairingNotice;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/shell/BuiltinShellStatus;", "discovery", "Lcom/mibot/core/shell/PairingDiscovery;", "AUTO_READ_GRACE_MS", "", "REALERT_MS", "", "getREALERT_MS", "()Ljava/util/List;", "MAX_REALERTS", "", "getMAX_REALERTS", "()I", "delayBefore", "notice", "autoRead", "", "realertAfter", "sent", "(Lcom/mibot/cap/phone/setup/PairingNotice;I)Ljava/lang/Long;", "follow", "Lkotlin/Pair;", "repairing", "submitted", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final long AUTO_READ_GRACE_MS = 5000;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final List<Long> REALERT_MS = CollectionsKt.listOf((Object[]) new Long[]{8000L, 20000L, 40000L});
        private static final int MAX_REALERTS = REALERT_MS.size();

        private Companion() {
        }

        public final PairingNotice of(BuiltinShellStatus status, PairingDiscovery discovery) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(discovery, "discovery");
            EnterCode enterCode = null;
            PairingDiscovery.Found found = discovery instanceof PairingDiscovery.Found ? (PairingDiscovery.Found) discovery : null;
            Integer port = found != null ? Integer.valueOf(found.getPort()) : null;
            if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
                return Done.INSTANCE;
            }
            if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
                return Working.INSTANCE;
            }
            if (status instanceof BuiltinShellStatus.Failed) {
                if (((BuiltinShellStatus.Failed) status).getReason().getDuringPairing()) {
                    return new EnterCode(port, PhoneSetupCopy.INSTANCE.notifyRetry(((BuiltinShellStatus.Failed) status).getReason()), false, 4, null);
                }
                if (((BuiltinShellStatus.Failed) status).getFix() == BuiltinShellFix.RePair && port != null) {
                    return new EnterCode(port, null, false, 6, null);
                }
                if (((BuiltinShellStatus.Failed) status).getFix() == BuiltinShellFix.RePair && Intrinsics.areEqual(discovery, PairingDiscovery.Searching.INSTANCE)) {
                    return new EnterCode(null, null, true, 2, null);
                }
                return new Problem(PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) status).getReason()).getTitle());
            }
            if (!Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (discovery instanceof PairingDiscovery.Found) {
                enterCode = new EnterCode(Integer.valueOf(((PairingDiscovery.Found) discovery).getPort()), null, false, 6, null);
            } else if (Intrinsics.areEqual(discovery, PairingDiscovery.Searching.INSTANCE)) {
                enterCode = new EnterCode(null, null, true, 2, null);
            } else if (!Intrinsics.areEqual(discovery, PairingDiscovery.Idle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return enterCode;
        }

        public final List<Long> getREALERT_MS() {
            return REALERT_MS;
        }

        public final int getMAX_REALERTS() {
            return MAX_REALERTS;
        }

        public final long delayBefore(PairingNotice notice, boolean autoRead) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            return ((notice instanceof EnterCode) && autoRead && !((EnterCode) notice).getQuiet()) ? 5000L : 0L;
        }

        public final Long realertAfter(PairingNotice notice, int sent) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (!(notice instanceof EnterCode) || ((EnterCode) notice).getQuiet()) {
                return null;
            }
            return (Long) CollectionsKt.getOrNull(REALERT_MS, sent);
        }

        public final Pair<PairingNotice, Boolean> follow(BuiltinShellStatus status, PairingDiscovery discovery, boolean repairing, boolean submitted) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(discovery, "discovery");
            boolean z = false;
            if (submitted) {
                return TuplesKt.to(Working.INSTANCE, false);
            }
            PairingNotice pairingNoticeOf = of(PhoneSetupFlow.INSTANCE.effectiveStatus(status, repairing), discovery);
            if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE) && !repairing) {
                z = true;
            }
            return TuplesKt.to(pairingNoticeOf, Boolean.valueOf(z));
        }
    }
}
