package com.openminis.app.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserUseJS.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult;", "", "<init>", "()V", "NO_RESULT_ERROR", "", "decode", "callbackValue", "classify", "Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "decoded", "syntaxErrorMessage", "detail", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserJSResult {
    public static final int $stable = 0;
    public static final BrowserJSResult INSTANCE = new BrowserJSResult();
    public static final String NO_RESULT_ERROR = "JavaScript error: the page script stopped without returning a result. Android WebView does not report the exception, so the reason is unknown - often the page was mid-navigation or is not an HTML page. Call get_page_info, then retry.";

    private BrowserJSResult() {
    }

    public final String decode(String callbackValue) {
        if (callbackValue == null || Intrinsics.areEqual(callbackValue, AbstractJsonLexerKt.NULL)) {
            return null;
        }
        if (callbackValue.length() >= 2 && StringsKt.startsWith$default(callbackValue, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(callbackValue, "\"", false, 2, (Object) null)) {
            try {
                return new JSONObject("{\"v\":" + callbackValue + "}").getString("v");
            } catch (Exception e) {
                return callbackValue;
            }
        }
        return callbackValue;
    }

    /* JADX INFO: compiled from: BrowserUseJS.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "", "NoResult", "ScriptError", "Json", "Text", "Lcom/openminis/app/browser/BrowserJSResult$Outcome$Json;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome$NoResult;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome$ScriptError;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome$Text;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: BrowserUseJS.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult$Outcome$NoResult;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoResult implements Outcome {
            public static final int $stable = 0;
            public static final NoResult INSTANCE = new NoResult();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoResult)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1852760970;
            }

            public String toString() {
                return "NoResult";
            }

            private NoResult() {
            }
        }

        /* JADX INFO: compiled from: BrowserUseJS.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult$Outcome$ScriptError;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ScriptError implements Outcome {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ ScriptError copy$default(ScriptError scriptError, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = scriptError.message;
                }
                return scriptError.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final ScriptError copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new ScriptError(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScriptError) && Intrinsics.areEqual(this.message, ((ScriptError) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "ScriptError(message=" + this.message + ")";
            }

            public ScriptError(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        /* JADX INFO: compiled from: BrowserUseJS.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult$Outcome$Json;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "json", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "getJson", "()Lorg/json/JSONObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Json implements Outcome {
            public static final int $stable = 8;
            private final JSONObject json;

            public static /* synthetic */ Json copy$default(Json json, JSONObject jSONObject, int i, Object obj) {
                if ((i & 1) != 0) {
                    jSONObject = json.json;
                }
                return json.copy(jSONObject);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JSONObject getJson() {
                return this.json;
            }

            public final Json copy(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                return new Json(json);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Json) && Intrinsics.areEqual(this.json, ((Json) other).json);
            }

            public int hashCode() {
                return this.json.hashCode();
            }

            public String toString() {
                return "Json(json=" + this.json + ")";
            }

            public Json(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                this.json = json;
            }

            public final JSONObject getJson() {
                return this.json;
            }
        }

        /* JADX INFO: compiled from: BrowserUseJS.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/browser/BrowserJSResult$Outcome$Text;", "Lcom/openminis/app/browser/BrowserJSResult$Outcome;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Text implements Outcome {
            public static final int $stable = 0;
            private final String text;

            public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = text.text;
                }
                return text.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final Text copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new Text(text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "Text(text=" + this.text + ")";
            }

            public Text(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }
    }

    public final Outcome classify(String decoded) throws JSONException {
        JSONObject json;
        if (decoded == null) {
            return Outcome.NoResult.INSTANCE;
        }
        try {
            json = new JSONObject(decoded);
        } catch (Exception e) {
            json = null;
        }
        if (json == null) {
            return new Outcome.Text(decoded);
        }
        if (!json.has("error")) {
            return new Outcome.Json(json);
        }
        String string = json.getString("error");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new Outcome.ScriptError(string);
    }

    public final String syntaxErrorMessage(String detail) {
        if (detail != null && StringsKt.startsWith$default(detail, "SyntaxError", false, 2, (Object) null)) {
            return "JavaScript error: the script does not parse, so it never ran - " + detail;
        }
        if (Intrinsics.areEqual(detail, "")) {
            return "JavaScript error: the script did not run. It compiles on its own, so either the page navigated away while it was injected, or the script breaks out of execute_js's async wrapper (e.g. a stray `})`). Retry, or simplify the script.";
        }
        return "JavaScript error: the script does not parse, so it never ran (a syntax error; this page does not report the details). Check for unbalanced braces, parentheses or quotes.";
    }
}
