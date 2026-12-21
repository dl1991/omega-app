package com.mibot.cap.sandbox;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.a11y.LazyPhoneScreen;
import com.mibot.cap.web.WebDownloads;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.workspace.SandboxError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BridgeProtocol.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J°\u0001\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u00122*\u0010\u0014\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182,\b\u0002\u0010\u001a\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0012H\u0086@¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0000¢\u0006\u0002\b!J!\u0010\"\u001a\u00020\r2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d0\u0012¢\u0006\u0002\b%H\u0002J&\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u000f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010)\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeProtocol;", "", "<init>", "()V", "MAX_REQUEST", "", "MAX_PROGRESS", "readLine", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line;", "input", "Ljava/io/InputStream;", "max", "handle", "Lcom/mibot/cap/sandbox/BridgeReply;", "line", "", HelperHandoff.KEY_TOKEN, NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "share", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "phone", "onError", "", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanProgress", "s", "cleanProgress$app_githubDebug", "ok", "b", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "error", "code", "message", AppAfterTask.CLOSE, "Line", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BridgeProtocol {
    public static final int $stable = 0;
    public static final BridgeProtocol INSTANCE = new BridgeProtocol();
    public static final int MAX_PROGRESS = 300;
    public static final int MAX_REQUEST = 65536;

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.BridgeProtocol$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: BridgeProtocol.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.BridgeProtocol", f = "BridgeProtocol.kt", i = {0, 0, 1, 1}, l = {72, 89}, m = "handle", n = {"this", "onError", "this", "onError"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BridgeProtocol.this.handle(null, null, null, null, null, null, null, this);
        }
    }

    private BridgeProtocol() {
    }

    /* JADX INFO: compiled from: BridgeProtocol.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeProtocol$Line;", "", "Text", "TooLarge", "End", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line$End;", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line$Text;", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line$TooLarge;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Line {

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeProtocol$Line$Text;", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Text implements Line {
            public static final int $stable = 0;
            private final String text;

            public Text(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeProtocol$Line$TooLarge;", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TooLarge implements Line {
            public static final int $stable = 0;
            public static final TooLarge INSTANCE = new TooLarge();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TooLarge)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -316952697;
            }

            public String toString() {
                return "TooLarge";
            }

            private TooLarge() {
            }
        }

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeProtocol$Line$End;", "Lcom/mibot/cap/sandbox/BridgeProtocol$Line;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class End implements Line {
            public static final int $stable = 0;
            public static final End INSTANCE = new End();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof End)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1668886629;
            }

            public String toString() {
                return "End";
            }

            private End() {
            }
        }
    }

    public static /* synthetic */ Line readLine$default(BridgeProtocol bridgeProtocol, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 65536;
        }
        return bridgeProtocol.readLine(inputStream, i);
    }

    public final Line readLine(InputStream input, int max) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        while (true) {
            int b = input.read();
            if (b < 0) {
                return Line.End.INSTANCE;
            }
            if (b == 10) {
                String string = buf.toString(Charsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new Line.Text(string);
            }
            if (buf.size() >= max) {
                return Line.TooLarge.INSTANCE;
            }
            buf.write(b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object handle$default(BridgeProtocol bridgeProtocol, String str, String str2, Function1 function1, Function3 function3, Function0 function0, Function3 function4, Function1 function2, Continuation continuation, int i, Object obj) {
        Function3 function5;
        Function1 function6;
        if ((i & 32) == 0) {
            function5 = function4;
        } else {
            function5 = null;
        }
        if ((i & 64) == 0) {
            function6 = function2;
        } else {
            function6 = new Function1() { // from class: com.mibot.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BridgeProtocol.handle$lambda$0((Throwable) obj2);
                }
            };
        }
        return bridgeProtocol.handle(str, str2, function1, function3, function0, function5, function6, continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object handle(String line, String str, final Function1<? super String, Boolean> function1, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> function3, Function0<JsonObject> function0, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function4, Function1<? super Throwable, Unit> function2, Continuation<? super BridgeReply> continuation) {
        AnonymousClass1 anonymousClass1;
        BridgeProtocol bridgeProtocol;
        JsonObject jsonObject;
        String given;
        String p0;
        Function1<? super Throwable, Unit> function5;
        Object objInvoke;
        BridgeProtocol bridgeProtocol2;
        Function1<? super Throwable, Unit> function6;
        Object objInvoke2;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (anonymousClass2.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        bridgeProtocol = this;
                        byte[] bytes = line.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        if (bytes.length > 65536) {
                            return error$default(bridgeProtocol, WebDownloads.TOO_LARGE, null, true, 2, null);
                        }
                        try {
                            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(line);
                            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                            break;
                        } catch (SerializationException e) {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            return error$default(bridgeProtocol, "bad_request", null, true, 2, null);
                        }
                        JsonObject req = jsonObject;
                        Object obj = req.get((Object) HelperHandoff.KEY_TOKEN);
                        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                        if (jsonPrimitive != null) {
                            JsonPrimitive it = jsonPrimitive;
                            if (!it.getIsString()) {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                given = jsonPrimitive.getContent();
                            } else {
                                given = null;
                            }
                        } else {
                            given = null;
                        }
                        if (given != null) {
                            byte[] bytes2 = given.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            byte[] bytes3 = str.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                            if (MessageDigest.isEqual(bytes2, bytes3)) {
                                Object obj2 = req.get((Object) "params");
                                JsonObject params = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                                if (params == null) {
                                    params = new JsonObject(MapsKt.emptyMap());
                                }
                                Object obj3 = req.get((Object) "method");
                                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                String content = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                                if (content != null) {
                                    switch (content.hashCode()) {
                                        case -1001078227:
                                            if (content.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                                                String p1 = handle$str(params, "text");
                                                if (p1 != null && (p0 = bridgeProtocol.cleanProgress$app_githubDebug(p1)) != null) {
                                                    String str2 = p0.length() > 0 ? p0 : null;
                                                    if (str2 != null) {
                                                        final String text = str2;
                                                        return bridgeProtocol.ok(new Function1() { // from class: com.mibot.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda0
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj4) {
                                                                return BridgeProtocol.handle$lambda$4(function1, text, (JsonObjectBuilder) obj4);
                                                            }
                                                        });
                                                    }
                                                }
                                                return error$default(bridgeProtocol, "bad_params", null, false, 6, null);
                                            }
                                            break;
                                        case 3237038:
                                            if (content.equals("info")) {
                                                return new BridgeReply(new JsonObject(MapsKt.plus(MapsKt.mapOf(TuplesKt.to("ok", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))), function0.invoke())).toString(), false, 2, null);
                                            }
                                            break;
                                        case 106642798:
                                            if (content.equals("phone")) {
                                                String tool = handle$str(params, "tool");
                                                if (tool != null) {
                                                    int length = tool.length();
                                                    if (!(1 <= length && length < 81)) {
                                                        tool = null;
                                                    }
                                                    if (tool != null) {
                                                        Object obj4 = params.get((Object) "args");
                                                        JsonObject args = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                                        if (args == null) {
                                                            return error$default(bridgeProtocol, "bad_params", null, false, 6, null);
                                                        }
                                                        if (function4 == null) {
                                                            return error$default(bridgeProtocol, LazyPhoneScreen.PHONE_UNAVAILABLE, null, false, 6, null);
                                                        }
                                                        try {
                                                            anonymousClass2.L$0 = bridgeProtocol;
                                                            anonymousClass2.L$1 = function2;
                                                            anonymousClass2.label = 2;
                                                            objInvoke = function4.invoke(tool, args, anonymousClass2);
                                                            if (objInvoke == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            function5 = function2;
                                                            return new BridgeReply(((JsonObject) objInvoke).toString(), false, 2, null);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            function5 = function2;
                                                            function5.invoke(e);
                                                            return error$default(bridgeProtocol, "phone_failed", null, false, 6, null);
                                                        }
                                                    }
                                                }
                                                return error$default(bridgeProtocol, "bad_params", null, false, 6, null);
                                            }
                                            break;
                                        case 109400031:
                                            if (content.equals("share")) {
                                                String path = handle$str(params, "path");
                                                if (path == null) {
                                                    return error$default(bridgeProtocol, "bad_params", null, false, 6, null);
                                                }
                                                try {
                                                    String strHandle$str = handle$str(params, HintConstants.AUTOFILL_HINT_NAME);
                                                    anonymousClass2.L$0 = bridgeProtocol;
                                                    anonymousClass2.L$1 = function2;
                                                    anonymousClass2.label = 1;
                                                    objInvoke2 = function3.invoke(path, strHandle$str, anonymousClass2);
                                                    if (objInvoke2 == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    bridgeProtocol2 = bridgeProtocol;
                                                    function6 = function2;
                                                    final String saved = (String) objInvoke2;
                                                    return bridgeProtocol2.ok(new Function1() { // from class: com.mibot.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj5) {
                                                            return BridgeProtocol.handle$lambda$5(saved, (JsonObjectBuilder) obj5);
                                                        }
                                                    });
                                                } catch (SandboxError e3) {
                                                    e = e3;
                                                    bridgeProtocol2 = bridgeProtocol;
                                                    return error$default(bridgeProtocol2, e.getCode(), e.getMessage(), false, 4, null);
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    bridgeProtocol2 = bridgeProtocol;
                                                    function6 = function2;
                                                    function6.invoke(e);
                                                    return error$default(bridgeProtocol2, "share_failed", null, false, 6, null);
                                                }
                                            }
                                            break;
                                    }
                                }
                                return error$default(bridgeProtocol, "unknown_method", null, false, 6, null);
                            }
                        }
                        return error$default(bridgeProtocol, "bad_token", null, true, 2, null);
                    case 1:
                        function6 = (Function1) anonymousClass2.L$1;
                        bridgeProtocol2 = (BridgeProtocol) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objInvoke2 = $result;
                            final String saved2 = (String) objInvoke2;
                            return bridgeProtocol2.ok(new Function1() { // from class: com.mibot.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return BridgeProtocol.handle$lambda$5(saved2, (JsonObjectBuilder) obj5);
                                }
                            });
                        } catch (SandboxError e5) {
                            e = e5;
                            return error$default(bridgeProtocol2, e.getCode(), e.getMessage(), false, 4, null);
                        } catch (Exception e6) {
                            e = e6;
                            function6.invoke(e);
                            return error$default(bridgeProtocol2, "share_failed", null, false, 6, null);
                        }
                    case 2:
                        function5 = (Function1) anonymousClass2.L$1;
                        bridgeProtocol = (BridgeProtocol) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objInvoke = $result;
                            return new BridgeReply(((JsonObject) objInvoke).toString(), false, 2, null);
                        } catch (Exception e7) {
                            e = e7;
                            function5.invoke(e);
                            return error$default(bridgeProtocol, "phone_failed", null, false, 6, null);
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e8) {
                throw e8;
            }
        } catch (CancellationException e9) {
            throw e9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final String handle$str(JsonObject params, String k) {
        Object obj = params.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$4(Function1 $progress, String $text, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "shown", (Boolean) $progress.invoke($text));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$5(String $saved, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "savedAs", $saved);
        return Unit.INSTANCE;
    }

    public final String cleanProgress$app_githubDebug(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder out = new StringBuilder();
        int count = 0;
        int i = 0;
        while (i < s.length() && count < 300) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            if (!Character.isISOControl(cp) && Character.getType(cp) != 16 && cp != 8232 && cp != 8233) {
                out.appendCodePoint(cp);
                count++;
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    private final BridgeReply ok(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) true);
        b.invoke(builder$iv);
        return new BridgeReply(builder$iv.build().toString(), false, 2, null);
    }

    private final BridgeReply error(String code, String message, boolean close) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", code);
        if (message != null) {
            JsonElementBuildersKt.put(builder$iv, "message", message);
        }
        return new BridgeReply(builder$iv.build().toString(), close);
    }

    static /* synthetic */ BridgeReply error$default(BridgeProtocol bridgeProtocol, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return bridgeProtocol.error(str, str2, z);
    }
}
