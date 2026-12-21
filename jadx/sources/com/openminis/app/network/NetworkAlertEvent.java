package com.openminis.app.network;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkAlertCenter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/openminis/app/network/NetworkAlertEvent;", "", "subject", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "recovered", "", "failures", "", "stage", "", "failureClass", "detail", "<init>", "(Lcom/openminis/app/network/NetworkAlertEvent$Subject;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubject", "()Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "getRecovered", "()Z", "getFailures", "()I", "getStage", "()Ljava/lang/String;", "getFailureClass", "getDetail", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Subject", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkAlertEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String detail;
    private final String failureClass;
    private final int failures;
    private final boolean recovered;
    private final String stage;
    private final Subject subject;

    public static /* synthetic */ NetworkAlertEvent copy$default(NetworkAlertEvent networkAlertEvent, Subject subject, boolean z, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            subject = networkAlertEvent.subject;
        }
        if ((i2 & 2) != 0) {
            z = networkAlertEvent.recovered;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            i = networkAlertEvent.failures;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str = networkAlertEvent.stage;
        }
        String str4 = str;
        if ((i2 & 16) != 0) {
            str2 = networkAlertEvent.failureClass;
        }
        String str5 = str2;
        if ((i2 & 32) != 0) {
            str3 = networkAlertEvent.detail;
        }
        return networkAlertEvent.copy(subject, z2, i3, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Subject getSubject() {
        return this.subject;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRecovered() {
        return this.recovered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFailures() {
        return this.failures;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFailureClass() {
        return this.failureClass;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final NetworkAlertEvent copy(Subject subject, boolean recovered, int failures, String stage, String failureClass, String detail) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(failureClass, "failureClass");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new NetworkAlertEvent(subject, recovered, failures, stage, failureClass, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkAlertEvent)) {
            return false;
        }
        NetworkAlertEvent networkAlertEvent = (NetworkAlertEvent) other;
        return Intrinsics.areEqual(this.subject, networkAlertEvent.subject) && this.recovered == networkAlertEvent.recovered && this.failures == networkAlertEvent.failures && Intrinsics.areEqual(this.stage, networkAlertEvent.stage) && Intrinsics.areEqual(this.failureClass, networkAlertEvent.failureClass) && Intrinsics.areEqual(this.detail, networkAlertEvent.detail);
    }

    public int hashCode() {
        return (((((((((this.subject.hashCode() * 31) + Boolean.hashCode(this.recovered)) * 31) + Integer.hashCode(this.failures)) * 31) + this.stage.hashCode()) * 31) + this.failureClass.hashCode()) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "NetworkAlertEvent(subject=" + this.subject + ", recovered=" + this.recovered + ", failures=" + this.failures + ", stage=" + this.stage + ", failureClass=" + this.failureClass + ", detail=" + this.detail + ")";
    }

    public NetworkAlertEvent(Subject subject, boolean recovered, int failures, String stage, String failureClass, String detail) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(failureClass, "failureClass");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.subject = subject;
        this.recovered = recovered;
        this.failures = failures;
        this.stage = stage;
        this.failureClass = failureClass;
        this.detail = detail;
    }

    public /* synthetic */ NetworkAlertEvent(Subject subject, boolean z, int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(subject, (i2 & 2) != 0 ? false : z, (i2 & 4) == 0 ? i : 0, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) == 0 ? str3 : "");
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final boolean getRecovered() {
        return this.recovered;
    }

    public final int getFailures() {
        return this.failures;
    }

    public final String getStage() {
        return this.stage;
    }

    public final String getFailureClass() {
        return this.failureClass;
    }

    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: compiled from: NetworkAlertCenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "", "<init>", "()V", "Proxy", "Tailscale", "Lcom/openminis/app/network/NetworkAlertEvent$Subject$Proxy;", "Lcom/openminis/app/network/NetworkAlertEvent$Subject$Tailscale;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Subject {
        public static final int $stable = 0;

        public /* synthetic */ Subject(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NetworkAlertCenter.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/network/NetworkAlertEvent$Subject$Proxy;", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Proxy extends Subject {
            public static final int $stable = 0;
            private final String id;

            public static /* synthetic */ Proxy copy$default(Proxy proxy, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = proxy.id;
                }
                return proxy.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final Proxy copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new Proxy(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Proxy) && Intrinsics.areEqual(this.id, ((Proxy) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "Proxy(id=" + this.id + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Proxy(String id) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        private Subject() {
        }

        /* JADX INFO: compiled from: NetworkAlertCenter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/network/NetworkAlertEvent$Subject$Tailscale;", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Tailscale extends Subject {
            public static final int $stable = 0;
            public static final Tailscale INSTANCE = new Tailscale();

            private Tailscale() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkAlertCenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/network/NetworkAlertEvent$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/network/NetworkAlertEvent;", "line", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0143  */
        /* JADX WARN: Code duplicated, block: B:54:0x0145  */
        /* JADX WARN: Code duplicated, block: B:57:0x0150  */
        /* JADX WARN: Code duplicated, block: B:60:0x015d  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final NetworkAlertEvent parse(String line) {
            Pair pair;
            String detail;
            Subject subject;
            String str;
            String str2;
            String str3;
            String str4;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(line, "line");
            int alert = StringsKt.indexOf$default((CharSequence) line, "[Net][Alert] ", 0, false, 6, (Object) null);
            int recoveredAt = StringsKt.indexOf$default((CharSequence) line, "[Net][Recovered] ", 0, false, 6, (Object) null);
            int i = 1;
            int iIntValue = 0;
            if (alert >= 0) {
                String strSubstring = line.substring(alert + 13);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                pair = TuplesKt.to(false, strSubstring);
            } else {
                if (recoveredAt < 0) {
                    return null;
                }
                String strSubstring2 = line.substring(recoveredAt + 17);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                pair = TuplesKt.to(true, strSubstring2);
            }
            boolean recovered = ((Boolean) pair.component1()).booleanValue();
            String rest = (String) pair.component2();
            HashMap fields = new HashMap();
            String cursor = rest;
            while (true) {
                if ((cursor.length() > 0 ? i : 0) == 0) {
                    detail = "";
                    break;
                }
                if (StringsKt.startsWith$default(cursor, "err=", false, 2, (Object) null)) {
                    String detail2 = StringsKt.removePrefix(cursor, (CharSequence) "err=");
                    detail = detail2;
                    break;
                }
                String token = StringsKt.substringBefore$default(cursor, ' ', (String) null, 2, (Object) null);
                String strRemovePrefix = StringsKt.removePrefix(cursor, (CharSequence) token);
                char[] cArr = new char[i];
                cArr[0] = ' ';
                cursor = StringsKt.trimStart(strRemovePrefix, cArr);
                int eq = StringsKt.indexOf$default((CharSequence) token, '=', 0, false, 6, (Object) null);
                if (eq > 0) {
                    String strSubstring3 = token.substring(0, eq);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String strSubstring4 = token.substring(eq + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    fields.put(strSubstring3, strSubstring4);
                }
                i = 1;
            }
            String str5 = (String) fields.get("exit");
            if (str5 != null) {
                switch (str5.hashCode()) {
                    case -57604358:
                        if (str5.equals("tailscale")) {
                            subject = Subject.Tailscale.INSTANCE;
                            str = (String) fields.get("failures");
                            if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                                iIntValue = intOrNull.intValue();
                            }
                            int i2 = iIntValue;
                            str2 = (String) fields.get("stage");
                            if (str2 == null) {
                                str3 = "";
                            } else {
                                str3 = str2;
                            }
                            str4 = (String) fields.get("class");
                            if (str4 == null) {
                                str4 = "";
                            }
                            String cursor2 = str4;
                            return new NetworkAlertEvent(subject, recovered, i2, str3, cursor2, detail);
                        }
                        break;
                    case 106941038:
                        if (str5.equals("proxy")) {
                            String it = (String) fields.get("id");
                            if (it != null) {
                                if (!(it.length() > 0)) {
                                    it = null;
                                }
                                if (it != null) {
                                    subject = new Subject.Proxy(it);
                                    str = (String) fields.get("failures");
                                    if (str != null) {
                                        iIntValue = intOrNull.intValue();
                                    }
                                    int i3 = iIntValue;
                                    str2 = (String) fields.get("stage");
                                    if (str2 == null) {
                                        str3 = "";
                                    } else {
                                        str3 = str2;
                                    }
                                    str4 = (String) fields.get("class");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    String cursor3 = str4;
                                    return new NetworkAlertEvent(subject, recovered, i3, str3, cursor3, detail);
                                }
                            }
                            return null;
                        }
                        break;
                    default:
                        break;
                }
            }
            return null;
        }
    }
}
