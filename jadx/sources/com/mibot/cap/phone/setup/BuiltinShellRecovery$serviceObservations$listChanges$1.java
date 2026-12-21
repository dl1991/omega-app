package com.mibot.cap.phone.setup;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$listChanges$1", f = "BuiltinShellRecovery.kt", i = {0, 0}, l = {173, 174}, m = "invokeSuspend", n = {"$this$callbackFlow", "observer"}, s = {"L$0", "L$1"})
final class BuiltinShellRecovery$serviceObservations$listChanges$1 extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContentResolver $cr;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellRecovery$serviceObservations$listChanges$1(ContentResolver contentResolver, Continuation<? super BuiltinShellRecovery$serviceObservations$listChanges$1> continuation) {
        super(2, continuation);
        this.$cr = contentResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BuiltinShellRecovery$serviceObservations$listChanges$1 builtinShellRecovery$serviceObservations$listChanges$1 = new BuiltinShellRecovery$serviceObservations$listChanges$1(this.$cr, continuation);
        builtinShellRecovery$serviceObservations$listChanges$1.L$0 = obj;
        return builtinShellRecovery$serviceObservations$listChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Unit> producerScope, Continuation<? super Unit> continuation) {
        return ((BuiltinShellRecovery$serviceObservations$listChanges$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope;
        final BuiltinShellRecovery$serviceObservations$listChanges$1$observer$1 builtinShellRecovery$serviceObservations$listChanges$1$observer$1;
        final ContentResolver contentResolver;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                producerScope = (ProducerScope) this.L$0;
                ContentObserver contentObserver = new ContentObserver() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$listChanges$1$observer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(null);
                    }

                    @Override // android.database.ContentObserver
                    public void onChange(boolean selfChange) {
                        producerScope.mo14678trySendJP2dKIU(Unit.INSTANCE);
                    }
                };
                this.$cr.registerContentObserver(Settings.Secure.getUriFor("enabled_accessibility_services"), false, contentObserver);
                this.L$0 = producerScope;
                this.L$1 = contentObserver;
                this.label = 1;
                builtinShellRecovery$serviceObservations$listChanges$1$observer$1 = contentObserver;
                if (producerScope.send(Unit.INSTANCE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                contentResolver = this.$cr;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$listChanges$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BuiltinShellRecovery$serviceObservations$listChanges$1.invokeSuspend$lambda$0(contentResolver, builtinShellRecovery$serviceObservations$listChanges$1$observer$1);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                BuiltinShellRecovery$serviceObservations$listChanges$1$observer$1 builtinShellRecovery$serviceObservations$listChanges$1$observer$2 = (BuiltinShellRecovery$serviceObservations$listChanges$1$observer$1) this.L$1;
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                builtinShellRecovery$serviceObservations$listChanges$1$observer$1 = builtinShellRecovery$serviceObservations$listChanges$1$observer$2;
                contentResolver = this.$cr;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$listChanges$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BuiltinShellRecovery$serviceObservations$listChanges$1.invokeSuspend$lambda$0(contentResolver, builtinShellRecovery$serviceObservations$listChanges$1$observer$1);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ContentResolver $cr, BuiltinShellRecovery$serviceObservations$listChanges$1$observer$1 $observer) {
        $cr.unregisterContentObserver($observer);
        return Unit.INSTANCE;
    }
}
