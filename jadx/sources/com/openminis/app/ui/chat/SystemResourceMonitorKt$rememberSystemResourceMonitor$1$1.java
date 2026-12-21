package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SystemResourceMonitor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1", f = "SystemResourceMonitor.kt", i = {0, 1, 2}, l = {278, 281, 282}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect", "$this$LaunchedEffect"}, s = {"L$0", "L$0", "L$0"})
final class SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $active;
    final /* synthetic */ Context $context;
    final /* synthetic */ SystemResourceMonitor $monitor;
    final /* synthetic */ MutableState<Integer> $tick$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1(boolean z, SystemResourceMonitor systemResourceMonitor, Context context, MutableState<Integer> mutableState, Continuation<? super SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1> continuation) {
        super(2, continuation);
        this.$active = z;
        this.$monitor = systemResourceMonitor;
        this.$context = context;
        this.$tick$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1 systemResourceMonitorKt$rememberSystemResourceMonitor$1$1 = new SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1(this.$active, this.$monitor, this.$context, this.$tick$delegate, continuation);
        systemResourceMonitorKt$rememberSystemResourceMonitor$1$1.L$0 = obj;
        return systemResourceMonitorKt$rememberSystemResourceMonitor$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a1 -> B:25:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 1
            switch(r1) {
                case 0: goto L2e;
                case 1: goto L26;
                case 2: goto L1d;
                case 3: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L13:
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r4 = r9
            goto La4
        L1d:
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r4 = r9
            goto L84
        L26:
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            boolean r4 = r9.$active
            if (r4 != 0) goto L41
            com.openminis.app.ui.chat.SystemResourceMonitor r0 = r9.$monitor
            r0.reset()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$1 r5 = new com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$1
            com.openminis.app.ui.chat.SystemResourceMonitor r6 = r9.$monitor
            android.content.Context r7 = r9.$context
            r5.<init>(r6, r7, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = r9
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r9.L$0 = r1
            r9.label = r3
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r6)
            if (r4 != r0) goto L60
            return r0
        L60:
            androidx.compose.runtime.MutableState<java.lang.Integer> r4 = r9.$tick$delegate
            int r4 = com.openminis.app.ui.chat.SystemResourceMonitorKt.access$rememberSystemResourceMonitor$lambda$2(r4)
            androidx.compose.runtime.MutableState<java.lang.Integer> r5 = r9.$tick$delegate
            int r4 = r4 + r3
            com.openminis.app.ui.chat.SystemResourceMonitorKt.access$rememberSystemResourceMonitor$lambda$3(r5, r4)
            r4 = r9
        L6d:
            boolean r5 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r5 == 0) goto Lb1
            r5 = r4
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r4.L$0 = r1
            r6 = 2
            r4.label = r6
            r6 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r6, r5)
            if (r5 != r0) goto L84
            return r0
        L84:
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$2 r6 = new com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$2
            com.openminis.app.ui.chat.SystemResourceMonitor r7 = r4.$monitor
            android.content.Context r8 = r4.$context
            r6.<init>(r7, r8, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = r4
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r4.L$0 = r1
            r8 = 3
            r4.label = r8
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r5 != r0) goto La4
            return r0
        La4:
            androidx.compose.runtime.MutableState<java.lang.Integer> r5 = r4.$tick$delegate
            int r5 = com.openminis.app.ui.chat.SystemResourceMonitorKt.access$rememberSystemResourceMonitor$lambda$2(r5)
            androidx.compose.runtime.MutableState<java.lang.Integer> r6 = r4.$tick$delegate
            int r5 = r5 + r3
            com.openminis.app.ui.chat.SystemResourceMonitorKt.access$rememberSystemResourceMonitor$lambda$3(r6, r5)
            goto L6d
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemResourceMonitor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$1", f = "SystemResourceMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SystemResourceMonitor $monitor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SystemResourceMonitor systemResourceMonitor, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$monitor = systemResourceMonitor;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$monitor, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$monitor.sampleOnce(this.$context);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SystemResourceMonitor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1$2", f = "SystemResourceMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SystemResourceMonitor $monitor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SystemResourceMonitor systemResourceMonitor, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$monitor = systemResourceMonitor;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$monitor, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$monitor.sampleOnce(this.$context);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
