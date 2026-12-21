package com.openminis.app.data.session;

import androidx.core.view.MotionEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionTree.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086@¢\u0006\u0002\u0010\u000bJF\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086@¢\u0006\u0002\u0010\u000bJ$\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0010J<\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00102\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0010¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/session/SessionTree;", "", "<init>", "()V", "descendantsDeepestFirst", "", "", "rootId", "childrenOf", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subtreeDeepestFirst", "rootOf", "id", "parentOf", "", "aggregateToRoots", "", "sizes", "membersOf", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionTree {
    public static final int $stable = 0;
    public static final SessionTree INSTANCE = new SessionTree();

    /* JADX INFO: renamed from: com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.session.SessionTree", f = "SessionTree.kt", i = {0}, l = {35}, m = "descendantsDeepestFirst", n = {"order"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionTree.this.descendantsDeepestFirst(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.session.SessionTree$subtreeDeepestFirst$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.session.SessionTree", f = "SessionTree.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "subtreeDeepestFirst", n = {"rootId"}, s = {"L$0"})
    static final class C15451 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15451(Continuation<? super C15451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionTree.this.subtreeDeepestFirst(null, null, this);
        }
    }

    private SessionTree() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object descendantsDeepestFirst(String rootId, Function2<? super String, ? super Continuation<? super List<String>>, ? extends Object> function2, Continuation<? super List<String>> continuation) {
        AnonymousClass1 anonymousClass1;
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
                Set seen = SetsKt.mutableSetOf(rootId);
                List order = new ArrayList();
                anonymousClass1.L$0 = order;
                anonymousClass1.label = 1;
                if (descendantsDeepestFirst$walk(function2, seen, order, rootId, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return order;
            case 1:
                List order2 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return order2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:19:0x0076->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:26:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object descendantsDeepestFirst$walk(kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>>, ? extends java.lang.Object> r6, java.util.Set<java.lang.String> r7, java.util.List<java.lang.String> r8, java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$walk$1
            if (r0 == 0) goto L14
            r0 = r10
            com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$walk$1 r0 = (com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$walk$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$walk$1 r0 = new com.openminis.app.data.session.SessionTree$descendantsDeepestFirst$walk$1
            r0.<init>(r10)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L55;
                case 1: goto L44;
                case 2: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2c:
            java.lang.Object r6 = r0.L$4
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.L$3
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$2
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.L$1
            java.util.Set r9 = (java.util.Set) r9
            java.lang.Object r3 = r0.L$0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto L9c
        L44:
            java.lang.Object r6 = r0.L$2
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.L$1
            java.util.Set r7 = (java.util.Set) r7
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            kotlin.ResultKt.throwOnFailure(r1)
            r9 = r1
            goto L6b
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r3 = 1
            r0.label = r3
            java.lang.Object r9 = r6.invoke(r9, r0)
            if (r9 != r2) goto L68
            return r2
        L68:
            r5 = r8
            r8 = r6
            r6 = r5
        L6b:
            java.util.List r9 = (java.util.List) r9
            java.util.Iterator r9 = r9.iterator()
            r3 = r8
            r8 = r6
            r5 = r9
            r9 = r7
            r7 = r5
        L76:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto La3
            java.lang.Object r6 = r7.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r4 = r9.add(r6)
            if (r4 == 0) goto L76
            r0.L$0 = r3
            r0.L$1 = r9
            r0.L$2 = r8
            r0.L$3 = r7
            r0.L$4 = r6
            r4 = 2
            r0.label = r4
            java.lang.Object r4 = descendantsDeepestFirst$walk(r3, r9, r8, r6, r0)
            if (r4 != r2) goto L9c
            return r2
        L9c:
            r4 = r8
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r6)
            goto L76
        La3:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.session.SessionTree.descendantsDeepestFirst$walk(kotlin.jvm.functions.Function2, java.util.Set, java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object subtreeDeepestFirst(String rootId, Function2<? super String, ? super Continuation<? super List<String>>, ? extends Object> function2, Continuation<? super List<String>> continuation) {
        C15451 c15451;
        Object objDescendantsDeepestFirst;
        if (continuation instanceof C15451) {
            c15451 = (C15451) continuation;
            if ((c15451.label & Integer.MIN_VALUE) != 0) {
                c15451.label -= Integer.MIN_VALUE;
            } else {
                c15451 = new C15451(continuation);
            }
        } else {
            c15451 = new C15451(continuation);
        }
        Object $result = c15451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15451.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c15451.L$0 = rootId;
                c15451.label = 1;
                objDescendantsDeepestFirst = descendantsDeepestFirst(rootId, function2, c15451);
                if (objDescendantsDeepestFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                rootId = (String) c15451.L$0;
                ResultKt.throwOnFailure($result);
                objDescendantsDeepestFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return CollectionsKt.plus((Collection<? extends String>) objDescendantsDeepestFirst, rootId);
    }

    public final String rootOf(String id, Map<String, String> parentOf) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parentOf, "parentOf");
        String cur = id;
        Set seen = SetsKt.mutableSetOf(cur);
        while (true) {
            String p = parentOf.get(cur);
            if (p == null) {
                return cur;
            }
            if (!parentOf.containsKey(p) || !seen.add(p)) {
                return cur;
            }
            cur = p;
        }
    }

    public final Map<String, Long> aggregateToRoots(Map<String, String> parentOf, Map<String, Long> sizes) {
        Intrinsics.checkNotNullParameter(parentOf, "parentOf");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Map out = new LinkedHashMap();
        for (String id : parentOf.keySet()) {
            String root = rootOf(id, parentOf);
            Long l = (Long) out.get(root);
            long jLongValue = 0;
            long jLongValue2 = l != null ? l.longValue() : 0L;
            Long l2 = sizes.get(id);
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            out.put(root, Long.valueOf(jLongValue2 + jLongValue));
        }
        return out;
    }

    public final List<String> membersOf(String rootId, Map<String, String> parentOf) {
        Intrinsics.checkNotNullParameter(rootId, "rootId");
        Intrinsics.checkNotNullParameter(parentOf, "parentOf");
        Iterable $this$filter$iv = parentOf.keySet();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (Intrinsics.areEqual(INSTANCE.rootOf(it, parentOf), rootId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
