package com.openminis.app.data.repository;

import android.util.Log;
import com.openminis.app.data.model.ProviderInstance;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ModelReconciler.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/repository/ModelReconciler;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lookup", "Lkotlin/Function1;", "", "Lcom/openminis/app/data/model/ProviderInstance;", "refresh", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "trigger", "Lkotlinx/coroutines/Job;", "instanceId", "forceRefresh", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelReconciler {

    @Deprecated
    public static final String TAG = "ProviderRepo";
    private final Function1<String, ProviderInstance> lookup;
    private final Function3<ProviderInstance, Boolean, Continuation<? super Unit>, Object> refresh;
    private final CoroutineScope scope;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelReconciler(CoroutineScope scope, Function1<? super String, ProviderInstance> lookup, Function3<? super ProviderInstance, ? super Boolean, ? super Continuation<? super Unit>, ? extends Object> refresh) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        this.scope = scope;
        this.lookup = lookup;
        this.refresh = refresh;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ModelReconciler$trigger$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelReconciler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ModelReconciler$trigger$1", f = "ModelReconciler.kt", i = {0}, l = {40}, m = "invokeSuspend", n = {"instance"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $instanceId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$instanceId = str;
            this.$forceRefresh = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelReconciler.this.new AnonymousClass1(this.$instanceId, this.$forceRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Throwable e;
            ProviderInstance instance;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ProviderInstance instance2 = (ProviderInstance) ModelReconciler.this.lookup.invoke(this.$instanceId);
                        if (instance2 != null) {
                            try {
                                Function3 function3 = ModelReconciler.this.refresh;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$forceRefresh);
                                this.L$0 = instance2;
                                this.label = 1;
                                if (function3.invoke(instance2, boolBoxBoolean, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                instance = instance2;
                                Log.i(ModelReconciler.TAG, "[ModelReconcile] refreshed " + instance.getId() + " (" + instance.getProviderType() + ") force=" + this.$forceRefresh);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                e = th;
                                instance = instance2;
                                Log.w(ModelReconciler.TAG, "[ModelReconcile] refresh failed for " + instance.getId() + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
                            }
                        } else {
                            Log.i(ModelReconciler.TAG, "[ModelReconcile] " + this.$instanceId + " no longer exists; skipped");
                            return Unit.INSTANCE;
                        }
                        break;
                    case 1:
                        instance = (ProviderInstance) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            Log.i(ModelReconciler.TAG, "[ModelReconcile] refreshed " + instance.getId() + " (" + instance.getProviderType() + ") force=" + this.$forceRefresh);
                            break;
                        } catch (Throwable th2) {
                            e = th2;
                            Log.w(ModelReconciler.TAG, "[ModelReconcile] refresh failed for " + instance.getId() + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        }
    }

    public final Job trigger(String instanceId, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(instanceId, forceRefresh, null), 3, null);
    }

    /* JADX INFO: compiled from: ModelReconciler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/data/repository/ModelReconciler$Companion;", "", "<init>", "()V", "TAG", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
