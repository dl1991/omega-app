package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LogManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$1$1", f = "LogManagementScreen.kt", i = {}, l = {457}, m = "invokeSuspend", n = {}, s = {})
final class LogManagementScreenKt$LogDetailScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $fileName;
    final /* synthetic */ MutableState<LazyLogFile> $lazyLog$delegate;
    final /* synthetic */ MutableState<String> $loadError$delegate;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogManagementScreenKt$LogDetailScreen$1$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, Context context, String str, MutableState<LazyLogFile> mutableState3, Continuation<? super LogManagementScreenKt$LogDetailScreen$1$1> continuation) {
        super(2, continuation);
        this.$loading$delegate = mutableState;
        this.$loadError$delegate = mutableState2;
        this.$context = context;
        this.$fileName = str;
        this.$lazyLog$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LogManagementScreenKt$LogDetailScreen$1$1(this.$loading$delegate, this.$loadError$delegate, this.$context, this.$fileName, this.$lazyLog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LogManagementScreenKt$LogDetailScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<LazyLogFile> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                LogManagementScreenKt.LogDetailScreen$lambda$42(this.$loading$delegate, true);
                this.$loadError$delegate.setValue(null);
                mutableState = this.$lazyLog$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, this.$fileName, this.$loadError$delegate, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                MutableState<LazyLogFile> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((LazyLogFile) $result);
        LogManagementScreenKt.LogDetailScreen$lambda$42(this.$loading$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogManagementScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/settings/LazyLogFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.LogManagementScreenKt$LogDetailScreen$1$1$1", f = "LogManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LazyLogFile>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileName;
        final /* synthetic */ MutableState<String> $loadError$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, MutableState<String> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$fileName = str;
            this.$loadError$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$fileName, this.$loadError$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LazyLogFile> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    LazyLogFile lazyLogFileOpen = null;
                    try {
                        File file = new File(new File(this.$context.getFilesDir(), Routes.LOGS), this.$fileName);
                        if (file.exists()) {
                            lazyLogFileOpen = LazyLogFile.INSTANCE.open(file);
                        } else {
                            this.$loadError$delegate.setValue(this.$context.getString(R.string.log_not_found));
                        }
                        break;
                    } catch (Exception e) {
                        MutableState<String> mutableState = this.$loadError$delegate;
                        Context context = this.$context;
                        int i = R.string.log_error_reading;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        mutableState.setValue(context.getString(i, message));
                    }
                    return lazyLogFileOpen;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
