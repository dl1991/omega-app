package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.State;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.ChatViewModel;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatShareDebug.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugKt$ChatShareDebugHost$3$1", f = "ChatShareDebug.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
final class ChatShareDebugKt$ChatShareDebugHost$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function1<String, Unit>> $open$delegate;
    final /* synthetic */ CompositionContext $parent;
    final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $prewarm;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ View $view;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatShareDebugKt$ChatShareDebugHost$3$1(String str, ChatViewModel chatViewModel, View view, CompositionContext compositionContext, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, State<? extends Function1<? super String, Unit>> state, Continuation<? super ChatShareDebugKt$ChatShareDebugHost$3$1> continuation) {
        super(2, continuation);
        this.$sessionId = str;
        this.$viewModel = chatViewModel;
        this.$view = view;
        this.$parent = compositionContext;
        this.$prewarm = function2;
        this.$open$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatShareDebugKt$ChatShareDebugHost$3$1(this.$sessionId, this.$viewModel, this.$view, this.$parent, this.$prewarm, this.$open$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatShareDebugKt$ChatShareDebugHost$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareDebugKt$ChatShareDebugHost$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ State<Function1<String, Unit>> $open$delegate;
        final /* synthetic */ CompositionContext $parent;
        final /* synthetic */ Function2<List<String>, Continuation<? super Unit>, Object> $prewarm;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ View $view;
        final /* synthetic */ ChatViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, ChatViewModel chatViewModel, View view, CompositionContext compositionContext, Function2<? super List<String>, ? super Continuation<? super Unit>, ? extends Object> function2, State<? extends Function1<? super String, Unit>> state) {
            this.$sessionId = str;
            this.$viewModel = chatViewModel;
            this.$view = view;
            this.$parent = compositionContext;
            this.$prewarm = function2;
            this.$open$delegate = state;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object emit(ChatShareDebugBridge.Event event, Continuation<? super Unit> continuation) {
            ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1 chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1;
            ChatShareDebugBridge.Event event2;
            Throwable th;
            ChatExportStage chatExportStage;
            Object objDebugRender;
            ChatShareDebugBridge.Event event3;
            CompletableDeferred completableDeferred;
            ChatMessage chatMessagePrevious;
            ChatMessage chatMessage;
            ChatMessage chatMessage2;
            if (continuation instanceof ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1) {
                chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1 = (ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1) continuation;
                if ((chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1 = new ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1(this, continuation);
                }
            } else {
                chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1 = new ChatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1(this, continuation);
            }
            Object obj = chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(event.getSessionId(), this.$sessionId)) {
                        return Unit.INSTANCE;
                    }
                    if (event instanceof ChatShareDebugBridge.OpenPicker) {
                        String messageId = ((ChatShareDebugBridge.OpenPicker) event).getMessageId();
                        if (messageId == null) {
                            List<ChatMessage> value = this.$viewModel.getUiMessages().getValue();
                            ListIterator<ChatMessage> listIterator = value.listIterator(value.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    chatMessagePrevious = listIterator.previous();
                                    chatMessage2 = chatMessagePrevious;
                                } else {
                                    chatMessagePrevious = null;
                                }
                                chatMessage = chatMessagePrevious;
                                if (chatMessage != null) {
                                    messageId = chatMessage.getId();
                                } else {
                                    messageId = null;
                                }
                            } while (!(Intrinsics.areEqual(chatMessage2.getRole(), "user") && !chatMessage2.isQueued()));
                            chatMessage = chatMessagePrevious;
                            if (chatMessage != null) {
                                messageId = chatMessage.getId();
                            } else {
                                messageId = null;
                            }
                        }
                        ChatShareDebugKt.ChatShareDebugHost$lambda$1(this.$open$delegate).invoke(messageId);
                        ((ChatShareDebugBridge.OpenPicker) event).getReply().complete(messageId);
                    } else {
                        if (!(event instanceof ChatShareDebugBridge.Render)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        View rootView = this.$view.getRootView();
                        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        ChatExportStage chatExportStage2 = new ChatExportStage((ViewGroup) rootView, this.$view, this.$parent);
                        try {
                            CompletableDeferred<JSONObject> reply = ((ChatShareDebugBridge.Render) event).getReply();
                            ChatViewModel chatViewModel = this.$viewModel;
                            JSONObject params = ((ChatShareDebugBridge.Render) event).getParams();
                            ChatExportRenderer chatExportRenderer = new ChatExportRenderer(chatExportStage2, this.$prewarm);
                            Context applicationContext = this.$view.getContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$0 = event;
                            chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$1 = chatExportStage2;
                            chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$2 = reply;
                            chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.label = 1;
                            objDebugRender = ChatShareDebugKt.debugRender(chatViewModel, params, chatExportRenderer, applicationContext, chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1);
                            if (objDebugRender == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            chatExportStage = chatExportStage2;
                            event3 = event;
                            completableDeferred = reply;
                            try {
                                completableDeferred.complete(objDebugRender);
                            } catch (Throwable th2) {
                                th = th2;
                                event2 = event3;
                                try {
                                    ((ChatShareDebugBridge.Render) event2).getReply().completeExceptionally(th);
                                } finally {
                                    chatExportStage.dispose();
                                }
                            }
                        } catch (Throwable th3) {
                            event2 = event;
                            th = th3;
                            chatExportStage = chatExportStage2;
                            ((ChatShareDebugBridge.Render) event2).getReply().completeExceptionally(th);
                            return Unit.INSTANCE;
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                case 1:
                    CompletableDeferred completableDeferred2 = (CompletableDeferred) chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$2;
                    chatExportStage = (ChatExportStage) chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$1;
                    event2 = (ChatShareDebugBridge.Event) chatShareDebugKt$ChatShareDebugHost$3$1$1$emit$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        event3 = event2;
                        objDebugRender = obj;
                        completableDeferred = completableDeferred2;
                        completableDeferred.complete(objDebugRender);
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        ((ChatShareDebugBridge.Render) event2).getReply().completeExceptionally(th);
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit((ChatShareDebugBridge.Event) value, (Continuation<? super Unit>) $completion);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (ChatShareDebugBridge.INSTANCE.getEvents().collect(new AnonymousClass1(this.$sessionId, this.$viewModel, this.$view, this.$parent, this.$prewarm, this.$open$delegate), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}
