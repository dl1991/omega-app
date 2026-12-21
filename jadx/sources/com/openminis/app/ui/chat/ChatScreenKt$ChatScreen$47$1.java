package com.openminis.app.ui.chat;

import android.net.Uri;
import androidx.compose.runtime.State;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$47$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$47$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $minisOpenTerminalVisible$delegate;
    final /* synthetic */ State<Uri> $pendingMinisOpenUrl$delegate;
    final /* synthetic */ Function1<String, Unit> $urlClickHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$47$1(Function1<? super String, Unit> function1, State<? extends Uri> state, State<Boolean> state2, Continuation<? super ChatScreenKt$ChatScreen$47$1> continuation) {
        super(2, continuation);
        this.$urlClickHandler = function1;
        this.$pendingMinisOpenUrl$delegate = state;
        this.$minisOpenTerminalVisible$delegate = state2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$47$1(this.$urlClickHandler, this.$pendingMinisOpenUrl$delegate, this.$minisOpenTerminalVisible$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Uri url = ChatScreenKt.ChatScreen$lambda$317(this.$pendingMinisOpenUrl$delegate);
                if (url != null && !ChatScreenKt.ChatScreen$lambda$318(this.$minisOpenTerminalVisible$delegate)) {
                    Function1<String, Unit> function1 = this.$urlClickHandler;
                    String string = url.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    function1.invoke(string);
                    MinisOpenUrlBroker.INSTANCE.consume();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
