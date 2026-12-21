package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/sandbox/offload/DebugOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "buildRpcCall", "Lcom/openminis/app/sandbox/offload/DebugOffloadHandler$RpcCall;", "sub", "", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "buildExecForwarder", "Lorg/json/JSONObject;", "rest", "", "postJsonRpc", "method", "params", "readHttpResponse", "input", "Ljava/io/BufferedInputStream;", "RpcCall", "BadArgsException", "ConnectionRefused", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugOffloadHandler implements NativeOffloadHandler {
    public static final int $stable = 0;
    private static final int DEBUG_SERVER_PORT = 5321;
    private static final String HELP = "minis-debug — CLI for the in-app DebugServer JSON-RPC (debug builds only)\n\nUsage:\n  minis-debug <subcommand> [options]\n\nSUBCOMMANDS:\n  discover                           List all registered RPC methods (rpc.discover)\n  appInfo                            Show platform / SDK / build info (debug.appInfo)\n  screenshot [--scale N]             Capture foreground Activity (debug.screenshot)\n\n  ls [path] [--recursive] [--maxDepth N]\n                                     List a path inside the PRoot rootfs (debug.ls)\n  read <path> [--offset N] [--limit N] [--base64]\n                                     Read a file from PRoot rootfs (debug.readFile)\n  write <path> --content <text> [--encoding utf8|base64]\n                                     Write a file inside PRoot rootfs (debug.writeFile)\n  exec <command...>                  Run a shell command via debug.shellExecute\n\nAndroid-only (DEBUG_ONLY_METHODS in DebugMethodRegistry):\n  shizuku <argv...>                  Invoke android-shizuku-cli (debug.shizuku.exec)\n  model-use <argv...>                Invoke omega-model-use (debug.modelUse.exec)\n\nEscape hatch (for any method not listed above):\n  call <method> [--params '<json>']  Invoke an arbitrary registered method\n\nGLOBAL OPTIONS:\n  --help, -h                         Show this help\n  --compact                          Minimize JSON output\n  -q, --quiet                        Output only the data/error field of the\n                                     iOS-style envelope (when present)\n\nEXAMPLES:\n  minis-debug discover\n  minis-debug appInfo\n  minis-debug ls /sdcard --recursive --maxDepth 2\n  minis-debug read /etc/passwd --offset 0 --limit 100\n  minis-debug exec uname -a\n  minis-debug call debug.logs.list --params '{}'\n\nThe handler talks to 127.0.0.1:5321 (DebugServer). If the server\nisn't running you'll see `debug_server_unreachable` — Release builds don't\nship this command at all.\n";
    private static final String TAG = "DebugOffload";
    private static final int TIMEOUT_MS = 30000;
    private static final Set<String> BOOLEAN_FLAGS = SetsKt.setOf((Object[]) new String[]{"recursive", "base64"});

    public DebugOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        JSONObject obj;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), BOOLEAN_FLAGS);
        if (request.getArgv().size() <= 1 || (args.hasFlag("h", "help") && args.getPositional().isEmpty())) {
            return new NativeOffloadResult(request.getArgv().size() > 1 ? 0 : 2, HELP);
        }
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        String sub = (String) CollectionsKt.getOrNull(args.getPositional(), 0);
        if (sub == null) {
            return new NativeOffloadResult(2, HELP);
        }
        try {
            RpcCall rpc = buildRpcCall(sub, args);
            try {
                String response = postJsonRpc(rpc.getMethod(), rpc.getParams());
                try {
                    obj = new JSONObject(response);
                } catch (Exception e) {
                    obj = null;
                }
                boolean isError = obj != null && obj.has("error");
                return new NativeOffloadResult(isError ? 1 : 0, OffloadOutput.INSTANCE.formatBody(response, args) + StringUtils.LF);
            } catch (ConnectionRefused e2) {
                String body = new JSONObject().put("error", "debug_server_unreachable").put("message", "Debug server not running on 127.0.0.1:5321. Is this a debug build?").toString();
                Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
            } catch (SocketTimeoutException e3) {
                String body2 = new JSONObject().put("error", "debug_server_timeout").put("message", "Debug server did not respond within 30s.").toString();
                Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
            } catch (Throwable e4) {
                Log.w(TAG, "uncaught: " + e4.getMessage(), e4);
                JSONObject jSONObjectPut = new JSONObject().put("error", "internal");
                String message = e4.getMessage();
                if (message == null) {
                    message = e4.getClass().getSimpleName();
                }
                String body3 = jSONObjectPut.put("message", message).toString();
                Intrinsics.checkNotNullExpressionValue(body3, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body3, args) + StringUtils.LF);
            }
        } catch (BadArgsException e5) {
            return new NativeOffloadResult(2, "minis-debug " + sub + ": " + e5.getMessage() + StringUtils.LF);
        }
    }

    /* JADX INFO: compiled from: DebugOffloadHandler.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/sandbox/offload/DebugOffloadHandler$RpcCall;", "", "method", "", "params", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "getMethod", "()Ljava/lang/String;", "getParams", "()Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class RpcCall {
        private final String method;
        private final JSONObject params;

        public static /* synthetic */ RpcCall copy$default(RpcCall rpcCall, String str, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rpcCall.method;
            }
            if ((i & 2) != 0) {
                jSONObject = rpcCall.params;
            }
            return rpcCall.copy(str, jSONObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JSONObject getParams() {
            return this.params;
        }

        public final RpcCall copy(String method, JSONObject params) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new RpcCall(method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RpcCall)) {
                return false;
            }
            RpcCall rpcCall = (RpcCall) other;
            return Intrinsics.areEqual(this.method, rpcCall.method) && Intrinsics.areEqual(this.params, rpcCall.params);
        }

        public int hashCode() {
            return (this.method.hashCode() * 31) + this.params.hashCode();
        }

        public String toString() {
            return "RpcCall(method=" + this.method + ", params=" + this.params + ")";
        }

        public RpcCall(String method, JSONObject params) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            this.method = method;
            this.params = params;
        }

        public final String getMethod() {
            return this.method;
        }

        public final JSONObject getParams() {
            return this.params;
        }
    }

    /* JADX INFO: compiled from: DebugOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/DebugOffloadHandler$BadArgsException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class BadArgsException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadArgsException(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0207, code lost:
    
        if (r12.equals("modelUse") != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0225, code lost:
    
        if (r12.equals("model-use") != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0232, code lost:
    
        return new com.openminis.app.sandbox.offload.DebugOffloadHandler.RpcCall("debug.modelUse.exec", buildExecForwarder(r0, r13));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RpcCall buildRpcCall(String sub, OffloadArgs args) throws JSONException {
        JSONObject params;
        boolean z = true;
        List<String> listDrop = CollectionsKt.drop(args.getPositional(), 1);
        switch (sub.hashCode()) {
            case -2011793181:
                break;
            case -794273169:
                if (sub.equals("appInfo")) {
                    return new RpcCall("debug.appInfo", new JSONObject());
                }
                break;
            case -619047522:
                break;
            case -416447130:
                if (sub.equals("screenshot")) {
                    JSONObject p = new JSONObject();
                    Double d = args.getDouble("scale");
                    if (d != null) {
                        p.put("scale", d.doubleValue());
                    }
                    return new RpcCall("debug.screenshot", p);
                }
                break;
            case 3463:
                if (sub.equals("ls")) {
                    JSONObject p2 = new JSONObject();
                    String it = (String) CollectionsKt.firstOrNull((List) listDrop);
                    if (it != null) {
                        p2.put("path", it);
                    }
                    if (args.hasFlag("recursive")) {
                        p2.put("recursive", true);
                    }
                    Integer num = args.getInt("maxDepth");
                    if (num != null) {
                        p2.put("maxDepth", num.intValue());
                    }
                    return new RpcCall("debug.ls", p2);
                }
                break;
            case 3045982:
                if (sub.equals(NotificationCompat.CATEGORY_CALL)) {
                    String method = (String) CollectionsKt.firstOrNull((List) listDrop);
                    if (method == null) {
                        throw new BadArgsException("missing <method>");
                    }
                    String raw = args.get("params");
                    String str = raw;
                    if (str != null && !StringsKt.isBlank(str)) {
                        z = false;
                    }
                    if (!z) {
                        try {
                            params = new JSONObject(raw);
                        } catch (Exception e) {
                            throw new BadArgsException("--params must be a JSON object");
                        }
                        break;
                    } else {
                        params = new JSONObject();
                    }
                    return new RpcCall(method, params);
                }
                break;
            case 3127441:
                if (sub.equals("exec")) {
                    if (listDrop.isEmpty()) {
                        throw new BadArgsException("missing <command...>");
                    }
                    String command = CollectionsKt.joinToString$default(listDrop, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    JSONObject jSONObjectPut = new JSONObject().put(DshToolRegistry.COMMAND_TOOL, command);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return new RpcCall("debug.shellExecute", jSONObjectPut);
                }
                break;
            case 3496342:
                if (sub.equals("read")) {
                    String path = (String) CollectionsKt.firstOrNull((List) listDrop);
                    if (path == null) {
                        throw new BadArgsException("missing <path>");
                    }
                    JSONObject p3 = new JSONObject().put("path", path);
                    Integer num2 = args.getInt("offset");
                    if (num2 != null) {
                        p3.put("offset", num2.intValue());
                    }
                    Integer num3 = args.getInt("limit");
                    if (num3 != null) {
                        p3.put("limit", num3.intValue());
                    }
                    if (args.hasFlag("base64")) {
                        p3.put("base64", true);
                    }
                    Intrinsics.checkNotNull(p3);
                    return new RpcCall("debug.readFile", p3);
                }
                break;
            case 113399775:
                if (sub.equals("write")) {
                    String path2 = (String) CollectionsKt.firstOrNull((List) listDrop);
                    if (path2 == null) {
                        throw new BadArgsException("missing <path>");
                    }
                    String content = args.get("content");
                    if (content == null) {
                        throw new BadArgsException("missing --content <text>");
                    }
                    JSONObject p4 = new JSONObject().put("path", path2).put("content", content);
                    String it2 = args.get("encoding");
                    if (it2 != null) {
                        p4.put("encoding", it2);
                    }
                    Intrinsics.checkNotNull(p4);
                    return new RpcCall("debug.writeFile", p4);
                }
                break;
            case 273184745:
                if (sub.equals("discover")) {
                    return new RpcCall("rpc.discover", new JSONObject());
                }
                break;
            case 2061859993:
                if (sub.equals(Routes.SHIZUKU)) {
                    return new RpcCall("debug.shizuku.exec", buildExecForwarder(listDrop, args));
                }
                break;
        }
        throw new BadArgsException("unknown subcommand '" + sub + "' (try `minis-debug --help`)");
    }

    private final JSONObject buildExecForwarder(List<String> rest, OffloadArgs args) throws JSONException {
        JSONArray $this$buildExecForwarder_u24lambda_u247;
        String explicit = args.get("args");
        if (explicit != null) {
            try {
                $this$buildExecForwarder_u24lambda_u247 = new JSONArray(explicit);
            } catch (Exception e) {
                throw new BadArgsException("--args must be a JSON array of strings");
            }
        } else {
            $this$buildExecForwarder_u24lambda_u247 = new JSONArray();
            List<String> $this$forEach$iv = rest;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                $this$buildExecForwarder_u24lambda_u247.put(it);
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("args", $this$buildExecForwarder_u24lambda_u247);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: DebugOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/sandbox/offload/DebugOffloadHandler$ConnectionRefused;", "Ljava/io/IOException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ConnectionRefused extends IOException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionRefused(Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    private final String postJsonRpc(String method, JSONObject params) {
        String body = new JSONObject().put("jsonrpc", "2.0").put("id", 1).put("method", method).put("params", params).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        byte[] bodyBytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bodyBytes, "getBytes(...)");
        Socket socket = new Socket();
        try {
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", DEBUG_SERVER_PORT), 30000);
                socket.setSoTimeout(30000);
                OutputStream out = socket.getOutputStream();
                Intrinsics.checkNotNullExpressionValue(out, "getOutputStream(...)");
                StringBuilder $this$postJsonRpc_u24lambda_u248 = new StringBuilder();
                $this$postJsonRpc_u24lambda_u248.append("POST / HTTP/1.1\r\n");
                $this$postJsonRpc_u24lambda_u248.append("Host: 127.0.0.1:5321\r\n");
                $this$postJsonRpc_u24lambda_u248.append("Content-Type: application/json\r\n");
                $this$postJsonRpc_u24lambda_u248.append("Content-Length: " + bodyBytes.length + "\r\n");
                $this$postJsonRpc_u24lambda_u248.append("Connection: close\r\n");
                $this$postJsonRpc_u24lambda_u248.append("\r\n");
                byte[] req = $this$postJsonRpc_u24lambda_u248.toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(req, "getBytes(...)");
                out.write(req);
                out.write(bodyBytes);
                out.flush();
                String httpResponse = readHttpResponse(new BufferedInputStream(socket.getInputStream()));
                try {
                    socket.close();
                } catch (Throwable th) {
                }
                return httpResponse;
            } catch (ConnectException e) {
                throw new ConnectionRefused(e);
            }
        } catch (Throwable th2) {
            try {
                socket.close();
            } catch (Throwable th3) {
            }
            throw th2;
        }
    }

    private final String readHttpResponse(BufferedInputStream input) throws IOException {
        ByteArrayOutputStream headerBuf = new ByteArrayOutputStream();
        int prev = -1;
        int prev2 = -1;
        int prev3 = -1;
        while (true) {
            int b = input.read();
            if (b == -1) {
                throw new IOException("debug server closed connection before headers complete");
            }
            headerBuf.write(b);
            if (prev3 != 13 || prev2 != 10 || prev != 13 || b != 10) {
                prev3 = prev2;
                prev2 = prev;
                prev = b;
            } else {
                String headerText = headerBuf.toString(ACRAConstants.UTF8);
                int contentLength = -1;
                Intrinsics.checkNotNull(headerText);
                for (String line : StringsKt.split$default((CharSequence) headerText, new String[]{"\r\n"}, false, 0, 6, (Object) null)) {
                    int idx = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                    if (idx > 0) {
                        String strSubstring = line.substring(0, idx);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (StringsKt.equals(strSubstring, HttpHeaders.CONTENT_LENGTH, true)) {
                            String strSubstring2 = line.substring(idx + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) strSubstring2).toString());
                            contentLength = intOrNull != null ? intOrNull.intValue() : -1;
                        }
                    }
                }
                if (contentLength < 0) {
                    ByteArrayOutputStream rest = new ByteArrayOutputStream();
                    byte[] buf = new byte[4096];
                    while (true) {
                        int n = input.read(buf);
                        if (n > 0) {
                            rest.write(buf, 0, n);
                        } else {
                            String string = rest.toString(ACRAConstants.UTF8);
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return string;
                        }
                    }
                } else {
                    byte[] bodyBuf = new byte[contentLength];
                    int read = 0;
                    while (read < contentLength) {
                        int n2 = input.read(bodyBuf, read, contentLength - read);
                        if (n2 < 0) {
                            throw new IOException("debug server closed connection at " + read + " / " + contentLength + " bytes");
                        }
                        read += n2;
                    }
                    return new String(bodyBuf, Charsets.UTF_8);
                }
            }
        }
    }
}
