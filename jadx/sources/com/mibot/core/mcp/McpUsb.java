package com.mibot.core.mcp;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteTaskApi;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpUsb.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ>\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/mcp/McpUsb;", "", "<init>", "()V", "INFO_FILE", "", "SCRIPT", "pretty", "Lkotlinx/serialization/json/Json;", "info", "port", "", HelperHandoff.KEY_TOKEN, "boot", "forward", "script", "scriptPath", "helperScript", "infoPath", "component", "onAction", "offAction", "quote", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpUsb {
    public static final String INFO_FILE = "mcp-usb.json";
    public static final String SCRIPT = "connect-computer.sh";
    public static final McpUsb INSTANCE = new McpUsb();
    private static final Json pretty = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.mcp.McpUsb$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return McpUsb.pretty$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    private McpUsb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pretty$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setPrettyPrint(true);
        return Unit.INSTANCE;
    }

    public final String info(int port, final String token, String boot) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(boot, "boot");
        Json json = pretty;
        KSerializer<JsonObject> kSerializerSerializer = JsonObject.INSTANCE.serializer();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "api_version", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "api_url", "http://127.0.0.1:" + port + RemoteTaskApi.ROOT);
        JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_TRANSPORT, "streamable-http");
        JsonElementBuildersKt.put(builder$iv, ImagesContract.URL, "http://127.0.0.1:" + port + McpRpc.PATH);
        JsonElementBuildersKt.putJsonObject(builder$iv, "headers", new Function1() { // from class: com.mibot.core.mcp.McpUsb$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpUsb.info$lambda$2$lambda$1(token, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(builder$iv, HelperHandoff.KEY_TOKEN, token);
        JsonElementBuildersKt.put(builder$iv, "port", Integer.valueOf(port));
        JsonElementBuildersKt.put(builder$iv, "forward", INSTANCE.forward(port));
        JsonElementBuildersKt.put(builder$iv, "boot", boot);
        Unit unit = Unit.INSTANCE;
        return json.encodeToString(kSerializerSerializer, builder$iv.build()) + StringUtils.LF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit info$lambda$2$lambda$1(String $token, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HttpHeaders.AUTHORIZATION, "Bearer " + $token);
        return Unit.INSTANCE;
    }

    public final String forward(int port) {
        return "adb forward tcp:" + port + " tcp:" + port;
    }

    public final String script(String scriptPath, String helperScript, String infoPath, String component, String onAction, String offAction, int port) {
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        Intrinsics.checkNotNullParameter(helperScript, "helperScript");
        Intrinsics.checkNotNullParameter(infoPath, "infoPath");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(offAction, "offAction");
        String again = "adb shell sh " + scriptPath;
        return StringsKt.trimMargin$default("\n            |#!/system/bin/sh\n            |# Written by Mika. Lets AI tools on a computer use Mika over USB: " + again + "   (turn off: " + again + " off)\n            |if [ \"$(id -u)\" != \"2000\" ]; then\n            |  echo \"Run this from a computer over USB: " + again + "\"\n            |  exit 1\n            |fi\n            |info=" + quote(infoPath) + "\n            |if [ \"$1\" = \"off\" ]; then\n            |  out=$(am start-foreground-service -n " + quote(component) + " -a " + quote(offAction) + " 2>&1)\n            |  case \"$out\" in *rror*|*xception*) echo \"$out\"; exit 1 ;; esac\n            |  i=0\n            |  while [ -f \"$info\" ]; do\n            |    i=$((i + 1))\n            |    if [ $i -gt 10 ]; then echo \"Omega did not confirm. Open Omega > Settings > Computer access (MCP) and turn off USB there.\"; exit 1; fi\n            |    sleep 1\n            |  done\n            |  echo \"Computer access over USB is off. The old token no longer works.\"\n            |  exit 0\n            |fi\n            |if [ -f " + quote(helperScript) + " ]; then\n            |  sh " + quote(helperScript) + " || echo \"Phone control is not ready yet; tasks that operate apps wait until it is.\"\n            |fi\n            |boot=$(settings get global boot_count 2>/dev/null)\n            |out=$(am start-foreground-service -n " + quote(component) + " -a " + quote(onAction) + " 2>&1)\n            |case \"$out\" in *rror*|*xception*) echo \"$out\"; echo \"Is Omega installed and up to date?\"; exit 1 ;; esac\n            |i=0\n            |until grep -q \"\\\"boot\\\": *\\\"$boot\\\"\" \"$info\" 2>/dev/null; do\n            |  i=$((i + 1))\n            |  if [ $i -gt 15 ]; then echo \"Omega did not open the connection. Open Omega > Settings > Computer access (MCP) to see why, then run this again.\"; exit 1; fi\n            |  sleep 1\n            |done\n            |echo \"Computer access over USB is on. On the computer, run: " + forward(port) + "\"\n            |echo \"Then add this MCP server (Streamable HTTP) to your AI tool:\"\n            |cat \"$info\"\n            |", null, 1, null);
    }

    private final String quote(String s) {
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }
}
