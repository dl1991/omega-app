package com.omegabot.core;

import android.content.Context;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.tools.ToolExecutionResult;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaPhoneDemo.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2.\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/omegabot/core/OmegaPhoneDemo;", "", "<init>", "()V", "TAG", "", "run", "", "ctx", "Landroid/content/Context;", "createSession", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "append", "Lkotlin/Function4;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "part", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaPhoneDemo {
    public static final int $stable = 0;
    public static final OmegaPhoneDemo INSTANCE = new OmegaPhoneDemo();
    private static final String TAG = "OmegaPhoneCI";

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneDemo$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPhoneDemo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneDemo", f = "OmegaPhoneDemo.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {21, 22, 23, 26, 27, MotionEventCompat.AXIS_RELATIVE_Y, 34, 35, 45}, m = "run", n = {"this", "ctx", "createSession", "append", "this", "ctx", "createSession", "append", AbstractCircuitBreaker.PROPERTY_NAME, "this", "ctx", "createSession", "append", AbstractCircuitBreaker.PROPERTY_NAME, "this", "ctx", "createSession", "append", AbstractCircuitBreaker.PROPERTY_NAME, "read", "pick", "this", "ctx", "createSession", "append", AbstractCircuitBreaker.PROPERTY_NAME, "read", "pick", "tap", "this", "createSession", "append", AbstractCircuitBreaker.PROPERTY_NAME, "read", "pick", "tap", "this", "append", AbstractCircuitBreaker.PROPERTY_NAME, "read", "pick", "tap", "back", "ok", "this", "append", AbstractCircuitBreaker.PROPERTY_NAME, "read", "pick", "tap", "back", "sid", "ok"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneDemo.this.run(null, null, null, this);
        }
    }

    private OmegaPhoneDemo() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x051f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x01b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x01e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x022e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0253 A[LOOP:0: B:34:0x0228->B:39:0x0253, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0261  */
    /* JADX WARN: Code duplicated, block: B:45:0x0293 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0294  */
    /* JADX WARN: Code duplicated, block: B:48:0x029d  */
    /* JADX WARN: Code duplicated, block: B:51:0x02bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0309  */
    /* JADX WARN: Code duplicated, block: B:69:0x0321  */
    /* JADX WARN: Code duplicated, block: B:72:0x0328  */
    /* JADX WARN: Code duplicated, block: B:73:0x0379  */
    /* JADX WARN: Code duplicated, block: B:75:0x0399  */
    /* JADX WARN: Code duplicated, block: B:78:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0404 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x0405  */
    /* JADX WARN: Code duplicated, block: B:86:0x0412  */
    /* JADX WARN: Code duplicated, block: B:87:0x0415  */
    /* JADX WARN: Code duplicated, block: B:90:0x0451 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x046a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0488  */
    /* JADX WARN: Code duplicated, block: B:97:0x049d  */
    /* JADX WARN: Code duplicated, block: B:98:0x04d1  */
    public final Object run(Context ctx, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        OmegaPhoneDemo omegaPhoneDemo;
        Object objExecute;
        Function2<? super String, ? super Continuation<? super String>, ? extends Object> function3;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function5;
        Context ctx2;
        ToolExecutionResult open;
        OmegaPhoneDemo omegaPhoneDemo2;
        ToolExecutionResult open2;
        Object objExecute2;
        OmegaPhoneDemo omegaPhoneDemo3;
        Function2<? super String, ? super Continuation<? super String>, ? extends Object> function6;
        ToolExecutionResult open3;
        Context ctx3;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function7;
        ToolExecutionResult read;
        Iterator it;
        Object obj;
        String pick;
        Context ctx4;
        ToolExecutionResult tap;
        Object objExecute3;
        Context ctx5;
        String pick2;
        Object element$iv;
        String it2;
        Object $result;
        Context ctx6;
        Context ctx7;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function8;
        OmegaPhoneDemo omegaPhoneDemo4;
        ToolExecutionResult tap2;
        Function2<? super String, ? super Continuation<? super String>, ? extends Object> function9;
        ToolExecutionResult open4;
        ToolExecutionResult read2;
        String pick3;
        Object objExecute4;
        OmegaPhoneDemo omegaPhoneDemo5;
        ToolExecutionResult back;
        int i;
        String strTake;
        String output;
        int i2;
        ToolExecutionResult read3;
        ToolExecutionResult open5;
        Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function10;
        ToolExecutionResult tap3;
        String pick4;
        OmegaPhoneDemo omegaPhoneDemo6;
        ToolExecutionResult back2;
        int i3;
        String sid;
        String str;
        String strPart;
        String strRun$block;
        String str2;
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
        Object $result2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str3 = "back";
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                omegaPhoneDemo = this;
                OmegaPhoneApp omegaPhoneApp = OmegaPhoneApp.INSTANCE;
                String strRun$a = run$a(TuplesKt.to("action", AbstractCircuitBreaker.PROPERTY_NAME), TuplesKt.to(KnowledgeIndex.APP, "设置"));
                anonymousClass1.L$0 = omegaPhoneDemo;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = function4;
                anonymousClass1.label = 1;
                objExecute = omegaPhoneApp.execute(ctx, null, strRun$a, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function3 = function2;
                function5 = function4;
                ctx2 = ctx;
                open = (ToolExecutionResult) objExecute;
                anonymousClass1.L$0 = omegaPhoneDemo;
                anonymousClass1.L$1 = ctx2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = function5;
                anonymousClass1.L$4 = open;
                anonymousClass1.label = 2;
                if (DelayKt.delay(1500L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo2 = omegaPhoneDemo;
                open2 = open;
                OmegaPhoneApp omegaPhoneApp2 = OmegaPhoneApp.INSTANCE;
                String strRun$a2 = run$a(TuplesKt.to("action", "read"));
                anonymousClass1.L$0 = omegaPhoneDemo2;
                anonymousClass1.L$1 = ctx2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = function5;
                anonymousClass1.L$4 = open2;
                anonymousClass1.label = 3;
                objExecute2 = omegaPhoneApp2.execute(ctx2, null, strRun$a2, anonymousClass1);
                if (objExecute2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo3 = omegaPhoneDemo2;
                function6 = function3;
                open3 = open2;
                ctx3 = ctx2;
                function7 = function5;
                read = (ToolExecutionResult) objExecute2;
                Iterable candidates = CollectionsKt.listOf((Object[]) new String[]{"Network & internet", "网络和互联网", "Display", "显示", "Storage", "存储", "Battery", "电池"});
                Iterable $this$firstOrNull$iv = candidates;
                it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (String) element$iv;
                        $result = $result2;
                        if (StringsKt.contains$default((CharSequence) read.getOutput(), (CharSequence) it2, false, 2, (Object) null)) {
                            obj = element$iv;
                        } else {
                            $result2 = $result;
                        }
                    } else {
                        obj = null;
                    }
                }
                pick = (String) obj;
                if (pick != null) {
                    OmegaPhoneApp omegaPhoneApp3 = OmegaPhoneApp.INSTANCE;
                    String strRun$a3 = run$a(TuplesKt.to("action", "tap"), TuplesKt.to("text", pick));
                    anonymousClass1.L$0 = omegaPhoneDemo3;
                    anonymousClass1.L$1 = ctx3;
                    anonymousClass1.L$2 = function6;
                    anonymousClass1.L$3 = function7;
                    anonymousClass1.L$4 = open3;
                    anonymousClass1.L$5 = read;
                    anonymousClass1.L$6 = pick;
                    anonymousClass1.label = 4;
                    objExecute3 = omegaPhoneApp3.execute(ctx3, null, strRun$a3, anonymousClass1);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx5 = ctx3;
                    pick2 = pick;
                    tap = (ToolExecutionResult) objExecute3;
                    pick = pick2;
                    ctx4 = ctx5;
                } else {
                    ctx4 = ctx3;
                    tap = null;
                }
                anonymousClass1.L$0 = omegaPhoneDemo3;
                anonymousClass1.L$1 = ctx4;
                anonymousClass1.L$2 = function6;
                anonymousClass1.L$3 = function7;
                anonymousClass1.L$4 = open3;
                anonymousClass1.L$5 = read;
                anonymousClass1.L$6 = pick;
                anonymousClass1.L$7 = tap;
                anonymousClass1.label = 5;
                ctx6 = ctx4;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx7 = ctx6;
                function8 = function7;
                omegaPhoneDemo4 = omegaPhoneDemo3;
                tap2 = tap;
                function9 = function6;
                open4 = open3;
                read2 = read;
                pick3 = pick;
                OmegaPhoneApp omegaPhoneApp4 = OmegaPhoneApp.INSTANCE;
                String strRun$a4 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp4.execute(ctx7, null, strRun$a4, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess() && read2.getSuccess() && inSettings) {
                    boolean inSettings2 = tap2 != null && tap2.getSuccess();
                    if (inSettings2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success = open4.getSuccess();
                    String strTake2 = StringsKt.take(open4.getOutput(), 160);
                    String strTake3 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null || (output = tap2.getOutput()) == null) {
                        strTake = null;
                    } else {
                        strTake = StringsKt.take(output, 120);
                    }
                    Log.e(TAG, "FAIL open=" + success + ":" + strTake2 + " read=" + strTake3 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr = new String[5];
                strArr[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it3 = tap3;
                    strRun$block = run$block("tap " + pick4, it3.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr[2] = strRun$block;
                strArr[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr[4] = str2;
                String body = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function11 = (Function4) anonymousClass1.L$3;
                Function2<? super String, ? super Continuation<? super String>, ? extends Object> function12 = (Function2) anonymousClass1.L$2;
                Context ctx8 = (Context) anonymousClass1.L$1;
                OmegaPhoneDemo omegaPhoneDemo7 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                objExecute = $result2;
                function5 = function11;
                omegaPhoneDemo = omegaPhoneDemo7;
                ctx2 = ctx8;
                function3 = function12;
                open = (ToolExecutionResult) objExecute;
                anonymousClass1.L$0 = omegaPhoneDemo;
                anonymousClass1.L$1 = ctx2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = function5;
                anonymousClass1.L$4 = open;
                anonymousClass1.label = 2;
                if (DelayKt.delay(1500L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo2 = omegaPhoneDemo;
                open2 = open;
                OmegaPhoneApp omegaPhoneApp5 = OmegaPhoneApp.INSTANCE;
                String strRun$a5 = run$a(TuplesKt.to("action", "read"));
                anonymousClass1.L$0 = omegaPhoneDemo2;
                anonymousClass1.L$1 = ctx2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = function5;
                anonymousClass1.L$4 = open2;
                anonymousClass1.label = 3;
                objExecute2 = omegaPhoneApp5.execute(ctx2, null, strRun$a5, anonymousClass1);
                if (objExecute2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo3 = omegaPhoneDemo2;
                function6 = function3;
                open3 = open2;
                ctx3 = ctx2;
                function7 = function5;
                read = (ToolExecutionResult) objExecute2;
                Iterable candidates2 = CollectionsKt.listOf((Object[]) new String[]{"Network & internet", "网络和互联网", "Display", "显示", "Storage", "存储", "Battery", "电池"});
                Iterable $this$firstOrNull$iv2 = candidates2;
                it = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (String) element$iv;
                        $result = $result2;
                        if (StringsKt.contains$default((CharSequence) read.getOutput(), (CharSequence) it2, false, 2, (Object) null)) {
                            obj = element$iv;
                        } else {
                            $result2 = $result;
                        }
                    } else {
                        obj = null;
                    }
                }
                pick = (String) obj;
                if (pick != null) {
                    OmegaPhoneApp omegaPhoneApp6 = OmegaPhoneApp.INSTANCE;
                    String strRun$a6 = run$a(TuplesKt.to("action", "tap"), TuplesKt.to("text", pick));
                    anonymousClass1.L$0 = omegaPhoneDemo3;
                    anonymousClass1.L$1 = ctx3;
                    anonymousClass1.L$2 = function6;
                    anonymousClass1.L$3 = function7;
                    anonymousClass1.L$4 = open3;
                    anonymousClass1.L$5 = read;
                    anonymousClass1.L$6 = pick;
                    anonymousClass1.label = 4;
                    objExecute3 = omegaPhoneApp6.execute(ctx3, null, strRun$a6, anonymousClass1);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx5 = ctx3;
                    pick2 = pick;
                    tap = (ToolExecutionResult) objExecute3;
                    pick = pick2;
                    ctx4 = ctx5;
                } else {
                    ctx4 = ctx3;
                    tap = null;
                }
                anonymousClass1.L$0 = omegaPhoneDemo3;
                anonymousClass1.L$1 = ctx4;
                anonymousClass1.L$2 = function6;
                anonymousClass1.L$3 = function7;
                anonymousClass1.L$4 = open3;
                anonymousClass1.L$5 = read;
                anonymousClass1.L$6 = pick;
                anonymousClass1.L$7 = tap;
                anonymousClass1.label = 5;
                ctx6 = ctx4;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx7 = ctx6;
                function8 = function7;
                omegaPhoneDemo4 = omegaPhoneDemo3;
                tap2 = tap;
                function9 = function6;
                open4 = open3;
                read2 = read;
                pick3 = pick;
                OmegaPhoneApp omegaPhoneApp7 = OmegaPhoneApp.INSTANCE;
                String strRun$a7 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp7.execute(ctx7, null, strRun$a7, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings3 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success2 = open4.getSuccess();
                    String strTake4 = StringsKt.take(open4.getOutput(), 160);
                    String strTake5 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success2 + ":" + strTake4 + " read=" + strTake5 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr2 = new String[5];
                strArr2[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr2[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it4 = tap3;
                    strRun$block = run$block("tap " + pick4, it4.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr2[2] = strRun$block;
                strArr2[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr2[4] = str2;
                String body2 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr2)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body2);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                open2 = (ToolExecutionResult) anonymousClass1.L$4;
                function5 = (Function4) anonymousClass1.L$3;
                function3 = (Function2) anonymousClass1.L$2;
                ctx2 = (Context) anonymousClass1.L$1;
                omegaPhoneDemo2 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                OmegaPhoneApp omegaPhoneApp8 = OmegaPhoneApp.INSTANCE;
                String strRun$a8 = run$a(TuplesKt.to("action", "read"));
                anonymousClass1.L$0 = omegaPhoneDemo2;
                anonymousClass1.L$1 = ctx2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = function5;
                anonymousClass1.L$4 = open2;
                anonymousClass1.label = 3;
                objExecute2 = omegaPhoneApp8.execute(ctx2, null, strRun$a8, anonymousClass1);
                if (objExecute2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo3 = omegaPhoneDemo2;
                function6 = function3;
                open3 = open2;
                ctx3 = ctx2;
                function7 = function5;
                read = (ToolExecutionResult) objExecute2;
                Iterable candidates3 = CollectionsKt.listOf((Object[]) new String[]{"Network & internet", "网络和互联网", "Display", "显示", "Storage", "存储", "Battery", "电池"});
                Iterable $this$firstOrNull$iv3 = candidates3;
                it = $this$firstOrNull$iv3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (String) element$iv;
                        $result = $result2;
                        if (StringsKt.contains$default((CharSequence) read.getOutput(), (CharSequence) it2, false, 2, (Object) null)) {
                            obj = element$iv;
                        } else {
                            $result2 = $result;
                        }
                    } else {
                        obj = null;
                    }
                }
                pick = (String) obj;
                if (pick != null) {
                    OmegaPhoneApp omegaPhoneApp9 = OmegaPhoneApp.INSTANCE;
                    String strRun$a9 = run$a(TuplesKt.to("action", "tap"), TuplesKt.to("text", pick));
                    anonymousClass1.L$0 = omegaPhoneDemo3;
                    anonymousClass1.L$1 = ctx3;
                    anonymousClass1.L$2 = function6;
                    anonymousClass1.L$3 = function7;
                    anonymousClass1.L$4 = open3;
                    anonymousClass1.L$5 = read;
                    anonymousClass1.L$6 = pick;
                    anonymousClass1.label = 4;
                    objExecute3 = omegaPhoneApp9.execute(ctx3, null, strRun$a9, anonymousClass1);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx5 = ctx3;
                    pick2 = pick;
                    tap = (ToolExecutionResult) objExecute3;
                    pick = pick2;
                    ctx4 = ctx5;
                } else {
                    ctx4 = ctx3;
                    tap = null;
                }
                anonymousClass1.L$0 = omegaPhoneDemo3;
                anonymousClass1.L$1 = ctx4;
                anonymousClass1.L$2 = function6;
                anonymousClass1.L$3 = function7;
                anonymousClass1.L$4 = open3;
                anonymousClass1.L$5 = read;
                anonymousClass1.L$6 = pick;
                anonymousClass1.L$7 = tap;
                anonymousClass1.label = 5;
                ctx6 = ctx4;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx7 = ctx6;
                function8 = function7;
                omegaPhoneDemo4 = omegaPhoneDemo3;
                tap2 = tap;
                function9 = function6;
                open4 = open3;
                read2 = read;
                pick3 = pick;
                OmegaPhoneApp omegaPhoneApp10 = OmegaPhoneApp.INSTANCE;
                String strRun$a10 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp10.execute(ctx7, null, strRun$a10, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings4 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success3 = open4.getSuccess();
                    String strTake6 = StringsKt.take(open4.getOutput(), 160);
                    String strTake7 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success3 + ":" + strTake6 + " read=" + strTake7 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr3 = new String[5];
                strArr3[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr3[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it5 = tap3;
                    strRun$block = run$block("tap " + pick4, it5.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr3[2] = strRun$block;
                strArr3[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr3[4] = str2;
                String body3 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr3)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body3);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                ToolExecutionResult open6 = (ToolExecutionResult) anonymousClass1.L$4;
                Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function13 = (Function4) anonymousClass1.L$3;
                Function2<? super String, ? super Continuation<? super String>, ? extends Object> function14 = (Function2) anonymousClass1.L$2;
                Context ctx9 = (Context) anonymousClass1.L$1;
                OmegaPhoneDemo omegaPhoneDemo8 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                objExecute2 = $result2;
                omegaPhoneDemo3 = omegaPhoneDemo8;
                function6 = function14;
                open3 = open6;
                ctx3 = ctx9;
                function7 = function13;
                read = (ToolExecutionResult) objExecute2;
                Iterable candidates4 = CollectionsKt.listOf((Object[]) new String[]{"Network & internet", "网络和互联网", "Display", "显示", "Storage", "存储", "Battery", "电池"});
                Iterable $this$firstOrNull$iv4 = candidates4;
                it = $this$firstOrNull$iv4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it2 = (String) element$iv;
                        $result = $result2;
                        if (StringsKt.contains$default((CharSequence) read.getOutput(), (CharSequence) it2, false, 2, (Object) null)) {
                            obj = element$iv;
                        } else {
                            $result2 = $result;
                        }
                    } else {
                        obj = null;
                    }
                }
                pick = (String) obj;
                if (pick != null) {
                    OmegaPhoneApp omegaPhoneApp11 = OmegaPhoneApp.INSTANCE;
                    String strRun$a11 = run$a(TuplesKt.to("action", "tap"), TuplesKt.to("text", pick));
                    anonymousClass1.L$0 = omegaPhoneDemo3;
                    anonymousClass1.L$1 = ctx3;
                    anonymousClass1.L$2 = function6;
                    anonymousClass1.L$3 = function7;
                    anonymousClass1.L$4 = open3;
                    anonymousClass1.L$5 = read;
                    anonymousClass1.L$6 = pick;
                    anonymousClass1.label = 4;
                    objExecute3 = omegaPhoneApp11.execute(ctx3, null, strRun$a11, anonymousClass1);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx5 = ctx3;
                    pick2 = pick;
                    tap = (ToolExecutionResult) objExecute3;
                    pick = pick2;
                    ctx4 = ctx5;
                } else {
                    ctx4 = ctx3;
                    tap = null;
                }
                anonymousClass1.L$0 = omegaPhoneDemo3;
                anonymousClass1.L$1 = ctx4;
                anonymousClass1.L$2 = function6;
                anonymousClass1.L$3 = function7;
                anonymousClass1.L$4 = open3;
                anonymousClass1.L$5 = read;
                anonymousClass1.L$6 = pick;
                anonymousClass1.L$7 = tap;
                anonymousClass1.label = 5;
                ctx6 = ctx4;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx7 = ctx6;
                function8 = function7;
                omegaPhoneDemo4 = omegaPhoneDemo3;
                tap2 = tap;
                function9 = function6;
                open4 = open3;
                read2 = read;
                pick3 = pick;
                OmegaPhoneApp omegaPhoneApp12 = OmegaPhoneApp.INSTANCE;
                String strRun$a12 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp12.execute(ctx7, null, strRun$a12, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings5 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success4 = open4.getSuccess();
                    String strTake8 = StringsKt.take(open4.getOutput(), 160);
                    String strTake9 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success4 + ":" + strTake8 + " read=" + strTake9 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr4 = new String[5];
                strArr4[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr4[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it6 = tap3;
                    strRun$block = run$block("tap " + pick4, it6.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr4[2] = strRun$block;
                strArr4[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr4[4] = str2;
                String body4 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr4)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body4);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                pick2 = (String) anonymousClass1.L$6;
                read = (ToolExecutionResult) anonymousClass1.L$5;
                open3 = (ToolExecutionResult) anonymousClass1.L$4;
                function7 = (Function4) anonymousClass1.L$3;
                function6 = (Function2) anonymousClass1.L$2;
                ctx5 = (Context) anonymousClass1.L$1;
                omegaPhoneDemo3 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                objExecute3 = $result2;
                tap = (ToolExecutionResult) objExecute3;
                pick = pick2;
                ctx4 = ctx5;
                anonymousClass1.L$0 = omegaPhoneDemo3;
                anonymousClass1.L$1 = ctx4;
                anonymousClass1.L$2 = function6;
                anonymousClass1.L$3 = function7;
                anonymousClass1.L$4 = open3;
                anonymousClass1.L$5 = read;
                anonymousClass1.L$6 = pick;
                anonymousClass1.L$7 = tap;
                anonymousClass1.label = 5;
                ctx6 = ctx4;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx7 = ctx6;
                function8 = function7;
                omegaPhoneDemo4 = omegaPhoneDemo3;
                tap2 = tap;
                function9 = function6;
                open4 = open3;
                read2 = read;
                pick3 = pick;
                OmegaPhoneApp omegaPhoneApp13 = OmegaPhoneApp.INSTANCE;
                String strRun$a13 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp13.execute(ctx7, null, strRun$a13, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings6 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success5 = open4.getSuccess();
                    String strTake10 = StringsKt.take(open4.getOutput(), 160);
                    String strTake11 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success5 + ":" + strTake10 + " read=" + strTake11 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr5 = new String[5];
                strArr5[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr5[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it7 = tap3;
                    strRun$block = run$block("tap " + pick4, it7.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr5[2] = strRun$block;
                strArr5[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr5[4] = str2;
                String body5 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr5)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body5);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                tap2 = (ToolExecutionResult) anonymousClass1.L$7;
                pick3 = (String) anonymousClass1.L$6;
                read2 = (ToolExecutionResult) anonymousClass1.L$5;
                open4 = (ToolExecutionResult) anonymousClass1.L$4;
                function8 = (Function4) anonymousClass1.L$3;
                function9 = (Function2) anonymousClass1.L$2;
                ctx7 = (Context) anonymousClass1.L$1;
                omegaPhoneDemo4 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                OmegaPhoneApp omegaPhoneApp14 = OmegaPhoneApp.INSTANCE;
                String strRun$a14 = run$a(TuplesKt.to("action", "back"));
                anonymousClass1.L$0 = omegaPhoneDemo4;
                anonymousClass1.L$1 = function9;
                anonymousClass1.L$2 = function8;
                anonymousClass1.L$3 = open4;
                anonymousClass1.L$4 = read2;
                anonymousClass1.L$5 = pick3;
                anonymousClass1.L$6 = tap2;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 6;
                objExecute4 = omegaPhoneApp14.execute(ctx7, null, strRun$a14, anonymousClass1);
                if (objExecute4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaPhoneDemo5 = omegaPhoneDemo4;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings7 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success6 = open4.getSuccess();
                    String strTake12 = StringsKt.take(open4.getOutput(), 160);
                    String strTake13 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success6 + ":" + strTake12 + " read=" + strTake13 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr6 = new String[5];
                strArr6[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr6[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it8 = tap3;
                    strRun$block = run$block("tap " + pick4, it8.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr6[2] = strRun$block;
                strArr6[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr6[4] = str2;
                String body6 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr6)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body6);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 6:
                tap2 = (ToolExecutionResult) anonymousClass1.L$6;
                pick3 = (String) anonymousClass1.L$5;
                read2 = (ToolExecutionResult) anonymousClass1.L$4;
                open4 = (ToolExecutionResult) anonymousClass1.L$3;
                function8 = (Function4) anonymousClass1.L$2;
                function9 = (Function2) anonymousClass1.L$1;
                omegaPhoneDemo5 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                objExecute4 = $result2;
                back = (ToolExecutionResult) objExecute4;
                boolean inSettings8 = StringsKt.contains$default((CharSequence) read2.getOutput(), (CharSequence) "com.android.settings", false, 2, (Object) null);
                if (!open4.getSuccess()) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    Log.i(TAG, "PASS open=" + open4.getSuccess() + " read=" + StringsKt.lines(read2.getOutput()).size() + " lines tap=" + pick3 + " back=" + back.getSuccess());
                } else {
                    boolean success7 = open4.getSuccess();
                    String strTake14 = StringsKt.take(open4.getOutput(), 160);
                    String strTake15 = StringsKt.take(read2.getOutput(), 200);
                    if (tap2 != null) {
                        strTake = null;
                    } else {
                        strTake = null;
                    }
                    Log.e(TAG, "FAIL open=" + success7 + ":" + strTake14 + " read=" + strTake15 + " tap=" + pick3 + ":" + strTake);
                }
                anonymousClass1.L$0 = omegaPhoneDemo5;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = open4;
                anonymousClass1.L$3 = read2;
                anonymousClass1.L$4 = pick3;
                anonymousClass1.L$5 = tap2;
                anonymousClass1.L$6 = back;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 7;
                $result2 = function9.invoke("操控手机演示", anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if ($result2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                read3 = read2;
                open5 = open4;
                function10 = function8;
                tap3 = tap2;
                pick4 = pick3;
                omegaPhoneDemo6 = omegaPhoneDemo5;
                back2 = back;
                i3 = i2;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr7 = new String[5];
                strArr7[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr7[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it9 = tap3;
                    strRun$block = run$block("tap " + pick4, it9.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr7[2] = strRun$block;
                strArr7[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr7[4] = str2;
                String body7 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr7)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body7);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 7:
                i3 = anonymousClass1.I$0;
                ToolExecutionResult back3 = (ToolExecutionResult) anonymousClass1.L$6;
                ToolExecutionResult tap4 = (ToolExecutionResult) anonymousClass1.L$5;
                String pick5 = (String) anonymousClass1.L$4;
                ToolExecutionResult read4 = (ToolExecutionResult) anonymousClass1.L$3;
                ToolExecutionResult open7 = (ToolExecutionResult) anonymousClass1.L$2;
                Function4<? super String, ? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function15 = (Function4) anonymousClass1.L$1;
                OmegaPhoneDemo omegaPhoneDemo9 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                str3 = "back";
                back2 = back3;
                omegaPhoneDemo6 = omegaPhoneDemo9;
                function10 = function15;
                tap3 = tap4;
                open5 = open7;
                read3 = read4;
                pick4 = pick5;
                sid = (String) $result2;
                if (pick4 == null) {
                    str = "网络";
                } else {
                    str = pick4;
                }
                strPart = omegaPhoneDemo6.part("打开设置，看看有哪些选项，再点进「" + str + "」看看");
                anonymousClass1.L$0 = omegaPhoneDemo6;
                anonymousClass1.L$1 = function10;
                anonymousClass1.L$2 = open5;
                anonymousClass1.L$3 = read3;
                anonymousClass1.L$4 = pick4;
                anonymousClass1.L$5 = tap3;
                anonymousClass1.L$6 = back2;
                anonymousClass1.L$7 = sid;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 8;
                if (function10.invoke(sid, "user", strPart, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr8 = new String[5];
                strArr8[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr8[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it10 = tap3;
                    strRun$block = run$block("tap " + pick4, it10.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr8[2] = strRun$block;
                strArr8[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr8[4] = str2;
                String body8 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr8)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body8);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 8:
                i3 = anonymousClass1.I$0;
                sid = (String) anonymousClass1.L$7;
                back2 = (ToolExecutionResult) anonymousClass1.L$6;
                tap3 = (ToolExecutionResult) anonymousClass1.L$5;
                pick4 = (String) anonymousClass1.L$4;
                read3 = (ToolExecutionResult) anonymousClass1.L$3;
                open5 = (ToolExecutionResult) anonymousClass1.L$2;
                function10 = (Function4) anonymousClass1.L$1;
                omegaPhoneDemo6 = (OmegaPhoneDemo) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                str3 = "back";
                String[] strArr9 = new String[5];
                strArr9[0] = "好的，我用「操控手机」工具来做（以下是 phone_app 在 CI 模拟器上的真实输出）：";
                strArr9[1] = run$block("open 设置", open5.getOutput());
                if (tap3 != null) {
                    ToolExecutionResult it11 = tap3;
                    strRun$block = run$block("tap " + pick4, it11.getOutput());
                } else {
                    strRun$block = null;
                }
                strArr9[2] = strRun$block;
                strArr9[3] = run$block(str3, back2.getOutput());
                if (i3 != 0) {
                    str2 = "设置已打开：主页有 " + (StringsKt.lines(read3.getOutput()).size() - 1) + " 个可读元素，已点进「" + pick4 + "」再返回。模拟器上没有 Shizuku，所以没有用虚拟屏，改在主屏操作。";
                } else {
                    str2 = "这次没有完全成功（见上面的输出）。";
                }
                strArr9[4] = str2;
                String body9 = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr9)), "\n\n", null, null, 0, null, null, 62, null);
                strPart2 = omegaPhoneDemo6.part(body9);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 9;
                if (function10.invoke(sid, "assistant", strPart2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 9:
                ResultKt.throwOnFailure($result2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final String run$a(Pair<String, ? extends Object>... pairArr) throws JSONException {
        JSONObject $this$run_u24a_u24lambda_u241 = new JSONObject();
        $this$run_u24a_u24lambda_u241.put(DshToolRegistry.TITLE, "CI");
        for (Pair<String, ? extends Object> pair : pairArr) {
            $this$run_u24a_u24lambda_u241.put(pair.getFirst(), pair.getSecond());
        }
        String string = $this$run_u24a_u24lambda_u241.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final String run$block(String title, String out) {
        return "**🔧 phone_app · " + title + "**\n```\n" + StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.lines(out), 14), StringUtils.LF, null, null, 0, null, null, 62, null), 900) + "\n```";
    }

    private final String part(String s) {
        String string = new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", s)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
