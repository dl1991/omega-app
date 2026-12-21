package com.openminis.app.scheduled;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: ScheduledSessionHold.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.scheduled.ScheduledSessionHold$windowed$1$1", f = "ScheduledSessionHold.kt", i = {0, 0, 1}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 111}, m = "invokeSuspend", n = {"$this$flow", MainScreenWatch.KEY_NOW, "$this$flow"}, s = {"L$0", "J$0", "L$0"})
final class ScheduledSessionHold$windowed$1$1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<I, Long, T> $derive;
    final /* synthetic */ I $i;
    final /* synthetic */ Function1<I, Long> $leadOf;
    final /* synthetic */ Function1<I, List<ScheduledTask>> $tasksOf;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ScheduledSessionHold$windowed$1$1(Function2<? super I, ? super Long, ? extends T> function2, I i, Function1<? super I, ? extends List<ScheduledTask>> function1, Function1<? super I, Long> function3, Continuation<? super ScheduledSessionHold$windowed$1$1> continuation) {
        super(2, continuation);
        this.$derive = function2;
        this.$i = i;
        this.$tasksOf = function1;
        this.$leadOf = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScheduledSessionHold$windowed$1$1 scheduledSessionHold$windowed$1$1 = new ScheduledSessionHold$windowed$1$1(this.$derive, this.$i, this.$tasksOf, this.$leadOf, continuation);
        scheduledSessionHold$windowed$1$1.L$0 = obj;
        return scheduledSessionHold$windowed$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        return ((ScheduledSessionHold$windowed$1$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:15:0x0076  */
    /* JADX WARN: Code duplicated, block: B:17:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0098  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0098 -> B:9:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            switch(r1) {
                case 0: goto L28;
                case 1: goto L1b;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L11:
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r12)
            r2 = r11
            goto L9a
        L1b:
            long r1 = r11.J$0
            java.lang.Object r3 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r12)
            r10 = r11
            r7 = r1
            r9 = r3
            goto L55
        L28:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r2 = r11
        L30:
            long r3 = java.lang.System.currentTimeMillis()
            kotlin.jvm.functions.Function2<I, java.lang.Long, T> r5 = r2.$derive
            I r6 = r2.$i
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            java.lang.Object r5 = r5.invoke(r6, r7)
            r6 = r2
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r2.L$0 = r1
            r2.J$0 = r3
            r7 = 1
            r2.label = r7
            java.lang.Object r5 = r1.emit(r5, r6)
            if (r5 != r0) goto L52
            return r0
        L52:
            r9 = r1
            r10 = r2
            r7 = r3
        L55:
            com.openminis.app.scheduled.ScheduledSessionHold r1 = com.openminis.app.scheduled.ScheduledSessionHold.INSTANCE
            kotlin.jvm.functions.Function1<I, java.util.List<com.openminis.app.scheduled.ScheduledTask>> r2 = r10.$tasksOf
            I r3 = r10.$i
            java.lang.Object r2 = r2.invoke(r3)
            java.util.List r2 = (java.util.List) r2
            kotlin.jvm.functions.Function1<I, java.lang.Long> r3 = r10.$leadOf
            I r4 = r10.$i
            java.lang.Object r3 = r3.invoke(r4)
            java.lang.Number r3 = (java.lang.Number) r3
            long r5 = r3.longValue()
            r3 = r7
            java.lang.Long r1 = r1.nextWindowStart(r2, r3, r5)
            if (r1 == 0) goto L9b
            long r1 = r1.longValue()
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r1 - r3
            r5 = 0
            long r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r5)
            r5 = 50
            long r3 = r3 + r5
            r5 = r10
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r10.L$0 = r9
            r6 = 2
            r10.label = r6
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r1 != r0) goto L98
            return r0
        L98:
            r1 = r9
            r2 = r10
        L9a:
            goto L30
        L9b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.scheduled.ScheduledSessionHold$windowed$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
