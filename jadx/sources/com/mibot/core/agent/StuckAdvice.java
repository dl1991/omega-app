package com.mibot.core.agent;

import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.Severity;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: StuckAdvice.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ$\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/StuckAdvice;", "", "<init>", "()V", "STUCK_CODES", "", "", HelperHandoff.KEY_NEXT, "Lkotlin/Pair;", "Lcom/mibot/core/agent/StuckState;", "s", "input", "Lcom/mibot/core/agent/StuckInput;", "typedText", "verb", "Lcom/mibot/core/tool/Verb;", "args", "Lkotlinx/serialization/json/JsonObject;", "content", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StuckAdvice {
    public static final StuckAdvice INSTANCE = new StuckAdvice();
    private static final Set<String> STUCK_CODES = SetsKt.setOf((Object[]) new String[]{"no_progress", "no_new_state", "read_loop"});

    private StuckAdvice() {
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0178  */
    public final Pair<StuckState, String> next(StuckState s, StuckInput input) {
        int count$iv;
        String str;
        String advice;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(input, "input");
        int warnings = input.getProgressed() ? 0 : s.getWarnings();
        Iterable $this$count$iv = input.getVerdicts();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                GuardVerdict it = (GuardVerdict) element$iv;
                if ((it.getSeverity() == Severity.Warn && STUCK_CODES.contains(it.getCode())) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int warnings2 = warnings + count$iv;
        Map<String, Integer> mapEmptyMap = input.getProgressed() ? MapsKt.emptyMap() : s.getTyped();
        String t = input.getTyped();
        if (t != null) {
            String key = input.getPlace() + "\u0000" + t;
            Integer num = mapEmptyMap.get(key);
            int n = (num != null ? num.intValue() : 0) + 1;
            mapEmptyMap = MapsKt.plus(mapEmptyMap, TuplesKt.to(key, Integer.valueOf(n)));
            if (n >= 2) {
                Iterable $this$any$iv = input.getVerdicts();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        if (STUCK_CODES.contains(((GuardVerdict) element$iv2).getCode())) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    str = Feedback.INSTANCE.format("repeated_input_advice", TuplesKt.to("text", t), TuplesKt.to("times", Integer.valueOf(n)), TuplesKt.to("answer_or_failure", TurnPolicyKt.getANSWER_OR_FAILURE()));
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        String again = str;
        if (warnings2 >= 2) {
            Iterable $this$any$iv2 = input.getVerdicts();
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it3 = $this$any$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv3 = it3.next();
                    if (STUCK_CODES.contains(((GuardVerdict) element$iv3).getCode())) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                advice = Feedback.INSTANCE.format("give_up_advice", TuplesKt.to("answer_or_failure", TurnPolicyKt.getANSWER_OR_FAILURE()));
            } else {
                advice = again;
            }
        } else {
            advice = again;
        }
        return TuplesKt.to(new StuckState(warnings2, mapEmptyMap), advice);
    }

    public final String typedText(Verb verb, JsonObject args, JsonObject content) {
        String contentOrNull;
        String it;
        Intrinsics.checkNotNullParameter(args, "args");
        if (verb == Verb.TypeText) {
            if (Intrinsics.areEqual(content != null ? (JsonElement) content.get("ok") : null, JsonElementKt.JsonPrimitive((Boolean) true)) && Intrinsics.areEqual(content.get("secret"), JsonElementKt.JsonPrimitive((Boolean) false))) {
                Object obj = args.get("text");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (it = StringsKt.trim((CharSequence) contentOrNull).toString()) == null) {
                    return null;
                }
                if (it.length() > 0) {
                    return it;
                }
                return null;
            }
        }
        return null;
    }
}
