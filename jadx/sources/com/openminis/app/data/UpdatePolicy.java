package com.openminis.app.data;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.BlobChunks;
import com.mibot.core.selfcheck.DeviceFacts;
import com.openminis.app.BuildConfig;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: UpdatePolicy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0007KLMNOPQB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ$\u0010\u0010\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u000eJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000e¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u000eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u000eJ1\u0010#\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0005¢\u0006\u0002\u0010(J$\u0010*\u001a\u0004\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00122\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012J\u0016\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u0002002\u0006\u0010\t\u001a\u00020\nJ\u001e\u00101\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u0002002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012J&\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u0002022\u0006\u0010\t\u001a\u00020\n2\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\fJ\u0016\u00107\u001a\u00020\f2\u0006\u0010\r\u001a\u0002022\u0006\u0010\u000f\u001a\u000202J.\u00108\u001a\u0004\u0018\u0001022\f\u00109\u001a\b\u0012\u0004\u0012\u0002020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\fJ>\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>2\u0006\u0010\t\u001a\u00020\n2\u0006\u00106\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u0015JA\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00152\b\u0010C\u001a\u0004\u0018\u00010\f2\u0006\u00106\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010\f2\b\u0010E\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nJ\u001d\u0010H\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010I\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010JR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy;", "", "<init>", "()V", "STABLE_INTERVAL_MS", "", "BETA_INTERVAL_MS", "RETRY_AFTER_FAILURE_MS", "intervalMs", "channel", "Lcom/openminis/app/data/UpdatePolicy$Channel;", "compareVersionNames", "", "a", "", "b", "split", "Lkotlin/Pair;", "", "v", "isBetaName", "", "isBetaTag", "tag", "isLegacyPreview", "APK_NAME", "Lkotlin/text/Regex;", "parseApkName", "Lcom/openminis/app/data/UpdatePolicy$ApkName;", HintConstants.AUTOFILL_HINT_NAME, "buildFromApkName", "(Ljava/lang/String;)Ljava/lang/Integer;", "versionFromApkName", "parseDigest", "digest", "archiveRefusal", "archivePackage", "archiveCode", "ourPackage", "installedCode", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;J)Ljava/lang/String;", "KNOWN_ABIS", "chooseApk", "Lcom/openminis/app/data/UpdatePolicy$Asset;", "assets", "supportedAbis", "eligible", "release", "Lcom/openminis/app/data/UpdatePolicy$Release;", "toCandidate", "Lcom/openminis/app/data/UpdatePolicy$Candidate;", "isNewer", "c", "localName", "localCode", "compareCandidates", "pickUpdate", "candidates", "autoDecision", "Lcom/openminis/app/data/UpdatePolicy$AutoDecision;", MainScreenWatch.KEY_NOW, "state", "Lcom/openminis/app/data/UpdatePolicy$ThrottleState;", "buildAllowsAuto", "userEnabled", "inFlight", "hasUpdateBadge", "availableCode", "skippedCode", "downloadedCode", "(ZZLjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;)Z", "hasHomeBadge", "displayVersion", "code", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "Channel", "ApkName", "Asset", "Release", "Candidate", "ThrottleState", "AutoDecision", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdatePolicy {
    public static final long BETA_INTERVAL_MS = 21600000;
    public static final long RETRY_AFTER_FAILURE_MS = 900000;
    public static final long STABLE_INTERVAL_MS = 86400000;
    public static final UpdatePolicy INSTANCE = new UpdatePolicy();
    private static final Regex APK_NAME = new Regex("^MinisApp-(.+)-build(\\d+)-([\\w-]+)\\.apk$");
    private static final List<String> KNOWN_ABIS = CollectionsKt.listOf((Object[]) new String[]{DeviceFacts.ARM64, "armeabi-v7a", "x86_64", "x86"});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Channel.values().length];
            try {
                iArr[Channel.STABLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Channel.BETA.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UpdatePolicy() {
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$Channel;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "STABLE", "BETA", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Channel {
        STABLE(BuildConfig.UPDATE_CHANNEL),
        BETA("beta");

        private final String id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Channel(String id) {
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: UpdatePolicy.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$Channel$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/data/UpdatePolicy$Channel;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Channel parse(String raw) {
                Channel channel;
                Iterator<Channel> it = Channel.getEntries().iterator();
                while (true) {
                    channel = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Channel next = it.next();
                    if (StringsKt.equals(next.getId(), raw != null ? StringsKt.trim((CharSequence) raw).toString() : null, true)) {
                        channel = next;
                        break;
                    }
                }
                Channel channel2 = channel;
                return channel2 == null ? Channel.STABLE : channel2;
            }
        }

        public static EnumEntries<Channel> getEntries() {
            return $ENTRIES;
        }
    }

    public final long intervalMs(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel == Channel.BETA ? 21600000L : 86400000L;
    }

    public final int compareVersionNames(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Pair<List<Integer>, String> pairSplit = split(a);
        List<Integer> listComponent1 = pairSplit.component1();
        String ap = pairSplit.component2();
        Pair<List<Integer>, String> pairSplit2 = split(b);
        List<Integer> listComponent2 = pairSplit2.component1();
        String bp = pairSplit2.component2();
        int i = 0;
        int iMax = Math.max(listComponent1.size(), listComponent2.size());
        while (true) {
            if (i < iMax) {
                Integer num = (Integer) CollectionsKt.getOrNull(listComponent1, i);
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) CollectionsKt.getOrNull(listComponent2, i);
                int c = Intrinsics.compare(iIntValue, num2 != null ? num2.intValue() : 0);
                if (c != 0) {
                    return c;
                }
                i++;
            } else {
                if (ap == null && bp == null) {
                    return 0;
                }
                int i2 = 1;
                if (ap == null) {
                    return 1;
                }
                int i3 = -1;
                if (bp == null) {
                    return -1;
                }
                List ax = StringsKt.split$default((CharSequence) ap, new char[]{'.'}, false, 0, 6, (Object) null);
                List bx = StringsKt.split$default((CharSequence) bp, new char[]{'.'}, false, 0, 6, (Object) null);
                int i4 = 0;
                int iMax2 = Math.max(ax.size(), bx.size());
                while (i4 < iMax2) {
                    String x = (String) CollectionsKt.getOrNull(ax, i4);
                    if (x == null) {
                        return i3;
                    }
                    String y = (String) CollectionsKt.getOrNull(bx, i4);
                    if (y == null) {
                        return i2;
                    }
                    Integer xi = StringsKt.toIntOrNull(x);
                    Integer yi = StringsKt.toIntOrNull(y);
                    int c2 = (xi == null || yi == null) ? x.compareTo(y) : Intrinsics.compare(xi.intValue(), yi.intValue());
                    if (c2 != 0) {
                        return c2;
                    }
                    i4++;
                    i2 = 1;
                    i3 = -1;
                }
                return 0;
            }
        }
    }

    private final Pair<List<Integer>, String> split(String v) {
        String core;
        String t = StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) v).toString(), (CharSequence) "v"), (CharSequence) ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        int dash = StringsKt.indexOf$default((CharSequence) t, Soundex.SILENT_MARKER, 0, false, 6, (Object) null);
        if (dash >= 0) {
            core = t.substring(0, dash);
            Intrinsics.checkNotNullExpressionValue(core, "substring(...)");
        } else {
            core = t;
        }
        String str = null;
        if (dash >= 0) {
            String strSubstring = t.substring(dash + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str2 = strSubstring;
            if (!(str2.length() == 0)) {
                str = str2;
            }
            str = str;
        }
        String pre = str;
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) core, new char[]{'.'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(it);
            destination$iv$iv.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        }
        return TuplesKt.to((List) destination$iv$iv, pre);
    }

    public final boolean isBetaName(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return StringsKt.contains((CharSequence) v, (CharSequence) "-beta", true);
    }

    public final boolean isBetaTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return StringsKt.startsWith(StringsKt.trim((CharSequence) tag).toString(), "0-beta", true);
    }

    public final boolean isLegacyPreview(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return StringsKt.endsWith(StringsKt.trim((CharSequence) tag).toString(), "-preview", true);
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$ApkName;", "", "version", "", "build", "", "abi", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getBuild", "()I", "getAbi", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ApkName {
        public static final int $stable = 0;
        private final String abi;
        private final int build;
        private final String version;

        public static /* synthetic */ ApkName copy$default(ApkName apkName, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = apkName.version;
            }
            if ((i2 & 2) != 0) {
                i = apkName.build;
            }
            if ((i2 & 4) != 0) {
                str2 = apkName.abi;
            }
            return apkName.copy(str, i, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBuild() {
            return this.build;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAbi() {
            return this.abi;
        }

        public final ApkName copy(String version, int build, String abi) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(abi, "abi");
            return new ApkName(version, build, abi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApkName)) {
                return false;
            }
            ApkName apkName = (ApkName) other;
            return Intrinsics.areEqual(this.version, apkName.version) && this.build == apkName.build && Intrinsics.areEqual(this.abi, apkName.abi);
        }

        public int hashCode() {
            return (((this.version.hashCode() * 31) + Integer.hashCode(this.build)) * 31) + this.abi.hashCode();
        }

        public String toString() {
            return "ApkName(version=" + this.version + ", build=" + this.build + ", abi=" + this.abi + ")";
        }

        public ApkName(String version, int build, String abi) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(abi, "abi");
            this.version = version;
            this.build = build;
            this.abi = abi;
        }

        public final String getAbi() {
            return this.abi;
        }

        public final int getBuild() {
            return this.build;
        }

        public final String getVersion() {
            return this.version;
        }
    }

    public final ApkName parseApkName(String name) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(name, "name");
        MatchResult m = APK_NAME.matchEntire(StringsKt.trim((CharSequence) name).toString());
        if (m == null || (intOrNull = StringsKt.toIntOrNull(m.getGroupValues().get(2))) == null) {
            return null;
        }
        int build = intOrNull.intValue();
        String str = m.getGroupValues().get(1);
        String it = str;
        if (StringsKt.isBlank(it)) {
            str = null;
        }
        String ver = str;
        if (ver == null) {
            return null;
        }
        return new ApkName(ver, build, m.getGroupValues().get(3));
    }

    public final Integer buildFromApkName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ApkName apkName = parseApkName(name);
        if (apkName != null) {
            return Integer.valueOf(apkName.getBuild());
        }
        return null;
    }

    public final String versionFromApkName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ApkName apkName = parseApkName(name);
        if (apkName != null) {
            return apkName.getVersion();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    public final String parseDigest(String digest) {
        String d;
        boolean z;
        boolean z2;
        char c;
        if (digest == null || (d = StringsKt.trim((CharSequence) digest).toString()) == null) {
            return null;
        }
        if (!StringsKt.startsWith(d, "sha256:", true)) {
            return null;
        }
        String strSubstring = d.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String hex = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hex, "toLowerCase(...)");
        if (hex.length() == 64) {
            String $this$all$iv = hex;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z2 = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i);
                if ('0' <= element$iv && element$iv < ':') {
                    c = 1;
                } else {
                    if ('a' <= element$iv && element$iv < 'g') {
                        c = 1;
                    } else {
                        c = 0;
                    }
                }
                if (c == 0) {
                    z2 = false;
                    break;
                }
                i++;
            }
            z = z2;
        }
        if (z) {
            return hex;
        }
        return null;
    }

    public final String archiveRefusal(String archivePackage, Long archiveCode, String ourPackage, long installedCode) {
        Intrinsics.checkNotNullParameter(ourPackage, "ourPackage");
        if (archivePackage == null || archiveCode == null) {
            return BlobChunks.UNREADABLE;
        }
        if (!Intrinsics.areEqual(archivePackage, ourPackage)) {
            return MainScreenWatch.KEY_PACKAGE;
        }
        if (archiveCode.longValue() <= installedCode) {
            return "not-newer";
        }
        return null;
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$Asset;", "", HintConstants.AUTOFILL_HINT_NAME, "", ImagesContract.URL, "size", "", "sha256", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getUrl", "getSize", "()J", "getSha256", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Asset {
        public static final int $stable = 0;
        private final String name;
        private final String sha256;
        private final long size;
        private final String url;

        public static /* synthetic */ Asset copy$default(Asset asset, String str, String str2, long j, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = asset.name;
            }
            if ((i & 2) != 0) {
                str2 = asset.url;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                j = asset.size;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str3 = asset.sha256;
            }
            return asset.copy(str, str4, j2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        public final Asset copy(String name, String url, long size, String sha256) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(url, "url");
            return new Asset(name, url, size, sha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Asset)) {
                return false;
            }
            Asset asset = (Asset) other;
            return Intrinsics.areEqual(this.name, asset.name) && Intrinsics.areEqual(this.url, asset.url) && this.size == asset.size && Intrinsics.areEqual(this.sha256, asset.sha256);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + (this.sha256 == null ? 0 : this.sha256.hashCode());
        }

        public String toString() {
            return "Asset(name=" + this.name + ", url=" + this.url + ", size=" + this.size + ", sha256=" + this.sha256 + ")";
        }

        public Asset(String name, String url, long size, String sha256) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(url, "url");
            this.name = name;
            this.url = url;
            this.size = size;
            this.sha256 = sha256;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final long getSize() {
            return this.size;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006&"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$Release;", "", "tag", "", HintConstants.AUTOFILL_HINT_NAME, "prerelease", "", "draft", ChatSearchUnits.BODY, "assets", "", "Lcom/openminis/app/data/UpdatePolicy$Asset;", "htmlUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getName", "getPrerelease", "()Z", "getDraft", "getBody", "getAssets", "()Ljava/util/List;", "getHtmlUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Release {
        public static final int $stable = 8;
        private final List<Asset> assets;
        private final String body;
        private final boolean draft;
        private final String htmlUrl;
        private final String name;
        private final boolean prerelease;
        private final String tag;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Release copy$default(Release release, String str, String str2, boolean z, boolean z2, String str3, List list, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = release.tag;
            }
            if ((i & 2) != 0) {
                str2 = release.name;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                z = release.prerelease;
            }
            boolean z3 = z;
            if ((i & 8) != 0) {
                z2 = release.draft;
            }
            boolean z4 = z2;
            if ((i & 16) != 0) {
                str3 = release.body;
            }
            String str6 = str3;
            if ((i & 32) != 0) {
                list = release.assets;
            }
            List list2 = list;
            if ((i & 64) != 0) {
                str4 = release.htmlUrl;
            }
            return release.copy(str, str5, z3, z4, str6, list2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPrerelease() {
            return this.prerelease;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDraft() {
            return this.draft;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<Asset> component6() {
            return this.assets;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getHtmlUrl() {
            return this.htmlUrl;
        }

        public final Release copy(String tag, String name, boolean prerelease, boolean draft, String body, List<Asset> assets, String htmlUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(assets, "assets");
            Intrinsics.checkNotNullParameter(htmlUrl, "htmlUrl");
            return new Release(tag, name, prerelease, draft, body, assets, htmlUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Release)) {
                return false;
            }
            Release release = (Release) other;
            return Intrinsics.areEqual(this.tag, release.tag) && Intrinsics.areEqual(this.name, release.name) && this.prerelease == release.prerelease && this.draft == release.draft && Intrinsics.areEqual(this.body, release.body) && Intrinsics.areEqual(this.assets, release.assets) && Intrinsics.areEqual(this.htmlUrl, release.htmlUrl);
        }

        public int hashCode() {
            return (((((((((((this.tag.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.prerelease)) * 31) + Boolean.hashCode(this.draft)) * 31) + this.body.hashCode()) * 31) + this.assets.hashCode()) * 31) + this.htmlUrl.hashCode();
        }

        public String toString() {
            return "Release(tag=" + this.tag + ", name=" + this.name + ", prerelease=" + this.prerelease + ", draft=" + this.draft + ", body=" + this.body + ", assets=" + this.assets + ", htmlUrl=" + this.htmlUrl + ")";
        }

        public Release(String tag, String name, boolean prerelease, boolean draft, String body, List<Asset> assets, String htmlUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(assets, "assets");
            Intrinsics.checkNotNullParameter(htmlUrl, "htmlUrl");
            this.tag = tag;
            this.name = name;
            this.prerelease = prerelease;
            this.draft = draft;
            this.body = body;
            this.assets = assets;
            this.htmlUrl = htmlUrl;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Release(String str, String str2, boolean z, boolean z2, String str3, List list, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str5;
            if ((i & 64) == 0) {
                str5 = str4;
            } else {
                str5 = "";
            }
            this(str, str2, z, z2, str3, list, str5);
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getPrerelease() {
            return this.prerelease;
        }

        public final boolean getDraft() {
            return this.draft;
        }

        public final String getBody() {
            return this.body;
        }

        public final List<Asset> getAssets() {
            return this.assets;
        }

        public final String getHtmlUrl() {
            return this.htmlUrl;
        }
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J`\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006+"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$Candidate;", "", "tag", "", "prerelease", "", "versionName", "versionCode", "", "apk", "Lcom/openminis/app/data/UpdatePolicy$Asset;", "changelog", "releaseName", "htmlUrl", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Lcom/openminis/app/data/UpdatePolicy$Asset;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getPrerelease", "()Z", "getVersionName", "getVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getApk", "()Lcom/openminis/app/data/UpdatePolicy$Asset;", "getChangelog", "getReleaseName", "getHtmlUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Lcom/openminis/app/data/UpdatePolicy$Asset;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/data/UpdatePolicy$Candidate;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Candidate {
        public static final int $stable = 0;
        private final Asset apk;
        private final String changelog;
        private final String htmlUrl;
        private final boolean prerelease;
        private final String releaseName;
        private final String tag;
        private final Integer versionCode;
        private final String versionName;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPrerelease() {
            return this.prerelease;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getVersionCode() {
            return this.versionCode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Asset getApk() {
            return this.apk;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getChangelog() {
            return this.changelog;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getReleaseName() {
            return this.releaseName;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getHtmlUrl() {
            return this.htmlUrl;
        }

        public final Candidate copy(String tag, boolean prerelease, String versionName, Integer versionCode, Asset apk, String changelog, String releaseName, String htmlUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apk, "apk");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            Intrinsics.checkNotNullParameter(releaseName, "releaseName");
            Intrinsics.checkNotNullParameter(htmlUrl, "htmlUrl");
            return new Candidate(tag, prerelease, versionName, versionCode, apk, changelog, releaseName, htmlUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.tag, candidate.tag) && this.prerelease == candidate.prerelease && Intrinsics.areEqual(this.versionName, candidate.versionName) && Intrinsics.areEqual(this.versionCode, candidate.versionCode) && Intrinsics.areEqual(this.apk, candidate.apk) && Intrinsics.areEqual(this.changelog, candidate.changelog) && Intrinsics.areEqual(this.releaseName, candidate.releaseName) && Intrinsics.areEqual(this.htmlUrl, candidate.htmlUrl);
        }

        public int hashCode() {
            return (((((((((((((this.tag.hashCode() * 31) + Boolean.hashCode(this.prerelease)) * 31) + this.versionName.hashCode()) * 31) + (this.versionCode == null ? 0 : this.versionCode.hashCode())) * 31) + this.apk.hashCode()) * 31) + this.changelog.hashCode()) * 31) + this.releaseName.hashCode()) * 31) + this.htmlUrl.hashCode();
        }

        public String toString() {
            return "Candidate(tag=" + this.tag + ", prerelease=" + this.prerelease + ", versionName=" + this.versionName + ", versionCode=" + this.versionCode + ", apk=" + this.apk + ", changelog=" + this.changelog + ", releaseName=" + this.releaseName + ", htmlUrl=" + this.htmlUrl + ")";
        }

        public Candidate(String tag, boolean prerelease, String versionName, Integer versionCode, Asset apk, String changelog, String releaseName, String htmlUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apk, "apk");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            Intrinsics.checkNotNullParameter(releaseName, "releaseName");
            Intrinsics.checkNotNullParameter(htmlUrl, "htmlUrl");
            this.tag = tag;
            this.prerelease = prerelease;
            this.versionName = versionName;
            this.versionCode = versionCode;
            this.apk = apk;
            this.changelog = changelog;
            this.releaseName = releaseName;
            this.htmlUrl = htmlUrl;
        }

        public final String getTag() {
            return this.tag;
        }

        public final boolean getPrerelease() {
            return this.prerelease;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final Integer getVersionCode() {
            return this.versionCode;
        }

        public final Asset getApk() {
            return this.apk;
        }

        public final String getChangelog() {
            return this.changelog;
        }

        public final String getReleaseName() {
            return this.releaseName;
        }

        public final String getHtmlUrl() {
            return this.htmlUrl;
        }
    }

    public final Asset chooseApk(List<Asset> assets, List<String> supportedAbis) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(supportedAbis, "supportedAbis");
        List<Asset> $this$filter$iv = assets;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Asset it = (Asset) element$iv$iv;
            if (StringsKt.endsWith(it.getName(), ".apk", true)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable apks = (List) destination$iv$iv;
        for (String abi : supportedAbis) {
            Iterable $this$filter$iv2 = apks;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                Asset it2 = (Asset) element$iv$iv2;
                if (StringsKt.equals(chooseApk$abiOf(it2), abi, true)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable $this$maxByOrNull$iv = (List) destination$iv$iv2;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (iterator$iv.hasNext()) {
                Object maxElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    Asset it3 = (Asset) maxElem$iv;
                    int maxValue$iv = INSTANCE.parseApkName(it3.getName()) != null ? 1 : 0;
                    do {
                        Object e$iv = iterator$iv.next();
                        Asset it4 = (Asset) e$iv;
                        int v$iv = INSTANCE.parseApkName(it4.getName()) != null ? 1 : 0;
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                    obj2 = maxElem$iv;
                } else {
                    obj2 = maxElem$iv;
                }
            } else {
                obj2 = null;
            }
            Asset it5 = (Asset) obj2;
            if (it5 != null) {
                return it5;
            }
        }
        Iterable $this$firstOrNull$iv = apks;
        for (Object element$iv : $this$firstOrNull$iv) {
            Asset it6 = (Asset) element$iv;
            if (chooseApk$abiOf(it6) == null) {
                obj = element$iv;
                return (Asset) obj;
            }
        }
        obj = null;
        return (Asset) obj;
    }

    private static final String chooseApk$abiOf(Asset a) {
        Object element$iv;
        String abi;
        ApkName apkName = INSTANCE.parseApkName(a.getName());
        if (apkName == null || (abi = apkName.getAbi()) == null) {
            Iterable $this$firstOrNull$iv = KNOWN_ABIS;
            Iterator it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                String it2 = (String) element$iv;
                if (StringsKt.contains((CharSequence) a.getName(), (CharSequence) ("-" + it2), true)) {
                    return (String) element$iv;
                }
            }
            element$iv = null;
            return (String) element$iv;
        }
        return abi;
    }

    public final boolean eligible(Release release, Channel channel) {
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (release.getDraft() || isLegacyPreview(release.getTag())) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[channel.ordinal()]) {
            case 1:
                return (release.getPrerelease() || isBetaTag(release.getTag()) || isBetaName(release.getTag())) ? false : true;
            case 2:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Candidate toCandidate(Release release, List<String> supportedAbis) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(supportedAbis, "supportedAbis");
        Asset apk = chooseApk(release.getAssets(), supportedAbis);
        if (apk == null) {
            return null;
        }
        ApkName parsed = parseApkName(apk.getName());
        String tag = release.getTag();
        boolean prerelease = release.getPrerelease();
        if (parsed == null || (strRemovePrefix = parsed.getVersion()) == null) {
            strRemovePrefix = StringsKt.removePrefix(StringsKt.trim((CharSequence) release.getTag()).toString(), (CharSequence) "v");
        }
        String str = strRemovePrefix;
        Integer numValueOf = parsed != null ? Integer.valueOf(parsed.getBuild()) : null;
        String body = release.getBody();
        String name = release.getName();
        if (StringsKt.isBlank(name)) {
            name = release.getTag();
        }
        return new Candidate(tag, prerelease, str, numValueOf, apk, body, name, release.getHtmlUrl());
    }

    public final boolean isNewer(Candidate c, Channel channel, String localName, int localCode) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(localName, "localName");
        if (c.getVersionCode() != null) {
            return c.getVersionCode().intValue() > localCode;
        }
        return channel == Channel.STABLE && compareVersionNames(c.getVersionName(), localName) > 0;
    }

    public final int compareCandidates(Candidate a, Candidate b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return (a.getVersionCode() == null || b.getVersionCode() == null) ? compareVersionNames(a.getVersionName(), b.getVersionName()) : Intrinsics.compare(a.getVersionCode().intValue(), b.getVersionCode().intValue());
    }

    /* JADX INFO: renamed from: com.openminis.app.data.UpdatePolicy$pickUpdate$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Candidate, Candidate, Integer> {
        AnonymousClass2(Object obj) {
            super(2, obj, UpdatePolicy.class, "compareCandidates", "compareCandidates(Lcom/openminis/app/data/UpdatePolicy$Candidate;Lcom/openminis/app/data/UpdatePolicy$Candidate;)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Integer invoke(Candidate p0, Candidate p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return Integer.valueOf(((UpdatePolicy) this.receiver).compareCandidates(p0, p1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pickUpdate$lambda$13(Function2 $tmp0, Object p0, Object p1) {
        return ((Number) $tmp0.invoke(p0, p1)).intValue();
    }

    public final Candidate pickUpdate(List<Candidate> candidates, Channel channel, String localName, int localCode) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(localName, "localName");
        List<Candidate> $this$filter$iv = candidates;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Candidate it = (Candidate) element$iv$iv;
            if (INSTANCE.isNewer(it, channel, localName, localCode)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        return (Candidate) CollectionsKt.maxWithOrNull((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.data.UpdatePolicy$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return UpdatePolicy.pickUpdate$lambda$13(anonymousClass2, obj, obj2);
            }
        });
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$ThrottleState;", "", "lastSuccessAt", "", "lastAttemptAt", "cacheChannel", "Lcom/openminis/app/data/UpdatePolicy$Channel;", "cacheVersionCode", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/data/UpdatePolicy$Channel;Ljava/lang/Integer;)V", "getLastSuccessAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastAttemptAt", "getCacheChannel", "()Lcom/openminis/app/data/UpdatePolicy$Channel;", "getCacheVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/data/UpdatePolicy$Channel;Ljava/lang/Integer;)Lcom/openminis/app/data/UpdatePolicy$ThrottleState;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ThrottleState {
        public static final int $stable = 0;
        private final Channel cacheChannel;
        private final Integer cacheVersionCode;
        private final Long lastAttemptAt;
        private final Long lastSuccessAt;

        public static /* synthetic */ ThrottleState copy$default(ThrottleState throttleState, Long l, Long l2, Channel channel, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                l = throttleState.lastSuccessAt;
            }
            if ((i & 2) != 0) {
                l2 = throttleState.lastAttemptAt;
            }
            if ((i & 4) != 0) {
                channel = throttleState.cacheChannel;
            }
            if ((i & 8) != 0) {
                num = throttleState.cacheVersionCode;
            }
            return throttleState.copy(l, l2, channel, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getLastSuccessAt() {
            return this.lastSuccessAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getLastAttemptAt() {
            return this.lastAttemptAt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Channel getCacheChannel() {
            return this.cacheChannel;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getCacheVersionCode() {
            return this.cacheVersionCode;
        }

        public final ThrottleState copy(Long lastSuccessAt, Long lastAttemptAt, Channel cacheChannel, Integer cacheVersionCode) {
            return new ThrottleState(lastSuccessAt, lastAttemptAt, cacheChannel, cacheVersionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThrottleState)) {
                return false;
            }
            ThrottleState throttleState = (ThrottleState) other;
            return Intrinsics.areEqual(this.lastSuccessAt, throttleState.lastSuccessAt) && Intrinsics.areEqual(this.lastAttemptAt, throttleState.lastAttemptAt) && this.cacheChannel == throttleState.cacheChannel && Intrinsics.areEqual(this.cacheVersionCode, throttleState.cacheVersionCode);
        }

        public int hashCode() {
            return ((((((this.lastSuccessAt == null ? 0 : this.lastSuccessAt.hashCode()) * 31) + (this.lastAttemptAt == null ? 0 : this.lastAttemptAt.hashCode())) * 31) + (this.cacheChannel == null ? 0 : this.cacheChannel.hashCode())) * 31) + (this.cacheVersionCode != null ? this.cacheVersionCode.hashCode() : 0);
        }

        public String toString() {
            return "ThrottleState(lastSuccessAt=" + this.lastSuccessAt + ", lastAttemptAt=" + this.lastAttemptAt + ", cacheChannel=" + this.cacheChannel + ", cacheVersionCode=" + this.cacheVersionCode + ")";
        }

        public ThrottleState(Long lastSuccessAt, Long lastAttemptAt, Channel cacheChannel, Integer cacheVersionCode) {
            this.lastSuccessAt = lastSuccessAt;
            this.lastAttemptAt = lastAttemptAt;
            this.cacheChannel = cacheChannel;
            this.cacheVersionCode = cacheVersionCode;
        }

        public final Long getLastSuccessAt() {
            return this.lastSuccessAt;
        }

        public final Long getLastAttemptAt() {
            return this.lastAttemptAt;
        }

        public final Channel getCacheChannel() {
            return this.cacheChannel;
        }

        public final Integer getCacheVersionCode() {
            return this.cacheVersionCode;
        }
    }

    /* JADX INFO: compiled from: UpdatePolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/data/UpdatePolicy$AutoDecision;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "IN_FLIGHT", "FRESH", "BACKING_OFF", "CHECK", "INVALIDATE_AND_CHECK", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AutoDecision {
        DISABLED,
        IN_FLIGHT,
        FRESH,
        BACKING_OFF,
        CHECK,
        INVALIDATE_AND_CHECK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<AutoDecision> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    public final AutoDecision autoDecision(long now, ThrottleState state, Channel channel, int localCode, boolean buildAllowsAuto, boolean userEnabled, boolean inFlight) {
        boolean expired;
        Integer cacheVersionCode;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!buildAllowsAuto || !userEnabled) {
            return AutoDecision.DISABLED;
        }
        if (inFlight) {
            return AutoDecision.IN_FLIGHT;
        }
        boolean cacheValid = state.getCacheChannel() == channel && (cacheVersionCode = state.getCacheVersionCode()) != null && cacheVersionCode.intValue() == localCode;
        if (!cacheValid && (state.getCacheChannel() != null || state.getCacheVersionCode() != null)) {
            return AutoDecision.INVALIDATE_AND_CHECK;
        }
        Long success = state.getLastSuccessAt();
        if (cacheValid && success != null && now >= success.longValue()) {
            if (now - success.longValue() < intervalMs(channel)) {
                expired = false;
            }
            if (!expired) {
                return AutoDecision.FRESH;
            }
            Long attempt = state.getLastAttemptAt();
            boolean failedRecently = attempt == null && (success == null || attempt.longValue() > success.longValue()) && now >= attempt.longValue() && now - attempt.longValue() < 900000;
            return failedRecently ? AutoDecision.BACKING_OFF : AutoDecision.CHECK;
        }
        expired = true;
        if (!expired) {
            return AutoDecision.FRESH;
        }
        Long attempt2 = state.getLastAttemptAt();
        if (attempt2 == null) {
        }
        if (failedRecently) {
        }
    }

    public final boolean hasUpdateBadge(boolean buildAllowsAuto, boolean userEnabled, Integer availableCode, int localCode, Integer skippedCode, Integer downloadedCode) {
        return buildAllowsAuto && userEnabled && availableCode != null && availableCode.intValue() > localCode && !Intrinsics.areEqual(availableCode, skippedCode) && !Intrinsics.areEqual(availableCode, downloadedCode);
    }

    public final boolean hasHomeBadge(boolean hasUpdateBadge, Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return hasUpdateBadge && channel == Channel.BETA;
    }

    public final String displayVersion(String name, Integer code) {
        Intrinsics.checkNotNullParameter(name, "name");
        return code != null ? name + " (build " + code + ")" : name;
    }
}
