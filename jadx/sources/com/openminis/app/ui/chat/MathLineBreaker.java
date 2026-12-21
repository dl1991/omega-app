package com.openminis.app.ui.chat;

import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MathLineBreaker.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0006JF\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/MathLineBreaker;", "", "<init>", "()V", "BREAK_RELATIONS", "", "", "splitAtTopLevelRelations", "latex", "packRows", "pieces", "fits", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MathLineBreaker {
    public static final MathLineBreaker INSTANCE = new MathLineBreaker();
    private static final List<String> BREAK_RELATIONS = CollectionsKt.listOf((Object[]) new String[]{"\\Leftrightarrow", "\\Rightarrow", "\\approx", "\\equiv", "\\neq", "\\leq", "\\geq", "\\ne", "\\le", "\\ge", "=", "<", ">"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.MathLineBreaker$packRows$1, reason: invalid class name */
    /* JADX INFO: compiled from: MathLineBreaker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.MathLineBreaker", f = "MathLineBreaker.kt", i = {0, 0, 0, 0, 0}, l = {78}, m = "packRows", n = {"fits", "rows", "current", "piece", "candidate"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5"})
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
            return MathLineBreaker.this.packRows(null, null, this);
        }
    }

    private MathLineBreaker() {
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00be A[SYNTHETIC] */
    public final List<String> splitAtTopLevelRelations(String latex) {
        Object element$iv;
        String token;
        String it;
        Intrinsics.checkNotNullParameter(latex, "latex");
        if (StringsKt.contains$default((CharSequence) latex, (CharSequence) "\\begin", false, 2, (Object) null)) {
            return CollectionsKt.listOf(latex);
        }
        List pieces = new ArrayList();
        StringBuilder current = new StringBuilder();
        int depth = 0;
        int leftRight = 0;
        int i = 0;
        while (i < latex.length()) {
            char c = latex.charAt(i);
            if (c == '\\' && i + 1 < latex.length() && (latex.charAt(i + 1) == '{' || latex.charAt(i + 1) == '}')) {
                current.append(c).append(latex.charAt(i + 1));
                i += 2;
            } else {
                switch (c) {
                    case '{':
                        depth++;
                        break;
                    case ConfigOffloadHandler.EXIT_USER_REJECTED /* 125 */:
                        depth = Math.max(0, depth - 1);
                        break;
                }
                if (splitAtTopLevelRelations$matches(latex, "\\left", i)) {
                    leftRight++;
                } else if (splitAtTopLevelRelations$matches(latex, "\\right", i)) {
                    leftRight = Math.max(0, leftRight - 1);
                }
                if (depth == 0 && leftRight == 0 && !StringsKt.isBlank(current)) {
                    Iterable $this$firstOrNull$iv = BREAK_RELATIONS;
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            it = (String) element$iv;
                        } else {
                            element$iv = null;
                        }
                        token = (String) element$iv;
                        if (token != null) {
                            String string = current.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            pieces.add(string);
                            current.setLength(0);
                            current.append(token);
                            i += token.length();
                        }
                    } while (!splitAtTopLevelRelations$matches(latex, it, i));
                    token = (String) element$iv;
                    if (token != null) {
                        String string2 = current.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        pieces.add(string2);
                        current.setLength(0);
                        current.append(token);
                        i += token.length();
                    }
                }
                current.append(c);
                i++;
            }
        }
        if (current.length() > 0) {
            String string3 = current.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            pieces.add(string3);
        }
        return pieces;
    }

    private static final boolean splitAtTopLevelRelations$matches(String $latex, String token, int at) {
        if (!StringsKt.startsWith$default($latex, token, at, false, 4, (Object) null)) {
            return false;
        }
        int next = token.length() + at;
        return (token.charAt(0) == '\\' && next < $latex.length() && Character.isLetter($latex.charAt(next))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[LOOP:0: B:14:0x0063->B:28:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a3 -> B:24:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object packRows(java.util.List<java.lang.String> r12, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r14) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MathLineBreaker.packRows(java.util.List, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
