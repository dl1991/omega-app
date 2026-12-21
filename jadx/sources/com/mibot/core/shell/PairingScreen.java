package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PairingScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\fH\u0002J.\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/shell/PairingScreen;", "", "<init>", "()V", "CODE", "Lkotlin/text/Regex;", "IPV4_PORT", "IPV6_PORT", "read", "Lcom/mibot/core/shell/PairingScreenReading;", "texts", "", "", "ports", "", "text", "attempt", "Lcom/mibot/core/shell/PairingAttempt;", "reading", "portFound", "", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/shell/BuiltinShellStatus;", "tried", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingScreen {
    public static final PairingScreen INSTANCE = new PairingScreen();
    private static final Regex CODE = new Regex("\\d{6}");
    private static final Regex IPV4_PORT = new Regex("(?<![\\w.:])(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3}):(\\d{1,5})(?![\\w.:])");
    private static final Regex IPV6_PORT = new Regex("\\[[0-9A-Fa-f]*:[0-9A-Fa-f:.]*(?:%[\\w.]+)?]:(\\d{1,5})(?![\\w.:])");

    private PairingScreen() {
    }

    public final PairingScreenReading read(List<String> texts) throws IOException {
        int $i$f$mapNotNullTo;
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> $this$mapNotNull$iv = texts;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo2 = 0;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            CharSequence t = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            CharSequence $this$filterNotTo$iv$iv = t;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Appendable destination$iv$iv2 = new StringBuilder();
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            int i = 0;
            while (true) {
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                int $i$f$mapNotNullTo3 = $this$filterNotTo$iv$iv.length();
                if (i >= $i$f$mapNotNullTo3) {
                    break;
                }
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv2.append(element$iv$iv);
                }
                i++;
                $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            }
            String it = ((StringBuilder) destination$iv$iv2).toString();
            if (!CODE.matches(it)) {
                it = null;
            }
            if (it != null) {
                destination$iv$iv.add(it);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
        }
        Set codes = CollectionsKt.toSet((List) destination$iv$iv);
        List<String> $this$flatMap$iv = texts;
        Collection destination$iv$iv3 = new ArrayList();
        for (String p0 : $this$flatMap$iv) {
            Iterable list$iv$iv = ports(p0);
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv);
        }
        Set ports = CollectionsKt.toSet((List) destination$iv$iv3);
        return new PairingScreenReading((String) CollectionsKt.singleOrNull(codes), (Integer) CollectionsKt.singleOrNull(ports));
    }

    private final List<Integer> ports(String text) {
        Sequence v4 = SequencesKt.map(SequencesKt.filter(Regex.findAll$default(IPV4_PORT, text, 0, 2, null), new Function1() { // from class: com.mibot.core.shell.PairingScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PairingScreen.ports$lambda$4((MatchResult) obj));
            }
        }), new Function1() { // from class: com.mibot.core.shell.PairingScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$5((MatchResult) obj);
            }
        });
        Sequence v6 = SequencesKt.map(Regex.findAll$default(IPV6_PORT, text, 0, 2, null), new Function1() { // from class: com.mibot.core.shell.PairingScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$6((MatchResult) obj);
            }
        });
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.plus(v4, v6), new Function1() { // from class: com.mibot.core.shell.PairingScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairingScreen.ports$lambda$8((String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ports$lambda$4(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Iterable $this$all$iv = new IntRange(1, 4);
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            return true;
        }
        Iterator it = $this$all$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            int it2 = Integer.parseInt(m.getGroupValues().get(element$iv)) <= 255 ? 1 : 0;
            if (it2 == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ports$lambda$5(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ports$lambda$6(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ports$lambda$8(String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Integer intOrNull = StringsKt.toIntOrNull(p);
        if (intOrNull != null) {
            int it = intOrNull.intValue();
            boolean z = false;
            if (1 <= it && it < 65536) {
                z = true;
            }
            if (z) {
                return intOrNull;
            }
        }
        return null;
    }

    public final PairingAttempt attempt(PairingScreenReading reading, boolean portFound, BuiltinShellStatus status, Set<String> tried) {
        Intrinsics.checkNotNullParameter(reading, "reading");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(tried, "tried");
        String code = reading.getCode();
        if (code == null || tried.contains(code)) {
            return null;
        }
        if (reading.getPort() == null && !portFound) {
            return null;
        }
        boolean z = true;
        if (!Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            if (status instanceof BuiltinShellStatus.Failed) {
                if (!((BuiltinShellStatus.Failed) status).getReason().getDuringPairing() && ((BuiltinShellStatus.Failed) status).getFix() != BuiltinShellFix.RePair) {
                    z = false;
                }
            } else {
                if (!Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE) && !Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                z = false;
            }
        }
        boolean waiting = z;
        if (waiting) {
            return new PairingAttempt(code, reading.getPort());
        }
        return null;
    }
}
