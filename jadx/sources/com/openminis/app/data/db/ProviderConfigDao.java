package com.openminis.app.data.db;

import com.openminis.app.sandbox.HandlerStub;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ProviderConfigDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H§@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H§@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0016\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0017\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0018\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0019\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u001a\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005JT\u0010\u001b\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0097@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020#H§@¢\u0006\u0002\u0010\u0005J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\u0006\u0010&\u001a\u00020'H§@¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\u0003H§@¢\u0006\u0002\u0010\u0005J\u0016\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020%H§@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020'H§@¢\u0006\u0002\u0010(J\u0016\u0010/\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H§@¢\u0006\u0002\u0010(J$\u00100\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020%0\u0003H\u0097@¢\u0006\u0002\u00101¨\u00062"}, d2 = {"Lcom/openminis/app/data/db/ProviderConfigDao;", "", "loadInstances", "", "Lcom/openminis/app/data/db/ProviderInstanceEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadEntries", "Lcom/openminis/app/data/db/ProviderModelEntryEntity;", "loadGroups", "Lcom/openminis/app/data/db/ProviderModelGroupEntity;", "loadAgentLoopIds", "Lcom/openminis/app/data/db/ProviderAgentLoopIdEntity;", "loadMeta", "Lcom/openminis/app/data/db/ProviderConfigMetaEntity;", "upsertInstances", "", "rows", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertEntries", "upsertGroups", "upsertAgentLoopIds", "upsertMeta", "clearInstances", "clearEntries", "clearGroups", "clearAgentLoopIds", "clearMeta", "replaceAll", "instances", "entries", "groups", "loopIds", "meta", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "instanceCount", "", "loadThinkingRules", "Lcom/openminis/app/data/db/ProviderThinkingRuleEntity;", "instanceId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAllThinkingRules", "upsertThinkingRule", "row", "(Lcom/openminis/app/data/db/ProviderThinkingRuleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteThinkingRule", "id", "deleteThinkingRulesForInstance", "replaceThinkingRules", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProviderConfigDao {

    /* JADX INFO: renamed from: com.openminis.app.data.db.ProviderConfigDao$replaceAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderConfigDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.db.ProviderConfigDao$DefaultImpls", f = "ProviderConfigDao.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 8, 8}, l = {62, 63, 64, 65, 66, 67, 68, HandlerStub.EXIT_UNAVAILABLE, 70, 71}, m = "replaceAll", n = {"$this", "instances", "entries", "groups", "loopIds", "meta", "$this", "instances", "entries", "groups", "loopIds", "meta", "$this", "instances", "entries", "groups", "loopIds", "meta", "$this", "instances", "entries", "groups", "loopIds", "meta", "$this", "instances", "entries", "groups", "loopIds", "meta", "$this", "entries", "groups", "loopIds", "meta", "$this", "groups", "loopIds", "meta", "$this", "loopIds", "meta", "$this", "meta"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.replaceAll(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.db.ProviderConfigDao$replaceThinkingRules$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderConfigDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.db.ProviderConfigDao$DefaultImpls", f = "ProviderConfigDao.kt", i = {0, 0, 1}, l = {102, 103}, m = "replaceThinkingRules", n = {"$this", "rows", "$this"}, s = {"L$0", "L$1", "L$0"})
    static final class C15041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15041(Continuation<? super C15041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.replaceThinkingRules(null, null, null, this);
        }
    }

    Object clearAgentLoopIds(Continuation<? super Unit> continuation);

    Object clearEntries(Continuation<? super Unit> continuation);

    Object clearGroups(Continuation<? super Unit> continuation);

    Object clearInstances(Continuation<? super Unit> continuation);

    Object clearMeta(Continuation<? super Unit> continuation);

    Object deleteThinkingRule(String str, Continuation<? super Unit> continuation);

    Object deleteThinkingRulesForInstance(String str, Continuation<? super Unit> continuation);

    Object instanceCount(Continuation<? super Integer> continuation);

    Object loadAgentLoopIds(Continuation<? super List<ProviderAgentLoopIdEntity>> continuation);

    Object loadAllThinkingRules(Continuation<? super List<ProviderThinkingRuleEntity>> continuation);

    Object loadEntries(Continuation<? super List<ProviderModelEntryEntity>> continuation);

    Object loadGroups(Continuation<? super List<ProviderModelGroupEntity>> continuation);

    Object loadInstances(Continuation<? super List<ProviderInstanceEntity>> continuation);

    Object loadMeta(Continuation<? super List<ProviderConfigMetaEntity>> continuation);

    Object loadThinkingRules(String str, Continuation<? super List<ProviderThinkingRuleEntity>> continuation);

    Object replaceAll(List<ProviderInstanceEntity> list, List<ProviderModelEntryEntity> list2, List<ProviderModelGroupEntity> list3, List<ProviderAgentLoopIdEntity> list4, List<ProviderConfigMetaEntity> list5, Continuation<? super Unit> continuation);

    Object replaceThinkingRules(String str, List<ProviderThinkingRuleEntity> list, Continuation<? super Unit> continuation);

    Object upsertAgentLoopIds(List<ProviderAgentLoopIdEntity> list, Continuation<? super Unit> continuation);

    Object upsertEntries(List<ProviderModelEntryEntity> list, Continuation<? super Unit> continuation);

    Object upsertGroups(List<ProviderModelGroupEntity> list, Continuation<? super Unit> continuation);

    Object upsertInstances(List<ProviderInstanceEntity> list, Continuation<? super Unit> continuation);

    Object upsertMeta(List<ProviderConfigMetaEntity> list, Continuation<? super Unit> continuation);

    Object upsertThinkingRule(ProviderThinkingRuleEntity providerThinkingRuleEntity, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: ProviderConfigDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:28:0x014a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0160 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0176 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x018c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x01a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:44:0x01b8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x01cb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:51:0x01de A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x01ed A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object replaceAll(ProviderConfigDao $this, List<ProviderInstanceEntity> list, List<ProviderModelEntryEntity> list2, List<ProviderModelGroupEntity> list3, List<ProviderAgentLoopIdEntity> list4, List<ProviderConfigMetaEntity> list5, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1;
            ProviderConfigDao $this2;
            List<ProviderConfigMetaEntity> list6;
            List<ProviderInstanceEntity> list7;
            List<ProviderAgentLoopIdEntity> list8;
            List<ProviderModelEntryEntity> list9;
            List<ProviderModelGroupEntity> list10;
            List<ProviderModelEntryEntity> list11;
            ProviderConfigDao $this3;
            List<ProviderAgentLoopIdEntity> list12;
            ProviderConfigDao $this4;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label -= Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object $result = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this;
                    anonymousClass1.L$1 = list;
                    anonymousClass1.L$2 = list2;
                    anonymousClass1.L$3 = list3;
                    anonymousClass1.L$4 = list4;
                    anonymousClass1.L$5 = list5;
                    anonymousClass1.label = 1;
                    if ($this.clearAgentLoopIds(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this2 = $this;
                    list6 = list5;
                    list7 = list;
                    list8 = list4;
                    list9 = list2;
                    list10 = list3;
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 2;
                    if ($this2.clearGroups(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 3;
                    if ($this2.clearEntries(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 4;
                    if ($this2.clearInstances(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 5;
                    if ($this2.clearMeta(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    list6 = (List) anonymousClass1.L$5;
                    list8 = (List) anonymousClass1.L$4;
                    list10 = (List) anonymousClass1.L$3;
                    list9 = (List) anonymousClass1.L$2;
                    list7 = (List) anonymousClass1.L$1;
                    $this2 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 2;
                    if ($this2.clearGroups(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 3;
                    if ($this2.clearEntries(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 4;
                    if ($this2.clearInstances(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 5;
                    if ($this2.clearMeta(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    list6 = (List) anonymousClass1.L$5;
                    list8 = (List) anonymousClass1.L$4;
                    list10 = (List) anonymousClass1.L$3;
                    list9 = (List) anonymousClass1.L$2;
                    list7 = (List) anonymousClass1.L$1;
                    $this2 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 3;
                    if ($this2.clearEntries(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 4;
                    if ($this2.clearInstances(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 5;
                    if ($this2.clearMeta(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    list6 = (List) anonymousClass1.L$5;
                    list8 = (List) anonymousClass1.L$4;
                    list10 = (List) anonymousClass1.L$3;
                    list9 = (List) anonymousClass1.L$2;
                    list7 = (List) anonymousClass1.L$1;
                    $this2 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 4;
                    if ($this2.clearInstances(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 5;
                    if ($this2.clearMeta(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    list6 = (List) anonymousClass1.L$5;
                    list8 = (List) anonymousClass1.L$4;
                    list10 = (List) anonymousClass1.L$3;
                    list9 = (List) anonymousClass1.L$2;
                    list7 = (List) anonymousClass1.L$1;
                    $this2 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list7;
                    anonymousClass1.L$2 = list9;
                    anonymousClass1.L$3 = list10;
                    anonymousClass1.L$4 = list8;
                    anonymousClass1.L$5 = list6;
                    anonymousClass1.label = 5;
                    if ($this2.clearMeta(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 5:
                    list6 = (List) anonymousClass1.L$5;
                    list8 = (List) anonymousClass1.L$4;
                    list10 = (List) anonymousClass1.L$3;
                    list9 = (List) anonymousClass1.L$2;
                    list7 = (List) anonymousClass1.L$1;
                    $this2 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this2;
                    anonymousClass1.L$1 = list9;
                    anonymousClass1.L$2 = list10;
                    anonymousClass1.L$3 = list8;
                    anonymousClass1.L$4 = list6;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.label = 6;
                    if ($this2.upsertInstances(list7, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list11 = list9;
                    $this3 = $this2;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 6:
                    list6 = (List) anonymousClass1.L$4;
                    list8 = (List) anonymousClass1.L$3;
                    list10 = (List) anonymousClass1.L$2;
                    List<ProviderModelEntryEntity> list13 = (List) anonymousClass1.L$1;
                    ProviderConfigDao $this5 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    list11 = list13;
                    $this3 = $this5;
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list10;
                    anonymousClass1.L$2 = list8;
                    anonymousClass1.L$3 = list6;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 7;
                    if ($this3.upsertEntries(list11, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 7:
                    list6 = (List) anonymousClass1.L$3;
                    list8 = (List) anonymousClass1.L$2;
                    list10 = (List) anonymousClass1.L$1;
                    $this3 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = $this3;
                    anonymousClass1.L$1 = list8;
                    anonymousClass1.L$2 = list6;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 8;
                    if ($this3.upsertGroups(list10, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list12 = list8;
                    $this4 = $this3;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 8:
                    list6 = (List) anonymousClass1.L$2;
                    List<ProviderAgentLoopIdEntity> list14 = (List) anonymousClass1.L$1;
                    ProviderConfigDao $this6 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    list12 = list14;
                    $this4 = $this6;
                    anonymousClass1.L$0 = $this4;
                    anonymousClass1.L$1 = list6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                    if ($this4.upsertAgentLoopIds(list12, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 9:
                    list6 = (List) anonymousClass1.L$1;
                    $this4 = (ProviderConfigDao) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 10;
                    if ($this4.upsertMeta(list6, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 10:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0062  */
        /* JADX WARN: Code duplicated, block: B:28:0x0075 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:19:0x005c->B:30:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object replaceThinkingRules(ProviderConfigDao $this, String instanceId, List<ProviderThinkingRuleEntity> list, Continuation<? super Unit> continuation) {
            C15041 c15041;
            ProviderConfigDao $this2;
            List<ProviderThinkingRuleEntity> list2;
            Iterator<ProviderThinkingRuleEntity> it;
            ProviderThinkingRuleEntity r;
            if (continuation instanceof C15041) {
                c15041 = (C15041) continuation;
                if ((c15041.label & Integer.MIN_VALUE) != 0) {
                    c15041.label -= Integer.MIN_VALUE;
                } else {
                    c15041 = new C15041(continuation);
                }
            } else {
                c15041 = new C15041(continuation);
            }
            Object $result = c15041.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (c15041.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c15041.L$0 = $this;
                    c15041.L$1 = list;
                    c15041.label = 1;
                    if ($this.deleteThinkingRulesForInstance(instanceId, c15041) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this2 = $this;
                    list2 = list;
                    it = list2.iterator();
                    while (it.hasNext()) {
                        r = it.next();
                        c15041.L$0 = $this2;
                        c15041.L$1 = it;
                        c15041.label = 2;
                        if ($this2.upsertThinkingRule(r, c15041) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    list2 = (List) c15041.L$1;
                    $this2 = (ProviderConfigDao) c15041.L$0;
                    ResultKt.throwOnFailure($result);
                    it = list2.iterator();
                    while (it.hasNext()) {
                        r = it.next();
                        c15041.L$0 = $this2;
                        c15041.L$1 = it;
                        c15041.label = 2;
                        if ($this2.upsertThinkingRule(r, c15041) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    it = (Iterator) c15041.L$1;
                    $this2 = (ProviderConfigDao) c15041.L$0;
                    ResultKt.throwOnFailure($result);
                    while (it.hasNext()) {
                        r = it.next();
                        c15041.L$0 = $this2;
                        c15041.L$1 = it;
                        c15041.label = 2;
                        if ($this2.upsertThinkingRule(r, c15041) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
