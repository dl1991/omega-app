package com.openminis.app.ui.components;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DocumentEditorField.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.DocumentEditorFieldKt$DocumentEditorField$1$1", f = "DocumentEditorField.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class DocumentEditorFieldKt$DocumentEditorField$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextFieldValue $field;
    final /* synthetic */ MutableState<Boolean> $focused$delegate;
    final /* synthetic */ MutableState<TextLayoutResult> $layout$delegate;
    final /* synthetic */ float $margin;
    final /* synthetic */ BringIntoViewRequester $requester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DocumentEditorFieldKt$DocumentEditorField$1$1(TextFieldValue textFieldValue, BringIntoViewRequester bringIntoViewRequester, float f, MutableState<Boolean> mutableState, MutableState<TextLayoutResult> mutableState2, Continuation<? super DocumentEditorFieldKt$DocumentEditorField$1$1> continuation) {
        super(2, continuation);
        this.$field = textFieldValue;
        this.$requester = bringIntoViewRequester;
        this.$margin = f;
        this.$focused$delegate = mutableState;
        this.$layout$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DocumentEditorFieldKt$DocumentEditorField$1$1(this.$field, this.$requester, this.$margin, this.$focused$delegate, this.$layout$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DocumentEditorFieldKt$DocumentEditorField$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        TextLayoutResult result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$8(this.$focused$delegate) && (result = DocumentEditorFieldKt.DocumentEditorField_eKw1uXw$lambda$5(this.$layout$delegate)) != null) {
                    int caret = RangesKt.coerceIn(TextRange.m7375getEndimpl(this.$field.getSelection()), 0, result.getLayoutInput().getText().length());
                    this.label = 1;
                    if (this.$requester.bringIntoView(EditorCaret.INSTANCE.revealRect(result.getCursorRect(caret), this.$margin), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
