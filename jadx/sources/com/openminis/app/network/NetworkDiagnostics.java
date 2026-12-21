package com.openminis.app.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellContext;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Credentials;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkDiagnostics.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003'()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0016\u0010\u0019\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\u0012\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/network/NetworkDiagnostics;", "", "<init>", "()V", "TAG", "", "PROBE_HOST", "PROBE_PORT", "", "ROUTE_PROBE_HOST", "TIMEOUT_MS", "run", "Lcom/openminis/app/network/NetworkDiagnostics$Report;", "context", "Landroid/content/Context;", "shellUdpDnsChecks", "", "Lcom/openminis/app/network/NetworkDiagnostics$Check;", "entryListening", "", "magicName", "httpFrontSelfTest", "", "httpPort", "password", "finish", "checks", "routeLabel", "s", "Lcom/openminis/app/network/NetworkSettings;", "raw", "ms", "", "t0", "classify", "t", "", "classifyText", "msg", "Result", "Check", "Report", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkDiagnostics {
    public static final int $stable = 0;
    public static final NetworkDiagnostics INSTANCE = new NetworkDiagnostics();
    public static final String PROBE_HOST = "www.apple.com";
    private static final int PROBE_PORT = 443;
    public static final String ROUTE_PROBE_HOST = "example.com";
    private static final String TAG = "Network";
    private static final int TIMEOUT_MS = 8000;

    private NetworkDiagnostics() {
    }

    /* JADX INFO: compiled from: NetworkDiagnostics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/network/NetworkDiagnostics$Result;", "", "<init>", "(Ljava/lang/String;I)V", "PASS", "FAIL", "WARN", "SKIP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Result {
        PASS,
        FAIL,
        WARN,
        SKIP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: NetworkDiagnostics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/network/NetworkDiagnostics$Check;", "", "name", "", "result", "Lcom/openminis/app/network/NetworkDiagnostics$Result;", "detail", "<init>", "(Ljava/lang/String;Lcom/openminis/app/network/NetworkDiagnostics$Result;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getResult", "()Lcom/openminis/app/network/NetworkDiagnostics$Result;", "getDetail", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Check {
        public static final int $stable = 0;
        private final String detail;
        private final String name;
        private final Result result;

        public static /* synthetic */ Check copy$default(Check check, String str, Result result, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = check.name;
            }
            if ((i & 2) != 0) {
                result = check.result;
            }
            if ((i & 4) != 0) {
                str2 = check.detail;
            }
            return check.copy(str, result, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Result getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Check copy(String name, Result result, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Check(name, result, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Check)) {
                return false;
            }
            Check check = (Check) other;
            return Intrinsics.areEqual(this.name, check.name) && this.result == check.result && Intrinsics.areEqual(this.detail, check.detail);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.result.hashCode()) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Check(name=" + this.name + ", result=" + this.result + ", detail=" + this.detail + ")";
        }

        public Check(String name, Result result, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.name = name;
            this.result = result;
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getName() {
            return this.name;
        }

        public final Result getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: NetworkDiagnostics.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u000eHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/network/NetworkDiagnostics$Report;", "", "checks", "", "Lcom/openminis/app/network/NetworkDiagnostics$Check;", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/util/List;J)V", "getChecks", "()Ljava/util/List;", "getAt", "()J", "failed", "", "getFailed", "()I", "toText", "", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final long at;
        private final List<Check> checks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                list = report.checks;
            }
            if ((i & 2) != 0) {
                j = report.at;
            }
            return report.copy(list, j);
        }

        public final List<Check> component1() {
            return this.checks;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final Report copy(List<Check> checks, long at) {
            Intrinsics.checkNotNullParameter(checks, "checks");
            return new Report(checks, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return Intrinsics.areEqual(this.checks, report.checks) && this.at == report.at;
        }

        public int hashCode() {
            return (this.checks.hashCode() * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "Report(checks=" + this.checks + ", at=" + this.at + ")";
        }

        public Report(List<Check> list, long at) {
            Intrinsics.checkNotNullParameter(list, "checks");
            this.checks = list;
            this.at = at;
        }

        public /* synthetic */ Report(List list, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? System.currentTimeMillis() : j);
        }

        public final long getAt() {
            return this.at;
        }

        public final List<Check> getChecks() {
            return this.checks;
        }

        public final int getFailed() {
            Iterable $this$count$iv = this.checks;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Check it = (Check) element$iv;
                if ((it.getResult() == Result.FAIL) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final String toText() {
            StringBuilder $this$toText_u24lambda_u241 = new StringBuilder();
            $this$toText_u24lambda_u241.append("Omega network diagnostics\n");
            for (Check c : this.checks) {
                $this$toText_u24lambda_u241.append("[" + c.getResult() + "] " + c.getName() + ": " + c.getDetail() + "\n");
            }
            return $this$toText_u24lambda_u241.toString();
        }

        public final JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u243 = new JSONObject();
            $this$toJson_u24lambda_u243.put("failed", getFailed());
            JSONArray $this$toJson_u24lambda_u243_u24lambda_u242 = new JSONArray();
            for (Check c : this.checks) {
                $this$toJson_u24lambda_u243_u24lambda_u242.put(new JSONObject().put("name", c.getName()).put("result", c.getResult().name()).put("detail", c.getDetail()));
            }
            Unit unit = Unit.INSTANCE;
            $this$toJson_u24lambda_u243.put("checks", $this$toJson_u24lambda_u243_u24lambda_u242);
            $this$toJson_u24lambda_u243.put("text", toText());
            return $this$toJson_u24lambda_u243;
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x079e  */
    /* JADX WARN: Code duplicated, block: B:377:0x0c7e  */
    public final Report run(Context context) {
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        Check check;
        NetworkDiagnostics networkDiagnostics;
        Object obj4;
        Check check2;
        Object obj5;
        String str;
        Object obj6;
        String str2;
        String str3;
        Check check3;
        String str4;
        String str5;
        Object next;
        Object obj7;
        String strOptString;
        Object obj8;
        String str6;
        Check check4;
        boolean z2;
        Object obj9;
        int i;
        Object obj10;
        String str7;
        Check check5;
        Object obj11;
        Check check6;
        String str8;
        String str9;
        Object obj12;
        Throwable th;
        LinkProperties linkProperties;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        NetworkSettings networkSettings = (NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue();
        NetworkRuntime.Snapshot snapshot = NetworkRuntime.INSTANCE.getSnapshot();
        if (networkSettings.getForceDirect()) {
            arrayList.add(new Check("Module", Result.PASS, "off (Restore Direct Connections): every connection is direct, settings kept"));
        } else if (networkSettings.isUnconfigured() || !(networkSettings.getNeedsEntry() || networkSettings.getNodeWanted())) {
            arrayList.add(new Check("Module", Result.PASS, "nothing configured: every connection is direct (unchanged behaviour)"));
        } else {
            arrayList.add(new Check("Module", Result.PASS, "on: default route=" + routeLabel(networkSettings, networkSettings.getDefaultRoute()) + ", tailscale=" + networkSettings.getTailscaleEnabled() + ", proxies=" + networkSettings.getProxies().size()));
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        String interfaceName = (activeNetwork == null || (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) == null) ? null : linkProperties.getInterfaceName();
        if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            arrayList.add(new Check("Device network", zHasCapability ? Result.PASS : Result.WARN, "default interface " + (interfaceName == null ? "?" : interfaceName) + (zHasCapability ? "" : " (Android has not validated internet access)") + (networkCapabilities.hasTransport(4) ? "; a VPN is active" : "")));
        } else {
            arrayList.add(new Check("Device network", Result.FAIL, "no network with internet access (offline / airplane mode)"));
        }
        long jNanoTime = System.nanoTime();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            NetworkDiagnostics networkDiagnostics2 = this;
            InetAddress[] allByName = InetAddress.getAllByName(PROBE_HOST);
            Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
            obj = kotlin.Result.constructor-impl((InetAddress) ArraysKt.first(allByName));
        } catch (Throwable th2) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Object obj13 = obj;
        if (kotlin.Result.isSuccess-impl(obj13)) {
            arrayList.add(new Check("DNS", Result.PASS, "www.apple.com resolved in " + ms(jNanoTime) + " ms"));
            long jNanoTime2 = System.nanoTime();
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                NetworkDiagnostics networkDiagnostics3 = this;
                Socket socket = new Socket();
                try {
                    Socket socket2 = socket;
                    ResultKt.throwOnFailure(obj13);
                    try {
                        try {
                            socket2.connect(new InetSocketAddress((InetAddress) obj13, PROBE_PORT), TIMEOUT_MS);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(socket, (Throwable) null);
                            obj12 = kotlin.Result.constructor-impl(Unit.INSTANCE);
                            arrayList.add(kotlin.Result.isSuccess-impl(obj12) ? new Check("Direct connection", Result.PASS, "www.apple.com:443 in " + ms(jNanoTime2) + " ms") : new Check("Direct connection", Result.FAIL, "www.apple.com:443: " + classify(kotlin.Result.exceptionOrNull-impl(obj12))));
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(socket, th);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj12 = kotlin.Result.constructor-impl(ResultKt.createFailure(th7));
            }
        } else {
            arrayList.add(new Check("DNS", Result.FAIL, "www.apple.com: " + classify(kotlin.Result.exceptionOrNull-impl(obj13))));
            arrayList.add(new Check("Direct connection", Result.SKIP, "no DNS"));
        }
        String str10 = "off";
        String str11 = "Tailscale";
        if (!networkSettings.getNeedsEntry() && !networkSettings.getNodeWanted()) {
            arrayList.add(new Check("Local entry", Result.SKIP, "not needed (no route uses it)"));
            ArrayList arrayList2 = arrayList;
            Result result = Result.SKIP;
            if (networkSettings.getForceDirect()) {
                str9 = str10;
                str9 = "off (Restore Direct Connections)";
            }
            str9 = str10;
            arrayList2.add(new Check("Tailscale", result, str9));
            return finish(arrayList);
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            NetworkDiagnostics networkDiagnostics4 = this;
            obj2 = kotlin.Result.constructor-impl(TailscaleNode.INSTANCE.health());
        } catch (Throwable th8) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(ResultKt.createFailure(th8));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject jSONObject = (JSONObject) obj2;
        boolean z3 = jSONObject != null && jSONObject.optBoolean("alive");
        String str12 = ")";
        String str13 = " (";
        if (z3) {
            z = z3;
            if (snapshot.getPort() == null) {
                arrayList.add(new Check("Local entry", Result.WARN, "listening, but not published to clients yet"));
                arrayList = arrayList;
                networkSettings = networkSettings;
                str = "off";
                str11 = "Tailscale";
                str12 = ")";
                str13 = " (";
                networkDiagnostics = this;
            } else {
                try {
                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                    NetworkDiagnostics networkDiagnostics5 = this;
                    obj3 = kotlin.Result.constructor-impl(Long.valueOf(TailscaleNode.selfTest$default(TailscaleNode.INSTANCE, 0, 1, null)));
                } catch (Throwable th9) {
                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                    obj3 = kotlin.Result.constructor-impl(ResultKt.createFailure(th9));
                }
                Object obj14 = obj3;
                ArrayList arrayList3 = arrayList;
                if (kotlin.Result.isSuccess-impl(obj14)) {
                    Result result2 = Result.PASS;
                    Integer port = snapshot.getPort();
                    Integer httpPort = snapshot.getHttpPort();
                    if (httpPort != null) {
                        obj5 = str10;
                        obj5 = httpPort;
                    }
                    obj5 = str10;
                    ResultKt.throwOnFailure(obj14);
                    check = new Check("Local entry", result2, "127.0.0.1:" + port + " (http " + obj5 + "): auth + relay ok in " + obj14 + " ms; " + jSONObject.optLong("connections") + " connections, " + jSONObject.optLong("failures") + " failed, " + jSONObject.optLong("active") + " active");
                    networkDiagnostics = this;
                } else {
                    Result result3 = Result.FAIL;
                    Throwable th10 = kotlin.Result.exceptionOrNull-impl(obj14);
                    String message = th10 != null ? th10.getMessage() : null;
                    if (message == null) {
                        message = r15;
                    }
                    networkDiagnostics = this;
                    check = new Check("Local entry", result3, "self-test: " + networkDiagnostics.classifyText(message));
                }
                arrayList3.add(check);
                Integer httpPort2 = snapshot.getHttpPort();
                if (httpPort2 == null) {
                    arrayList.add(new Check("Local entry (HTTP)", Result.WARN, "HTTP front not listening: model requests, MCP sign-in and the browser go direct"));
                    str = str10;
                } else {
                    long jNanoTime3 = System.nanoTime();
                    try {
                        kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                        networkDiagnostics.httpFrontSelfTest(httpPort2.intValue(), snapshot.getPassword());
                        obj4 = kotlin.Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th11) {
                        kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                        obj4 = kotlin.Result.constructor-impl(ResultKt.createFailure(th11));
                    }
                    ArrayList arrayList4 = arrayList;
                    if (kotlin.Result.isSuccess-impl(obj4)) {
                        check2 = new Check("Local entry (HTTP)", Result.PASS, "127.0.0.1:" + httpPort2 + ": refuses a client without the password (407), tunnels with it, in " + networkDiagnostics.ms(jNanoTime3) + " ms");
                    } else {
                        Result result4 = Result.FAIL;
                        Throwable th12 = kotlin.Result.exceptionOrNull-impl(obj4);
                        String message2 = th12 != null ? th12.getMessage() : null;
                        if (message2 == null) {
                            message2 = r15;
                        }
                        check2 = new Check("Local entry (HTTP)", result4, "self-test: " + networkDiagnostics.classifyText(message2));
                    }
                    arrayList4.add(check2);
                    str = str10;
                }
            }
        } else {
            ArrayList arrayList5 = arrayList;
            Result result5 = Result.FAIL;
            String str14 = (String) NetworkHub.INSTANCE.getLastError().getValue();
            if (str14 == null || (str8 = " (" + str14 + ")") == null) {
                str8 = "";
            }
            z = z3;
            arrayList5.add(new Check("Local entry", result5, "not listening" + str8 + " -> clients fall back to direct"));
            arrayList = arrayList;
            networkSettings = networkSettings;
            str = "off";
            str11 = "Tailscale";
            str12 = ")";
            str13 = " (";
            networkDiagnostics = this;
        }
        boolean z4 = false;
        String str15 = null;
        String str16 = " -> ";
        String str17 = "kind";
        String str18 = ": ";
        if (networkSettings.getNodeWanted()) {
            try {
                kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                obj6 = kotlin.Result.constructor-impl(TailscaleStatus.INSTANCE.parse(TailscaleNode.INSTANCE.status()));
            } catch (Throwable th13) {
                kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                obj6 = kotlin.Result.constructor-impl(ResultKt.createFailure(th13));
            }
            TailscaleStatus tailscaleStatus = new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
            if (kotlin.Result.isFailure-impl(obj6)) {
                obj6 = tailscaleStatus;
            }
            TailscaleStatus tailscaleStatus2 = (TailscaleStatus) obj6;
            boolean zIsLoggedIn = tailscaleStatus2.isLoggedIn();
            ArrayList arrayList6 = arrayList;
            if (tailscaleStatus2.isLoggedIn()) {
                Result result6 = Result.PASS;
                String tailnet = tailscaleStatus2.getTailnet();
                if (tailnet.length() == 0) {
                    tailnet = "tailnet";
                }
                List<String> ips = tailscaleStatus2.getIps();
                int i2 = 0;
                Iterator it = ips.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str2 = str15;
                        obj9 = null;
                        break;
                    }
                    Object next2 = it.next();
                    str2 = str15;
                    List<String> list = ips;
                    int i3 = i2;
                    Iterator it2 = it;
                    obj9 = next2;
                    if (!StringsKt.contains$default((String) next2, ':', false, 2, (Object) null)) {
                        break;
                    }
                    ips = list;
                    str15 = str2;
                    i2 = i3;
                    it = it2;
                }
                String str19 = (String) obj9;
                String str20 = str19 == null ? "?" : str19;
                List<TailscalePeer> peers = tailscaleStatus2.getPeers();
                if ((peers instanceof Collection) && peers.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    Iterator<T> it3 = peers.iterator();
                    while (it3.hasNext()) {
                        if (((TailscalePeer) it3.next()).getOnline() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                check3 = new Check(str11, result6, "connected to " + ((Object) tailnet) + " as " + str20 + "; " + i + "/" + tailscaleStatus2.getPeers().size() + " devices online");
            } else {
                str2 = null;
                String str21 = str11;
                if (tailscaleStatus2.getNeedsLogin()) {
                    check3 = new Check(str21, Result.FAIL, "not logged in (sign in under Settings > Network); non-tailnet traffic is unaffected");
                } else if (tailscaleStatus2.getRunning()) {
                    Result result7 = Result.WARN;
                    String backendState = tailscaleStatus2.getBackendState();
                    if (backendState.length() == 0) {
                        backendState = "starting";
                    }
                    String error = tailscaleStatus2.getError();
                    if (error == null || (str3 = ": " + error) == null) {
                        str3 = r15;
                    }
                    check3 = new Check(str21, result7, "state " + ((Object) backendState) + str3);
                } else {
                    Result result8 = Result.FAIL;
                    String str22 = (String) NetworkHub.INSTANCE.getLastError().getValue();
                    if (str22 == null || (str4 = str13 + str22 + str12) == null) {
                        str4 = r15;
                    }
                    check3 = new Check(str21, result8, "node not running" + str4);
                }
            }
            arrayList6.add(check3);
            if (zIsLoggedIn) {
                Iterator<T> it4 = tailscaleStatus2.getPeers().iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    TailscalePeer tailscalePeer = (TailscalePeer) next;
                    if (!tailscalePeer.getOnline()) {
                        z2 = false;
                    } else if (tailscalePeer.getDnsName().length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } while (!z2);
                TailscalePeer tailscalePeer2 = (TailscalePeer) next;
                if (tailscalePeer2 == null) {
                    arrayList.add(new Check("Tailnet connection", Result.SKIP, "no other device online"));
                } else {
                    String dnsName = tailscalePeer2.getDnsName();
                    String strTrimEnd = StringsKt.trimEnd(dnsName, new char[]{'.'});
                    try {
                        kotlin.Result.Companion companion13 = kotlin.Result.Companion;
                        obj7 = kotlin.Result.constructor-impl(TailscaleNode.INSTANCE.decide(NetworkHttp.DEFAULT_TAG, dnsName));
                    } catch (Throwable th14) {
                        kotlin.Result.Companion companion14 = kotlin.Result.Companion;
                        obj7 = kotlin.Result.constructor-impl(ResultKt.createFailure(th14));
                    }
                    if (kotlin.Result.isFailure-impl(obj7)) {
                        obj7 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj7;
                    ArrayList arrayList7 = arrayList;
                    Result result9 = Intrinsics.areEqual(jSONObject2 != null ? jSONObject2.optString("kind") : null, "tailscale") ? Result.PASS : Result.FAIL;
                    if (jSONObject2 == null || (strOptString = jSONObject2.optString("kind")) == null) {
                        strOptString = r14;
                    }
                    arrayList7.add(new Check("MagicDNS", result9, dnsName + " -> " + strOptString));
                    long jNanoTime4 = System.nanoTime();
                    try {
                        kotlin.Result.Companion companion15 = kotlin.Result.Companion;
                        obj8 = kotlin.Result.constructor-impl(Long.valueOf(TailscaleNode.INSTANCE.dialTest(dnsName + ":22", TIMEOUT_MS)));
                    } catch (Throwable th15) {
                        kotlin.Result.Companion companion16 = kotlin.Result.Companion;
                        obj8 = kotlin.Result.constructor-impl(ResultKt.createFailure(th15));
                    }
                    Throwable th16 = kotlin.Result.exceptionOrNull-impl(obj8);
                    String message3 = th16 != null ? th16.getMessage() : null;
                    if (message3 == null) {
                        message3 = r15;
                    }
                    String str23 = message3;
                    ArrayList arrayList8 = arrayList;
                    if (kotlin.Result.isSuccess-impl(obj8)) {
                        str6 = strTrimEnd;
                        str16 = " -> ";
                        snapshot = snapshot;
                        check4 = new Check("Tailnet connection", Result.PASS, tailscalePeer2.getDisplayName() + ":22 in " + networkDiagnostics.ms(jNanoTime4) + " ms");
                    } else {
                        str16 = " -> ";
                        snapshot = snapshot;
                        str6 = strTrimEnd;
                        check4 = StringsKt.contains$default(str23, "refused", false, 2, (Object) null) ? new Check("Tailnet connection", Result.PASS, tailscalePeer2.getDisplayName() + " reachable (port 22 closed) in " + networkDiagnostics.ms(jNanoTime4) + " ms") : new Check("Tailnet connection", Result.FAIL, tailscalePeer2.getDisplayName() + ": " + networkDiagnostics.classifyText(str23));
                    }
                    arrayList8.add(check4);
                    z4 = zIsLoggedIn;
                    str5 = str6;
                }
            }
            z4 = zIsLoggedIn;
            str5 = str2;
        } else {
            str16 = " -> ";
            snapshot = snapshot;
            arrayList.add(new Check(str11, Result.SKIP, str));
            str5 = null;
        }
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.listOf(networkSettings.getDefaultRoute()), networkSettings.getScopes().values()), networkSettings.getProviderRoutes().values());
        ArrayList arrayList9 = new ArrayList();
        Iterator it5 = listPlus.iterator();
        while (it5.hasNext()) {
            List list2 = listPlus;
            boolean z5 = z4;
            NetworkRoute networkRoute = NetworkRoute.INSTANCE.parse((String) it5.next());
            NetworkRoute.Proxy proxy = networkRoute instanceof NetworkRoute.Proxy ? (NetworkRoute.Proxy) networkRoute : null;
            String id = proxy != null ? proxy.getId() : null;
            if (id != null) {
                arrayList9.add(id);
            }
            listPlus = list2;
            z4 = z5;
        }
        Set set = CollectionsKt.toSet(arrayList9);
        for (ProxyServer proxyServer : networkSettings.getProxies()) {
            if (set.contains(proxyServer.getId())) {
                try {
                    kotlin.Result.Companion companion17 = kotlin.Result.Companion;
                    obj11 = kotlin.Result.constructor-impl(Long.valueOf(NetworkHub.INSTANCE.testProxy(proxyServer, NetworkHub.INSTANCE.proxyPassword(proxyServer.getId()), "www.apple.com:443")));
                } catch (Throwable th17) {
                    kotlin.Result.Companion companion18 = kotlin.Result.Companion;
                    obj11 = kotlin.Result.constructor-impl(ResultKt.createFailure(th17));
                }
                ArrayList arrayList10 = arrayList;
                if (kotlin.Result.isSuccess-impl(obj11)) {
                    String str24 = "Proxy " + proxyServer.getDisplayName();
                    Result result10 = Result.PASS;
                    String strKindLabel = ProxyServer.INSTANCE.kindLabel(proxyServer.getKind());
                    ResultKt.throwOnFailure(obj11);
                    check6 = new Check(str24, result10, strKindLabel + " -> www.apple.com in " + obj11 + " ms");
                } else {
                    String str25 = "Proxy " + proxyServer.getDisplayName();
                    Result result11 = Result.FAIL;
                    String strKindLabel2 = ProxyServer.INSTANCE.kindLabel(proxyServer.getKind());
                    Throwable th18 = kotlin.Result.exceptionOrNull-impl(obj11);
                    String message4 = th18 != null ? th18.getMessage() : null;
                    if (message4 == null) {
                        message4 = r15;
                    }
                    check6 = new Check(str25, result11, strKindLabel2 + ": " + networkDiagnostics.classifyText(message4));
                }
                arrayList10.add(check6);
            } else {
                arrayList.add(new Check("Proxy " + proxyServer.getDisplayName(), Result.SKIP, "not used by any route"));
            }
        }
        List<ProxyServer> proxies = networkSettings.getProxies();
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(proxies, 10));
        Iterator<T> it6 = proxies.iterator();
        while (it6.hasNext()) {
            arrayList11.add(((ProxyServer) it6.next()).getId());
        }
        for (String str26 : SetsKt.minus(set, CollectionsKt.toSet(arrayList11))) {
            arrayList.add(new Check("Proxy (deleted)", Result.WARN, "a route names a proxy that no longer exists; it connects directly"));
        }
        if (z) {
            List listListOf = CollectionsKt.listOf(NetworkHttp.DEFAULT_TAG);
            Iterable entries = NetworkScope.getEntries();
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator it7 = entries.iterator();
            while (it7.hasNext()) {
                arrayList12.add(((NetworkScope) it7.next()).getTag());
            }
            for (Iterator it8 = CollectionsKt.plus(listListOf, arrayList12).iterator(); it8.hasNext(); it8 = it8) {
                String str27 = (String) it8.next();
                long jNanoTime5 = System.nanoTime();
                try {
                    kotlin.Result.Companion companion19 = kotlin.Result.Companion;
                    try {
                        obj10 = kotlin.Result.constructor-impl(TailscaleNode.INSTANCE.probe(str27, "example.com:443", TIMEOUT_MS));
                    } catch (Throwable th19) {
                        th = th19;
                        kotlin.Result.Companion companion20 = kotlin.Result.Companion;
                        obj10 = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th20) {
                    th = th20;
                }
                if (kotlin.Result.isFailure-impl(obj10)) {
                    obj10 = null;
                }
                JSONObject jSONObject3 = (JSONObject) obj10;
                String strOptString2 = jSONObject3 != null ? jSONObject3.optString(str17) : null;
                if (strOptString2 == null) {
                    strOptString2 = r15;
                }
                String strOptString3 = jSONObject3 != null ? jSONObject3.optString("route") : null;
                if (strOptString3 == null) {
                    strOptString3 = r15;
                }
                String strOptString4 = jSONObject3 != null ? jSONObject3.optString("error") : null;
                if (strOptString4 == null) {
                    strOptString4 = r15;
                }
                ArrayList arrayList13 = arrayList;
                if (jSONObject3 == null) {
                    str7 = str16;
                    str18 = str18;
                    check5 = new Check("Route " + str27, Result.FAIL, strOptString3 + str7 + strOptString2 + str18 + networkDiagnostics.classifyText(strOptString4));
                } else if (strOptString4.length() == 0) {
                    Result result12 = Result.PASS;
                    long jMs = networkDiagnostics.ms(jNanoTime5);
                    str7 = str16;
                    check5 = new Check("Route " + str27, result12, strOptString3 + str7 + strOptString2 + ", example.com in " + jMs + " ms");
                    str18 = str18;
                } else {
                    str7 = str16;
                    str18 = str18;
                    check5 = new Check("Route " + str27, Result.FAIL, strOptString3 + str7 + strOptString2 + str18 + networkDiagnostics.classifyText(strOptString4));
                }
                arrayList13.add(check5);
                str16 = str7;
                set = set;
                str17 = str17;
            }
        }
        if (snapshot.endpoint(NetworkScope.BROWSER.getTag()) != null && !WebViewNetworkProxy.INSTANCE.isSupported()) {
            arrayList.add(new Check("Browser (WebView)", Result.WARN, "this device's WebView cannot use a proxy: the browser connects directly, whatever its route"));
        }
        CollectionsKt.addAll(arrayList, networkDiagnostics.shellUdpDnsChecks(z, str5));
        arrayList.add(new Check("Inbound / ICMP", Result.SKIP, "not supported: tailnet devices cannot connect to services in the shell, and ping is not routed"));
        return networkDiagnostics.finish(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x021a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0229  */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0230  */
    /* JADX WARN: Code duplicated, block: B:87:0x0256  */
    /* JADX WARN: Code duplicated, block: B:89:0x0268  */
    /* JADX WARN: Code duplicated, block: B:90:0x026a  */
    private final List<Check> shellUdpDnsChecks(boolean entryListening, String magicName) {
        Object obj;
        Object obj2;
        String counts;
        JSONObject udp;
        Check check;
        boolean z;
        String str;
        boolean z2;
        ShellTransparentNet.Stage2 s2 = ShellTransparentNet.INSTANCE.currentStage2();
        if (!entryListening || s2 == null) {
            String why = ShellTransparentNet.INSTANCE.offReason();
            if (why == null) {
                why = "forwarding is off";
            }
            return CollectionsKt.listOf(new Check("Shell UDP / DNS", Result.SKIP, why + ": the shell's UDP and DNS go direct (unchanged behaviour)"));
        }
        List<String> listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{magicName, ROUTE_PROBE_HOST});
        String str2 = (String) CollectionsKt.firstOrNull(s2.getResolvers());
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String resolver = str2;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            NetworkDiagnostics networkDiagnostics = this;
            obj = kotlin.Result.constructor-impl(TailscaleNode.INSTANCE.shellProbe(resolver, listListOfNotNull, TIMEOUT_MS));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object r = obj;
        JSONObject jSONObject = (JSONObject) (kotlin.Result.isFailure-impl(r) ? null : r);
        String str4 = "Shell UDP";
        if (jSONObject == null) {
            Result result = Result.FAIL;
            Throwable th2 = kotlin.Result.exceptionOrNull-impl(r);
            String message = th2 != null ? th2.getMessage() : null;
            return CollectionsKt.listOf(new Check("Shell UDP", result, classifyText(message != null ? message : "")));
        }
        JSONObject probe = jSONObject;
        List out = new ArrayList();
        JSONObject jSONObjectOptJSONObject = probe.optJSONObject("udp");
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            NetworkDiagnostics networkDiagnostics2 = this;
            obj2 = kotlin.Result.constructor-impl(TailscaleNode.INSTANCE.xparentStatus());
        } catch (Throwable th3) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject stats = (JSONObject) obj2;
        if (stats != null) {
            JSONObject m = stats.optJSONObject("udp");
            JSONObject rl = stats.optJSONObject("relay");
            counts = "; connected sockets: " + (m != null ? m.optLong("opened") : 0L) + " sessions, " + (m != null ? m.optLong("sent") : 0L) + " sent / " + (m != null ? m.optLong("received") : 0L) + " received, " + (m != null ? m.optLong("unmapped") : 0L) + " unmapped; sendto: " + (rl != null ? rl.optLong("opened") : 0L) + " associations, " + (rl != null ? rl.optLong("sent") : 0L) + " sent";
        } else {
            s2 = s2;
            str3 = "";
            resolver = resolver;
            str4 = "Shell UDP";
            probe = probe;
            counts = null;
        }
        if (counts == null) {
            counts = str3;
        }
        List list = out;
        String str5 = "error";
        if (jSONObjectOptJSONObject != 0) {
            udp = jSONObjectOptJSONObject;
            if (udp.has("ms")) {
                check = new Check(str4, Result.PASS, "relay round trip in " + udp.optLong("ms") + " ms; udp hook " + s2.getUdpHook().size() + " prefixes" + counts);
            }
            list.add(check);
            if (!s2.getDns()) {
                List list2 = out;
                Result result2 = Result.SKIP;
                str = resolver;
                if (str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str = "its resolver";
                }
                list2.add(new Check("Shell DNS", result2, "not intercepted (the node is down): the shell asks " + ((Object) str) + " directly, as before"));
                return out;
            }
            JSONArray dns = probe.optJSONArray("dns");
            if (resolver.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z || dns == null || dns.length() == 0) {
                out.add(new Check("Shell DNS", Result.WARN, "no nameserver in the shell's resolv.conf"));
                return out;
            }
            Iterable $this$map$iv = RangesKt.until(0, dns.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            IntIterator it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = it.nextInt();
                destination$iv$iv.add(dns.optJSONObject(item$iv$iv));
            }
            Iterable parts = (List) destination$iv$iv;
            Iterable $this$filter$iv = parts;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String counts2 = counts;
                JSONArray dns2 = dns;
                JSONObject it2 = (JSONObject) element$iv$iv;
                JSONObject udp2 = udp;
                String strOptString = it2.optString(str5);
                String str6 = str5;
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if ((strOptString.length() > 0) || it2.optInt("answers") == 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
                counts = counts2;
                dns = dns2;
                str5 = str6;
                udp = udp2;
            }
            List failed = (List) destination$iv$iv2;
            String text = CollectionsKt.joinToString$default(parts, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.network.NetworkDiagnostics$$ExternalSyntheticLambda0
                public final Object invoke(Object obj3) {
                    return NetworkDiagnostics.shellUdpDnsChecks$lambda$31((JSONObject) obj3);
                }
            }, 30, (Object) null);
            out.add(new Check("Shell DNS", failed.isEmpty() ? Result.PASS : Result.FAIL, "resolver " + resolver + ": " + text));
            return out;
        }
        udp = jSONObjectOptJSONObject;
        Result result3 = Result.FAIL;
        String strOptString2 = udp != null ? udp.optString("error") : null;
        check = new Check(str4, result3, classifyText(strOptString2 == null ? str3 : strOptString2));
        list.add(check);
        if (!s2.getDns()) {
            List list3 = out;
            Result result4 = Result.SKIP;
            str = resolver;
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str = "its resolver";
            }
            list3.add(new Check("Shell DNS", result4, "not intercepted (the node is down): the shell asks " + ((Object) str) + " directly, as before"));
            return out;
        }
        JSONArray dns3 = probe.optJSONArray("dns");
        if (resolver.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
        }
        out.add(new Check("Shell DNS", Result.WARN, "no nameserver in the shell's resolv.conf"));
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence shellUdpDnsChecks$lambda$31(JSONObject it) {
        String strOptString = it.optString("name");
        String strOptString2 = it.optString("via");
        String strOptString3 = it.optString("rule");
        String strOptString4 = it.optString("error");
        if (strOptString4.length() == 0) {
            strOptString4 = it.optString("rcode") + ", " + it.optInt("answers") + " answers in " + it.optLong("ms") + " ms";
        }
        return strOptString + " via " + strOptString2 + " (" + strOptString3 + ") " + ((Object) strOptString4);
    }

    private final void httpFrontSelfTest(int httpPort, String password) {
        ServerSocket serverSocket = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"));
        try {
            ServerSocket target = serverSocket;
            target.setSoTimeout(5000);
            String anonymous = httpFrontSelfTest$lambda$37$connect(httpPort, target, null);
            if (StringsKt.contains$default(anonymous, " 407", false, 2, (Object) null)) {
                String ok = httpFrontSelfTest$lambda$37$connect(httpPort, target, Credentials.basic$default("diag", password, (Charset) null, 4, (Object) null));
                if (!StringsKt.contains$default(ok, " 200", false, 2, (Object) null)) {
                    throw new IllegalArgumentException(("CONNECT with the password failed: " + StringsKt.take(ok, 60)).toString());
                }
                target.accept().close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(serverSocket, (Throwable) null);
                return;
            }
            throw new IllegalArgumentException(("a client without the password was not refused: " + StringsKt.take(anonymous, 60)).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(serverSocket, th);
                throw th2;
            }
        }
    }

    private static final String httpFrontSelfTest$lambda$37$connect(int $httpPort, ServerSocket $target, String auth) {
        String str;
        Socket socket = new Socket();
        try {
            Socket sock = socket;
            sock.connect(new InetSocketAddress("127.0.0.1", $httpPort), ShellContext.SHELL_UID);
            sock.setSoTimeout(5000);
            String dst = "127.0.0.1:" + $target.getLocalPort();
            if (auth == null || (str = "Proxy-Authorization: " + auth + "\r\n") == null) {
                str = "";
            }
            String req = "CONNECT " + dst + " HTTP/1.1\r\nHost: " + dst + "\r\n" + str + "\r\n";
            OutputStream $this$httpFrontSelfTest_u24lambda_u2437_u24connect_u24lambda_u2434_u24lambda_u2433 = sock.getOutputStream();
            byte[] bytes = req.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            $this$httpFrontSelfTest_u24lambda_u2437_u24connect_u24lambda_u2434_u24lambda_u2433.write(bytes);
            $this$httpFrontSelfTest_u24lambda_u2437_u24connect_u24lambda_u2434_u24lambda_u2433.flush();
            InputStream inputStream = sock.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            String line = (inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)).readLine();
            String str2 = line != null ? line : "";
            CloseableKt.closeFinally(socket, (Throwable) null);
            return str2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(socket, th);
                throw th2;
            }
        }
    }

    private final Report finish(List<Check> checks) {
        Report r = new Report(checks, 0L, 2, null);
        AppLogger.INSTANCE.info("Network", "[Net][Diag] " + checks.size() + " checks, " + r.getFailed() + " failed: " + CollectionsKt.joinToString$default(checks, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.network.NetworkDiagnostics$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return NetworkDiagnostics.finish$lambda$38((NetworkDiagnostics.Check) obj);
            }
        }, 30, (Object) null));
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence finish$lambda$38(Check it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + "=" + it.getResult();
    }

    private final String routeLabel(NetworkSettings s, String raw) {
        Object element$iv;
        String displayName;
        ProxyServer it;
        NetworkRoute r = NetworkRoute.INSTANCE.parse(raw);
        if (!(r instanceof NetworkRoute.Proxy)) {
            return r.getRaw();
        }
        Iterable $this$firstOrNull$iv = s.getProxies();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ProxyServer) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), ((NetworkRoute.Proxy) r).getId()));
        ProxyServer proxyServer = (ProxyServer) element$iv;
        if (proxyServer == null || (displayName = proxyServer.getDisplayName()) == null) {
            displayName = "(deleted)";
        }
        return "proxy:" + displayName;
    }

    private final long ms(long t0) {
        return (System.nanoTime() - t0) / ((long) 1000000);
    }

    private final String classify(Throwable t) {
        String simpleName;
        String message;
        Class<?> cls;
        String str = "";
        if (t == null || (cls = t.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
            simpleName = "";
        }
        if (t != null && (message = t.getMessage()) != null) {
            str = message;
        }
        return classifyText(simpleName + ": " + str);
    }

    public final String classifyText(String msg) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String m = msg.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(m, "toLowerCase(...)");
        if (StringsKt.contains$default(m, "407", false, 2, (Object) null) || StringsKt.contains$default(m, "authentication", false, 2, (Object) null) || (StringsKt.contains$default(m, "auth", false, 2, (Object) null) && StringsKt.contains$default(m, "fail", false, 2, (Object) null))) {
            str = "auth-failed";
        } else if (StringsKt.contains$default(m, "unknownhost", false, 2, (Object) null) || StringsKt.contains$default(m, "no such host", false, 2, (Object) null) || StringsKt.contains$default(m, "lookup", false, 2, (Object) null) || StringsKt.contains$default(m, "unable to resolve", false, 2, (Object) null)) {
            str = "dns";
        } else {
            str = "refused";
            if (!StringsKt.contains$default(m, "refused", false, 2, (Object) null)) {
                str = "timeout";
                if (!StringsKt.contains$default(m, "timeout", false, 2, (Object) null) && !StringsKt.contains$default(m, "timed out", false, 2, (Object) null) && !StringsKt.contains$default(m, "deadline", false, 2, (Object) null)) {
                    str = "unreachable";
                    if (!StringsKt.contains$default(m, "unreachable", false, 2, (Object) null) && !StringsKt.contains$default(m, "no route", false, 2, (Object) null)) {
                        str = "tls";
                        if (!StringsKt.contains$default(m, "tls", false, 2, (Object) null) && !StringsKt.contains$default(m, "handshake", false, 2, (Object) null) && !StringsKt.contains$default(m, "certificate", false, 2, (Object) null)) {
                            if (StringsKt.contains$default(m, "proxy connect", false, 2, (Object) null) || StringsKt.contains$default(m, "502", false, 2, (Object) null) || StringsKt.contains$default(m, "403", false, 2, (Object) null)) {
                                str = "proxy-rejected";
                            } else if (StringsKt.contains$default(m, "nostate", false, 2, (Object) null) || StringsKt.contains$default(m, "needslogin", false, 2, (Object) null) || StringsKt.contains$default(m, "not started", false, 2, (Object) null)) {
                                str = "tailscale-not-ready";
                            } else {
                                str = "error";
                            }
                        }
                    }
                }
            }
        }
        String cls = str;
        return cls + " (" + TailscaleNode.INSTANCE.redact(StringsKt.take(StringsKt.trim(msg).toString(), 160)) + ")";
    }
}
