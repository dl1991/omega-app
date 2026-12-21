package com.openminis.app.debug;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.mcp.McpRpc;
import com.openminis.app.MinisApp;
import com.openminis.app.backup.remote.RcloneBridge;
import com.openminis.app.browser.BrowserAction;
import com.openminis.app.browser.BrowserActionInput;
import com.openminis.app.browser.BrowserActionResult;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserUseManager;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.network.NetworkDiagnostics;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.NetworkSecrets;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.NetworkSettingsStore;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.network.SocksEndpoint;
import com.openminis.app.network.TailscaleNode;
import com.openminis.app.network.TailscalePathMonitor;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetDebugMethods.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u001e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0019J6\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0002J4\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0001H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/openminis/app/debug/NetDebugMethods;", "", "<init>", "()V", "names", "", "", "getNames", "()Ljava/util/Set;", "dispatch", "context", "Landroid/content/Context;", "method", "params", "Lorg/json/JSONObject;", "(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeClient", "Lokhttp3/OkHttpClient;", "getProbeClient", "()Lokhttp3/OkHttpClient;", "probeClient$delegate", "Lkotlin/Lazy;", "httpGet", "state", Routes.SETTINGS, "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "Lcom/openminis/app/debug/DebugMethodRegistry$MethodSpec;", HintConstants.AUTOFILL_HINT_NAME, "description", "", "Lcom/openminis/app/debug/DebugMethodRegistry$ParamSpec;", "returns", "example", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "required", "", "default", "specs", "getSpecs", "()Ljava/util/List;", "specs$delegate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetDebugMethods {
    public static final NetDebugMethods INSTANCE = new NetDebugMethods();
    private static final Set<String> names = SetsKt.setOf((Object[]) new String[]{"debug.net.tsStart", "debug.net.tsStatus", "debug.net.tsRoutes", "debug.net.tsStop", "debug.net.tsLogout", "debug.net.tsDialTest", "debug.net.tsInterfaces", "debug.net.rcloneInfo", "debug.net.settings", "debug.net.probe", "debug.net.decide", "debug.net.entryStatus", "debug.net.diagnose", "debug.net.restoreDirect", "debug.net.resume", "debug.net.httpGet", "debug.net.rcloneProbe", "debug.net.browserOpen", "debug.net.killEntry", "debug.net.xparent", "debug.net.bringForward"});

    /* JADX INFO: renamed from: probeClient$delegate, reason: from kotlin metadata */
    private static final Lazy probeClient = LazyKt.lazy(new Function0() { // from class: com.openminis.app.debug.NetDebugMethods$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetDebugMethods.probeClient_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: specs$delegate, reason: from kotlin metadata */
    private static final Lazy specs = LazyKt.lazy(new Function0() { // from class: com.openminis.app.debug.NetDebugMethods$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetDebugMethods.specs_delegate$lambda$8();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.debug.NetDebugMethods$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.NetDebugMethods", f = "NetDebugMethods.kt", i = {}, l = {36}, m = "dispatch", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetDebugMethods.this.dispatch(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.NetDebugMethods$settings$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.NetDebugMethods", f = "NetDebugMethods.kt", i = {0, 1}, l = {214, 217}, m = Routes.SETTINGS, n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C15921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15921(Continuation<? super C15921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetDebugMethods.this.settings(null, null, this);
        }
    }

    private NetDebugMethods() {
    }

    public final Set<String> getNames() {
        return names;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.NetDebugMethods$dispatch$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetDebugMethods.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.NetDebugMethods$dispatch$2", f = "NetDebugMethods.kt", i = {1, 2, 2, 3}, l = {71, 113, 117, 150, 154, TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {KnowledgeIndex.APP, KnowledgeIndex.APP, "r", "delayMs"}, s = {"L$0", "L$0", "L$1", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $method;
        final /* synthetic */ JSONObject $params;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Context context, JSONObject jSONObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$method = str;
            this.$context = context;
            this.$params = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$method, this.$context, this.$params, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:123:0x0356 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:124:0x0357  */
        /* JADX WARN: Code duplicated, block: B:127:0x0390 A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:133:0x03a4 A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x03ae A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:142:0x03c2 A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:145:0x03d8 A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:149:0x03f8 A[Catch: NodeException -> 0x005a, TryCatch #3 {NodeException -> 0x005a, blocks: (B:7:0x001f, B:258:0x0719, B:8:0x0024, B:33:0x00aa, B:11:0x002f, B:296:0x082d, B:14:0x003f, B:125:0x035a, B:127:0x0390, B:129:0x0396, B:131:0x039c, B:134:0x03a6, B:136:0x03ae, B:138:0x03b4, B:140:0x03ba, B:143:0x03c4, B:145:0x03d8, B:147:0x03de, B:150:0x03fa, B:149:0x03f8, B:142:0x03c2, B:133:0x03a4, B:17:0x004a, B:18:0x0051), top: B:317:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:310:0x0890  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, RPCException {
            TailscaleNode.NodeException nodeException;
            Object obj2;
            String str;
            long j;
            Object obj3;
            Object obj4;
            Object obj5;
            Object objM13175constructorimpl;
            Object message;
            Object obj6;
            JSONArray jSONArrayOptJSONArray;
            MinisApp minisApp;
            Object obj7;
            Object obj8;
            Object obj9;
            BrowserActionResult browserActionResult;
            BrowserActionResult browserActionResult2;
            Object obj10;
            BrowserTabPool.Tab tab;
            String value;
            String value2;
            SocksEndpoint socksEndpointEndpoint;
            Object obj11;
            Integer httpPort;
            BrowserUseManager manager;
            StateFlow<String> pageTitle;
            BrowserUseManager manager2;
            StateFlow<String> currentURL;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            try {
                                String str2 = this.$method;
                                obj2 = obj;
                                switch (str2.hashCode()) {
                                    case -2105839147:
                                        if (str2.equals("debug.net.tsLogout")) {
                                            TailscaleNode.INSTANCE.logout();
                                            return new JSONObject().put("loggedOut", true);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -2034344001:
                                        if (str2.equals("debug.net.bringForward")) {
                                            str = "delayMs";
                                            long jCoerceIn = RangesKt.coerceIn(this.$params.optLong(str, 5000L), 0L, 60000L);
                                            this.J$0 = jCoerceIn;
                                            this.label = 4;
                                            if (DelayKt.delay(jCoerceIn, this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            j = jCoerceIn;
                                            obj3 = obj2;
                                            NetworkHub.INSTANCE.bringAppForward$app_githubDebug();
                                            return new JSONObject().put("called", true).put(str, j);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1933642859:
                                        if (str2.equals("debug.net.tsRoutes")) {
                                            return TailscaleNode.INSTANCE.routes();
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1900991427:
                                        if (str2.equals("debug.net.tsStatus")) {
                                            JSONObject jSONObjectStatus = TailscaleNode.INSTANCE.status();
                                            File fileStateDirectory = TailscaleNode.INSTANCE.stateDirectory(this.$context);
                                            jSONObjectStatus.put("stateDir", "noBackupFiles/tailscale");
                                            String[] list = fileStateDirectory.list();
                                            List listSorted = list != null ? ArraysKt.sorted(list) : null;
                                            if (listSorted == null) {
                                                listSorted = CollectionsKt.emptyList();
                                            }
                                            jSONObjectStatus.put("stateFiles", new JSONArray((Collection) listSorted));
                                            return jSONObjectStatus;
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1656863916:
                                        if (str2.equals("debug.net.decide")) {
                                            TailscaleNode tailscaleNode = TailscaleNode.INSTANCE;
                                            String strOptString = this.$params.optString("tag");
                                            if (strOptString.length() == 0) {
                                                strOptString = "default";
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                                            String str3 = strOptString;
                                            String strOptString2 = this.$params.optString("host");
                                            if (strOptString2.length() == 0) {
                                                throw new RPCException(McpRpc.INVALID_PARAMS, "host is required");
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strOptString2, "ifEmpty(...)");
                                            return tailscaleNode.decide(str3, strOptString2);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1409085083:
                                        if (str2.equals("debug.net.rcloneInfo")) {
                                            RcloneBridge.INSTANCE.initializeIfNeeded();
                                            return new JSONObject().put("version", RcloneBridge.INSTANCE.smokeTest()).put("backends", new JSONArray((Collection) RcloneBridge.INSTANCE.supportedBackends()));
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1255567335:
                                        if (str2.equals("debug.net.resume")) {
                                            NetworkHub.INSTANCE.resume();
                                            this.label = 6;
                                            if (NetworkHub.INSTANCE.awaitIdle(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            obj4 = obj2;
                                            return NetDebugMethods.INSTANCE.state();
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -1186333939:
                                        if (str2.equals("debug.net.tsStop")) {
                                            TailscaleNode.INSTANCE.stop();
                                            return new JSONObject().put("stopped", true);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -952733032:
                                        if (str2.equals("debug.net.entryStatus")) {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("entry", TailscaleNode.INSTANCE.getEntryTouched() ? TailscaleNode.INSTANCE.entryStatus() : new JSONObject().put(MainScreenWatch.KEY_LISTENING, false).put("touched", false));
                                            jSONObject.put("runtime", NetworkRuntime.INSTANCE.getSnapshot().toString());
                                            JSONObject jSONObject2 = new JSONObject();
                                            List listListOf = CollectionsKt.listOf("default");
                                            EnumEntries<NetworkScope> entries = NetworkScope.getEntries();
                                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                                            Iterator<NetworkScope> it = entries.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(it.next().getTag());
                                                jSONObject = jSONObject;
                                            }
                                            JSONObject jSONObject3 = jSONObject;
                                            for (String str4 : CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList)) {
                                                SocksEndpoint socksEndpointEndpoint2 = NetworkRuntime.INSTANCE.endpoint(str4);
                                                if (socksEndpointEndpoint2 == null || (obj5 = "127.0.0.1:" + socksEndpointEndpoint2.getPort()) == null) {
                                                    obj5 = JSONObject.NULL;
                                                }
                                                jSONObject2.put(str4, obj5);
                                            }
                                            Unit unit = Unit.INSTANCE;
                                            jSONObject.put("endpoints", jSONObject2);
                                            return jSONObject3;
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -810649307:
                                        if (str2.equals("debug.net.tsInterfaces")) {
                                            return new JSONObject().put("interfaces", TailscalePathMonitor.INSTANCE.interfacesJson$app_githubDebug());
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -734703036:
                                        if (str2.equals("debug.net.probe")) {
                                            TailscaleNode tailscaleNode2 = TailscaleNode.INSTANCE;
                                            String strOptString3 = this.$params.optString("tag");
                                            if (strOptString3.length() == 0) {
                                                strOptString3 = "default";
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strOptString3, "ifEmpty(...)");
                                            String str5 = strOptString3;
                                            String strOptString4 = this.$params.optString("address");
                                            if (strOptString4.length() == 0) {
                                                throw new RPCException(McpRpc.INVALID_PARAMS, "address (host:port) is required");
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strOptString4, "ifEmpty(...)");
                                            return tailscaleNode2.probe(str5, strOptString4, this.$params.optInt("timeoutMs", 8000));
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -725372455:
                                        if (str2.equals("debug.net.rcloneProbe")) {
                                            String strOptString5 = this.$params.optString("fs");
                                            JSONObject jSONObject4 = this.$params;
                                            if (strOptString5.length() == 0) {
                                                String strOptString6 = jSONObject4.optString(ImagesContract.URL);
                                                if (strOptString6.length() == 0) {
                                                    throw new RPCException(McpRpc.INVALID_PARAMS, "url or fs is required");
                                                }
                                                strOptString5 = ":webdav,url='" + strOptString6 + "':";
                                            }
                                            String str6 = strOptString5;
                                            RcloneBridge.INSTANCE.initializeIfNeeded();
                                            RcloneBridge.INSTANCE.applyNetworkProxy();
                                            long jNanoTime = System.nanoTime();
                                            try {
                                                Result.Companion companion = Result.INSTANCE;
                                                objM13175constructorimpl = Result.m13175constructorimpl(RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", str6), TuplesKt.to("remote", ""))));
                                                break;
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                            Object obj12 = objM13175constructorimpl;
                                            JSONObject jSONObjectPut = new JSONObject().put("ms", (System.nanoTime() - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS)).put("ok", Result.m13182isSuccessimpl(obj12));
                                            Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(obj12);
                                            if (thM13178exceptionOrNullimpl == null || (message = thM13178exceptionOrNullimpl.getMessage()) == null) {
                                                message = JSONObject.NULL;
                                            }
                                            JSONObject jSONObjectPut2 = jSONObjectPut.put("error", message);
                                            JSONObject jSONObject5 = (JSONObject) (Result.m13181isFailureimpl(obj12) ? null : obj12);
                                            IntRange intRangeUntil = RangesKt.until(0, (jSONObject5 == null || (jSONArrayOptJSONArray = jSONObject5.optJSONArray("list")) == null) ? 0 : jSONArrayOptJSONArray.length());
                                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                            Iterator<Integer> it2 = intRangeUntil.iterator();
                                            while (it2.hasNext()) {
                                                int iNextInt = ((IntIterator) it2).nextInt();
                                                Object obj13 = Result.m13181isFailureimpl(obj12) ? null : obj12;
                                                Intrinsics.checkNotNull(obj13);
                                                JSONArray jSONArrayOptJSONArray2 = ((JSONObject) obj13).optJSONArray("list");
                                                Intrinsics.checkNotNull(jSONArrayOptJSONArray2);
                                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(iNextInt);
                                                arrayList2.add(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("Name") : null);
                                            }
                                            JSONObject jSONObjectPut3 = jSONObjectPut2.put("names", new JSONArray((Collection) arrayList2));
                                            SocksEndpoint socksEndpointEndpoint3 = NetworkRuntime.INSTANCE.endpoint(NetworkScope.BACKUP.getTag());
                                            if (socksEndpointEndpoint3 == null || (obj6 = "127.0.0.1:" + socksEndpointEndpoint3.getPort()) == null) {
                                                obj6 = JSONObject.NULL;
                                            }
                                            return jSONObjectPut3.put("backupEndpoint", obj6);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -588563162:
                                        if (str2.equals("debug.net.browserOpen")) {
                                            String strOptString7 = this.$params.optString(ImagesContract.URL);
                                            if (strOptString7.length() == 0) {
                                                throw new RPCException(McpRpc.INVALID_PARAMS, "url is required");
                                            }
                                            String str7 = strOptString7;
                                            Context applicationContext = this.$context.getApplicationContext();
                                            MinisApp minisApp2 = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                                            if (minisApp2 == null) {
                                                throw new RPCException(-32000, "MinisApp not initialized");
                                            }
                                            MinisApp minisApp3 = minisApp2;
                                            this.L$0 = minisApp3;
                                            this.label = 2;
                                            Object objExecute$default = BrowserTabPool.execute$default(minisApp3.getSharedBrowserTabPool(), new BrowserActionInput(BrowserAction.NEW_TAB, str7, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, false, null, 8388604, null), false, "debug-net", this, 2, null);
                                            if (objExecute$default == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            minisApp = minisApp3;
                                            obj7 = objExecute$default;
                                            browserActionResult = (BrowserActionResult) obj7;
                                            this.L$0 = minisApp;
                                            this.L$1 = browserActionResult;
                                            this.label = 3;
                                            if (DelayKt.delay(this.$params.optLong("waitMs", 4000L), this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            browserActionResult2 = browserActionResult;
                                            obj10 = obj2;
                                            tab = (BrowserTabPool.Tab) CollectionsKt.lastOrNull((List) minisApp.getSharedBrowserTabPool().getTabs().getValue());
                                            JSONObject jSONObjectPut4 = new JSONObject().put("result", StringsKt.take(browserActionResult2.getText(), 200)).put("success", browserActionResult2.getSuccess());
                                            if (tab != null || (manager2 = tab.getManager()) == null || (currentURL = manager2.getCurrentURL()) == null || (value = currentURL.getValue()) == null) {
                                                value = JSONObject.NULL;
                                            }
                                            JSONObject jSONObjectPut5 = jSONObjectPut4.put(ImagesContract.URL, value);
                                            if (tab != null || (manager = tab.getManager()) == null || (pageTitle = manager.getPageTitle()) == null || (value2 = pageTitle.getValue()) == null) {
                                                value2 = JSONObject.NULL;
                                            }
                                            JSONObject jSONObjectPut6 = jSONObjectPut5.put(ChatSearchUnits.TITLE, value2);
                                            socksEndpointEndpoint = NetworkRuntime.INSTANCE.endpoint(NetworkScope.BROWSER.getTag());
                                            if (socksEndpointEndpoint != null || (httpPort = socksEndpointEndpoint.getHttpPort()) == null || (obj11 = "127.0.0.1:" + httpPort.intValue()) == null) {
                                                obj11 = JSONObject.NULL;
                                            }
                                            return jSONObjectPut6.put("browserEndpoint", obj11);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case -122808510:
                                        if (str2.equals("debug.net.httpGet")) {
                                            return NetDebugMethods.INSTANCE.httpGet(this.$params);
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 382896810:
                                        if (str2.equals("debug.net.diagnose")) {
                                            return Intrinsics.areEqual(this.$params.optString("engine"), "go") ? TailscaleNode.INSTANCE.goDiagnose(this.$params.optInt("timeoutMs", 8000)) : NetworkDiagnostics.INSTANCE.run(this.$context).toJson();
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 495478856:
                                        if (str2.equals("debug.net.killEntry")) {
                                            TailscaleNode.INSTANCE.stopEntry();
                                            return new JSONObject().put("killed", true).put("runtime", NetworkRuntime.INSTANCE.getSnapshot().toString());
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 1060373686:
                                        if (str2.equals("debug.net.xparent")) {
                                            JSONObject jSONObject6 = new JSONObject();
                                            if (this.$params.optBoolean("stopListener")) {
                                                TailscaleNode.INSTANCE.xparentStop();
                                            }
                                            ShellTransparentNet.awaitIdle$default(ShellTransparentNet.INSTANCE, 0L, 1, null);
                                            String routesPath = ShellTransparentNet.INSTANCE.getRoutesPath();
                                            File file = routesPath != null ? new File(routesPath) : null;
                                            Object obj14 = routesPath;
                                            if (routesPath == null) {
                                                obj14 = JSONObject.NULL;
                                            }
                                            jSONObject6.put("routesPath", obj14);
                                            jSONObject6.put("routes", file != null && file.exists() ? new Regex("(?m)^pass .*$").replace(FilesKt.readText$default(file, null, 1, null), "pass <redacted>") : JSONObject.NULL);
                                            jSONObject6.put(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, TailscaleNode.INSTANCE.getEntryTouched() ? TailscaleNode.INSTANCE.xparentStatus() : new JSONObject().put("port4", 0));
                                            return jSONObject6;
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 1249968557:
                                        if (str2.equals("debug.net.tsDialTest")) {
                                            String strOptString8 = this.$params.optString("address");
                                            if (strOptString8.length() == 0) {
                                                throw new RPCException(McpRpc.INVALID_PARAMS, "address (host:port) is required");
                                            }
                                            String str8 = strOptString8;
                                            TailscaleNode tailscaleNode3 = TailscaleNode.INSTANCE;
                                            Intrinsics.checkNotNull(str8);
                                            return new JSONObject().put("address", str8).put("ms", tailscaleNode3.dialTest(str8, this.$params.optInt("timeoutMs", 8000)));
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 1878340279:
                                        if (str2.equals("debug.net.tsStart")) {
                                            long jNanoTime2 = System.nanoTime();
                                            TailscaleNode tailscaleNode4 = TailscaleNode.INSTANCE;
                                            Context context = this.$context;
                                            String strOptString9 = this.$params.optString("authKey");
                                            if (strOptString9.length() == 0) {
                                                strOptString9 = null;
                                            }
                                            String str9 = strOptString9;
                                            String strOptString10 = this.$params.optString("hostname");
                                            if (strOptString10.length() == 0) {
                                                strOptString10 = "minis-android";
                                            }
                                            Intrinsics.checkNotNullExpressionValue(strOptString10, "ifEmpty(...)");
                                            tailscaleNode4.start(context, str9, strOptString10);
                                            TailscaleNode.INSTANCE.setAcceptRoutes(this.$params.optBoolean("acceptRoutes", false));
                                            return new JSONObject().put("started", true).put("ms", (System.nanoTime() - jNanoTime2) / ((long) DurationKt.NANOS_IN_MILLIS)).put(NotificationCompat.CATEGORY_STATUS, TailscaleNode.INSTANCE.status());
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 2056009999:
                                        if (str2.equals("debug.net.settings")) {
                                            this.label = 1;
                                            obj8 = NetDebugMethods.INSTANCE.settings(this.$context, this.$params, this);
                                            if (obj8 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            return (JSONObject) obj8;
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    case 2088529579:
                                        if (str2.equals("debug.net.restoreDirect")) {
                                            NetworkHub.INSTANCE.restoreDirect();
                                            this.label = 5;
                                            if (NetworkHub.INSTANCE.awaitIdle(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            obj9 = obj2;
                                            return NetDebugMethods.INSTANCE.state();
                                        }
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                    default:
                                        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + this.$method);
                                }
                            } catch (TailscaleNode.NodeException e) {
                                nodeException = e;
                                TailscaleNode tailscaleNode5 = TailscaleNode.INSTANCE;
                                String message2 = nodeException.getMessage();
                                throw new RPCException(-32000, tailscaleNode5.redact(message2 != null ? message2 : ""));
                            }
                        case 1:
                            obj8 = obj;
                            ResultKt.throwOnFailure(obj8);
                            obj2 = obj8;
                            return (JSONObject) obj8;
                        case 2:
                            obj7 = obj;
                            minisApp = (MinisApp) this.L$0;
                            ResultKt.throwOnFailure(obj7);
                            obj2 = obj7;
                            browserActionResult = (BrowserActionResult) obj7;
                            this.L$0 = minisApp;
                            this.L$1 = browserActionResult;
                            this.label = 3;
                            if (DelayKt.delay(this.$params.optLong("waitMs", 4000L), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            browserActionResult2 = browserActionResult;
                            obj10 = obj2;
                            tab = (BrowserTabPool.Tab) CollectionsKt.lastOrNull((List) minisApp.getSharedBrowserTabPool().getTabs().getValue());
                            JSONObject jSONObjectPut7 = new JSONObject().put("result", StringsKt.take(browserActionResult2.getText(), 200)).put("success", browserActionResult2.getSuccess());
                            if (tab != null) {
                                value = JSONObject.NULL;
                            } else {
                                value = JSONObject.NULL;
                            }
                            JSONObject jSONObjectPut8 = jSONObjectPut7.put(ImagesContract.URL, value);
                            if (tab != null) {
                                value2 = JSONObject.NULL;
                            } else {
                                value2 = JSONObject.NULL;
                            }
                            JSONObject jSONObjectPut9 = jSONObjectPut8.put(ChatSearchUnits.TITLE, value2);
                            socksEndpointEndpoint = NetworkRuntime.INSTANCE.endpoint(NetworkScope.BROWSER.getTag());
                            if (socksEndpointEndpoint != null) {
                                obj11 = JSONObject.NULL;
                            } else {
                                obj11 = JSONObject.NULL;
                            }
                            return jSONObjectPut9.put("browserEndpoint", obj11);
                        case 3:
                            obj10 = obj;
                            browserActionResult2 = (BrowserActionResult) this.L$1;
                            minisApp = (MinisApp) this.L$0;
                            ResultKt.throwOnFailure(obj10);
                            tab = (BrowserTabPool.Tab) CollectionsKt.lastOrNull((List) minisApp.getSharedBrowserTabPool().getTabs().getValue());
                            JSONObject jSONObjectPut10 = new JSONObject().put("result", StringsKt.take(browserActionResult2.getText(), 200)).put("success", browserActionResult2.getSuccess());
                            if (tab != null) {
                                value = JSONObject.NULL;
                            } else {
                                value = JSONObject.NULL;
                            }
                            JSONObject jSONObjectPut11 = jSONObjectPut10.put(ImagesContract.URL, value);
                            if (tab != null) {
                                value2 = JSONObject.NULL;
                            } else {
                                value2 = JSONObject.NULL;
                            }
                            JSONObject jSONObjectPut12 = jSONObjectPut11.put(ChatSearchUnits.TITLE, value2);
                            socksEndpointEndpoint = NetworkRuntime.INSTANCE.endpoint(NetworkScope.BROWSER.getTag());
                            if (socksEndpointEndpoint != null) {
                                obj11 = JSONObject.NULL;
                            } else {
                                obj11 = JSONObject.NULL;
                            }
                            return jSONObjectPut12.put("browserEndpoint", obj11);
                        case 4:
                            obj3 = obj;
                            j = this.J$0;
                            ResultKt.throwOnFailure(obj3);
                            str = "delayMs";
                            NetworkHub.INSTANCE.bringAppForward$app_githubDebug();
                            return new JSONObject().put("called", true).put(str, j);
                        case 5:
                            obj9 = obj;
                            ResultKt.throwOnFailure(obj9);
                            return NetDebugMethods.INSTANCE.state();
                        case 6:
                            obj4 = obj;
                            ResultKt.throwOnFailure(obj4);
                            return NetDebugMethods.INSTANCE.state();
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (TailscaleNode.NodeException e2) {
                    nodeException = e2;
                    TailscaleNode tailscaleNode6 = TailscaleNode.INSTANCE;
                    String message3 = nodeException.getMessage();
                    throw new RPCException(-32000, tailscaleNode6.redact(message3 != null ? message3 : ""));
                }
            } catch (TailscaleNode.NodeException e3) {
                nodeException = e3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dispatch(Context context, String method, JSONObject params, Continuation<Object> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(method, context, params, null);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    private final OkHttpClient getProbeClient() {
        return (OkHttpClient) probeClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient probeClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject httpGet(JSONObject params) throws JSONException, RPCException {
        Throwable th;
        String string;
        String strOptString = params.optString("tag");
        if (strOptString.length() == 0) {
            strOptString = "default";
        }
        String tag = strOptString;
        String strOptString2 = params.optString(ImagesContract.URL);
        if (strOptString2.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "url is required");
        }
        String url = strOptString2;
        OkHttpClient client = NetworkHttp.INSTANCE.client(tag, getProbeClient());
        boolean routed = client != getProbeClient();
        long t0 = System.nanoTime();
        try {
            try {
                Request.Builder builder = new Request.Builder();
                Intrinsics.checkNotNull(url);
                Response responseExecute = client.newCall(builder.url(url).build()).execute();
                try {
                    Response r = responseExecute;
                    try {
                        JSONObject jSONObjectPut = new JSONObject().put("tag", tag).put("viaEntry", routed).put("code", r.code()).put("ms", (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS));
                        Proxy proxy = client.proxy();
                        if (proxy == null || (string = proxy.toString()) == null) {
                            string = VoiceRole.NONE;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("proxy", string);
                        ResponseBody responseBodyBody = r.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("bodyStart", StringsKt.take(strString, 80));
                        CloseableKt.closeFinally(responseExecute, null);
                        Intrinsics.checkNotNull(jSONObjectPut3);
                        return jSONObjectPut3;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(responseExecute, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e) {
                e = e;
                t0 = t0;
                JSONObject jSONObjectPut4 = new JSONObject().put("tag", tag).put("viaEntry", routed).put("error", e.toString()).put("ms", (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS));
                Intrinsics.checkNotNull(jSONObjectPut4);
                return jSONObjectPut4;
            }
        } catch (Exception e2) {
            e = e2;
            JSONObject jSONObjectPut5 = new JSONObject().put("tag", tag).put("viaEntry", routed).put("error", e.toString()).put("ms", (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS));
            Intrinsics.checkNotNull(jSONObjectPut5);
            return jSONObjectPut5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject state() throws JSONException {
        JSONObject $this$state_u24lambda_u244 = new JSONObject();
        $this$state_u24lambda_u244.put(Routes.SETTINGS, new JSONObject(NetworkSettingsStore.INSTANCE.encode(NetworkHub.INSTANCE.getSettings().getValue())));
        Integer value = NetworkHub.INSTANCE.getEntryPort().getValue();
        if (value == null) {
            value = JSONObject.NULL;
        }
        $this$state_u24lambda_u244.put("entryPort", value);
        String value2 = NetworkHub.INSTANCE.getLastError().getValue();
        if (value2 == null) {
            value2 = JSONObject.NULL;
        }
        $this$state_u24lambda_u244.put("lastError", value2);
        $this$state_u24lambda_u244.put("tailscale", NetworkHub.INSTANCE.getTailscale().getValue().getBackendState());
        $this$state_u24lambda_u244.put("runtime", NetworkRuntime.INSTANCE.getSnapshot().toString());
        return $this$state_u24lambda_u244;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object settings(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15921 c15921;
        NetDebugMethods netDebugMethods;
        NetDebugMethods netDebugMethods2;
        Object objM13175constructorimpl;
        NetDebugMethods netDebugMethods3;
        if (continuation instanceof C15921) {
            c15921 = (C15921) continuation;
            if ((c15921.label & Integer.MIN_VALUE) != 0) {
                c15921.label -= Integer.MIN_VALUE;
            } else {
                c15921 = new C15921(continuation);
            }
        } else {
            c15921 = new C15921(continuation);
        }
        Object $result = c15921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15921.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                netDebugMethods = this;
                String id = params.optString("proxyId");
                Intrinsics.checkNotNull(id);
                if ((id.length() > 0) && params.has("proxyPassword")) {
                    NetworkSecrets networkSecrets = NetworkSecrets.INSTANCE;
                    String strOptString = params.optString("proxyPassword");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    networkSecrets.setPassword(context, id, strOptString);
                }
                JSONObject patch = params.optJSONObject(Routes.SETTINGS);
                if (patch != null) {
                    JSONObject merged = new JSONObject(NetworkSettingsStore.INSTANCE.encode(NetworkHub.INSTANCE.getSettings().getValue()));
                    Iterator<String> itKeys = patch.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String k = itKeys.next();
                        merged.put(k, patch.get(k));
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Json json = NetworkSettingsStore.INSTANCE.getJson();
                        KSerializer<NetworkSettings> kSerializerSerializer = NetworkSettings.INSTANCE.serializer();
                        String string = merged.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        objM13175constructorimpl = Result.m13175constructorimpl((NetworkSettings) json.decodeFromString(kSerializerSerializer, string));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "settings did not decode as NetworkSettings: " + it.getMessage());
                    }
                    final NetworkSettings next = (NetworkSettings) objM13175constructorimpl;
                    NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.debug.NetDebugMethods$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NetDebugMethods.settings$lambda$7(next, (NetworkSettings) obj);
                        }
                    });
                    NetworkHub networkHub = NetworkHub.INSTANCE;
                    c15921.L$0 = netDebugMethods;
                    c15921.label = 1;
                    if (networkHub.awaitIdle(c15921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    netDebugMethods3 = netDebugMethods;
                    netDebugMethods = netDebugMethods3;
                    break;
                } else if (id.length() > 0) {
                    NetworkHub.apply$default(NetworkHub.INSTANCE, false, null, 3, null);
                    NetworkHub networkHub2 = NetworkHub.INSTANCE;
                    c15921.L$0 = netDebugMethods;
                    c15921.label = 2;
                    if (networkHub2.awaitIdle(c15921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    netDebugMethods2 = netDebugMethods;
                    netDebugMethods = netDebugMethods2;
                }
                return netDebugMethods.state();
            case 1:
                netDebugMethods3 = (NetDebugMethods) c15921.L$0;
                ResultKt.throwOnFailure($result);
                netDebugMethods = netDebugMethods3;
                return netDebugMethods.state();
            case 2:
                netDebugMethods2 = (NetDebugMethods) c15921.L$0;
                ResultKt.throwOnFailure($result);
                netDebugMethods = netDebugMethods2;
                return netDebugMethods.state();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings settings$lambda$7(NetworkSettings $next, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $next;
    }

    private final DebugMethodRegistry.MethodSpec spec(String name, String description, List<DebugMethodRegistry.ParamSpec> params, String returns, JSONObject example) {
        return new DebugMethodRegistry.MethodSpec(name, description, params, returns, example);
    }

    static /* synthetic */ DebugMethodRegistry.ParamSpec p$default(NetDebugMethods netDebugMethods, String str, String str2, boolean z, String str3, Object obj, int i, Object obj2) {
        if ((i & 16) != 0) {
            obj = null;
        }
        return netDebugMethods.p(str, str2, z, str3, obj);
    }

    private final DebugMethodRegistry.ParamSpec p(String name, String type, boolean required, String description, Object obj) {
        return new DebugMethodRegistry.ParamSpec(name, type, required, obj, description);
    }

    public final List<DebugMethodRegistry.MethodSpec> getSpecs() {
        return (List) specs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List specs_delegate$lambda$8() throws JSONException {
        NetDebugMethods netDebugMethods = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{p$default(INSTANCE, "authKey", "string", false, "Tailscale auth key (used once, never logged).", null, 16, null), INSTANCE.p("hostname", "string", false, "Node name in the tailnet.", "minis-android"), INSTANCE.p("acceptRoutes", "bool", false, "Accept subnet routes peers advertise.", false)});
        JSONObject jSONObjectPut = new JSONObject().put("hostname", "minis-android");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        NetDebugMethods netDebugMethods2 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf2 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{p$default(INSTANCE, "address", "string", true, "host:port (Tailscale IP or MagicDNS name).", null, 16, null), INSTANCE.p("timeoutMs", "int", false, "Dial timeout.", 8000)});
        JSONObject jSONObjectPut2 = new JSONObject().put("address", "100.64.0.1:22");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        NetDebugMethods netDebugMethods3 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf3 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{p$default(INSTANCE, Routes.SETTINGS, "object", false, "Partial NetworkSettings (tailscaleEnabled, hostname, acceptRoutes, exitNodeIP, defaultRoute, scopes, proxies, providerRoutes, forceDirect).", null, 16, null), p$default(INSTANCE, "proxyId", "string", false, "Proxy whose password to set.", null, 16, null), p$default(INSTANCE, "proxyPassword", "string", false, "The password (empty removes it).", null, 16, null)});
        JSONObject jSONObjectPut3 = new JSONObject().put(Routes.SETTINGS, new JSONObject().put("defaultRoute", "direct"));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        NetDebugMethods netDebugMethods4 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf4 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{INSTANCE.p("tag", "string", false, "default | shell | browser | mcp | backup | prov:<id>", "default"), p$default(INSTANCE, "address", "string", true, "host:port", null, 16, null), INSTANCE.p("timeoutMs", "int", false, "Timeout.", 8000)});
        JSONObject jSONObjectPut4 = new JSONObject().put("tag", "default").put("address", "example.com:443");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        NetDebugMethods netDebugMethods5 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf5 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{INSTANCE.p("tag", "string", false, "Policy tag.", "default"), p$default(INSTANCE, "host", "string", true, "Host name or IP.", null, 16, null)});
        JSONObject jSONObjectPut5 = new JSONObject().put("host", NetworkDiagnostics.ROUTE_PROBE_HOST);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
        NetDebugMethods netDebugMethods6 = INSTANCE;
        DebugMethodRegistry.ParamSpec[] paramSpecArr = {INSTANCE.p("engine", "string", false, "\"go\" = the Go checks, same JSON as iOS MinisNetDiagnose.", KnowledgeIndex.APP), INSTANCE.p("timeoutMs", "int", false, "Per-check timeout for engine=go.", 8000)};
        NetDebugMethods netDebugMethods7 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf6 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{INSTANCE.p("tag", "string", false, "Policy tag.", "default"), p$default(INSTANCE, ImagesContract.URL, "string", true, "URL to fetch.", null, 16, null)});
        JSONObject jSONObjectPut6 = new JSONObject().put("tag", Routes.MCP).put(ImagesContract.URL, "https://example.com/");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
        NetDebugMethods netDebugMethods8 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf7 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{p$default(INSTANCE, ImagesContract.URL, "string", true, "Page URL.", null, 16, null), INSTANCE.p("waitMs", "int", false, "How long to wait before reading the title.", 4000)});
        JSONObject jSONObjectPut7 = new JSONObject().put(ImagesContract.URL, "https://example.org/");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
        NetDebugMethods netDebugMethods9 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf8 = CollectionsKt.listOf(INSTANCE.p("delayMs", "int", false, "Wait before the call.", 5000));
        JSONObject jSONObjectPut8 = new JSONObject().put("delayMs", 5000);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
        NetDebugMethods netDebugMethods10 = INSTANCE;
        List<DebugMethodRegistry.ParamSpec> listListOf9 = CollectionsKt.listOf((Object[]) new DebugMethodRegistry.ParamSpec[]{p$default(INSTANCE, ImagesContract.URL, "string", false, "https URL to list (WebDAV).", null, 16, null), p$default(INSTANCE, "fs", "string", false, "Or an on-the-fly rclone remote, e.g. :sftp,host=…,user=…,pass=<obscured>: (SFTP / FTP follow the route through socks_proxy).", null, 16, null)});
        JSONObject jSONObjectPut9 = new JSONObject().put(ImagesContract.URL, "https://example.net/");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
        return CollectionsKt.listOf((Object[]) new DebugMethodRegistry.MethodSpec[]{netDebugMethods.spec("debug.net.tsStart", "Start the embedded Tailscale node (state in noBackupFiles/tailscale). Without authKey it waits for a browser login: tsStatus then carries authURL.", listListOf, "{started, ms, status}", jSONObjectPut), INSTANCE.spec("debug.net.tsStatus", "Node status: running, backendState, authURL, tailscaleIPs, dnsName, tailnet, peers, plus the state files present.", CollectionsKt.emptyList(), "{running, backendState, authURL?, tailscaleIPs, dnsName, tailnet, magicDNSSuffix, peers, stateDir, stateFiles}", new JSONObject()), INSTANCE.spec("debug.net.tsRoutes", "Prefixes reachable through the tailnet now (peers, accepted subnet routes, 0/0 with an exit node) and the MagicDNS suffix.", CollectionsKt.emptyList(), "{prefixes, magicDNSSuffix, exitNode, acceptRoutes}", new JSONObject()), INSTANCE.spec("debug.net.tsStop", "Stop the node (the login is kept).", CollectionsKt.emptyList(), "{stopped}", new JSONObject()), INSTANCE.spec("debug.net.tsLogout", "Sign the node out of the tailnet and stop it.", CollectionsKt.emptyList(), "{loggedOut}", new JSONObject()), netDebugMethods2.spec("debug.net.tsDialTest", "Dial host:port through the tailnet and report the time taken.", listListOf2, "{address, ms}", jSONObjectPut2), INSTANCE.spec("debug.net.tsInterfaces", "The interface list the app feeds the node (java.net.NetworkInterface), as pushed on each network change.", CollectionsKt.emptyList(), "{interfaces}", new JSONObject()), netDebugMethods3.spec("debug.net.settings", "Read Settings > Network, or merge a partial NetworkSettings JSON and apply it exactly as the UI would. proxyId + proxyPassword stores a proxy password in the encrypted store (never echoed).", listListOf3, "{settings, entryPort, lastError, tailscale, runtime}", jSONObjectPut3), netDebugMethods4.spec("debug.net.probe", "Dial host:port for a policy tag exactly as a client of the local entry would be routed, then close.", listListOf4, "{kind, route, ms} or {ok:false, error, kind, route}", jSONObjectPut4), netDebugMethods5.spec("debug.net.decide", "Where a connection from tag to host would go, without dialing.", listListOf5, "{kind, route}", jSONObjectPut5), INSTANCE.spec("debug.net.xparent", "Shell transparent forwarding (proot --xnet): the routes file (null = forwarding off, every connection direct) and the Go listener's ports and counters.", CollectionsKt.listOf(INSTANCE.p("stopListener", "bool", false, "Fault injection: stop the Go listener only, keeping the routes file.", false)), "{routesPath, routes, listener:{port4, port6, connections, failures}}", new JSONObject()), INSTANCE.spec("debug.net.entryStatus", "Local entry status, the published runtime snapshot and the endpoint each scope would get (null = direct).", CollectionsKt.emptyList(), "{entry, runtime, endpoints}", new JSONObject()), netDebugMethods6.spec("debug.net.diagnose", "Network Diagnostics: each stage (device network, DNS, direct, entry, Tailscale, tailnet, proxies, routes) with PASS/FAIL/WARN/SKIP and a reason. Redacted.", CollectionsKt.listOf((Object[]) paramSpecArr), "{failed, checks:[{name,result,detail}], text} | engine=go: {checks:[{name,status,detail,ms}], runtime}", new JSONObject()), INSTANCE.spec("debug.net.restoreDirect", "Restore Direct Connections: the module turns off at once (settings kept).", CollectionsKt.emptyList(), "{settings, entryPort, …}", new JSONObject()), INSTANCE.spec("debug.net.resume", "Turn the network settings back on after restoreDirect.", CollectionsKt.emptyList(), "{settings, entryPort, …}", new JSONObject()), netDebugMethods7.spec("debug.net.httpGet", "One OkHttp GET through the Settings > Network client for a tag (NetworkHttp.client): code, time, whether it went through the local entry.", listListOf6, "{tag, viaEntry, code, ms, proxy, bodyStart} or {error}", jSONObjectPut6), netDebugMethods8.spec("debug.net.browserOpen", "Open url in a new agent browser tab (owner debug-net) and report the title it reached - checks the Browser route end to end.", listListOf7, "{result, url, title, browserEndpoint}", jSONObjectPut7), netDebugMethods9.spec("debug.net.bringForward", "After delayMs, call the same bringAppForward() the Tailscale sign-in uses once the node is Running (tests Android's background-activity-launch rules with a Custom Tab on top).", listListOf8, "{called, delayMs}", jSONObjectPut8), INSTANCE.spec("debug.net.killEntry", "Fault injection: stop the local entry without telling the hub (as if it died). For testing fallback and recovery.", CollectionsKt.emptyList(), "{killed, runtime}", new JSONObject()), netDebugMethods10.spec("debug.net.rcloneProbe", "One rclone WebDAV listing of url through rclone's global HTTPProxy (the Backup route), without writing any config.", listListOf9, "{ok, error, ms, backupEndpoint}", jSONObjectPut9), INSTANCE.spec("debug.net.rcloneInfo", "rclone's core/version and linked backends (read-only; rclone shares the Go runtime with the Tailscale node).", CollectionsKt.emptyList(), "{version, backends}", new JSONObject())});
    }
}
