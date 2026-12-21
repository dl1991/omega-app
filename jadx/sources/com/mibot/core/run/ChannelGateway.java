package com.mibot.core.run;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChannelGateway.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/run/ChannelGateway;", "", "owners", "Lcom/mibot/core/run/OwnerIdentity;", "activeAsk", "Lkotlin/Function1;", "", "Lcom/mibot/core/run/Delivery$Ask;", "route", "Lcom/mibot/core/run/ChannelGateway$Route;", "<init>", "(Lcom/mibot/core/run/OwnerIdentity;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/run/ChannelGateway$Route;)V", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "channel", "Lcom/mibot/core/run/Channel;", "Route", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelGateway {
    private final Function1<String, Delivery.Ask> activeAsk;
    private final OwnerIdentity owners;
    private final Route route;

    /* JADX INFO: compiled from: ChannelGateway.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/run/ChannelGateway$Route;", "", "newTask", "", "peer", "Lcom/mibot/core/run/ChannelPeer;", "messageId", "", "text", "(Lcom/mibot/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answer", "", "threadId", "askId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PageDialog.CONFIRM, "choice", "Lcom/mibot/core/action/ConfirmChoice;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/action/ConfirmChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "runId", "Lcom/mibot/core/run/RunId;", "stop-jBimF8Q", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAsk", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Route {
        Object answer(String str, String str2, String str3, Continuation<? super Boolean> continuation);

        Object cancelAsk(String str, Continuation<? super Unit> continuation);

        Object confirm(String str, String str2, ConfirmChoice confirmChoice, Continuation<? super Boolean> continuation);

        Object newTask(ChannelPeer channelPeer, String str, String str2, Continuation<? super Unit> continuation);

        /* JADX INFO: renamed from: stop-jBimF8Q, reason: not valid java name */
        Object m8817stopjBimF8Q(String str, Continuation<? super Unit> continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelGateway(OwnerIdentity owners, Function1<? super String, Delivery.Ask> activeAsk, Route route) {
        Intrinsics.checkNotNullParameter(owners, "owners");
        Intrinsics.checkNotNullParameter(activeAsk, "activeAsk");
        Intrinsics.checkNotNullParameter(route, "route");
        this.owners = owners;
        this.activeAsk = activeAsk;
        this.route = route;
    }

    /* JADX INFO: renamed from: com.mibot.core.run.ChannelGateway$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChannelGateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements ChannelInputSink {
        final /* synthetic */ Channel $channel;
        final /* synthetic */ ChannelGateway this$0;

        AnonymousClass1(Channel channel, ChannelGateway channelGateway) {
            this.$channel = channel;
            this.this$0 = channelGateway;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0109  */
        /* JADX WARN: Code duplicated, block: B:52:0x0161 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.mibot.core.run.ChannelInputSink
        public final Object receive(ChannelInput input, Continuation<? super Unit> continuation) {
            ChannelGateway$start$1$receive$1 channelGateway$start$1$receive$1;
            AnonymousClass1 anonymousClass1;
            Object objAnswer;
            AnonymousClass1 anonymousClass2;
            Route route;
            ChannelPeer peer;
            String messageId;
            String text;
            if (continuation instanceof ChannelGateway$start$1$receive$1) {
                channelGateway$start$1$receive$1 = (ChannelGateway$start$1$receive$1) continuation;
                if ((channelGateway$start$1$receive$1.label & Integer.MIN_VALUE) != 0) {
                    channelGateway$start$1$receive$1.label -= Integer.MIN_VALUE;
                } else {
                    channelGateway$start$1$receive$1 = new ChannelGateway$start$1$receive$1(this, continuation);
                }
            } else {
                channelGateway$start$1$receive$1 = new ChannelGateway$start$1$receive$1(this, continuation);
            }
            Object $result = channelGateway$start$1$receive$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (channelGateway$start$1$receive$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1 = this;
                    if (!Intrinsics.areEqual(input.getPeer().getChannelId(), anonymousClass1.$channel.getId()) || !anonymousClass1.this$0.owners.isOwner(input.getPeer())) {
                        return Unit.INSTANCE;
                    }
                    if (input instanceof ChannelInput.Stop) {
                        Route route2 = anonymousClass1.this$0.route;
                        String strM8821getRunIdEeC5jE = ((ChannelInput.Stop) input).m8821getRunIdEeC5jE();
                        channelGateway$start$1$receive$1.label = 1;
                        if (route2.m8817stopjBimF8Q(strM8821getRunIdEeC5jE, channelGateway$start$1$receive$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (input instanceof ChannelInput.Text) {
                        Delivery.Ask ask = (Delivery.Ask) anonymousClass1.this$0.activeAsk.invoke(((ChannelInput.Text) input).getPeer().getThreadId());
                        if (((ChannelInput.Text) input).getReplyToAskId() != null) {
                            if (Intrinsics.areEqual(ask != null ? ask.getAskId() : null, ((ChannelInput.Text) input).getReplyToAskId()) && ask.getKind() == Delivery.Ask.Kind.Input) {
                                Route route3 = anonymousClass1.this$0.route;
                                String threadId = ((ChannelInput.Text) input).getPeer().getThreadId();
                                String askId = ask.getAskId();
                                String text2 = ((ChannelInput.Text) input).getText();
                                channelGateway$start$1$receive$1.L$0 = anonymousClass1;
                                channelGateway$start$1$receive$1.L$1 = input;
                                channelGateway$start$1$receive$1.label = 2;
                                objAnswer = route3.answer(threadId, askId, text2, channelGateway$start$1$receive$1);
                                if (objAnswer == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                anonymousClass2 = anonymousClass1;
                                if (((Boolean) objAnswer).booleanValue()) {
                                    anonymousClass2.$channel.acknowledge(((ChannelInput.Text) input).getMessageId());
                                }
                            }
                        }
                        if (ask != null) {
                            Route route4 = anonymousClass1.this$0.route;
                            String threadId2 = ((ChannelInput.Text) input).getPeer().getThreadId();
                            channelGateway$start$1$receive$1.L$0 = anonymousClass1;
                            channelGateway$start$1$receive$1.L$1 = input;
                            channelGateway$start$1$receive$1.label = 3;
                            if (route4.cancelAsk(threadId2, channelGateway$start$1$receive$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        route = anonymousClass1.this$0.route;
                        peer = ((ChannelInput.Text) input).getPeer();
                        messageId = ((ChannelInput.Text) input).getMessageId();
                        text = ((ChannelInput.Text) input).getText();
                        channelGateway$start$1$receive$1.L$0 = null;
                        channelGateway$start$1$receive$1.L$1 = null;
                        channelGateway$start$1$receive$1.label = 4;
                        if (route.newTask(peer, messageId, text, channelGateway$start$1$receive$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (!(input instanceof ChannelInput.Confirm)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Delivery.Ask ask2 = (Delivery.Ask) anonymousClass1.this$0.activeAsk.invoke(((ChannelInput.Confirm) input).getPeer().getThreadId());
                        if (Intrinsics.areEqual(ask2 != null ? ask2.getAskId() : null, ((ChannelInput.Confirm) input).getAskId()) && ask2.getKind() == Delivery.Ask.Kind.Confirm && anonymousClass1.$channel.getConfirms()) {
                            Route route5 = anonymousClass1.this$0.route;
                            String threadId3 = ((ChannelInput.Confirm) input).getPeer().getThreadId();
                            String askId2 = ask2.getAskId();
                            ConfirmChoice choice = ((ChannelInput.Confirm) input).getChoice();
                            channelGateway$start$1$receive$1.label = 5;
                            if (route5.confirm(threadId3, askId2, choice, channelGateway$start$1$receive$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                case 4:
                case 5:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 2:
                    input = (ChannelInput) channelGateway$start$1$receive$1.L$1;
                    anonymousClass2 = (AnonymousClass1) channelGateway$start$1$receive$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objAnswer = $result;
                    if (((Boolean) objAnswer).booleanValue()) {
                        anonymousClass2.$channel.acknowledge(((ChannelInput.Text) input).getMessageId());
                    }
                    return Unit.INSTANCE;
                case 3:
                    input = (ChannelInput) channelGateway$start$1$receive$1.L$1;
                    anonymousClass1 = (AnonymousClass1) channelGateway$start$1$receive$1.L$0;
                    ResultKt.throwOnFailure($result);
                    route = anonymousClass1.this$0.route;
                    peer = ((ChannelInput.Text) input).getPeer();
                    messageId = ((ChannelInput.Text) input).getMessageId();
                    text = ((ChannelInput.Text) input).getText();
                    channelGateway$start$1$receive$1.L$0 = null;
                    channelGateway$start$1$receive$1.L$1 = null;
                    channelGateway$start$1$receive$1.label = 4;
                    if (route.newTask(peer, messageId, text, channelGateway$start$1$receive$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final AutoCloseable start(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel.start(new AnonymousClass1(channel, this));
    }
}
