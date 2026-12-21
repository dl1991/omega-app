package com.mibot.core.action;

import com.mibot.core.gate.Irreversible;
import com.mibot.core.gate.IrreversibleDetector;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RiskJudge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0006J,\u0010\n\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/action/ClassifiedRisk;", "Lcom/mibot/core/action/RiskJudge;", "<init>", "()V", "CHANGE_VERBS", "", "Lcom/mibot/core/tool/Verb;", "changesState", "", "verb", "assess", "Lcom/mibot/core/action/Risk;", "hit", "Lcom/mibot/core/gate/Irreversible;", "screen", "Lkotlin/Function0;", "Lcom/mibot/core/uistate/ScreenSnapshot;", "target", "Lcom/mibot/core/uistate/UiElement;", "args", "Lkotlinx/serialization/json/JsonObject;", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClassifiedRisk implements RiskJudge {
    public static final ClassifiedRisk INSTANCE = new ClassifiedRisk();
    private static final Set<Verb> CHANGE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.TypeText, Verb.ClearText, Verb.PressKey, Verb.Upload, Verb.Interact});

    /* JADX INFO: compiled from: RiskJudge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrrevAction.values().length];
            try {
                iArr[IrrevAction.send.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[IrrevAction.submit.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[IrrevAction.pay.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[IrrevAction.order.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[IrrevAction.delete.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[IrrevAction.other.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ClassifiedRisk() {
    }

    public final boolean changesState(Verb verb) {
        return CollectionsKt.contains(CHANGE_VERBS, verb);
    }

    @Override // com.mibot.core.action.RiskJudge
    public Risk assess(Verb verb, Irreversible hit, Function0<ScreenSnapshot> screen) {
        ActionRisk level;
        boolean payment;
        Intrinsics.checkNotNullParameter(screen, "screen");
        IrrevAction action = hit != null ? hit.getAction() : null;
        switch (action == null ? -1 : WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case -1:
                level = CollectionsKt.contains(CHANGE_VERBS, verb) ? ActionRisk.Change : ActionRisk.Read;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
                level = ActionRisk.External;
                break;
            case 3:
            case 4:
            case 5:
                level = ActionRisk.Irreversible;
                break;
            case 6:
                level = ActionRisk.Unknown;
                break;
        }
        if (hit == null) {
            return new Risk(level, false, null, 6, null);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[hit.getAction().ordinal()]) {
            case 1:
                payment = false;
                break;
            case 2:
            default:
                ScreenSnapshot p0 = screen.invoke();
                payment = p0 != null && IrreversibleDetector.INSTANCE.hasPayableAmount(p0);
                break;
            case 3:
            case 4:
                payment = true;
                break;
        }
        return new Risk(level, payment, null, 4, null);
    }

    private static final String target$str(JsonObject $args, String k) {
        Object obj = $args.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public final UiElement target(Verb verb, JsonObject args, ScreenSnapshot s) {
        Object obj;
        Double doubleOrNull;
        Double doubleOrNull2;
        Object minElem$iv;
        Object obj2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(s, "s");
        String ref = target$str(args, "ref");
        if (ref != null) {
            Iterable $this$firstOrNull$iv = s.getElements();
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(((UiElement) element$iv).getRef(), ref)) {
                    obj2 = element$iv;
                    return (UiElement) obj2;
                }
            }
            obj2 = null;
            return (UiElement) obj2;
        }
        if (verb == Verb.TypeText || verb == Verb.ClearText) {
            Object obj3 = null;
            boolean z = true;
            Iterable $this$firstOrNull$iv2 = s.getElements();
            for (Object element$iv2 : $this$firstOrNull$iv2) {
                UiElement it = (UiElement) element$iv2;
                if ((it.getFocused() && it.getEditable()) ? z : false) {
                    obj = element$iv2;
                    return (UiElement) obj;
                }
            }
            obj = obj3;
            return (UiElement) obj;
        }
        String strTarget$str = target$str(args, "x");
        if (strTarget$str == null || (doubleOrNull = StringsKt.toDoubleOrNull(strTarget$str)) == null) {
            return null;
        }
        double x = doubleOrNull.doubleValue();
        String strTarget$str2 = target$str(args, "y");
        if (strTarget$str2 == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(strTarget$str2)) == null) {
            return null;
        }
        double y = doubleOrNull2.doubleValue();
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement e = (UiElement) element$iv$iv;
            if (e.getBounds().size() == 4 && x >= ((double) e.getBounds().get(0).intValue()) && x <= ((double) e.getBounds().get(2).intValue()) && y >= ((double) e.getBounds().get(1).intValue()) && y <= ((double) e.getBounds().get(3).intValue())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        int $i$f$minByOrNull = 0;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UiElement it2 = (UiElement) minElem$iv;
                long minValue$iv = ((long) (it2.getBounds().get(2).intValue() - it2.getBounds().get(0).intValue())) * ((long) (it2.getBounds().get(3).intValue() - it2.getBounds().get(1).intValue()));
                while (true) {
                    Object e$iv = iterator$iv.next();
                    UiElement it3 = (UiElement) e$iv;
                    Iterable $this$minByOrNull$iv2 = $this$minByOrNull$iv;
                    int $i$f$minByOrNull2 = $i$f$minByOrNull;
                    long v$iv = ((long) (it3.getBounds().get(2).intValue() - it3.getBounds().get(0).intValue())) * ((long) (it3.getBounds().get(3).intValue() - it3.getBounds().get(1).intValue()));
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                    if (!iterator$iv.hasNext()) {
                        break;
                    }
                    $this$minByOrNull$iv = $this$minByOrNull$iv2;
                    $i$f$minByOrNull = $i$f$minByOrNull2;
                }
            }
        } else {
            minElem$iv = null;
        }
        return (UiElement) minElem$iv;
    }
}
