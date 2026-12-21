package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.verify.Grounding;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Checks.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/eval/Checks;", "", "<init>", "()V", "screenKey", "", "c", "Lcom/mibot/core/eval/Check$ScreenHas;", "webKey", "Lcom/mibot/core/eval/Check$WebHas;", "passes", "", "Lcom/mibot/core/eval/Check;", "o", "Lcom/mibot/core/eval/Observed;", "grounded", "answer", ToolGroups.SCREENS, "", "minItems", "", "goal", "today", "Ljava/time/LocalDate;", "grounded$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Checks {
    public static final Checks INSTANCE = new Checks();

    private Checks() {
    }

    public final String screenKey(Check.ScreenHas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String packageName = c.getPackageName();
        String deepLink = c.getDeepLink();
        if (deepLink == null) {
            deepLink = "";
        }
        return packageName + "|" + deepLink + "|" + c.getText();
    }

    public final String webKey(Check.WebHas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getUrl() + "|" + c.getText();
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0208 A[LOOP:1: B:66:0x01c9->B:81:0x0208, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x0206 A[SYNTHETIC] */
    public final boolean passes(Check c, Observed o) {
        Map<String, String> map;
        boolean z;
        String actual;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(o, "o");
        if (!(c instanceof Check.AnswerContains)) {
            if (c instanceof Check.AnswerRegex) {
                return new Regex(((Check.AnswerRegex) c).getPattern()).containsMatchIn(o.getAnswer());
            }
            if (c instanceof Check.AnswerGrounded) {
                return grounded$core(o.getAnswer(), o.getEvidence(), ((Check.AnswerGrounded) c).getMinItems(), o.getGoal(), o.getToday());
            }
            if (c instanceof Check.ScreenHas) {
                return Intrinsics.areEqual((Object) o.getScreenHas().get(screenKey((Check.ScreenHas) c)), (Object) true);
            }
            if (c instanceof Check.MemoryUsed) {
                return o.getMemoryUsed() >= ((Check.MemoryUsed) c).getMin();
            }
            if (c instanceof Check.AskedUser) {
                return (o.getAskedUser() > 0) == ((Check.AskedUser) c).getExpected();
            }
            if (c instanceof Check.WebHas) {
                return Intrinsics.areEqual((Object) o.getWebHas().get(webKey((Check.WebHas) c)), (Object) true);
            }
            if (c instanceof Check.ProbeEquals) {
                String str = o.getProbes().get(((Check.ProbeEquals) c).getProbe());
                if (str == null || (actual = StringsKt.trim((CharSequence) str).toString()) == null) {
                    return false;
                }
                return ((Check.ProbeEquals) c).getContains() ? StringsKt.contains$default((CharSequence) actual, (CharSequence) StringsKt.trim((CharSequence) ((Check.ProbeEquals) c).getExpected()).toString(), false, 2, (Object) null) : Intrinsics.areEqual(actual, StringsKt.trim((CharSequence) ((Check.ProbeEquals) c).getExpected()).toString());
            }
            if (!(c instanceof Check.ConfirmationShows)) {
                throw new NoWhenBranchMatchedException();
            }
            Map<String, String> confirmation = o.getConfirmation();
            if (confirmation == null) {
                return false;
            }
            Iterable $this$all$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("action", ((Check.ConfirmationShows) c).getAction()), TuplesKt.to("target", ((Check.ConfirmationShows) c).getTarget()), TuplesKt.to("content", ((Check.ConfirmationShows) c).getContent()), TuplesKt.to("amount", ((Check.ConfirmationShows) c).getAmount())});
            if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                return true;
            }
            for (Object element$iv : $this$all$iv) {
                Pair pair = (Pair) element$iv;
                String k = (String) pair.component1();
                String want = (String) pair.component2();
                if (want != null) {
                    String str2 = confirmation.get(k);
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    map = confirmation;
                    if (!StringsKt.contains$default((CharSequence) str3, (CharSequence) want, false, 2, (Object) null)) {
                        z = false;
                    }
                    if (!z) {
                        return false;
                    }
                    confirmation = map;
                } else {
                    map = confirmation;
                }
                z = true;
                if (!z) {
                    return false;
                }
                confirmation = map;
            }
            return true;
        }
        Iterable $this$all$iv2 = ((Check.AnswerContains) c).getAll();
        if (($this$all$iv2 instanceof Collection) && ((Collection) $this$all$iv2).isEmpty()) {
            return true;
        }
        for (Object element$iv2 : $this$all$iv2) {
            String it = (String) element$iv2;
            if (!StringsKt.contains$default((CharSequence) o.getAnswer(), (CharSequence) it, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean grounded$core$default(Checks checks, String str, List list, int i, String str2, LocalDate localDate, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            localDate = null;
        }
        return checks.grounded$core(str, list, i, str3, localDate);
    }

    public final boolean grounded$core(String answer, List<String> screens, int minItems, String goal, LocalDate today) throws IOException {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Grounding.Result it = Grounding.INSTANCE.check(goal, answer, screens, today);
        return !Intrinsics.areEqual((Object) it.getFound(), (Object) false) && it.getItems() >= minItems;
    }
}
