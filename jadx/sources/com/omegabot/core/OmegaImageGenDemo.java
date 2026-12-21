package com.omegabot.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.Base64;
import android.util.Log;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMMediaAttachment;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import com.openminis.app.provider.openai.OpenAIProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaImageGenDemo.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2.\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/omegabot/core/OmegaImageGenDemo;", "", "<init>", "()V", "TAG", "", "run", "", "ctx", "Landroid/content/Context;", "createSession", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "append", "Lkotlin/Function4;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "part", "s", "renderPng", "", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class OmegaImageGenDemo {
    public static final int $stable = 0;
    public static final OmegaImageGenDemo INSTANCE = new OmegaImageGenDemo();
    private static final String TAG = "OmegaImageCI";

    /* JADX INFO: renamed from: com.omegabot.core.OmegaImageGenDemo$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaImageGenDemo.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaImageGenDemo", f = "OmegaImageGenDemo.kt", i = {0, 0, 0, 0, 0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_FULL}, l = {94, 103, 104, 107, 114}, m = "run", n = {"this", "ctx", "createSession", "append", "seenBody", "seenPath", "t", "this", "ctx", "append", "seenBody", "seenPath", "result", "media", "sentOk", "this", "ctx", "append", "seenBody", "seenPath", "result", "media", "sid", "sentOk"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaImageGenDemo.this.run(null, null, null, (Continuation) this);
        }
    }

    private OmegaImageGenDemo() {
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0429  */
    /* JADX WARN: Code duplicated, block: B:103:0x042e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0467  */
    /* JADX WARN: Code duplicated, block: B:108:0x046d  */
    /* JADX WARN: Code duplicated, block: B:111:0x04a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0269 A[Catch: all -> 0x02a2, TryCatch #3 {all -> 0x02a2, blocks: (B:49:0x0263, B:51:0x0269, B:53:0x0277, B:55:0x027f, B:57:0x0287, B:61:0x0299), top: B:120:0x0263 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0298  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02df  */
    /* JADX WARN: Code duplicated, block: B:83:0x02fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0326 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x032f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x040f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:99:0x0414  */
    public final Object run(Context context, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) throws InterruptedException {
        AnonymousClass1 anonymousClass1;
        OmegaImageGenDemo omegaImageGenDemo;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function5;
        final Ref.ObjectRef seenBody;
        final Ref.ObjectRef seenPath;
        boolean z;
        boolean z2;
        Ref.ObjectRef seenPath2;
        Function2<? super String, ? super Continuation<? super String>, ? extends Object> function3;
        Thread t;
        Context ctx;
        Object objGenerateImage;
        Object obj;
        Object result;
        int i;
        LLMMediaAttachment lLMMediaAttachment;
        Object obj2;
        Boolean boolBoxBoolean;
        boolean sentOk;
        Object obj3;
        LLMResponse lLMResponse;
        LLMMediaAttachment media;
        Object objInvoke;
        Ref.ObjectRef seenBody2;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function6;
        Ref.ObjectRef seenPath3;
        Object result2;
        LLMMediaAttachment media2;
        List mediaAttachments;
        boolean z3;
        String sid;
        String strPart;
        Throwable th;
        String message;
        Throwable th2;
        String message2;
        String strPart2;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                omegaImageGenDemo = this;
                Function2<? super String, ? super Continuation<? super String>, ? extends Object> function7 = function2;
                Context ctx2 = context;
                function5 = function4;
                byte[] png = omegaImageGenDemo.renderPng();
                final String b64 = Base64.encodeToString(png, 2);
                final ServerSocket server = new ServerSocket(0, 4, InetAddress.getByName("127.0.0.1"));
                seenBody = new Ref.ObjectRef();
                seenBody.element = "";
                seenPath = new Ref.ObjectRef();
                seenPath.element = "";
                Thread t2 = ThreadsKt.thread$default(false, false, (ClassLoader) null, "omega-image-ci", 0, new Function0() { // from class: com.omegabot.core.OmegaImageGenDemo$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaImageGenDemo.run$lambda$4(server, seenPath, seenBody, b64);
                    }
                }, 23, (Object) null);
                try {
                    Result.Companion companion = Result.Companion;
                    try {
                        ProviderInstance inst = new ProviderInstance("omega-ci-agnes", "Agnes AI", ProviderType.openAI, ProviderCredential.apiKey, false, 0L, "http://127.0.0.1:" + server.getLocalPort(), false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8112, (DefaultConstructorMarker) null);
                        LLMModel model = new LLMModel("agnes-image-2.1-flash", "Agnes Image 2.1 Flash", "Agnes AI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16376, (DefaultConstructorMarker) null);
                        LLMProvider lLMProviderCreate$default = ProviderFactory.create$default(ProviderFactory.INSTANCE, inst, "ci-mock-key", model, ctx2, (String) null, (ModelOverrides) null, 32, (Object) null);
                        Intrinsics.checkNotNull(lLMProviderCreate$default, "null cannot be cast to non-null type com.openminis.app.provider.openai.OpenAIProvider");
                        OpenAIProvider p = (OpenAIProvider) lLMProviderCreate$default;
                        anonymousClass2.L$0 = omegaImageGenDemo;
                        anonymousClass2.L$1 = ctx2;
                        anonymousClass2.L$2 = function7;
                        anonymousClass2.L$3 = function5;
                        anonymousClass2.L$4 = seenBody;
                        anonymousClass2.L$5 = seenPath;
                        anonymousClass2.L$6 = t2;
                        try {
                            anonymousClass2.label = 1;
                            z = false;
                            z2 = true;
                            try {
                                objGenerateImage = p.generateImage("一只在窗台上晒太阳的橘猫，水彩风，柔和午后光线", (30 & 2) != 0 ? 1 : 0, (30 & 4) != 0 ? null : null, (30 & 8) != 0 ? null : null, (30 & 16) != 0 ? CollectionsKt.emptyList() : null, anonymousClass2);
                                if (objGenerateImage == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function3 = function7;
                                omegaImageGenDemo = omegaImageGenDemo;
                                t = t2;
                                seenBody = seenBody;
                                function5 = function5;
                                ctx = ctx2;
                                try {
                                    obj = Result.constructor-impl((LLMResponse) objGenerateImage);
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                    seenPath2 = seenPath;
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                    seenPath = seenPath2;
                                }
                                result = obj;
                                t.join(5000L);
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    JSONObject j = new JSONObject((String) seenBody.element);
                                    i = 2;
                                    lLMMediaAttachment = null;
                                    try {
                                        if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null) && Intrinsics.areEqual(j.optString("model"), "agnes-image-2.1-flash") && j.optBoolean("return_base64") && !j.has("response_format") && Intrinsics.areEqual(j.optString("size"), "1K")) {
                                            z3 = z2;
                                        } else {
                                            z3 = z;
                                        }
                                        obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        Result.Companion companion4 = Result.Companion;
                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i = 2;
                                    lLMMediaAttachment = null;
                                }
                                boolBoxBoolean = Boxing.boxBoolean(z);
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = boolBoxBoolean;
                                }
                                sentOk = ((Boolean) obj2).booleanValue();
                                if (Result.isFailure-impl(result)) {
                                    obj3 = lLMMediaAttachment;
                                } else {
                                    obj3 = result;
                                }
                                lLMResponse = (LLMResponse) obj3;
                                if (lLMResponse != null || (mediaAttachments = lLMResponse.getMediaAttachments()) == null) {
                                    media = lLMMediaAttachment;
                                } else {
                                    media = (LLMMediaAttachment) CollectionsKt.firstOrNull(mediaAttachments);
                                }
                                anonymousClass2.L$0 = omegaImageGenDemo;
                                anonymousClass2.L$1 = ctx;
                                anonymousClass2.L$2 = function5;
                                anonymousClass2.L$3 = seenBody;
                                anonymousClass2.L$4 = seenPath;
                                anonymousClass2.L$5 = result;
                                anonymousClass2.L$6 = media;
                                anonymousClass2.Z$0 = sentOk;
                                anonymousClass2.label = i;
                                objInvoke = function3.invoke("生图演示", anonymousClass2);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                seenBody2 = seenBody;
                                function6 = function5;
                                seenPath3 = seenPath;
                                result2 = result;
                                media2 = media;
                                sid = (String) objInvoke;
                                strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                                anonymousClass2.L$0 = omegaImageGenDemo;
                                anonymousClass2.L$1 = ctx;
                                anonymousClass2.L$2 = function6;
                                anonymousClass2.L$3 = seenBody2;
                                anonymousClass2.L$4 = seenPath3;
                                anonymousClass2.L$5 = result2;
                                anonymousClass2.L$6 = media2;
                                anonymousClass2.L$7 = sid;
                                anonymousClass2.Z$0 = sentOk;
                                anonymousClass2.label = 3;
                                if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (media2 == null && sentOk) {
                                    File $this$run_u24lambda_u247 = new File(ctx.getFilesDir(), "minis-sessions/" + sid + "/attachments");
                                    $this$run_u24lambda_u247.mkdirs();
                                    String name = "model-use-agnes-image-2.1-flash-" + (System.currentTimeMillis() / ((long) 1000)) + "-0.png";
                                    FilesKt.writeBytes(new File($this$run_u24lambda_u247, name), media2.getData());
                                    Log.i(TAG, StringsKt.take("PASS path=" + seenPath3.element + " bytes=" + media2.getData().length + " mime=" + media2.getMimeType() + " body=" + seenBody2.element, 400));
                                    String strPart3 = omegaImageGenDemo.part("画好了（agnes-image-2.1-flash）：\n\n![生成的图片](minis://attachments/" + name + ")\n\n要不要再出一张 16:9 的壁纸版？");
                                    anonymousClass2.L$0 = null;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.L$5 = null;
                                    anonymousClass2.L$6 = null;
                                    anonymousClass2.L$7 = null;
                                    anonymousClass2.label = 5;
                                    if (function6.invoke(sid, "assistant", strPart3, anonymousClass2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                if (sentOk) {
                                    z = z2;
                                }
                                Object obj4 = seenPath3.element;
                                String strTake = StringsKt.take((String) seenBody2.element, 300);
                                th = Result.exceptionOrNull-impl(result2);
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj4 + " body=" + strTake + " err=" + message);
                                th2 = Result.exceptionOrNull-impl(result2);
                                if (th2 != null || (message2 = th2.getMessage()) == null) {
                                    message2 = "请求格式不符";
                                }
                                strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.label = 4;
                                if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th6) {
                                th = th6;
                                seenPath2 = seenPath;
                                function3 = function7;
                                omegaImageGenDemo = omegaImageGenDemo;
                                t = t2;
                                seenBody = seenBody;
                                function5 = function5;
                                ctx = ctx2;
                                Result.Companion companion5 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th));
                                seenPath = seenPath2;
                                result = obj;
                                t.join(5000L);
                                Result.Companion companion6 = Result.Companion;
                                JSONObject j2 = new JSONObject((String) seenBody.element);
                                i = 2;
                                lLMMediaAttachment = null;
                                if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null)) {
                                    z3 = z;
                                } else {
                                    z3 = z;
                                }
                                obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                                boolBoxBoolean = Boxing.boxBoolean(z);
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = boolBoxBoolean;
                                }
                                sentOk = ((Boolean) obj2).booleanValue();
                                if (Result.isFailure-impl(result)) {
                                    obj3 = lLMMediaAttachment;
                                } else {
                                    obj3 = result;
                                }
                                lLMResponse = (LLMResponse) obj3;
                                if (lLMResponse != null) {
                                    media = lLMMediaAttachment;
                                } else {
                                    media = lLMMediaAttachment;
                                }
                                anonymousClass2.L$0 = omegaImageGenDemo;
                                anonymousClass2.L$1 = ctx;
                                anonymousClass2.L$2 = function5;
                                anonymousClass2.L$3 = seenBody;
                                anonymousClass2.L$4 = seenPath;
                                anonymousClass2.L$5 = result;
                                anonymousClass2.L$6 = media;
                                anonymousClass2.Z$0 = sentOk;
                                anonymousClass2.label = i;
                                objInvoke = function3.invoke("生图演示", anonymousClass2);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                seenBody2 = seenBody;
                                function6 = function5;
                                seenPath3 = seenPath;
                                result2 = result;
                                media2 = media;
                                sid = (String) objInvoke;
                                strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                                anonymousClass2.L$0 = omegaImageGenDemo;
                                anonymousClass2.L$1 = ctx;
                                anonymousClass2.L$2 = function6;
                                anonymousClass2.L$3 = seenBody2;
                                anonymousClass2.L$4 = seenPath3;
                                anonymousClass2.L$5 = result2;
                                anonymousClass2.L$6 = media2;
                                anonymousClass2.L$7 = sid;
                                anonymousClass2.Z$0 = sentOk;
                                anonymousClass2.label = 3;
                                if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (media2 == null) {
                                }
                                if (sentOk) {
                                    z = z2;
                                }
                                Object obj5 = seenPath3.element;
                                String strTake2 = StringsKt.take((String) seenBody2.element, 300);
                                th = Result.exceptionOrNull-impl(result2);
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj5 + " body=" + strTake2 + " err=" + message);
                                th2 = Result.exceptionOrNull-impl(result2);
                                if (th2 != null) {
                                    message2 = "请求格式不符";
                                } else {
                                    message2 = "请求格式不符";
                                }
                                strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                                anonymousClass2.L$0 = null;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.L$7 = null;
                                anonymousClass2.label = 4;
                                if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z2 = true;
                            t2 = t2;
                            ctx2 = ctx2;
                            function7 = function7;
                            z = false;
                            seenPath2 = seenPath;
                            function3 = function7;
                            t = t2;
                            ctx = ctx2;
                            Result.Companion companion7 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                            seenPath = seenPath2;
                            result = obj;
                            t.join(5000L);
                            Result.Companion companion8 = Result.Companion;
                            JSONObject j3 = new JSONObject((String) seenBody.element);
                            i = 2;
                            lLMMediaAttachment = null;
                            if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null)) {
                                z3 = z;
                            } else {
                                z3 = z;
                            }
                            obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                            boolBoxBoolean = Boxing.boxBoolean(z);
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = boolBoxBoolean;
                            }
                            sentOk = ((Boolean) obj2).booleanValue();
                            if (Result.isFailure-impl(result)) {
                                obj3 = lLMMediaAttachment;
                            } else {
                                obj3 = result;
                            }
                            lLMResponse = (LLMResponse) obj3;
                            if (lLMResponse != null) {
                                media = lLMMediaAttachment;
                            } else {
                                media = lLMMediaAttachment;
                            }
                            anonymousClass2.L$0 = omegaImageGenDemo;
                            anonymousClass2.L$1 = ctx;
                            anonymousClass2.L$2 = function5;
                            anonymousClass2.L$3 = seenBody;
                            anonymousClass2.L$4 = seenPath;
                            anonymousClass2.L$5 = result;
                            anonymousClass2.L$6 = media;
                            anonymousClass2.Z$0 = sentOk;
                            anonymousClass2.label = i;
                            objInvoke = function3.invoke("生图演示", anonymousClass2);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            seenBody2 = seenBody;
                            function6 = function5;
                            seenPath3 = seenPath;
                            result2 = result;
                            media2 = media;
                            sid = (String) objInvoke;
                            strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                            anonymousClass2.L$0 = omegaImageGenDemo;
                            anonymousClass2.L$1 = ctx;
                            anonymousClass2.L$2 = function6;
                            anonymousClass2.L$3 = seenBody2;
                            anonymousClass2.L$4 = seenPath3;
                            anonymousClass2.L$5 = result2;
                            anonymousClass2.L$6 = media2;
                            anonymousClass2.L$7 = sid;
                            anonymousClass2.Z$0 = sentOk;
                            anonymousClass2.label = 3;
                            if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (media2 == null) {
                            }
                            if (sentOk) {
                                z = z2;
                            }
                            Object obj6 = seenPath3.element;
                            String strTake3 = StringsKt.take((String) seenBody2.element, 300);
                            th = Result.exceptionOrNull-impl(result2);
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj6 + " body=" + strTake3 + " err=" + message);
                            th2 = Result.exceptionOrNull-impl(result2);
                            if (th2 != null) {
                                message2 = "请求格式不符";
                            } else {
                                message2 = "请求格式不符";
                            }
                            strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.L$7 = null;
                            anonymousClass2.label = 4;
                            if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        z = false;
                        z2 = true;
                        seenPath2 = seenPath;
                        function3 = function7;
                        t = t2;
                        ctx = ctx2;
                        Result.Companion companion9 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        seenPath = seenPath2;
                        result = obj;
                        t.join(5000L);
                        Result.Companion companion10 = Result.Companion;
                        JSONObject j4 = new JSONObject((String) seenBody.element);
                        i = 2;
                        lLMMediaAttachment = null;
                        if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null)) {
                            z3 = z;
                        } else {
                            z3 = z;
                        }
                        obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                        boolBoxBoolean = Boxing.boxBoolean(z);
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = boolBoxBoolean;
                        }
                        sentOk = ((Boolean) obj2).booleanValue();
                        if (Result.isFailure-impl(result)) {
                            obj3 = lLMMediaAttachment;
                        } else {
                            obj3 = result;
                        }
                        lLMResponse = (LLMResponse) obj3;
                        if (lLMResponse != null) {
                            media = lLMMediaAttachment;
                        } else {
                            media = lLMMediaAttachment;
                        }
                        anonymousClass2.L$0 = omegaImageGenDemo;
                        anonymousClass2.L$1 = ctx;
                        anonymousClass2.L$2 = function5;
                        anonymousClass2.L$3 = seenBody;
                        anonymousClass2.L$4 = seenPath;
                        anonymousClass2.L$5 = result;
                        anonymousClass2.L$6 = media;
                        anonymousClass2.Z$0 = sentOk;
                        anonymousClass2.label = i;
                        objInvoke = function3.invoke("生图演示", anonymousClass2);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        seenBody2 = seenBody;
                        function6 = function5;
                        seenPath3 = seenPath;
                        result2 = result;
                        media2 = media;
                        sid = (String) objInvoke;
                        strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                        anonymousClass2.L$0 = omegaImageGenDemo;
                        anonymousClass2.L$1 = ctx;
                        anonymousClass2.L$2 = function6;
                        anonymousClass2.L$3 = seenBody2;
                        anonymousClass2.L$4 = seenPath3;
                        anonymousClass2.L$5 = result2;
                        anonymousClass2.L$6 = media2;
                        anonymousClass2.L$7 = sid;
                        anonymousClass2.Z$0 = sentOk;
                        anonymousClass2.label = 3;
                        if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (media2 == null) {
                        }
                        if (sentOk) {
                            z = z2;
                        }
                        Object obj7 = seenPath3.element;
                        String strTake4 = StringsKt.take((String) seenBody2.element, 300);
                        th = Result.exceptionOrNull-impl(result2);
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj7 + " body=" + strTake4 + " err=" + message);
                        th2 = Result.exceptionOrNull-impl(result2);
                        if (th2 != null) {
                            message2 = "请求格式不符";
                        } else {
                            message2 = "请求格式不符";
                        }
                        strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                        anonymousClass2.L$0 = null;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.L$6 = null;
                        anonymousClass2.L$7 = null;
                        anonymousClass2.label = 4;
                        if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                }
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                t = (Thread) anonymousClass2.L$6;
                seenPath2 = (Ref.ObjectRef) anonymousClass2.L$5;
                seenBody = (Ref.ObjectRef) anonymousClass2.L$4;
                function5 = (Function4) anonymousClass2.L$3;
                function3 = (Function2) anonymousClass2.L$2;
                ctx = (Context) anonymousClass2.L$1;
                omegaImageGenDemo = (OmegaImageGenDemo) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    seenPath = seenPath2;
                    z = false;
                    objGenerateImage = $result;
                    z2 = true;
                    obj = Result.constructor-impl((LLMResponse) objGenerateImage);
                    break;
                } catch (Throwable th10) {
                    th = th10;
                    z = false;
                    z2 = true;
                    Result.Companion companion11 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    seenPath = seenPath2;
                    result = obj;
                    t.join(5000L);
                    Result.Companion companion12 = Result.Companion;
                    JSONObject j5 = new JSONObject((String) seenBody.element);
                    i = 2;
                    lLMMediaAttachment = null;
                    if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null)) {
                        z3 = z;
                    } else {
                        z3 = z;
                    }
                    obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                    boolBoxBoolean = Boxing.boxBoolean(z);
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = boolBoxBoolean;
                    }
                    sentOk = ((Boolean) obj2).booleanValue();
                    if (Result.isFailure-impl(result)) {
                        obj3 = lLMMediaAttachment;
                    } else {
                        obj3 = result;
                    }
                    lLMResponse = (LLMResponse) obj3;
                    if (lLMResponse != null) {
                        media = lLMMediaAttachment;
                    } else {
                        media = lLMMediaAttachment;
                    }
                    anonymousClass2.L$0 = omegaImageGenDemo;
                    anonymousClass2.L$1 = ctx;
                    anonymousClass2.L$2 = function5;
                    anonymousClass2.L$3 = seenBody;
                    anonymousClass2.L$4 = seenPath;
                    anonymousClass2.L$5 = result;
                    anonymousClass2.L$6 = media;
                    anonymousClass2.Z$0 = sentOk;
                    anonymousClass2.label = i;
                    objInvoke = function3.invoke("生图演示", anonymousClass2);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    seenBody2 = seenBody;
                    function6 = function5;
                    seenPath3 = seenPath;
                    result2 = result;
                    media2 = media;
                    sid = (String) objInvoke;
                    strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                    anonymousClass2.L$0 = omegaImageGenDemo;
                    anonymousClass2.L$1 = ctx;
                    anonymousClass2.L$2 = function6;
                    anonymousClass2.L$3 = seenBody2;
                    anonymousClass2.L$4 = seenPath3;
                    anonymousClass2.L$5 = result2;
                    anonymousClass2.L$6 = media2;
                    anonymousClass2.L$7 = sid;
                    anonymousClass2.Z$0 = sentOk;
                    anonymousClass2.label = 3;
                    if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (media2 == null) {
                    }
                    if (sentOk) {
                        z = z2;
                    }
                    Object obj8 = seenPath3.element;
                    String strTake5 = StringsKt.take((String) seenBody2.element, 300);
                    th = Result.exceptionOrNull-impl(result2);
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj8 + " body=" + strTake5 + " err=" + message);
                    th2 = Result.exceptionOrNull-impl(result2);
                    if (th2 != null) {
                        message2 = "请求格式不符";
                    } else {
                        message2 = "请求格式不符";
                    }
                    strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.L$6 = null;
                    anonymousClass2.L$7 = null;
                    anonymousClass2.label = 4;
                    if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                result = obj;
                t.join(5000L);
                Result.Companion companion13 = Result.Companion;
                JSONObject j6 = new JSONObject((String) seenBody.element);
                i = 2;
                lLMMediaAttachment = null;
                if (!StringsKt.endsWith$default((String) seenPath.element, "/v1/images/generations", z, 2, (Object) null)) {
                    z3 = z;
                } else {
                    z3 = z;
                }
                obj2 = Result.constructor-impl(Boxing.boxBoolean(z3));
                boolBoxBoolean = Boxing.boxBoolean(z);
                if (Result.isFailure-impl(obj2)) {
                    obj2 = boolBoxBoolean;
                }
                sentOk = ((Boolean) obj2).booleanValue();
                if (Result.isFailure-impl(result)) {
                    obj3 = lLMMediaAttachment;
                } else {
                    obj3 = result;
                }
                lLMResponse = (LLMResponse) obj3;
                if (lLMResponse != null) {
                    media = lLMMediaAttachment;
                } else {
                    media = lLMMediaAttachment;
                }
                anonymousClass2.L$0 = omegaImageGenDemo;
                anonymousClass2.L$1 = ctx;
                anonymousClass2.L$2 = function5;
                anonymousClass2.L$3 = seenBody;
                anonymousClass2.L$4 = seenPath;
                anonymousClass2.L$5 = result;
                anonymousClass2.L$6 = media;
                anonymousClass2.Z$0 = sentOk;
                anonymousClass2.label = i;
                objInvoke = function3.invoke("生图演示", anonymousClass2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                seenBody2 = seenBody;
                function6 = function5;
                seenPath3 = seenPath;
                result2 = result;
                media2 = media;
                sid = (String) objInvoke;
                strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                anonymousClass2.L$0 = omegaImageGenDemo;
                anonymousClass2.L$1 = ctx;
                anonymousClass2.L$2 = function6;
                anonymousClass2.L$3 = seenBody2;
                anonymousClass2.L$4 = seenPath3;
                anonymousClass2.L$5 = result2;
                anonymousClass2.L$6 = media2;
                anonymousClass2.L$7 = sid;
                anonymousClass2.Z$0 = sentOk;
                anonymousClass2.label = 3;
                if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (media2 == null) {
                }
                if (sentOk) {
                    z = z2;
                }
                Object obj9 = seenPath3.element;
                String strTake6 = StringsKt.take((String) seenBody2.element, 300);
                th = Result.exceptionOrNull-impl(result2);
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj9 + " body=" + strTake6 + " err=" + message);
                th2 = Result.exceptionOrNull-impl(result2);
                if (th2 != null) {
                    message2 = "请求格式不符";
                } else {
                    message2 = "请求格式不符";
                }
                strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                anonymousClass2.L$0 = null;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 4;
                if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                sentOk = anonymousClass2.Z$0;
                LLMMediaAttachment media3 = (LLMMediaAttachment) anonymousClass2.L$6;
                Object result3 = anonymousClass2.L$5;
                Ref.ObjectRef seenPath4 = (Ref.ObjectRef) anonymousClass2.L$4;
                Ref.ObjectRef seenBody3 = (Ref.ObjectRef) anonymousClass2.L$3;
                Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function8 = (Function4) anonymousClass2.L$2;
                ctx = (Context) anonymousClass2.L$1;
                OmegaImageGenDemo omegaImageGenDemo2 = (OmegaImageGenDemo) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                z = false;
                omegaImageGenDemo = omegaImageGenDemo2;
                objInvoke = $result;
                z2 = true;
                function6 = function8;
                seenBody2 = seenBody3;
                seenPath3 = seenPath4;
                result2 = result3;
                media2 = media3;
                sid = (String) objInvoke;
                strPart = omegaImageGenDemo.part("画一只在窗台上晒太阳的橘猫，水彩风");
                anonymousClass2.L$0 = omegaImageGenDemo;
                anonymousClass2.L$1 = ctx;
                anonymousClass2.L$2 = function6;
                anonymousClass2.L$3 = seenBody2;
                anonymousClass2.L$4 = seenPath3;
                anonymousClass2.L$5 = result2;
                anonymousClass2.L$6 = media2;
                anonymousClass2.L$7 = sid;
                anonymousClass2.Z$0 = sentOk;
                anonymousClass2.label = 3;
                if (function6.invoke(sid, "user", strPart, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (media2 == null) {
                }
                if (sentOk) {
                    z = z2;
                }
                Object obj10 = seenPath3.element;
                String strTake7 = StringsKt.take((String) seenBody2.element, 300);
                th = Result.exceptionOrNull-impl(result2);
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj10 + " body=" + strTake7 + " err=" + message);
                th2 = Result.exceptionOrNull-impl(result2);
                if (th2 != null) {
                    message2 = "请求格式不符";
                } else {
                    message2 = "请求格式不符";
                }
                strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                anonymousClass2.L$0 = null;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 4;
                if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                sentOk = anonymousClass2.Z$0;
                sid = (String) anonymousClass2.L$7;
                media2 = (LLMMediaAttachment) anonymousClass2.L$6;
                result2 = anonymousClass2.L$5;
                seenPath3 = (Ref.ObjectRef) anonymousClass2.L$4;
                seenBody2 = (Ref.ObjectRef) anonymousClass2.L$3;
                function6 = (Function4) anonymousClass2.L$2;
                ctx = (Context) anonymousClass2.L$1;
                omegaImageGenDemo = (OmegaImageGenDemo) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                z = false;
                z2 = true;
                if (media2 == null) {
                }
                if (sentOk) {
                    z = z2;
                }
                Object obj11 = seenPath3.element;
                String strTake8 = StringsKt.take((String) seenBody2.element, 300);
                th = Result.exceptionOrNull-impl(result2);
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                Log.e(TAG, "FAIL sentOk=" + z + " path=" + obj11 + " body=" + strTake8 + " err=" + message);
                th2 = Result.exceptionOrNull-impl(result2);
                if (th2 != null) {
                    message2 = "请求格式不符";
                } else {
                    message2 = "请求格式不符";
                }
                strPart2 = omegaImageGenDemo.part("生图自检失败：" + message2);
                anonymousClass2.L$0 = null;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 4;
                if (function6.invoke(sid, "assistant", strPart2, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$4(ServerSocket $server, Ref.ObjectRef $seenPath, Ref.ObjectRef $seenBody, String $b64) {
        Object obj;
        Throwable th;
        int i;
        OmegaImageGenDemo omegaImageGenDemo = INSTANCE;
        try {
            try {
                Result.Companion companion = Result.Companion;
                $server.setSoTimeout(30000);
                Socket socketAccept = $server.accept();
                try {
                    Socket sock = socketAccept;
                    sock.setSoTimeout(20000);
                    InputStream raw = sock.getInputStream();
                    String first = run$lambda$4$lambda$1$lambda$0$line(raw);
                    if (first == null) {
                        first = "";
                    }
                    try {
                        boolean z = true;
                        try {
                            String str = (String) CollectionsKt.getOrNull(StringsKt.split$default(first, new char[]{' '}, false, 0, 6, (Object) null), 1);
                            try {
                                $seenPath.element = str != null ? str : "";
                                int len = 0;
                                while (true) {
                                    String l = run$lambda$4$lambda$1$lambda$0$line(raw);
                                    if (l == null) {
                                        i = 0;
                                        break;
                                    }
                                    if (l.length() == 0 ? z : false) {
                                        i = 0;
                                        break;
                                    }
                                    try {
                                        String lowerCase = l.toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        if (StringsKt.startsWith$default(lowerCase, "content-length:", false, 2, (Object) null)) {
                                            len = Integer.parseInt(StringsKt.trim(StringsKt.substringAfter$default(l, ':', (String) null, 2, (Object) null)).toString());
                                            z = true;
                                        } else {
                                            z = true;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(socketAccept, th);
                                        throw th3;
                                    }
                                }
                                byte[] buf = new byte[len];
                                int off = 0;
                                while (off < len) {
                                    int n = raw.read(buf, off, len - off);
                                    if (n < 0) {
                                        break;
                                    }
                                    off += n;
                                }
                                $seenBody.element = new String(buf, i, off, Charsets.UTF_8);
                                try {
                                    try {
                                        String string = new JSONObject().put("created", System.currentTimeMillis() / ((long) 1000)).put("data", new JSONArray().put(new JSONObject().put("url", JSONObject.NULL).put("b64_json", $b64).put("revised_prompt", JSONObject.NULL))).toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        byte[] body = string.getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(body, "getBytes(...)");
                                        OutputStream out = sock.getOutputStream();
                                        byte[] bytes = ("HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: " + body.length + "\r\nConnection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        out.write(bytes);
                                        out.write(body);
                                        out.flush();
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(socketAccept, (Throwable) null);
                                        obj = Result.constructor-impl(Unit.INSTANCE);
                                        Throwable it = Result.exceptionOrNull-impl(obj);
                                        if (it != null) {
                                            Log.w(TAG, "server: " + it.getMessage());
                                        }
                                        OmegaImageGenDemo omegaImageGenDemo2 = INSTANCE;
                                        try {
                                            Result.Companion companion2 = Result.Companion;
                                            $server.close();
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th4) {
                                            Result.Companion companion3 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th4));
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                th = th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th12) {
            th = th12;
            Result.Companion companion5 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static final String run$lambda$4$lambda$1$lambda$0$line(InputStream raw) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        while (true) {
            int c = raw.read();
            if (c < 0) {
                if (b.size() == 0) {
                    return null;
                }
                return b.toString("UTF-8");
            }
            if (c == 10) {
                String string = b.toString("UTF-8");
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return StringsKt.trimEnd(string, new char[]{'\r'});
            }
            b.write(c);
        }
    }

    private final String part(String s) {
        String string = new JSONArray().put(new JSONObject().put("type", "text").put("value", s)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final byte[] renderPng() {
        Bitmap bmp = Bitmap.createBitmap(768, 768, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas c = new Canvas(bmp);
        Paint p = new Paint(1);
        p.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 768, -9816, -877461, Shader.TileMode.CLAMP));
        c.drawRect(0.0f, 0.0f, 768, 768, p);
        p.setShader(null);
        p.setColor(-2858);
        c.drawCircle(560.0f, 200.0f, 90.0f, p);
        p.setColor(-7579076);
        c.drawRect(0.0f, 560.0f, 768, 600.0f, p);
        p.setColor(-9550288);
        c.drawRect(0.0f, 600.0f, 768, 768, p);
        p.setColor(-1);
        p.setAlpha(70);
        c.drawRect(60.0f, 60.0f, 70.0f, 560.0f, p);
        c.drawRect(60.0f, 300.0f, 708.0f, 310.0f, p);
        p.setAlpha(255);
        p.setColor(-1539526);
        c.drawOval(new RectF(250.0f, 400.0f, 520.0f, 580.0f), p);
        c.drawCircle(300.0f, 400.0f, 78.0f, p);
        Path $this$renderPng_u24lambda_u248 = new Path();
        $this$renderPng_u24lambda_u248.moveTo(238.0f, 370.0f);
        $this$renderPng_u24lambda_u248.lineTo(250.0f, 290.0f);
        $this$renderPng_u24lambda_u248.lineTo(300.0f, 340.0f);
        $this$renderPng_u24lambda_u248.close();
        $this$renderPng_u24lambda_u248.moveTo(312.0f, 336.0f);
        $this$renderPng_u24lambda_u248.lineTo(360.0f, 290.0f);
        $this$renderPng_u24lambda_u248.lineTo(370.0f, 372.0f);
        $this$renderPng_u24lambda_u248.close();
        c.drawPath($this$renderPng_u24lambda_u248, p);
        p.setColor(-3578582);
        p.setStrokeWidth(10.0f);
        p.setStyle(Paint.Style.STROKE);
        c.drawArc(new RectF(470.0f, 470.0f, 620.0f, 590.0f), 200.0f, 120.0f, false, p);
        p.setStyle(Paint.Style.FILL);
        p.setColor(-12965344);
        c.drawCircle(275.0f, 395.0f, 7.0f, p);
        c.drawCircle(328.0f, 395.0f, 7.0f, p);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out);
        bmp.recycle();
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
