package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Accuracy.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u001a\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002\u001a,\u0010\u0012\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u001a\"\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u001ab\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\u001e\b\u0002\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130&2\b\b\u0002\u0010'\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010(\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006)²\u0006\n\u0010*\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"RELOCATE_MAX_SHIFT", "", "SAME_SPOT_SHIFT", "relocate", "Lcom/mibot/core/uistate/Relocation;", "previous", "Lcom/mibot/core/uistate/ElementLocator;", "before", "", "after", "shortSide", "", "stripDigits", "", "s", "shift", "a", "b", "stationary", "", "spot", "normText", "ambiguousFieldReadback", "shown", "placeholder", "typing", "typeAndVerify", "Lcom/mibot/core/uistate/Verification;", "field", "Lcom/mibot/core/uistate/TextField;", "text", "attempts", "settle", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "reacted", "Lkotlin/Function0;", "secret", "(Lcom/mibot/core/uistate/TextField;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE, "still"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccuracyKt {
    public static final double RELOCATE_MAX_SHIFT = 0.15d;
    public static final double SAME_SPOT_SHIFT = 0.02d;

    /* JADX INFO: renamed from: com.mibot.core.uistate.AccuracyKt$typeAndVerify$1, reason: invalid class name */
    /* JADX INFO: compiled from: Accuracy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AccuracyKt", f = "Accuracy.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {146, 158}, m = "typeAndVerify", n = {"field", "text", "settle", "reacted", "want", "baseline", "attempts", "cleared", "field", "text", "settle", "reacted", "want", "baseline", "stuck", "wrote", "attempts"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccuracyKt.typeAndVerify(null, null, 0, null, null, false, this);
        }
    }

    public static final Relocation relocate(ElementLocator previous, final List<ElementLocator> before, final List<ElementLocator> after, int shortSide) {
        int count$iv;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        if (StringsKt.isBlank(previous.getName())) {
            String resourceId = previous.getResourceId();
            if (resourceId == null || StringsKt.isBlank(resourceId)) {
                return Relocation.Ambiguous.INSTANCE;
            }
        }
        final double spot = ((double) shortSide) * 0.02d;
        Lazy still$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.AccuracyKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AccuracyKt.stationary(before, after, spot));
            }
        });
        Iterable $this$filter$iv = CollectionsKt.withIndex(after);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            IndexedValue it = (IndexedValue) element$iv$iv;
            if (relocate$same(previous, (ElementLocator) it.getValue())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List candidates = (List) destination$iv$iv;
        if (candidates.isEmpty()) {
            String resourceId2 = previous.getResourceId();
            if ((resourceId2 == null || StringsKt.isBlank(resourceId2)) || !relocate$lambda$1(still$delegate)) {
                return Relocation.Gone.INSTANCE;
            }
            Iterable $this$filter$iv2 = CollectionsKt.withIndex(after);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ElementLocator e = (ElementLocator) ((IndexedValue) element$iv$iv2).component2();
                Iterable $this$filter$iv3 = $this$filter$iv2;
                if (Intrinsics.areEqual(e.getRole(), previous.getRole()) && Intrinsics.areEqual(e.getResourceId(), previous.getResourceId()) && shift(e, previous) <= spot) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv2 = $this$filter$iv3;
            }
            List inPlace = (List) destination$iv$iv2;
            IndexedValue found = (IndexedValue) CollectionsKt.singleOrNull(inPlace);
            if (found == null) {
                return Relocation.Gone.INSTANCE;
            }
            boolean renamedAlike = previous.getHint() || Intrinsics.areEqual(stripDigits(((ElementLocator) found.getValue()).getName()), stripDigits(previous.getName()));
            return renamedAlike ? new Relocation.Found(found.getIndex()) : Relocation.Gone.INSTANCE;
        }
        if (candidates.size() <= 1) {
            List<ElementLocator> $this$count$iv = before;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    ElementLocator p0 = (ElementLocator) element$iv;
                    if (relocate$same(previous, p0) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (count$iv <= 1) {
                IndexedValue indexedValue = (IndexedValue) CollectionsKt.single(candidates);
                int index = indexedValue.getIndex();
                ElementLocator found2 = (ElementLocator) indexedValue.component2();
                double moved = shift(found2, previous);
                if (moved > ((double) shortSide) * 0.15d) {
                    return Relocation.Moved.INSTANCE;
                }
                return (Intrinsics.areEqual(found2.getContext(), previous.getContext()) || (relocate$lambda$1(still$delegate) && moved <= spot && !previous.getInList())) ? new Relocation.Found(index) : Relocation.Moved.INSTANCE;
            }
        }
        return Relocation.Ambiguous.INSTANCE;
    }

    private static final boolean relocate$lambda$1(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    private static final boolean relocate$same(ElementLocator $previous, ElementLocator e) {
        return Intrinsics.areEqual(e.getRole(), $previous.getRole()) && Intrinsics.areEqual(e.getName(), $previous.getName()) && Intrinsics.areEqual(e.getResourceId(), $previous.getResourceId());
    }

    private static final String stripDigits(String s) throws IOException {
        String $this$filterNotTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!(Character.isDigit(element$iv$iv) || CharsKt.isWhitespace(element$iv$iv))) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filterNot$iv;
    }

    private static final double shift(ElementLocator a, ElementLocator b) {
        return Math.hypot(a.getCenterX() - b.getCenterX(), a.getCenterY() - b.getCenterY());
    }

    private static final Triple<String, String, String> stationary$key(ElementLocator e) {
        return new Triple<>(e.getRole(), e.getName(), e.getResourceId());
    }

    public static final boolean stationary(List<ElementLocator> before, List<ElementLocator> after, double spot) {
        ElementLocator a;
        Object answer$iv$iv$iv;
        Object answer$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        List<ElementLocator> $this$filter$iv = after;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ElementLocator it = (ElementLocator) element$iv$iv;
            if (!StringsKt.isBlank(it.getName())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$groupBy$iv = (List) destination$iv$iv;
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Object element$iv$iv2 : $this$groupBy$iv) {
            ElementLocator p0 = (ElementLocator) element$iv$iv2;
            Triple<String, String, String> tripleStationary$key = stationary$key(p0);
            Object value$iv$iv$iv = destination$iv$iv2.get(tripleStationary$key);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv2.put(tripleStationary$key, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv2;
            list$iv$iv.add(element$iv$iv2);
        }
        int shared = 0;
        int inPlace = 0;
        List<ElementLocator> $this$filter$iv2 = before;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            ElementLocator it2 = (ElementLocator) element$iv$iv3;
            if (!StringsKt.isBlank(it2.getName())) {
                destination$iv$iv3.add(element$iv$iv3);
            }
        }
        Iterable $this$groupBy$iv2 = (List) destination$iv$iv3;
        Map destination$iv$iv4 = new LinkedHashMap();
        for (Object element$iv$iv4 : $this$groupBy$iv2) {
            ElementLocator p1 = (ElementLocator) element$iv$iv4;
            Triple<String, String, String> tripleStationary$key2 = stationary$key(p1);
            Object value$iv$iv$iv2 = destination$iv$iv4.get(tripleStationary$key2);
            if (value$iv$iv$iv2 == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv4.put(tripleStationary$key2, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv2;
            }
            List list$iv$iv2 = (List) answer$iv$iv$iv;
            list$iv$iv2.add(element$iv$iv4);
        }
        for (Map.Entry entry : destination$iv$iv4.entrySet()) {
            Triple k = (Triple) entry.getKey();
            List list = (List) entry.getValue();
            List list2 = (List) destination$iv$iv2.get(k);
            if (list2 != null && (a = (ElementLocator) CollectionsKt.singleOrNull(list2)) != null && list.size() == 1) {
                shared++;
                if (shift((ElementLocator) list.get(0), a) <= spot) {
                    inPlace++;
                }
            }
        }
        return shared >= 2 && ((double) inPlace) >= ((double) shared) * 0.8d;
    }

    private static final String normText(String s) throws IOException {
        String $this$filterNotTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filterNot$iv;
    }

    public static final boolean ambiguousFieldReadback(String shown, String placeholder, String typing) {
        String label;
        String wanted;
        int separatorLength;
        Intrinsics.checkNotNullParameter(shown, "shown");
        if (placeholder != null && (label = StringsKt.trim((CharSequence) placeholder).toString()) != null) {
            if (!(label.length() > 0)) {
                label = null;
            }
            if (label != null && typing != null && (wanted = StringsKt.trim((CharSequence) typing).toString()) != null) {
                if (!(wanted.length() > 0)) {
                    wanted = null;
                }
                if (wanted != null) {
                    String value = StringsKt.trim((CharSequence) shown).toString();
                    if (!StringsKt.startsWith$default(value, label, false, 2, (Object) null) || !StringsKt.endsWith$default(value, wanted, false, 2, (Object) null) || (separatorLength = (value.length() - label.length()) - wanted.length()) <= 0) {
                        return false;
                    }
                    CharSequence charSequenceSubstring = value.substring(label.length(), label.length() + separatorLength);
                    Intrinsics.checkNotNullExpressionValue(charSequenceSubstring, "substring(...)");
                    CharSequence $this$all$iv = charSequenceSubstring;
                    for (int i = 0; i < $this$all$iv.length(); i++) {
                        char element$iv = $this$all$iv.charAt(i);
                        if (!CharsKt.isWhitespace(element$iv)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x016a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x0183  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x016b -> B:63:0x016d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x019a -> B:77:0x019b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object typeAndVerify(com.mibot.core.uistate.TextField r20, java.lang.String r21, int r22, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r23, kotlin.jvm.functions.Function0<java.lang.Boolean> r24, boolean r25, kotlin.coroutines.Continuation<? super com.mibot.core.uistate.Verification> r26) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.uistate.AccuracyKt.typeAndVerify(com.mibot.core.uistate.TextField, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AccuracyKt$typeAndVerify$2, reason: invalid class name */
    /* JADX INFO: compiled from: Accuracy.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AccuracyKt$typeAndVerify$2", f = "Accuracy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean typeAndVerify$lambda$13() {
        return false;
    }
}
