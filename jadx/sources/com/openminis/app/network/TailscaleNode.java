package com.openminis.app.network;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import com.openminis.rclone.gomobile.Gomobile;
import com.openminis.rclone.gomobile.LogSink;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TailscaleNode.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003JKLB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J \u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020\u0015J\u0006\u0010'\u001a\u00020\u001dJ\u0006\u0010(\u001a\u00020\u001dJ\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001dJ\u0006\u00101\u001a\u00020\u0015J\u001c\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000505J*\u00106\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u0005052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000505J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J&\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0005052\b\b\u0002\u0010,\u001a\u00020-J\u0006\u0010>\u001a\u00020\u0015J\u0006\u0010?\u001a\u00020\u001dJ\u0006\u0010@\u001a\u00020\u001dJ\u0006\u0010A\u001a\u00020\u001dJ\u0010\u0010B\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020-J\u0010\u0010C\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020-J\u0016\u0010D\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005J \u0010F\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020-J \u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006M"}, d2 = {"Lcom/openminis/app/network/TailscaleNode;", "", "<init>", "()V", "TAG", "", "loginLink", "Lkotlin/text/Regex;", "redact", "line", "isVerbose", "", "isVerbose$app_githubDebug", "loggerInstalled", "value", "nodeTouched", "getNodeTouched", "()Z", "entryTouched", "getEntryTouched", "installLogger", "", "stateDirectory", "Ljava/io/File;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_CALL, "raw", "callObject", "Lorg/json/JSONObject;", RootControl.KEY_START, "authKey", "hostname", "setAcceptRoutes", "on", "setExitNode", "ip", "stop", "logout", NotificationCompat.CATEGORY_STATUS, "routes", "dialTest", "", "address", "timeoutMs", "", "configureEntry", "Lcom/openminis/app/network/TailscaleNode$Entry;", "config", "stopEntry", "hookRoutes", "tag", ImagesContract.LOCAL, "", "hookRoutes2", "resolvers", "xparentStart", "Lcom/openminis/app/network/TailscaleNode$XparentPorts;", "mapDir", "shellProbe", "resolver", "names", "xparentStop", "xparentStatus", "entryStatus", "health", "selfTest", "goDiagnose", "decide", "host", "probe", "testUpstream", "upstream", "target", "NodeException", "Entry", "XparentPorts", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TailscaleNode {
    private static final String TAG = "Network";
    private static volatile boolean entryTouched;
    private static volatile boolean loggerInstalled;
    private static volatile boolean nodeTouched;
    public static final TailscaleNode INSTANCE = new TailscaleNode();
    private static final Regex loginLink = new Regex("(login\\.tailscale\\.com/a/)[A-Za-z0-9]+");
    public static final int $stable = 8;

    private TailscaleNode() {
    }

    /* JADX INFO: compiled from: TailscaleNode.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/network/TailscaleNode$NodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NodeException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NodeException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final String redact(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return loginLink.replace(line, "$1<redacted>");
    }

    public final boolean isVerbose$app_githubDebug(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return StringsKt.contains$default((CharSequence) line, (CharSequence) "[v1]", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) line, (CharSequence) "[v2]", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) line, (CharSequence) "JSON]", false, 2, (Object) null);
    }

    public final boolean getNodeTouched() {
        return nodeTouched;
    }

    public final boolean getEntryTouched() {
        return entryTouched;
    }

    public final synchronized void installLogger() {
        if (loggerInstalled) {
            return;
        }
        Gomobile.tsSetLogger(new LogSink() { // from class: com.openminis.app.network.TailscaleNode.installLogger.1
            @Override // com.openminis.rclone.gomobile.LogSink
            public void line(String line) {
                String text;
                Intrinsics.checkNotNullParameter(line, "line");
                NetworkAlertCenter.INSTANCE.ingest(line);
                if (StringsKt.startsWith$default(line, "[Net][", false, 2, (Object) null)) {
                    text = TailscaleNode.INSTANCE.redact(line);
                } else {
                    text = "[Net][TS] " + TailscaleNode.INSTANCE.redact(line);
                }
                if (TailscaleNode.INSTANCE.isVerbose$app_githubDebug(line)) {
                    AppLogger.INSTANCE.debug("Network", text);
                } else {
                    AppLogger.INSTANCE.info("Network", text);
                }
            }
        });
        loggerInstalled = true;
    }

    public final File stateDirectory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getNoBackupFilesDir(), "tailscale");
    }

    private final Object call(String raw) throws NodeException {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            TailscaleNode tailscaleNode = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        if (obj == null) {
            throw new NodeException("tsnet returned invalid JSON");
        }
        if (obj.optBoolean("ok")) {
            return obj.opt("result");
        }
        String strOptString = obj.optString("error");
        if (strOptString.length() == 0) {
            strOptString = "tsnet call failed";
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
        throw new NodeException(strOptString);
    }

    private final JSONObject callObject(String raw) throws NodeException {
        Object objCall = call(raw);
        JSONObject jSONObject = objCall instanceof JSONObject ? (JSONObject) objCall : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final void start(Context context, String authKey, String hostname) throws NodeException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        installLogger();
        File dir = stateDirectory(context);
        if (!dir.isDirectory() && !dir.mkdirs()) {
            throw new NodeException("cannot create the Tailscale state directory");
        }
        nodeTouched = true;
        TailscalePathMonitor.INSTANCE.start(context);
        String str = authKey;
        AppLogger.INSTANCE.info("Network", "[Net][TS] start hostname=" + hostname + " authKey=" + (str == null || str.length() == 0 ? VoiceRole.NONE : "provided") + " dir=noBackupFiles/tailscale");
        long t0 = System.nanoTime();
        try {
            String strTsStart = Gomobile.tsStart(authKey == null ? "" : authKey, hostname, dir.getAbsolutePath());
            Intrinsics.checkNotNullExpressionValue(strTsStart, "tsStart(...)");
            call(strTsStart);
            AppLogger appLogger = AppLogger.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf((System.nanoTime() - t0) / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            appLogger.info("Network", "[Net][TS] start ok in " + str2 + "s");
        } catch (NodeException e) {
            AppLogger appLogger2 = AppLogger.INSTANCE;
            String message = e.getMessage();
            appLogger2.error("Network", "[Net][TS] start FAILED: " + redact(message != null ? message : ""));
            throw e;
        }
    }

    public final void setAcceptRoutes(boolean on) throws NodeException {
        String strTsSetAcceptRoutes = Gomobile.tsSetAcceptRoutes(Boolean.valueOf(on));
        Intrinsics.checkNotNullExpressionValue(strTsSetAcceptRoutes, "tsSetAcceptRoutes(...)");
        call(strTsSetAcceptRoutes);
        AppLogger.INSTANCE.info("Network", "[Net][TS] accept subnet routes = " + on);
    }

    public final void setExitNode(String ip) throws NodeException {
        Intrinsics.checkNotNullParameter(ip, "ip");
        String strTsSetExitNode = Gomobile.tsSetExitNode(ip);
        Intrinsics.checkNotNullExpressionValue(strTsSetExitNode, "tsSetExitNode(...)");
        call(strTsSetExitNode);
        AppLogger appLogger = AppLogger.INSTANCE;
        String str = ip;
        if (str.length() == 0) {
            str = VoiceRole.NONE;
        }
        appLogger.info("Network", "[Net][TS] exit node = " + ((Object) str));
    }

    public final void stop() throws NodeException {
        String strTsStop = Gomobile.tsStop(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strTsStop, "tsStop(...)");
        call(strTsStop);
        AppLogger.INSTANCE.info("Network", "[Net][TS] stopped");
    }

    public final void logout() throws NodeException {
        String strTsLogout = Gomobile.tsLogout(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strTsLogout, "tsLogout(...)");
        call(strTsLogout);
        AppLogger.INSTANCE.info("Network", "[Net][TS] logged out");
    }

    public final JSONObject status() {
        String strTsStatus = Gomobile.tsStatus(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strTsStatus, "tsStatus(...)");
        return callObject(strTsStatus);
    }

    public final JSONObject routes() {
        String strTsRoutes = Gomobile.tsRoutes(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strTsRoutes, "tsRoutes(...)");
        return callObject(strTsRoutes);
    }

    public static /* synthetic */ long dialTest$default(TailscaleNode tailscaleNode, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8000;
        }
        return tailscaleNode.dialTest(str, i);
    }

    public final long dialTest(String address, int timeoutMs) {
        Intrinsics.checkNotNullParameter(address, "address");
        String strTsDialTest = Gomobile.tsDialTest(address, Long.valueOf(timeoutMs));
        Intrinsics.checkNotNullExpressionValue(strTsDialTest, "tsDialTest(...)");
        return callObject(strTsDialTest).optLong("ms", -1L);
    }

    /* JADX INFO: compiled from: TailscaleNode.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/network/TailscaleNode$Entry;", "", "port", "", "httpPort", HintConstants.AUTOFILL_HINT_PASSWORD, "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;)V", "getPort", "()I", "getHttpPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPassword", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;Ljava/lang/String;)Lcom/openminis/app/network/TailscaleNode$Entry;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final Integer httpPort;
        private final String password;
        private final int port;

        public static /* synthetic */ Entry copy$default(Entry entry, int i, Integer num, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = entry.port;
            }
            if ((i2 & 2) != 0) {
                num = entry.httpPort;
            }
            if ((i2 & 4) != 0) {
                str = entry.password;
            }
            return entry.copy(i, num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getHttpPort() {
            return this.httpPort;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final Entry copy(int port, Integer httpPort, String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            return new Entry(port, httpPort, password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.port == entry.port && Intrinsics.areEqual(this.httpPort, entry.httpPort) && Intrinsics.areEqual(this.password, entry.password);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.port) * 31) + (this.httpPort == null ? 0 : this.httpPort.hashCode())) * 31) + this.password.hashCode();
        }

        public String toString() {
            return "Entry(port=" + this.port + ", httpPort=" + this.httpPort + ", password=" + this.password + ")";
        }

        public Entry(int port, Integer httpPort, String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            this.port = port;
            this.httpPort = httpPort;
            this.password = password;
        }

        public final Integer getHttpPort() {
            return this.httpPort;
        }

        public final String getPassword() {
            return this.password;
        }

        public final int getPort() {
            return this.port;
        }
    }

    public final Entry configureEntry(JSONObject config) throws NodeException {
        Intrinsics.checkNotNullParameter(config, "config");
        installLogger();
        entryTouched = true;
        String strNetConfigure = Gomobile.netConfigure(config.toString());
        Intrinsics.checkNotNullExpressionValue(strNetConfigure, "netConfigure(...)");
        JSONObject r = callObject(strNetConfigure);
        int port = r.optInt("port", 0);
        String password = r.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
        if (port > 0) {
            Intrinsics.checkNotNull(password);
            if (!(password.length() == 0)) {
                Integer numValueOf = Integer.valueOf(r.optInt("httpPort", 0));
                int it = numValueOf.intValue();
                if (!(it > 0)) {
                    numValueOf = null;
                }
                return new Entry(port, numValueOf, password);
            }
        }
        throw new NodeException("local entry did not report its port");
    }

    public final void stopEntry() throws NodeException {
        String strNetStop = Gomobile.netStop(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strNetStop, "netStop(...)");
        call(strNetStop);
    }

    public final JSONObject hookRoutes(String tag, List<String> local) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(local, "local");
        String strNetHookRoutes = Gomobile.netHookRoutes(tag, new JSONArray((Collection) local).toString());
        Intrinsics.checkNotNullExpressionValue(strNetHookRoutes, "netHookRoutes(...)");
        return callObject(strNetHookRoutes);
    }

    public final JSONObject hookRoutes2(String tag, List<String> local, List<String> resolvers) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        String strNetHookRoutes2 = Gomobile.netHookRoutes2(tag, new JSONArray((Collection) local).toString(), new JSONArray((Collection) resolvers).toString());
        Intrinsics.checkNotNullExpressionValue(strNetHookRoutes2, "netHookRoutes2(...)");
        return callObject(strNetHookRoutes2);
    }

    /* JADX INFO: compiled from: TailscaleNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/network/TailscaleNode$XparentPorts;", "", "port4", "", "port6", "udpPort", "<init>", "(III)V", "getPort4", "()I", "getPort6", "getUdpPort", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class XparentPorts {
        public static final int $stable = 0;
        private final int port4;
        private final int port6;
        private final int udpPort;

        public static /* synthetic */ XparentPorts copy$default(XparentPorts xparentPorts, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = xparentPorts.port4;
            }
            if ((i4 & 2) != 0) {
                i2 = xparentPorts.port6;
            }
            if ((i4 & 4) != 0) {
                i3 = xparentPorts.udpPort;
            }
            return xparentPorts.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPort4() {
            return this.port4;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPort6() {
            return this.port6;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUdpPort() {
            return this.udpPort;
        }

        public final XparentPorts copy(int port4, int port6, int udpPort) {
            return new XparentPorts(port4, port6, udpPort);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof XparentPorts)) {
                return false;
            }
            XparentPorts xparentPorts = (XparentPorts) other;
            return this.port4 == xparentPorts.port4 && this.port6 == xparentPorts.port6 && this.udpPort == xparentPorts.udpPort;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.port4) * 31) + Integer.hashCode(this.port6)) * 31) + Integer.hashCode(this.udpPort);
        }

        public String toString() {
            return "XparentPorts(port4=" + this.port4 + ", port6=" + this.port6 + ", udpPort=" + this.udpPort + ")";
        }

        public XparentPorts(int port4, int port6, int udpPort) {
            this.port4 = port4;
            this.port6 = port6;
            this.udpPort = udpPort;
        }

        public final int getPort4() {
            return this.port4;
        }

        public final int getPort6() {
            return this.port6;
        }

        public final int getUdpPort() {
            return this.udpPort;
        }
    }

    public final XparentPorts xparentStart(String mapDir, String tag) throws NodeException {
        Intrinsics.checkNotNullParameter(mapDir, "mapDir");
        Intrinsics.checkNotNullParameter(tag, "tag");
        installLogger();
        String strNetXparentStart = Gomobile.netXparentStart(mapDir, tag);
        Intrinsics.checkNotNullExpressionValue(strNetXparentStart, "netXparentStart(...)");
        JSONObject r = callObject(strNetXparentStart);
        return new XparentPorts(r.optInt("port4"), r.optInt("port6"), r.optInt("udpPort"));
    }

    public static /* synthetic */ JSONObject shellProbe$default(TailscaleNode tailscaleNode, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 5000;
        }
        return tailscaleNode.shellProbe(str, list, i);
    }

    public final JSONObject shellProbe(String resolver, List<String> names, int timeoutMs) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(names, "names");
        String strNetShellProbe = Gomobile.netShellProbe(resolver, new JSONArray((Collection) names).toString(), Long.valueOf(timeoutMs));
        Intrinsics.checkNotNullExpressionValue(strNetShellProbe, "netShellProbe(...)");
        return callObject(strNetShellProbe);
    }

    public final void xparentStop() {
        try {
            Result.Companion companion = Result.INSTANCE;
            TailscaleNode $this$xparentStop_u24lambda_u244 = this;
            String strNetXparentStop = Gomobile.netXparentStop(new Object[0]);
            Intrinsics.checkNotNullExpressionValue(strNetXparentStop, "netXparentStop(...)");
            Result.m13175constructorimpl($this$xparentStop_u24lambda_u244.call(strNetXparentStop));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final JSONObject xparentStatus() {
        String strNetXparentStatus = Gomobile.netXparentStatus(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strNetXparentStatus, "netXparentStatus(...)");
        return callObject(strNetXparentStatus);
    }

    public final JSONObject entryStatus() {
        String strNetStatus = Gomobile.netStatus(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strNetStatus, "netStatus(...)");
        return callObject(strNetStatus);
    }

    public final JSONObject health() {
        String strNetHealth = Gomobile.netHealth(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strNetHealth, "netHealth(...)");
        return callObject(strNetHealth);
    }

    public static /* synthetic */ long selfTest$default(TailscaleNode tailscaleNode, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5000;
        }
        return tailscaleNode.selfTest(i);
    }

    public final long selfTest(int timeoutMs) {
        String strNetSelfTest = Gomobile.netSelfTest(Long.valueOf(timeoutMs));
        Intrinsics.checkNotNullExpressionValue(strNetSelfTest, "netSelfTest(...)");
        return callObject(strNetSelfTest).optLong("ms", -1L);
    }

    public static /* synthetic */ JSONObject goDiagnose$default(TailscaleNode tailscaleNode, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8000;
        }
        return tailscaleNode.goDiagnose(i);
    }

    public final JSONObject goDiagnose(int timeoutMs) {
        String strNetDiagnose = Gomobile.netDiagnose(Long.valueOf(timeoutMs));
        Intrinsics.checkNotNullExpressionValue(strNetDiagnose, "netDiagnose(...)");
        return callObject(strNetDiagnose);
    }

    public final JSONObject decide(String tag, String host) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(host, "host");
        String strNetDecide = Gomobile.netDecide(tag, host);
        Intrinsics.checkNotNullExpressionValue(strNetDecide, "netDecide(...)");
        return callObject(strNetDecide);
    }

    public static /* synthetic */ JSONObject probe$default(TailscaleNode tailscaleNode, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 8000;
        }
        return tailscaleNode.probe(str, str2, i);
    }

    public final JSONObject probe(String tag, String address, int timeoutMs) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(address, "address");
        JSONObject obj = new JSONObject(Gomobile.netProbe(tag, address, Long.valueOf(timeoutMs)));
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("result");
        return jSONObjectOptJSONObject == null ? obj : jSONObjectOptJSONObject;
    }

    public static /* synthetic */ long testUpstream$default(TailscaleNode tailscaleNode, JSONObject jSONObject, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 8000;
        }
        return tailscaleNode.testUpstream(jSONObject, str, i);
    }

    public final long testUpstream(JSONObject upstream, String target, int timeoutMs) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Intrinsics.checkNotNullParameter(target, "target");
        String strNetTestUpstream = Gomobile.netTestUpstream(upstream.toString(), target, Long.valueOf(timeoutMs));
        Intrinsics.checkNotNullExpressionValue(strNetTestUpstream, "netTestUpstream(...)");
        return callObject(strNetTestUpstream).optLong("ms", -1L);
    }
}
