package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.uistate.ScreenDiagnosis;
import com.openminis.app.sandbox.offload.SessionsUpdateRules;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ToolResults.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0005\u001a!\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0000\u001a!\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0000\u001a\"\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0000\u001a\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000eH\u0000\"\u0014\u0010\u0019\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001c\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b\"\u0014\u0010 \u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001b\"\u0014\u0010$\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001b\"\u0014\u0010&\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001b\"\u0014\u0010(\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001b\"\u0014\u0010*\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001b\"\u0014\u0010,\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001b\"'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0/8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"okObj", "Lkotlinx/serialization/json/JsonObject;", "b", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "ok", "Lcom/mibot/core/tool/ToolExecution;", "fail", "error", "", "message", "recoverable", "", "refExpired", "cause", "invalid", "e", "Lcom/mibot/core/tool/ArgError;", "failCode", "code", "switchHint", "pkg", "byTarget", "HINT_TAP_UNCHANGED", "getHINT_TAP_UNCHANGED", "()Ljava/lang/String;", "HINT_PROTECTED", "getHINT_PROTECTED", "HINT_DISPLAY_CAPTURE", "getHINT_DISPLAY_CAPTURE", "HINT_PAYMENT_TAKEOVER", "getHINT_PAYMENT_TAKEOVER", "HINT_UNSUPPORTED_BROWSER", "getHINT_UNSUPPORTED_BROWSER", "HINT_PAYMENT_PAGE", "getHINT_PAYMENT_PAGE", "HINT_NOT_SETTLED", "getHINT_NOT_SETTLED", "CAPTURE_UNTRUSTED", "getCAPTURE_UNTRUSTED", "NOTE_CHANGED_DURING_READ", "getNOTE_CHANGED_DURING_READ", "DOWNLOAD_NAMES_UNTRUSTED", "getDOWNLOAD_NAMES_UNTRUSTED", "FAILURE_MESSAGES", "", "getFAILURE_MESSAGES", "()Ljava/util/Map;", "FAILURE_MESSAGES$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolResultsKt {
    private static final Lazy FAILURE_MESSAGES$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.tool.ToolResultsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ToolResultsKt.FAILURE_MESSAGES_delegate$lambda$2();
        }
    });

    public static final JsonObject okObj(Function1<? super JsonObjectBuilder, Unit> b) {
        Intrinsics.checkNotNullParameter(b, "b");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) true);
        b.invoke(builder$iv);
        return builder$iv.build();
    }

    public static final ToolExecution ok(Function1<? super JsonObjectBuilder, Unit> b) {
        Intrinsics.checkNotNullParameter(b, "b");
        return new ToolExecution(okObj(b), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    public static final ToolExecution fail(String error, String message, boolean recoverable) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(message, "message");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        JsonElementBuildersKt.put(builder$iv, "recoverable", Boolean.valueOf(recoverable));
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    public static /* synthetic */ ToolExecution fail$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return fail(str, str2, z);
    }

    public static final ToolExecution refExpired(String message, String cause) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
        return new ToolExecution(new JsonObject(MapsKt.plus(fail$default("ref_expired", message, false, 4, null).getContent(), TuplesKt.to("cause", JsonElementKt.JsonPrimitive(cause)))), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    public static final ToolExecution invalid(ArgError e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String message = e.getMessage();
        if (message == null) {
            message = "invalid arguments";
        }
        return fail$default(SessionsUpdateRules.INVALID_ARGUMENTS, message, false, 4, null);
    }

    public static final ToolExecution failCode(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return fail$default(code, (String) MapsKt.getValue(getFAILURE_MESSAGES(), code), false, 4, null);
    }

    public static final String switchHint(String pkg, boolean byTarget) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return byTarget ? Feedback.INSTANCE.format("switch.by_target", TuplesKt.to("pkg", pkg)) : Feedback.INSTANCE.format("switch.interruption", TuplesKt.to("pkg", pkg));
    }

    public static final String getHINT_TAP_UNCHANGED() {
        return Feedback.INSTANCE.get("tap_unchanged");
    }

    public static final String getHINT_PROTECTED() {
        return Feedback.INSTANCE.get("protected");
    }

    public static final String getHINT_DISPLAY_CAPTURE() {
        return Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE);
    }

    public static final String getHINT_PAYMENT_TAKEOVER() {
        return Feedback.INSTANCE.get("payment_takeover");
    }

    public static final String getHINT_UNSUPPORTED_BROWSER() {
        return Feedback.INSTANCE.get(ScreenDiagnosis.UNSUPPORTED_BROWSER);
    }

    public static final String getHINT_PAYMENT_PAGE() {
        return Feedback.INSTANCE.get("payment_page");
    }

    public static final String getHINT_NOT_SETTLED() {
        return Feedback.INSTANCE.get("not_settled");
    }

    public static final String getCAPTURE_UNTRUSTED() {
        return Feedback.INSTANCE.get("capture_untrusted");
    }

    public static final String getNOTE_CHANGED_DURING_READ() {
        return Feedback.INSTANCE.get("changed_during_read");
    }

    public static final String getDOWNLOAD_NAMES_UNTRUSTED() {
        return Feedback.INSTANCE.get("download_names_untrusted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map FAILURE_MESSAGES_delegate$lambda$2() {
        return Feedback.INSTANCE.section("failure.");
    }

    public static final Map<String, String> getFAILURE_MESSAGES() {
        return (Map) FAILURE_MESSAGES$delegate.getValue();
    }
}
