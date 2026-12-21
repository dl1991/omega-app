package com.openminis.app.ui.glass;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: GlassBackdrop.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/openminis/app/ui/glass/WeatherKind;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.glass.GlassBackdropKt$rememberWeather$weather$2$1", f = "GlassBackdrop.kt", i = {0, 1}, l = {32, 33}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
final class GlassBackdropKt$rememberWeather$weather$2$1 extends SuspendLambda implements Function2<ProduceStateScope<WeatherKind>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlassBackdropKt$rememberWeather$weather$2$1(Context context, Continuation<? super GlassBackdropKt$rememberWeather$weather$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GlassBackdropKt$rememberWeather$weather$2$1 glassBackdropKt$rememberWeather$weather$2$1 = new GlassBackdropKt$rememberWeather$weather$2$1(this.$context, continuation);
        glassBackdropKt$rememberWeather$weather$2$1.L$0 = obj;
        return glassBackdropKt$rememberWeather$weather$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<WeatherKind> produceStateScope, Continuation<? super Unit> continuation) {
        return ((GlassBackdropKt$rememberWeather$weather$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0067 -> B:9:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            switch(r1) {
                case 0: goto L2b;
                case 1: goto L1a;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L11:
            java.lang.Object r1 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r2 = r7
            goto L6b
        L1a:
            java.lang.Object r1 = r7.L$1
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            java.lang.Object r2 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r2 = (androidx.compose.runtime.ProduceStateScope) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r4 = r7
            r3 = r2
            r2 = r1
            r1 = r0
            r0 = r8
            goto L4f
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r1 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            r2 = r7
        L33:
            com.openminis.app.ui.glass.WeatherSource r3 = com.openminis.app.ui.glass.WeatherSource.INSTANCE
            android.content.Context r4 = r2.$context
            r5 = r2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r2.L$0 = r1
            r2.L$1 = r1
            r6 = 1
            r2.label = r6
            java.lang.Object r3 = r3.current(r4, r5)
            if (r3 != r0) goto L49
            return r0
        L49:
            r4 = r2
            r2 = r1
            r1 = r0
            r0 = r8
            r8 = r3
            r3 = r2
        L4f:
            r2.setValue(r8)
            r8 = r4
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r4.L$0 = r3
            r2 = 0
            r4.L$1 = r2
            r2 = 2
            r4.label = r2
            r5 = 1800000(0x1b7740, double:8.89318E-318)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r8 != r1) goto L67
            return r1
        L67:
            r8 = r0
            r0 = r1
            r1 = r3
            r2 = r4
        L6b:
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.glass.GlassBackdropKt$rememberWeather$weather$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
