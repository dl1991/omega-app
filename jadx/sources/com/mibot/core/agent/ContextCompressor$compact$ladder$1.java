package com.mibot.core.agent;

import com.mibot.core.model.Message;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: ContextCompressor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lcom/mibot/core/agent/Compressed;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.ContextCompressor$compact$ladder$1", f = "ContextCompressor.kt", i = {0, 0, 1, 2, 2}, l = {141, 142, 145}, m = "invokeSuspend", n = {"$this$sequence", "pruned", "$this$sequence", "$this$sequence", "last"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1"})
final class ContextCompressor$compact$ladder$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Compressed>, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $aggressive;
    final /* synthetic */ List<Message> $history;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ContextCompressor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContextCompressor$compact$ladder$1(boolean z, List<Message> list, ContextCompressor contextCompressor, Continuation<? super ContextCompressor$compact$ladder$1> continuation) {
        super(2, continuation);
        this.$aggressive = z;
        this.$history = list;
        this.this$0 = contextCompressor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContextCompressor$compact$ladder$1 contextCompressor$compact$ladder$1 = new ContextCompressor$compact$ladder$1(this.$aggressive, this.$history, this.this$0, continuation);
        contextCompressor$compact$ladder$1.L$0 = obj;
        return contextCompressor$compact$ladder$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Compressed> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ContextCompressor$compact$ladder$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00da  */
    /* JADX WARN: Code duplicated, block: B:24:0x0101  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:22:0x00fb->B:33:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        SequenceScope $this$sequence;
        List<Message> listPrune;
        Iterator it;
        SequenceScope $this$sequence2;
        List<Message> list;
        int keep;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$sequence = (SequenceScope) this.L$0;
                if (!this.$aggressive) {
                    listPrune = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, new HistoryPruner.Cut(this.this$0.keepRecent));
                    this.L$0 = $this$sequence;
                    this.L$1 = listPrune;
                    this.label = 1;
                    if ($this$sequence.yield(new Compressed(listPrune, 0, 0, false, 12, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = $this$sequence;
                    this.L$1 = null;
                    this.label = 2;
                    if ($this$sequence.yield(this.this$0.fold(listPrune, this.this$0.keepRecent, false), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                List<Message> listPrune2 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
                Integer[] numArr = new Integer[3];
                Integer numBoxInt = Boxing.boxInt(this.this$0.keepRecent);
                boolean z = this.$aggressive;
                numBoxInt.intValue();
                numArr[0] = z ? null : numBoxInt;
                numArr[1] = Boxing.boxInt(6);
                numArr[2] = Boxing.boxInt(1);
                it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr)).iterator();
                $this$sequence2 = $this$sequence;
                list = listPrune2;
                while (it.hasNext()) {
                    keep = ((Number) it.next()).intValue();
                    this.L$0 = $this$sequence2;
                    this.L$1 = list;
                    this.L$2 = it;
                    this.label = 3;
                    if ($this$sequence2.yield(this.this$0.fold(list, keep, this.$aggressive), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                List<Message> list2 = (List) this.L$1;
                SequenceScope $this$sequence3 = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure($result);
                listPrune = list2;
                $this$sequence = $this$sequence3;
                this.L$0 = $this$sequence;
                this.L$1 = null;
                this.label = 2;
                if ($this$sequence.yield(this.this$0.fold(listPrune, this.this$0.keepRecent, false), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List<Message> listPrune3 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
                Integer[] numArr2 = new Integer[3];
                Integer numBoxInt2 = Boxing.boxInt(this.this$0.keepRecent);
                boolean z2 = this.$aggressive;
                numBoxInt2.intValue();
                numArr2[0] = z2 ? null : numBoxInt2;
                numArr2[1] = Boxing.boxInt(6);
                numArr2[2] = Boxing.boxInt(1);
                it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr2)).iterator();
                $this$sequence2 = $this$sequence;
                list = listPrune3;
                while (it.hasNext()) {
                    keep = ((Number) it.next()).intValue();
                    this.L$0 = $this$sequence2;
                    this.L$1 = list;
                    this.L$2 = it;
                    this.label = 3;
                    if ($this$sequence2.yield(this.this$0.fold(list, keep, this.$aggressive), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
                $this$sequence = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure($result);
                List<Message> listPrune4 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
                Integer[] numArr3 = new Integer[3];
                Integer numBoxInt3 = Boxing.boxInt(this.this$0.keepRecent);
                boolean z3 = this.$aggressive;
                numBoxInt3.intValue();
                numArr3[0] = z3 ? null : numBoxInt3;
                numArr3[1] = Boxing.boxInt(6);
                numArr3[2] = Boxing.boxInt(1);
                it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr3)).iterator();
                $this$sequence2 = $this$sequence;
                list = listPrune4;
                while (it.hasNext()) {
                    keep = ((Number) it.next()).intValue();
                    this.L$0 = $this$sequence2;
                    this.L$1 = list;
                    this.L$2 = it;
                    this.label = 3;
                    if ($this$sequence2.yield(this.this$0.fold(list, keep, this.$aggressive), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                it = (Iterator) this.L$2;
                list = (List) this.L$1;
                $this$sequence2 = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure($result);
                while (it.hasNext()) {
                    keep = ((Number) it.next()).intValue();
                    this.L$0 = $this$sequence2;
                    this.L$1 = list;
                    this.L$2 = it;
                    this.label = 3;
                    if ($this$sequence2.yield(this.this$0.fold(list, keep, this.$aggressive), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
