package com.openminis.app.ui.chat;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.ui.components.ModelSearch;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatModelPickerSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/components/ModelSearch$Result;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1", f = "ChatModelPickerSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelSearch.Result<ProviderInstance>>, Object> {
    final /* synthetic */ List<Pair<ProviderInstance, List<ModelEntry>>> $baseSections;
    final /* synthetic */ String $query;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1(List<? extends Pair<ProviderInstance, ? extends List<ModelEntry>>> list, String str, Continuation<? super ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1> continuation) {
        super(2, continuation);
        this.$baseSections = list;
        this.$query = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1(this.$baseSections, this.$query, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelSearch.Result<ProviderInstance>> continuation) {
        return ((ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$2$1$r$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatModelPickerSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ProviderInstance, String> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, Intrinsics.Kotlin.class, "sectionLabel", "ModelPickerSheet$sectionLabel(Lcom/openminis/app/data/model/ProviderInstance;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(ProviderInstance p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ChatModelPickerSheetKt.ModelPickerSheet$sectionLabel(p0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return ModelSearch.search$default(ModelSearch.INSTANCE, this.$baseSections, AnonymousClass1.INSTANCE, this.$query, 0, 8, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
