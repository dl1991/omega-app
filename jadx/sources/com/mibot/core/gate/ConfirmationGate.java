package com.mibot.core.gate;

import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.Hant;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfirmationGate.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 J2\u00020\u0001:\u0002IJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\fJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J<\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!J\u0016\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u001eH\u0002J\u001e\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!H\u0002J\u0010\u0010.\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u000100J\u0006\u00101\u001a\u00020\u0012J\u0018\u00102\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001eH\u0002J\"\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u00105\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001eH\u0002J\"\u00106\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u00010\f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\fH\u0002J \u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0!H\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\fH\u0002J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020:0!2\u0006\u0010A\u001a\u00020\fH\u0002J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020<H\u0002J\u0010\u0010D\u001a\u00020\u00162\u0006\u0010C\u001a\u00020<H\u0002J\u0018\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u00020<H\u0002J\u0010\u0010H\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006K"}, d2 = {"Lcom/mibot/core/gate/ConfirmationGate;", "", "<init>", "()V", "pending", "Lcom/mibot/core/gate/ConfirmationRequest;", "grant", "Lcom/mibot/core/gate/ConfirmationGate$Grant;", "declined", "", "Lkotlin/Pair;", "Lcom/mibot/core/risk/IrrevAction;", "", "declare", "Lcom/mibot/core/gate/DeclareResult;", "req", "foregroundApp", "decide", "", "approved", "", "step", "", "choice", "Lcom/mibot/core/action/ConfirmChoice;", "permits", "Lcom/mibot/core/gate/Permit;", "hit", "Lcom/mibot/core/gate/Irreversible;", "screen", "Lcom/mibot/core/uistate/ScreenSnapshot;", "typing", "seen", "", "permitsExactly", "ask", "textless", "s", "seenShows", "r", "hasGrant", "getHasGrant", "()Z", "granted", "getGranted", "()Lcom/mibot/core/gate/ConfirmationRequest;", "noteWrite", "verb", "Lcom/mibot/core/tool/Verb;", "reset", "targetShown", "contentMatches", "content", "amountBinds", "amountShown", "amount", "button", "totalOf", "Ljava/math/BigDecimal;", "label", "Lcom/mibot/core/uistate/UiElement;", "shown", "currencyFree", "t", "amounts", "name", "top", "e", "centerY", "inside", "c", "p", "norm", "Grant", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationGate {
    private static final int DISCOUNT_WINDOW = 4;
    public static final int MATCH_CHARS = 20;
    public static final int MAX_STEPS = 3;
    public static final int TITLE_BAND = 150;
    private final Set<Pair<IrrevAction, String>> declined = new LinkedHashSet();
    private Grant grant;
    private ConfirmationRequest pending;
    private static final Regex NUMBER = new Regex("\\d+(\\.\\d+)?");
    private static final Regex CURRENCY = new Regex("[¥￥$＄]\\s*(\\d+(?:\\.\\d+)?)|(\\d+(?:\\.\\d+)?)\\s*元");
    private static final Regex THOUSANDS = new Regex("(?<=\\d),(?=\\d{3}(?!\\d))");
    private static final List<String> TOTAL_LABELS = IrreversibleDetector.INSTANCE.getTOTAL_LABELS();
    private static final List<String> DISCOUNTS = CollectionsKt.listOf(new String[]{"优惠", "减", "抵扣", "运费", "券", "红包", "已省"});
    private static final Set<Verb> KEEPS_GRANT = SetsKt.setOf(new Verb[]{Verb.TypeText, Verb.ClearText});

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(k = ConfirmationGate.MAX_STEPS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrrevAction.values().length];
            try {
                iArr[IrrevAction.order.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[IrrevAction.pay.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[IrrevAction.other.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[IrrevAction.send.ordinal()] = ConfirmationGate.DISCOUNT_WINDOW;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[IrrevAction.submit.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[IrrevAction.delete.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/gate/ConfirmationGate$Grant;", "", "request", "Lcom/mibot/core/gate/ConfirmationRequest;", "step", "", "<init>", "(Lcom/mibot/core/gate/ConfirmationRequest;I)V", "getRequest", "()Lcom/mibot/core/gate/ConfirmationRequest;", "getStep", "()I", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Grant {
        private final ConfirmationRequest request;
        private final int step;

        public Grant(ConfirmationRequest request, int step) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.step = step;
        }

        public final ConfirmationRequest getRequest() {
            return this.request;
        }

        public final int getStep() {
            return this.step;
        }
    }

    public final synchronized DeclareResult declare(ConfirmationRequest req, String foregroundApp) {
        Intrinsics.checkNotNullParameter(req, "req");
        if (req.getAction() == IrrevAction.pay) {
            return DeclareResult.Unsupported.INSTANCE;
        }
        if (this.declined.contains(TuplesKt.to(req.getAction(), req.getApp()))) {
            return DeclareResult.Declined.INSTANCE;
        }
        if (foregroundApp != null && Intrinsics.areEqual(foregroundApp, req.getApp())) {
            this.pending = req;
            return DeclareResult.Pending.INSTANCE;
        }
        return DeclareResult.Mismatch.INSTANCE;
    }

    public static /* synthetic */ void decide$default(ConfirmationGate confirmationGate, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        confirmationGate.decide(z, i);
    }

    public final void decide(boolean approved, int step) {
        decide(approved ? ConfirmChoice.Once : ConfirmChoice.Deny, step);
    }

    public final synchronized void decide(ConfirmChoice choice, int step) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        ConfirmationRequest req = this.pending;
        if (req == null) {
            return;
        }
        this.pending = null;
        if (!choice.getApproved()) {
            this.declined.add(TuplesKt.to(req.getAction(), req.getApp()));
        } else {
            this.grant = new Grant(req, step);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Permit permits$default(ConfirmationGate confirmationGate, Irreversible irreversible, ScreenSnapshot screenSnapshot, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return confirmationGate.permits(irreversible, screenSnapshot, i, str2, list);
    }

    public final synchronized Permit permits(Irreversible hit, ScreenSnapshot screen, int step, String typing, List<String> seen) {
        String packageName;
        String reason;
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(seen, "seen");
        Grant g = this.grant;
        if (g == null) {
            return Permit.NoGrant.INSTANCE;
        }
        this.grant = null;
        ConfirmationRequest r = g.getRequest();
        if (hit.getAction() == IrrevAction.pay) {
            reason = "payment is never approved here";
        } else if (step - g.getStep() > 3) {
            reason = "the approval expired (3 steps)";
        } else if (hit.getAction() != r.getAction()) {
            reason = "approved " + r.getAction().name() + " but this step is " + hit.getAction().name();
        } else {
            if ((screen != null ? screen.getPackageName() : null) == null || !Intrinsics.areEqual(screen.getPackageName(), r.getApp())) {
                String app = r.getApp();
                if (screen == null || (packageName = screen.getPackageName()) == null) {
                    packageName = "unknown";
                }
                reason = "approved in " + app + " but the screen shows " + packageName;
            } else if (!targetShown(r, screen) && (!textless(screen) || !seenShows(r, seen))) {
                reason = "the target \"" + r.getTarget() + "\" is not shown " + (r.getAction() == IrrevAction.send ? "in the title area" : "on the screen");
            } else if (r.getAction() == IrrevAction.send && !contentMatches(r.getContent(), screen, typing) && (!textless(screen) || !seenShows(r, seen))) {
                reason = "the text to send is not exactly what was approved";
            } else {
                if (!amountBinds(hit, screen) || amountShown(r.getAmount(), screen, hit.getMatched())) {
                    return Permit.Allowed.INSTANCE;
                }
                String amount = r.getAmount();
                if (amount == null) {
                    amount = "(none)";
                }
                reason = "the approved amount " + amount + " is not on the screen";
            }
        }
        return new Permit.Mismatch(reason);
    }

    public final synchronized Permit permitsExactly(ConfirmationRequest ask, int step) {
        Permit.Allowed mismatch;
        Intrinsics.checkNotNullParameter(ask, "ask");
        Grant g = this.grant;
        if (g == null) {
            return Permit.NoGrant.INSTANCE;
        }
        this.grant = null;
        if (step - g.getStep() > 3) {
            mismatch = new Permit.Mismatch("the approval expired (3 steps)");
        } else {
            mismatch = !Intrinsics.areEqual(g.getRequest(), ask) ? new Permit.Mismatch("approved a different action than this one") : Permit.Allowed.INSTANCE;
        }
        return mismatch;
    }

    private final boolean textless(ScreenSnapshot s) {
        Iterable $this$none$iv = s.getElements();
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            UiElement it = (UiElement) element$iv;
            if (!StringsKt.isBlank(it.getName())) {
                return false;
            }
        }
        return true;
    }

    private final boolean seenShows(ConfirmationRequest r, List<String> seen) {
        boolean z;
        String t = StringsKt.take(norm(r.getTarget()), 20);
        if (t.length() < 2) {
            return false;
        }
        List<String> $this$any$iv = seen;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.contains$default(norm(it), t, false, 2, (Object) null)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    public final synchronized boolean getHasGrant() {
        return this.grant != null;
    }

    public final synchronized ConfirmationRequest getGranted() {
        Grant grant;
        grant = this.grant;
        return grant != null ? grant.getRequest() : null;
    }

    public final synchronized void noteWrite(Verb verb) {
        if (!CollectionsKt.contains(KEEPS_GRANT, verb)) {
            this.grant = null;
        }
    }

    public final synchronized void reset() {
        this.pending = null;
        this.grant = null;
        this.declined.clear();
    }

    private final boolean targetShown(ConfirmationRequest r, ScreenSnapshot s) {
        String t = StringsKt.take(norm(r.getTarget()), 20);
        if (t.length() < 2) {
            return false;
        }
        Iterable $this$any$iv = s.getElements();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            UiElement e = (UiElement) element$iv;
            if (!e.getEditable() && StringsKt.contains$default(norm(e.getName()), t, false, 2, (Object) null) && (r.getAction() != IrrevAction.send || (e.getBounds().size() == DISCOUNT_WINDOW && ((Number) e.getBounds().get(1)).intValue() <= 150))) {
                return true;
            }
        }
        return false;
    }

    private final boolean contentMatches(String content, ScreenSnapshot s, String typing) throws IOException {
        boolean capped = StringsKt.endsWith$default(content, "…", false, 2, (Object) null);
        String c = norm(StringsKt.removeSuffix(content, "…"));
        if (typing != null) {
            return contentMatches$same(this, capped, c, typing);
        }
        Iterable $this$any$iv = s.getElements();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            UiElement it = (UiElement) element$iv;
            if (it.getEditable() && !it.getHint() && contentMatches$same(this, capped, c, it.getName())) {
                return true;
            }
        }
        return false;
    }

    private static final boolean contentMatches$same(ConfirmationGate this$0, boolean capped, String c, String x) throws IOException {
        String it = this$0.norm(x);
        return capped ? StringsKt.startsWith$default(it, c, false, 2, (Object) null) : Intrinsics.areEqual(it, c);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean amountBinds(Irreversible hit, ScreenSnapshot s) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[hit.getAction().ordinal()]) {
            case 1:
            case 2:
            case MAX_STEPS /* 3 */:
                return true;
            case DISCOUNT_WINDOW /* 4 */:
                return false;
            case 5:
            case 6:
                return IrreversibleDetector.INSTANCE.hasPayableAmount(s);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean amountShown(String amount, ScreenSnapshot s, String button) {
        String it;
        boolean z;
        Object element$iv;
        Object minElem$iv;
        Iterable $this$filter$iv;
        char c;
        Iterable $this$filter$iv2;
        int $i$f$filter;
        boolean z2;
        if (amount != null && (it = currencyFree(amount)) != null) {
            char c2 = 2;
            Iterable iterable = null;
            MatchResult matchResultFind$default = Regex.find$default(NUMBER, it, 0, 2, (Object) null);
            String value = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
            if (value != null) {
                BigDecimal declared = StringsKt.toBigDecimalOrNull(value);
                if (declared == null) {
                    return false;
                }
                Iterable $this$filter$iv3 = s.getElements();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv3) {
                    UiElement it2 = (UiElement) element$iv$iv;
                    if ((it2.getEditable() || it2.getHint()) ? false : true) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List shown = (List) destination$iv$iv;
                Iterable $this$filter$iv4 = s.getElements();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv4) {
                    if (((UiElement) element$iv$iv2).getScrollable()) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                List scrollables = (List) destination$iv$iv2;
                List $this$filter$iv5 = shown;
                int $i$f$filter2 = 0;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv5) {
                    UiElement e = (UiElement) element$iv$iv3;
                    Iterable $this$any$iv = TOTAL_LABELS;
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        $this$filter$iv = $this$filter$iv5;
                        c = c2;
                        $this$filter$iv2 = iterable;
                        $i$f$filter = $i$f$filter2;
                        z2 = false;
                    } else {
                        Iterator it3 = $this$any$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                $this$filter$iv = $this$filter$iv5;
                                c = c2;
                                $this$filter$iv2 = iterable;
                                $i$f$filter = $i$f$filter2;
                                z2 = false;
                                break;
                            }
                            Object element$iv2 = it3.next();
                            Iterator it4 = it3;
                            $this$filter$iv = $this$filter$iv5;
                            $i$f$filter = $i$f$filter2;
                            c = 2;
                            $this$filter$iv2 = null;
                            if (StringsKt.contains$default(Hant.INSTANCE.fold(e.getName()), (String) element$iv2, false, 2, (Object) null)) {
                                z2 = true;
                                break;
                            }
                            c2 = 2;
                            iterable = null;
                            $this$filter$iv5 = $this$filter$iv;
                            $i$f$filter2 = $i$f$filter;
                            it3 = it4;
                        }
                    }
                    if (z2) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    c2 = c;
                    iterable = $this$filter$iv2;
                    $this$filter$iv5 = $this$filter$iv;
                    $i$f$filter2 = $i$f$filter;
                }
                List labels = (List) destination$iv$iv3;
                if (labels.isEmpty()) {
                    List $this$filter$iv6 = shown;
                    Collection destination$iv$iv4 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filter$iv6) {
                        UiElement p0 = (UiElement) element$iv$iv4;
                        if (amountShown$outside(scrollables, this, p0)) {
                            destination$iv$iv4.add(element$iv$iv4);
                        }
                    }
                    Iterable $this$flatMap$iv = (List) destination$iv$iv4;
                    Collection destination$iv$iv5 = new ArrayList();
                    Iterator it5 = $this$flatMap$iv.iterator();
                    while (it5.hasNext()) {
                        Iterable list$iv$iv = amounts(((UiElement) it5.next()).getName());
                        CollectionsKt.addAll(destination$iv$iv5, list$iv$iv);
                    }
                    BigDecimal largest = (BigDecimal) CollectionsKt.maxOrNull((List) destination$iv$iv5);
                    if (largest == null) {
                        return false;
                    }
                    return amountShown$same$7(declared, largest);
                }
                List $this$map$iv = labels;
                Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    UiElement it6 = (UiElement) item$iv$iv;
                    destination$iv$iv6.add(TuplesKt.to(it6, totalOf(it6, shown)));
                }
                Iterable totals = (List) destination$iv$iv6;
                Iterable $this$any$iv2 = totals;
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it7 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv3 = it7.next();
                        if (((Pair) element$iv3).getSecond() == null) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return false;
                }
                Iterable $this$filter$iv7 = totals;
                Collection destination$iv$iv7 = new ArrayList();
                for (Object element$iv$iv5 : $this$filter$iv7) {
                    if (amountShown$outside(scrollables, this, (UiElement) ((Pair) element$iv$iv5).getFirst())) {
                        destination$iv$iv7.add(element$iv$iv5);
                    }
                }
                Iterable out = (List) destination$iv$iv7;
                if (!((Collection) out).isEmpty()) {
                    Iterable $this$all$iv = out;
                    if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
                        return true;
                    }
                    for (Object element$iv4 : $this$all$iv) {
                        Object second = ((Pair) element$iv4).getSecond();
                        Intrinsics.checkNotNull(second);
                        if (!amountShown$same$7(declared, (BigDecimal) second)) {
                            return false;
                        }
                    }
                    return true;
                }
                List $this$firstOrNull$iv = shown;
                Iterator it8 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it8.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it8.next();
                } while (!Intrinsics.areEqual(StringsKt.trim(((UiElement) element$iv).getName()).toString(), button));
                UiElement b = (UiElement) element$iv;
                Iterable $this$minByOrNull$iv = totals;
                Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    minElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        UiElement e2 = (UiElement) ((Pair) minElem$iv).component1();
                        int minValue$iv = b == null ? -top(e2) : Math.abs(centerY(e2) - centerY(b));
                        while (true) {
                            Object e$iv = iterator$iv.next();
                            UiElement e3 = (UiElement) ((Pair) e$iv).component1();
                            int v$iv = b == null ? -top(e3) : Math.abs(centerY(e3) - centerY(b));
                            if (minValue$iv > v$iv) {
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            }
                            if (!iterator$iv.hasNext()) {
                                break;
                            }
                            labels = labels;
                        }
                    }
                } else {
                    minElem$iv = null;
                }
                Intrinsics.checkNotNull(minElem$iv);
                Pair near = (Pair) minElem$iv;
                Object second2 = near.getSecond();
                Intrinsics.checkNotNull(second2);
                return amountShown$same$7(declared, (BigDecimal) second2);
            }
        }
        return false;
    }

    private static final boolean amountShown$same$7(BigDecimal declared, BigDecimal x) {
        return x.compareTo(declared) == 0;
    }

    private static final boolean amountShown$outside(List<UiElement> list, ConfirmationGate this$0, UiElement e) {
        List<UiElement> $this$none$iv = list;
        if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            UiElement it = (UiElement) element$iv;
            if (this$0.inside(e, it)) {
                return false;
            }
        }
        return true;
    }

    private static final BigDecimal totalOf$after(ConfirmationGate this$0, String text) {
        Iterable $this$mapNotNull$iv = TOTAL_LABELS;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String w = (String) element$iv$iv$iv;
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(text, w, 0, false, 6, (Object) null));
            int it2 = numValueOf.intValue();
            if (!(it2 >= 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int it3 = numValueOf.intValue();
                String strSubstring = text.substring(w.length() + it3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = strSubstring;
            }
            if (str != null) {
                destination$iv$iv.add(str);
            }
        }
        for (String it4 : (List) destination$iv$iv) {
            BigDecimal bigDecimal = (BigDecimal) CollectionsKt.firstOrNull(this$0.amounts(it4));
            if (bigDecimal != null) {
                return bigDecimal;
            }
        }
        return null;
    }

    private final BigDecimal totalOf(UiElement label, List<UiElement> shown) {
        BigDecimal bigDecimal = totalOf$after(this, Hant.INSTANCE.fold(label.getName()));
        return bigDecimal == null ? totalOf$after(this, Hant.INSTANCE.fold(IrreversibleDetector.INSTANCE.rowText$core(label, shown))) : bigDecimal;
    }

    private final String currencyFree(String t) {
        return THOUSANDS.replace(t, "");
    }

    private final List<BigDecimal> amounts(String name) {
        final String t = currencyFree(Hant.INSTANCE.fold(name));
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.filter(Regex.findAll$default(CURRENCY, t, 0, 2, (Object) null), new Function1() { // from class: com.mibot.core.gate.ConfirmationGate$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConfirmationGate.amounts$lambda$25(t, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.mibot.core.gate.ConfirmationGate$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ConfirmationGate.amounts$lambda$27((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean amounts$lambda$25(String $t, MatchResult m) {
        boolean z;
        Intrinsics.checkNotNullParameter(m, "m");
        String before = $t.substring(Math.max(0, m.getRange().getFirst() - 4), m.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(before, "substring(...)");
        Iterable $this$none$iv = DISCOUNTS;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default(before, it2, false, 2, (Object) null)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        return z && !StringsKt.endsWith$default(StringsKt.trimEnd(before).toString(), "-", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigDecimal amounts$lambda$27(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        CharSequence charSequence = (CharSequence) m.getGroupValues().get(1);
        if (charSequence.length() == 0) {
            charSequence = (String) m.getGroupValues().get(2);
        }
        return StringsKt.toBigDecimalOrNull((String) charSequence);
    }

    private final int top(UiElement e) {
        if (e.getBounds().size() == DISCOUNT_WINDOW) {
            return ((Number) e.getBounds().get(1)).intValue();
        }
        return 0;
    }

    private final int centerY(UiElement e) {
        if (e.getBounds().size() == DISCOUNT_WINDOW) {
            return (((Number) e.getBounds().get(1)).intValue() + ((Number) e.getBounds().get(3)).intValue()) / 2;
        }
        return 0;
    }

    private final boolean inside(UiElement c, UiElement p) {
        List a = c.getBounds();
        List b = p.getBounds();
        return a.size() == DISCOUNT_WINDOW && b.size() == DISCOUNT_WINDOW && ((Number) a.get(0)).intValue() >= ((Number) b.get(0)).intValue() && ((Number) a.get(1)).intValue() >= ((Number) b.get(1)).intValue() && ((Number) a.get(2)).intValue() <= ((Number) b.get(2)).intValue() && ((Number) a.get(3)).intValue() <= ((Number) b.get(3)).intValue();
    }

    private final String norm(String s) throws IOException {
        String $this$filterNotTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String lowerCase = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
