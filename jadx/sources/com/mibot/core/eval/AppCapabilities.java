package com.mibot.core.eval;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u0007J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\rJ@\u0010\u000e\u001a\u0004\u0018\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/eval/AppCapabilities;", "", "<init>", "()V", "COMPONENT", "Lkotlin/text/Regex;", "SYSTEM_PACKAGE", "", "packagesIn", "", "output", RootControl.KEY_COMMANDS, "i", "Lcom/mibot/core/eval/AppIntent;", "choose", "candidates", "launched", "own", "written", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCapabilities {
    private static final String SYSTEM_PACKAGE = "android";
    public static final AppCapabilities INSTANCE = new AppCapabilities();
    private static final Regex COMPONENT = new Regex("^\\s*([A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z0-9_]+)+)/\\S+");

    private AppCapabilities() {
    }

    public final List<String> packagesIn(String output) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(output, "output");
        Iterable $this$mapNotNull$iv = StringsKt.lines(output);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            String str = null;
            MatchResult matchResultFind$default = Regex.find$default(COMPONENT, it, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str = groupValues.get(1);
            }
            if (str != null) {
                destination$iv$iv.add(str);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it2, "android")) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.distinct((List) destination$iv$iv2);
    }

    public final List<String> commands(AppIntent i) {
        String it;
        Intrinsics.checkNotNullParameter(i, "i");
        String action = i.getAction();
        String it2 = i.getCategory();
        if (it2 == null || (it = " -c " + it2) == null) {
            it = "";
        }
        String args = "-a " + action + it;
        return CollectionsKt.listOf((Object[]) new String[]{"cmd package resolve-activity --brief " + args, "cmd package query-activities --brief " + args});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String choose$default(AppCapabilities appCapabilities, List list, List list2, String str, List list3, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        return appCapabilities.choose(list, list2, str, list3);
    }

    public final String choose(List<String> candidates, List<String> launched, String own, List<String> written) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(launched, "launched");
        Intrinsics.checkNotNullParameter(written, "written");
        List<String> $this$filter$iv = launched;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            String it2 = (String) element$iv$iv;
            if ((Intrinsics.areEqual(it2, own) || Intrinsics.areEqual(it2, "android")) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List used = (List) destination$iv$iv;
        List<String> $this$firstOrNull$iv = candidates;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
        } while (!used.contains((String) element$iv));
        String it4 = (String) element$iv;
        if (it4 != null) {
            return it4;
        }
        String it5 = (String) CollectionsKt.firstOrNull((List) candidates);
        if (it5 != null) {
            return it5;
        }
        List<String> $this$filter$iv2 = written;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it6 = (String) element$iv$iv2;
            if ((Intrinsics.areEqual(it6, own) || Intrinsics.areEqual(it6, "android")) ? false : true) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        return (String) CollectionsKt.singleOrNull(CollectionsKt.distinct((List) destination$iv$iv2));
    }
}
