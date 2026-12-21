package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/omegabot/ui/PhoneControlStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1", f = "OmegaSetupScreens.kt", i = {0, 1}, l = {123, ConfigOffloadHandler.EXIT_TIMEOUT}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
final class OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1 extends SuspendLambda implements Function2<ProduceStateScope<PhoneControlStatus>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1(Context context, Continuation<? super OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1 omegaSetupScreensKt$rememberPhoneControlStatus$st$2$1 = new OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1(this.$ctx, continuation);
        omegaSetupScreensKt$rememberPhoneControlStatus$st$2$1.L$0 = obj;
        return omegaSetupScreensKt$rememberPhoneControlStatus$st$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<PhoneControlStatus> produceStateScope, Continuation<? super Unit> continuation) {
        return ((OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0072 -> B:9:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            switch(r1) {
                case 0: goto L2d;
                case 1: goto L1c;
                case 2: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L12:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r3 = r8
            goto L76
        L1c:
            java.lang.Object r1 = r8.L$1
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            java.lang.Object r3 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r3 = (androidx.compose.runtime.ProduceStateScope) r3
            kotlin.ResultKt.throwOnFailure(r9)
            r5 = r8
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            goto L5c
        L2d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            r3 = r8
        L35:
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1$1 r5 = new com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1$1
            android.content.Context r6 = r3.$ctx
            r5.<init>(r6, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r3
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r3.L$0 = r1
            r3.L$1 = r1
            r7 = 1
            r3.label = r7
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r6)
            if (r4 != r0) goto L56
            return r0
        L56:
            r5 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            r9 = r4
            r4 = r3
        L5c:
            r3.setValue(r9)
            r9 = r5
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r5.L$0 = r4
            r5.L$1 = r2
            r3 = 2
            r5.label = r3
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r9)
            if (r9 != r1) goto L72
            return r1
        L72:
            r9 = r0
            r0 = r1
            r1 = r4
            r3 = r5
        L76:
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/omegabot/ui/PhoneControlStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.ui.OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1$1", f = "OmegaSetupScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhoneControlStatus>, Object> {
        final /* synthetic */ Context $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhoneControlStatus> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return PhoneControlStatus.INSTANCE.read(this.$ctx);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
