package com.openminis.app.ui.glass;

import android.content.Context;
import androidx.compose.runtime.MutableFloatState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.web.cdp.DesktopProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AmbientFog.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.glass.AmbientFogKt$rememberAmbientTime$1$1", f = "AmbientFog.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
final class AmbientFogKt$rememberAmbientTime$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $frameMs;
    final /* synthetic */ LifecycleOwner $owner;
    final /* synthetic */ MutableFloatState $t$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AmbientFogKt$rememberAmbientTime$1$1(LifecycleOwner lifecycleOwner, Context context, long j, MutableFloatState mutableFloatState, Continuation<? super AmbientFogKt$rememberAmbientTime$1$1> continuation) {
        super(2, continuation);
        this.$owner = lifecycleOwner;
        this.$context = context;
        this.$frameMs = j;
        this.$t$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AmbientFogKt$rememberAmbientTime$1$1(this.$owner, this.$context, this.$frameMs, this.$t$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AmbientFogKt$rememberAmbientTime$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.AmbientFogKt$rememberAmbientTime$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AmbientFog.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.glass.AmbientFogKt$rememberAmbientTime$1$1$1", f = "AmbientFog.kt", i = {0, 0, 0}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "invokeSuspend", n = {"last", "sinceCheck", "allowed"}, s = {"J$0", "J$1", "Z$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ long $frameMs;
        final /* synthetic */ MutableFloatState $t$delegate;
        long J$0;
        long J$1;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, long j, MutableFloatState mutableFloatState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$frameMs = j;
            this.$t$delegate = mutableFloatState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$frameMs, this.$t$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003b  */
        /* JADX WARN: Code duplicated, block: B:11:0x003e  */
        /* JADX WARN: Code duplicated, block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0068  */
        /* JADX WARN: Code duplicated, block: B:19:0x0072  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:15:0x0052). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0068
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1000(0x3e8, double:4.94E-321)
                switch(r2) {
                    case 0: goto L22;
                    case 1: goto L15;
                    default: goto Ld;
                }
            Ld:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L15:
                r2 = r18
                boolean r5 = r0.Z$0
                long r6 = r0.J$1
                long r8 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r2)
                r10 = r0
                goto L52
            L22:
                kotlin.ResultKt.throwOnFailure(r18)
                r2 = r18
                long r5 = java.lang.System.nanoTime()
                r7 = 0
                android.content.Context r9 = r0.$context
                boolean r9 = com.openminis.app.ui.glass.AmbientFogKt.ambientMotionAllowed(r9)
                r10 = r0
                r15 = r5
                r5 = r9
                r6 = r7
                r8 = r15
            L38:
                if (r5 == 0) goto L3e
                long r11 = r10.$frameMs
                goto L3f
            L3e:
                r11 = r3
            L3f:
                r13 = r10
                kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                r10.J$0 = r8
                r10.J$1 = r6
                r10.Z$0 = r5
                r14 = 1
                r10.label = r14
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r11, r13)
                if (r11 != r1) goto L52
                return r1
            L52:
                long r11 = java.lang.System.nanoTime()
                long r13 = r11 - r8
                float r13 = (float) r13
                r14 = 1315859240(0x4e6e6b28, float:1.0E9)
                float r13 = r13 / r14
                r8 = r11
                r11 = 1000(0x3e8, float:1.401E-42)
                float r11 = (float) r11
                float r11 = r11 * r13
                long r11 = (long) r11
                long r6 = r6 + r11
                int r11 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r11 < 0) goto L70
                android.content.Context r5 = r10.$context
                boolean r5 = com.openminis.app.ui.glass.AmbientFogKt.ambientMotionAllowed(r5)
                r6 = 0
            L70:
                if (r5 == 0) goto L38
                androidx.compose.runtime.MutableFloatState r11 = r10.$t$delegate
                androidx.compose.runtime.MutableFloatState r12 = r10.$t$delegate
                float r12 = com.openminis.app.ui.glass.AmbientFogKt.access$rememberAmbientTime$lambda$2(r12)
                r14 = 1048576000(0x3e800000, float:0.25)
                float r14 = kotlin.ranges.RangesKt.coerceAtMost(r13, r14)
                float r12 = r12 + r14
                r14 = 1163984896(0x45610000, float:3600.0)
                float r12 = r12 % r14
                com.openminis.app.ui.glass.AmbientFogKt.access$rememberAmbientTime$lambda$3(r11, r12)
                goto L38
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.glass.AmbientFogKt$rememberAmbientTime$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(this.$owner.getLifecycle(), Lifecycle.State.RESUMED, new AnonymousClass1(this.$context, this.$frameMs, this.$t$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
