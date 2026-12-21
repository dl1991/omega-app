package com.openminis.app.provider;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.google.mlkit.common.MlKitException;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMStreamChunk;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: LLMProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a8\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"failOnSilentEmptyCompletion", "Lkotlinx/coroutines/flow/Flow;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "providerName", "", "withIdleTimeout", ExifInterface.GPS_DIRECTION_TRUE, "idleMs", "", "onTimeout", "Lkotlin/Function1;", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LLMProviderKt {

    /* JADX INFO: renamed from: com.openminis.app.provider.LLMProviderKt$failOnSilentEmptyCompletion$1, reason: invalid class name */
    /* JADX INFO: compiled from: LLMProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/openminis/app/data/model/LLMStreamChunk;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.LLMProviderKt$failOnSilentEmptyCompletion$1", f = "LLMProvider.kt", i = {0, 0}, l = {158}, m = "invokeSuspend", n = {"sawContent", "sawFinishReason"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super LLMStreamChunk>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $providerName;
        final /* synthetic */ Flow<LLMStreamChunk> $this_failOnSilentEmptyCompletion;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Flow<? extends LLMStreamChunk> flow, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_failOnSilentEmptyCompletion = flow;
            this.$providerName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_failOnSilentEmptyCompletion, this.$providerName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super LLMStreamChunk> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws LLMError.TransientError {
            Ref.BooleanRef sawContent;
            Ref.BooleanRef sawFinishReason;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final FlowCollector $this$flow = (FlowCollector) this.L$0;
                    final Ref.BooleanRef sawContent2 = new Ref.BooleanRef();
                    final Ref.BooleanRef sawFinishReason2 = new Ref.BooleanRef();
                    this.L$0 = sawContent2;
                    this.L$1 = sawFinishReason2;
                    this.label = 1;
                    if (this.$this_failOnSilentEmptyCompletion.collect(new FlowCollector() { // from class: com.openminis.app.provider.LLMProviderKt.failOnSilentEmptyCompletion.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((LLMStreamChunk) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(LLMStreamChunk chunk, Continuation<? super Unit> continuation) {
                            if (chunk instanceof LLMStreamChunk.Text) {
                                if (((LLMStreamChunk.Text) chunk).getText().length() > 0) {
                                    sawContent2.element = true;
                                }
                            } else if (chunk instanceof LLMStreamChunk.ThinkingDelta) {
                                if (((LLMStreamChunk.ThinkingDelta) chunk).getText().length() > 0) {
                                    sawContent2.element = true;
                                }
                            } else if (chunk instanceof LLMStreamChunk.ReasoningContent) {
                                if (((LLMStreamChunk.ReasoningContent) chunk).getContent().length() > 0) {
                                    sawContent2.element = true;
                                }
                            } else if ((chunk instanceof LLMStreamChunk.ToolUseStart) || (chunk instanceof LLMStreamChunk.ToolInputDelta) || (chunk instanceof LLMStreamChunk.ToolCallComplete) || (chunk instanceof LLMStreamChunk.MediaAttachment)) {
                                sawContent2.element = true;
                            } else if ((chunk instanceof LLMStreamChunk.Finished) && ((LLMStreamChunk.Finished) chunk).getStopReason() != null) {
                                sawFinishReason2.element = true;
                            }
                            Object objEmit = $this$flow.emit(chunk, continuation);
                            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sawContent = sawContent2;
                    sawFinishReason = sawFinishReason2;
                    break;
                    break;
                case 1:
                    sawFinishReason = (Ref.BooleanRef) this.L$1;
                    sawContent = (Ref.BooleanRef) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (!sawContent.element && !sawFinishReason.element) {
                Log.w("LLMProvider", this.$providerName + ": stream completed with no content and no finish reason — treating as transient upstream failure");
                throw new LLMError.TransientError("Server returned an empty response (connection dropped or upstream error)", null, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public static final Flow<LLMStreamChunk> failOnSilentEmptyCompletion(Flow<? extends LLMStreamChunk> flow, String providerName) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return FlowKt.flow(new AnonymousClass1(flow, providerName, null));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LLMProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1", f = "LLMProvider.kt", i = {}, l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "invokeSuspend", n = {}, s = {})
    static final class C16681<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $idleMs;
        final /* synthetic */ Function1<Long, Unit> $onTimeout;
        final /* synthetic */ Flow<T> $this_withIdleTimeout;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C16681(Flow<? extends T> flow, long j, Function1<? super Long, Unit> function1, Continuation<? super C16681> continuation) {
            super(2, continuation);
            this.$this_withIdleTimeout = flow;
            this.$idleMs = j;
            this.$onTimeout = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16681 c16681 = new C16681(this.$this_withIdleTimeout, this.$idleMs, this.$onTimeout, continuation);
            c16681.L$0 = obj;
            return c16681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((C16681) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LLMProvider.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1$1", f = "LLMProvider.kt", i = {0, 1}, l = {212, 228}, m = "invokeSuspend", n = {"channel", "channel"}, s = {"L$0", "L$0"})
        static final class C02141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<T> $$this$flow;
            final /* synthetic */ long $idleMs;
            final /* synthetic */ Function1<Long, Unit> $onTimeout;
            final /* synthetic */ Flow<T> $this_withIdleTimeout;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C02141(Flow<? extends T> flow, long j, Function1<? super Long, Unit> function1, FlowCollector<? super T> flowCollector, Continuation<? super C02141> continuation) {
                super(2, continuation);
                this.$this_withIdleTimeout = flow;
                this.$idleMs = j;
                this.$onTimeout = function1;
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02141 c02141 = new C02141(this.$this_withIdleTimeout, this.$idleMs, this.$onTimeout, this.$$this$flow, continuation);
                c02141.L$0 = obj;
                return c02141;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x004f A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:12:0x0050  */
            /* JADX WARN: Code duplicated, block: B:15:0x005b  */
            /* JADX WARN: Code duplicated, block: B:17:0x0065  */
            /* JADX WARN: Code duplicated, block: B:19:0x006f  */
            /* JADX WARN: Code duplicated, block: B:21:0x0072  */
            /* JADX WARN: Code duplicated, block: B:23:0x0074  */
            /* JADX WARN: Code duplicated, block: B:25:0x008b A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:26:0x008c  */
            /* JADX WARN: Code duplicated, block: B:28:0x0091  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008c -> B:9:0x0037). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 0
                    switch(r1) {
                        case 0: goto L29;
                        case 1: goto L1d;
                        case 2: goto L12;
                        default: goto La;
                    }
                La:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L12:
                    java.lang.Object r1 = r10.L$0
                    kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1
                    kotlin.ResultKt.throwOnFailure(r11)
                    r3 = r1
                    r1 = r10
                    goto L90
                L1d:
                    java.lang.Object r1 = r10.L$0
                    kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1
                    kotlin.ResultKt.throwOnFailure(r11)
                    r3 = r10
                    r4 = r1
                    r1 = r0
                    r0 = r11
                    goto L56
                L29:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r1 = r10.L$0
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                    kotlinx.coroutines.flow.Flow<T> r3 = r10.$this_withIdleTimeout
                    kotlinx.coroutines.channels.ReceiveChannel r3 = kotlinx.coroutines.flow.FlowKt.produceIn(r3, r1)
                    r1 = r10
                L37:
                    long r4 = r1.$idleMs
                    com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1$1$result$1 r6 = new com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1$1$result$1
                    r6.<init>(r3, r2)
                    kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
                    r7 = r1
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    r1.L$0 = r3
                    r8 = 1
                    r1.label = r8
                    java.lang.Object r4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r6, r7)
                    if (r4 != r0) goto L50
                    return r0
                L50:
                    r9 = r0
                    r0 = r11
                    r11 = r4
                    r4 = r3
                    r3 = r1
                    r1 = r9
                L56:
                    kotlinx.coroutines.channels.ChannelResult r11 = (kotlinx.coroutines.channels.ChannelResult) r11
                    r5 = 2
                    if (r11 == 0) goto L91
                    java.lang.Object r6 = r11.getHolder()
                    boolean r6 = kotlinx.coroutines.channels.ChannelResult.m14701isClosedimpl(r6)
                    if (r6 == 0) goto L74
                    java.lang.Object r1 = r11.getHolder()
                    java.lang.Throwable r11 = kotlinx.coroutines.channels.ChannelResult.m14697exceptionOrNullimpl(r1)
                    if (r11 != 0) goto L72
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                L72:
                    r1 = 0
                    throw r11
                L74:
                    kotlinx.coroutines.flow.FlowCollector<T> r6 = r3.$$this$flow
                    java.lang.Object r7 = r11.getHolder()
                    java.lang.Object r7 = kotlinx.coroutines.channels.ChannelResult.m14699getOrThrowimpl(r7)
                    r8 = r3
                    kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                    r3.L$0 = r4
                    r3.label = r5
                    java.lang.Object r11 = r6.emit(r7, r8)
                    if (r11 != r1) goto L8c
                    return r1
                L8c:
                    r11 = r0
                    r0 = r1
                    r1 = r3
                    r3 = r4
                L90:
                    goto L37
                L91:
                    kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r11 = r3.$onTimeout
                    long r6 = r3.$idleMs
                    java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)
                    r11.invoke(r1)
                    com.openminis.app.data.model.LLMError$TransientError r11 = new com.openminis.app.data.model.LLMError$TransientError
                    long r6 = r3.$idleMs
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r8 = "Stream idle for "
                    java.lang.StringBuilder r1 = r1.append(r8)
                    java.lang.StringBuilder r1 = r1.append(r6)
                    java.lang.String r6 = "ms with no new data"
                    java.lang.StringBuilder r1 = r1.append(r6)
                    java.lang.String r1 = r1.toString()
                    r11.<init>(r1, r2, r5, r2)
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.LLMProviderKt.C16681.C02141.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FlowCollector $this$flow = (FlowCollector) this.L$0;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(new C02141(this.$this_withIdleTimeout, this.$idleMs, this.$onTimeout, $this$flow, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> Flow<T> withIdleTimeout(Flow<? extends T> flow, long idleMs, Function1<? super Long, Unit> onTimeout) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        return FlowKt.flow(new C16681(flow, idleMs, onTimeout, null));
    }
}
