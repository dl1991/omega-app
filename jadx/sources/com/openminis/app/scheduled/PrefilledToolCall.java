package com.openminis.app.scheduled;

import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrefilledToolCall.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u000f\u001a\u00020\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/scheduled/PrefilledToolCall;", "", "toolName", "", "argsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToolName", "()Ljava/lang/String;", "getArgsJson", "args", "Lorg/json/JSONObject;", "shellCommand", "getShellCommand", "validationError", "toJson", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PrefilledToolCall {
    public static final int $stable = 0;
    public static final String ID_PREFIX = "call_sched_";
    public static final int MAX_COMMAND_LENGTH = 16000;
    private final String argsJson;
    private final String toolName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final IntRange TIMEOUT_RANGE_SEC = new IntRange(1, 3600);
    public static final String SHELL_TOOL = "shell_execute";
    private static final Set<String> SUPPORTED_TOOLS = SetsKt.setOf(SHELL_TOOL);
    private static final Map<String, String> ALIASES = MapsKt.mapOf(TuplesKt.to(ShellTransparentNet.SHELL_TAG, SHELL_TOOL), TuplesKt.to("sh", SHELL_TOOL), TuplesKt.to("bash", SHELL_TOOL));

    public static /* synthetic */ PrefilledToolCall copy$default(PrefilledToolCall prefilledToolCall, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = prefilledToolCall.toolName;
        }
        if ((i & 2) != 0) {
            str2 = prefilledToolCall.argsJson;
        }
        return prefilledToolCall.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolName() {
        return this.toolName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArgsJson() {
        return this.argsJson;
    }

    public final PrefilledToolCall copy(String toolName, String argsJson) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        return new PrefilledToolCall(toolName, argsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrefilledToolCall)) {
            return false;
        }
        PrefilledToolCall prefilledToolCall = (PrefilledToolCall) other;
        return Intrinsics.areEqual(this.toolName, prefilledToolCall.toolName) && Intrinsics.areEqual(this.argsJson, prefilledToolCall.argsJson);
    }

    public int hashCode() {
        return (this.toolName.hashCode() * 31) + this.argsJson.hashCode();
    }

    public String toString() {
        return "PrefilledToolCall(toolName=" + this.toolName + ", argsJson=" + this.argsJson + ")";
    }

    public PrefilledToolCall(String toolName, String argsJson) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        this.toolName = toolName;
        this.argsJson = argsJson;
    }

    public final String getToolName() {
        return this.toolName;
    }

    public final String getArgsJson() {
        return this.argsJson;
    }

    public final JSONObject args() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PrefilledToolCall $this$args_u24lambda_u240 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject($this$args_u24lambda_u240.argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = new JSONObject();
        }
        return (JSONObject) objM13175constructorimpl;
    }

    public final String getShellCommand() {
        String str = null;
        if (!Intrinsics.areEqual(this.toolName, SHELL_TOOL)) {
            return null;
        }
        String strOptString = args().optString(DshToolRegistry.COMMAND_TOOL, "");
        if (!StringsKt.isBlank(strOptString)) {
            str = strOptString;
        }
        return str;
    }

    public final String validationError() {
        Object objM13175constructorimpl;
        if (!SUPPORTED_TOOLS.contains(this.toolName)) {
            return "prefilled tool '" + this.toolName + "' is not supported yet (supported: " + CollectionsKt.joinToString$default(SUPPORTED_TOOLS, null, null, null, 0, null, null, 63, null) + ")";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PrefilledToolCall $this$validationError_u24lambda_u243 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject($this$validationError_u24lambda_u243.argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject a = (JSONObject) objM13175constructorimpl;
        if (a == null) {
            return "prefilled tool arguments must be a JSON object";
        }
        if (!Intrinsics.areEqual(this.toolName, SHELL_TOOL)) {
            return null;
        }
        String strOptString = a.optString(DshToolRegistry.COMMAND_TOOL, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (StringsKt.isBlank(strOptString)) {
            return "shell prefill needs a non-empty command";
        }
        if (a.optString(DshToolRegistry.COMMAND_TOOL, "").length() > 16000) {
            return "shell command is longer than 16000 characters; put the script in a file and run that file";
        }
        if (!a.has("timeout")) {
            return null;
        }
        IntRange intRange = TIMEOUT_RANGE_SEC;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int iOptInt = a.optInt("timeout", -1);
        boolean z = false;
        if (first <= iOptInt && iOptInt <= last) {
            z = true;
        }
        if (z) {
            return null;
        }
        return "shell timeout must be between " + TIMEOUT_RANGE_SEC.getFirst() + "s and " + TIMEOUT_RANGE_SEC.getLast() + "s";
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("tool", this.toolName).put("args", args());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: PrefilledToolCall.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J+\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010 \u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/scheduled/PrefilledToolCall$Companion;", "", "<init>", "()V", "SHELL_TOOL", "", "MAX_COMMAND_LENGTH", "", "TIMEOUT_RANGE_SEC", "Lkotlin/ranges/IntRange;", "getTIMEOUT_RANGE_SEC", "()Lkotlin/ranges/IntRange;", "SUPPORTED_TOOLS", "", "getSUPPORTED_TOOLS", "()Ljava/util/Set;", "ALIASES", "", "canonicalToolName", "raw", ShellTransparentNet.SHELL_TAG, "Lcom/openminis/app/scheduled/PrefilledToolCall;", DshToolRegistry.COMMAND_TOOL, ChatSearchUnits.TITLE, "timeoutSec", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/openminis/app/scheduled/PrefilledToolCall;", "of", "toolName", "args", "Lorg/json/JSONObject;", "fromJson", "o", "newToolUseId", "ID_PREFIX", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IntRange getTIMEOUT_RANGE_SEC() {
            return PrefilledToolCall.TIMEOUT_RANGE_SEC;
        }

        public final Set<String> getSUPPORTED_TOOLS() {
            return PrefilledToolCall.SUPPORTED_TOOLS;
        }

        public final String canonicalToolName(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String t = StringsKt.trim((CharSequence) raw).toString();
            Map map = PrefilledToolCall.ALIASES;
            String lowerCase = t.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = (String) map.get(lowerCase);
            return str == null ? t : str;
        }

        public static /* synthetic */ PrefilledToolCall shell$default(Companion companion, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                num = null;
            }
            return companion.shell(str, str2, num);
        }

        public final PrefilledToolCall shell(String command, String title, Integer timeoutSec) throws JSONException {
            Intrinsics.checkNotNullParameter(command, "command");
            JSONObject $this$shell_u24lambda_u241 = new JSONObject().put(DshToolRegistry.COMMAND_TOOL, command);
            if (timeoutSec != null) {
                int it = timeoutSec.intValue();
                $this$shell_u24lambda_u241.put("timeout", it);
            }
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullExpressionValue($this$shell_u24lambda_u241, "apply(...)");
            return of(PrefilledToolCall.SHELL_TOOL, $this$shell_u24lambda_u241, title);
        }

        public static /* synthetic */ PrefilledToolCall of$default(Companion companion, String str, JSONObject jSONObject, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.of(str, jSONObject, str2);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0055  */
        /* JADX WARN: Code duplicated, block: B:27:0x008f  */
        /* JADX WARN: Code duplicated, block: B:29:0x0092  */
        public final PrefilledToolCall of(String toolName, JSONObject args, String title) throws JSONException {
            String str;
            String string;
            String it;
            String it2;
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(args, "args");
            String name = canonicalToolName(toolName);
            JSONObject copy = new JSONObject(args.toString());
            String strOptString = copy.optString(DshToolRegistry.TITLE, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (StringsKt.isBlank(strOptString)) {
                String str2 = null;
                if (title == null || (it2 = StringsKt.trim((CharSequence) title).toString()) == null) {
                    String strOptString2 = copy.optString(DshToolRegistry.COMMAND_TOOL, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(strOptString2));
                    if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && (it = StringsKt.take(string, 40)) != null) {
                        if (it.length() > 0) {
                            str2 = it;
                        }
                    }
                } else {
                    if (!(it2.length() > 0)) {
                        it2 = null;
                    }
                    if (it2 == null) {
                        String strOptString3 = copy.optString(DshToolRegistry.COMMAND_TOOL, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(strOptString3));
                        if (str != null) {
                            if (it.length() > 0) {
                                str2 = it;
                            }
                        }
                    } else {
                        str2 = it2;
                    }
                }
                String fallback = str2;
                if (fallback != null) {
                    copy.put(DshToolRegistry.TITLE, fallback);
                }
            }
            String string2 = copy.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new PrefilledToolCall(name, string2);
        }

        public final PrefilledToolCall fromJson(JSONObject o) {
            if (o == null) {
                return null;
            }
            String it = o.optString("tool", "");
            Intrinsics.checkNotNull(it);
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it == null) {
                return null;
            }
            String tool = it;
            JSONObject args = o.optJSONObject("args");
            if (args == null) {
                args = new JSONObject();
            }
            String string = args.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new PrefilledToolCall(tool, string);
        }

        public final String newToolUseId() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return PrefilledToolCall.ID_PREFIX + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 24);
        }
    }
}
