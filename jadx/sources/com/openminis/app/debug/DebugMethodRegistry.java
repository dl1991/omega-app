package com.openminis.app.debug;

import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.room.RoomMasterTable;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.chat.ToolDurationWire;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugMethodRegistry.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0004\u001a\u00020\u00052.\u0010\u0006\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0007\"\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0002¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\rH\u0002J\u0006\u0010\u0016\u001a\u00020\u0005R!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/debug/DebugMethodRegistry;", "", "<init>", "()V", "ex", "Lorg/json/JSONObject;", "pairs", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Lorg/json/JSONObject;", "methods", "", "Lcom/openminis/app/debug/DebugMethodRegistry$MethodSpec;", "getMethods", "()Ljava/util/List;", "methods$delegate", "Lkotlin/Lazy;", "DEBUG_ONLY_METHODS", "BASE_METHODS", "encode", "method", "discover", "methodNames", "getMethodNames", "ParamSpec", "MethodSpec", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugMethodRegistry {
    public static final int $stable;
    private static final List<MethodSpec> BASE_METHODS;
    private static final List<MethodSpec> DEBUG_ONLY_METHODS;
    public static final DebugMethodRegistry INSTANCE = new DebugMethodRegistry();

    /* JADX INFO: renamed from: methods$delegate, reason: from kotlin metadata */
    private static final Lazy methods = LazyKt.lazy(new Function0() { // from class: com.openminis.app.debug.DebugMethodRegistry$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DebugMethodRegistry.methods_delegate$lambda$1();
        }
    });

    private DebugMethodRegistry() {
    }

    /* JADX INFO: compiled from: DebugMethodRegistry.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/debug/DebugMethodRegistry$ParamSpec;", "", HintConstants.AUTOFILL_HINT_NAME, "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "required", "", "default", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Object;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getType", "getRequired", "()Z", "getDefault", "()Ljava/lang/Object;", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParamSpec {
        public static final int $stable = 8;
        private final Object default;
        private final String description;
        private final String name;
        private final boolean required;
        private final String type;

        public static /* synthetic */ ParamSpec copy$default(ParamSpec paramSpec, String str, String str2, boolean z, Object obj, String str3, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = paramSpec.name;
            }
            if ((i & 2) != 0) {
                str2 = paramSpec.type;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                z = paramSpec.required;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                obj = paramSpec.default;
            }
            Object obj3 = obj;
            if ((i & 16) != 0) {
                str3 = paramSpec.description;
            }
            return paramSpec.copy(str, str4, z2, obj3, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRequired() {
            return this.required;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Object getDefault() {
            return this.default;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final ParamSpec copy(String name, String type, boolean required, Object obj, String description) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(description, "description");
            return new ParamSpec(name, type, required, obj, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamSpec)) {
                return false;
            }
            ParamSpec paramSpec = (ParamSpec) other;
            return Intrinsics.areEqual(this.name, paramSpec.name) && Intrinsics.areEqual(this.type, paramSpec.type) && this.required == paramSpec.required && Intrinsics.areEqual(this.default, paramSpec.default) && Intrinsics.areEqual(this.description, paramSpec.description);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + (this.default == null ? 0 : this.default.hashCode())) * 31) + this.description.hashCode();
        }

        public String toString() {
            return "ParamSpec(name=" + this.name + ", type=" + this.type + ", required=" + this.required + ", default=" + this.default + ", description=" + this.description + ")";
        }

        public ParamSpec(String name, String type, boolean required, Object obj, String description) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(description, "description");
            this.name = name;
            this.type = type;
            this.required = required;
            this.default = obj;
            this.description = description;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ParamSpec(String str, String str2, boolean z, Object obj, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Object obj2;
            if ((i & 8) == 0) {
                obj2 = obj;
            } else {
                obj2 = null;
            }
            this(str, str2, z, obj2, str3);
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public final boolean getRequired() {
            return this.required;
        }

        public final Object getDefault() {
            return this.default;
        }

        public final String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: DebugMethodRegistry.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/openminis/app/debug/DebugMethodRegistry$MethodSpec;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "params", "", "Lcom/openminis/app/debug/DebugMethodRegistry$ParamSpec;", "returns", "example", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lorg/json/JSONObject;)V", "getName", "()Ljava/lang/String;", "getDescription", "getParams", "()Ljava/util/List;", "getReturns", "getExample", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MethodSpec {
        public static final int $stable = 8;
        private final String description;
        private final JSONObject example;
        private final String name;
        private final List<ParamSpec> params;
        private final String returns;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MethodSpec copy$default(MethodSpec methodSpec, String str, String str2, List list, String str3, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = methodSpec.name;
            }
            if ((i & 2) != 0) {
                str2 = methodSpec.description;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                list = methodSpec.params;
            }
            List list2 = list;
            if ((i & 8) != 0) {
                str3 = methodSpec.returns;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                jSONObject = methodSpec.example;
            }
            return methodSpec.copy(str, str4, list2, str5, jSONObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<ParamSpec> component3() {
            return this.params;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReturns() {
            return this.returns;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JSONObject getExample() {
            return this.example;
        }

        public final MethodSpec copy(String name, String description, List<ParamSpec> params, String returns, JSONObject example) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(returns, "returns");
            Intrinsics.checkNotNullParameter(example, "example");
            return new MethodSpec(name, description, params, returns, example);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodSpec)) {
                return false;
            }
            MethodSpec methodSpec = (MethodSpec) other;
            return Intrinsics.areEqual(this.name, methodSpec.name) && Intrinsics.areEqual(this.description, methodSpec.description) && Intrinsics.areEqual(this.params, methodSpec.params) && Intrinsics.areEqual(this.returns, methodSpec.returns) && Intrinsics.areEqual(this.example, methodSpec.example);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.params.hashCode()) * 31) + this.returns.hashCode()) * 31) + this.example.hashCode();
        }

        public String toString() {
            return "MethodSpec(name=" + this.name + ", description=" + this.description + ", params=" + this.params + ", returns=" + this.returns + ", example=" + this.example + ")";
        }

        public MethodSpec(String name, String description, List<ParamSpec> params, String returns, JSONObject example) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(returns, "returns");
            Intrinsics.checkNotNullParameter(example, "example");
            this.name = name;
            this.description = description;
            this.params = params;
            this.returns = returns;
            this.example = example;
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final List<ParamSpec> getParams() {
            return this.params;
        }

        public final String getReturns() {
            return this.returns;
        }

        public final JSONObject getExample() {
            return this.example;
        }
    }

    private final JSONObject ex(Pair<String, ? extends Object>... pairs) throws JSONException {
        JSONObject o = new JSONObject();
        for (Pair<String, ? extends Object> pair : pairs) {
            String k = pair.component1();
            Object v = pair.component2();
            o.put(k, v);
        }
        return o;
    }

    static {
        int i = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object obj = null;
        List listListOf = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", true, null, "The session currently shown in the app.", 8, null), new ParamSpec("messageId", "string", false, obj, "Message whose round is preselected; default the last user message.", i, defaultConstructorMarker)});
        DebugMethodRegistry debugMethodRegistry = INSTANCE;
        Pair<String, ? extends Object>[] pairArr = {TuplesKt.to("sessionId", ToolTextTail.ELLIPSIS)};
        List listListOf2 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", true, obj, "The session currently shown in the app.", i, defaultConstructorMarker), new ParamSpec("format", "string", false, Verifier.IMAGE, "image | pdf"), new ParamSpec("unitIndexes", "[int]", false, obj, "Units (questions, replies, callback cards) to include by index; default all.", i, defaultConstructorMarker), new ParamSpec("lastUnits", "int", false, null, "Include only the last N units.", 8, null), new ParamSpec("includeToolCalls", "bool", false, false, "Include tool-call cells."), new ParamSpec("includeThinking", "bool", false, false, "Include thinking cells."), new ParamSpec("wideLayout", "bool", false, false, "Tablet (1024dp) width."), new ParamSpec("adaptiveTables", "bool", false, false, "Tables at their natural width."), new ParamSpec("dark", "bool", false, false, "Dark appearance."), new ParamSpec(ChatSearchUnits.TITLE, "string", false, "Debug Export", "Header / footer title."), new ParamSpec("inline", "bool", false, false, "Also return the file as base64 (up to 8 MB).")});
        DebugMethodRegistry debugMethodRegistry2 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr2 = {TuplesKt.to("sessionId", ToolTextTail.ELLIPSIS), TuplesKt.to("format", "pdf"), TuplesKt.to("lastUnits", 2)};
        int i2 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z = false;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        int i3 = 8;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        boolean z2 = false;
        DefaultConstructorMarker defaultConstructorMarker5 = null;
        List listListOf3 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("args", "[string]", z, defaultConstructorMarker3, "argv past `android-shizuku-cli` (e.g. [\"exec\", \"id\"]). Either this or 'command' is required.", i2, defaultConstructorMarker2), new ParamSpec(DshToolRegistry.COMMAND_TOOL, "string", z2, defaultConstructorMarker5, "Whitespace-separated alternative to args, e.g. \"exec id\".", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry3 = INSTANCE;
        JSONArray $this$DEBUG_ONLY_METHODS_u24lambda_u242 = new JSONArray();
        $this$DEBUG_ONLY_METHODS_u24lambda_u242.put("exec");
        $this$DEBUG_ONLY_METHODS_u24lambda_u242.put("id");
        Unit unit = Unit.INSTANCE;
        Pair<String, ? extends Object>[] pairArr3 = {TuplesKt.to("args", $this$DEBUG_ONLY_METHODS_u24lambda_u242)};
        List listListOf4 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("args", "[string]", z, defaultConstructorMarker3, "argv past `minis-model-use` (e.g. [\"run\", \"--model\", \"gpt-5.3-codex\"]).", i2, defaultConstructorMarker2), new ParamSpec(DshToolRegistry.COMMAND_TOOL, "string", z2, defaultConstructorMarker5, "Whitespace-separated alternative to args.", i3, defaultConstructorMarker4), new ParamSpec("input", "string", z, defaultConstructorMarker3, "Raw JSON/text fed to the handler as the --input file contents (written to a temp file under /tmp).", i2, defaultConstructorMarker2)});
        DebugMethodRegistry debugMethodRegistry4 = INSTANCE;
        JSONArray $this$DEBUG_ONLY_METHODS_u24lambda_u243 = new JSONArray();
        $this$DEBUG_ONLY_METHODS_u24lambda_u243.put("run");
        $this$DEBUG_ONLY_METHODS_u24lambda_u243.put("--model");
        $this$DEBUG_ONLY_METHODS_u24lambda_u243.put("gpt-5.3-codex");
        Unit unit2 = Unit.INSTANCE;
        Pair<String, ? extends Object>[] pairArr4 = {TuplesKt.to("args", $this$DEBUG_ONLY_METHODS_u24lambda_u243), TuplesKt.to("input", "{\"messages\":[{\"role\":\"user\",\"content\":\"Reply with the single word OK.\"}]}")};
        List listListOf5 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("args", "[string]", z, defaultConstructorMarker3, "argv past `minis-sessions-cli` (e.g. [\"messages\", \"--id\", \"<session_id>\", \"--full\"]).", i2, defaultConstructorMarker2), new ParamSpec(DshToolRegistry.COMMAND_TOOL, "string", z2, defaultConstructorMarker5, "Whitespace-separated alternative to args.", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry5 = INSTANCE;
        JSONArray $this$DEBUG_ONLY_METHODS_u24lambda_u244 = new JSONArray();
        $this$DEBUG_ONLY_METHODS_u24lambda_u244.put("messages");
        $this$DEBUG_ONLY_METHODS_u24lambda_u244.put("--id");
        $this$DEBUG_ONLY_METHODS_u24lambda_u244.put("<session_id>");
        $this$DEBUG_ONLY_METHODS_u24lambda_u244.put("--full");
        Unit unit3 = Unit.INSTANCE;
        Pair<String, ? extends Object>[] pairArr5 = {TuplesKt.to("args", $this$DEBUG_ONLY_METHODS_u24lambda_u244)};
        List listListOf6 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("args", "[string]", z, defaultConstructorMarker3, "argv past `android-calendar` (e.g. [\"update\", \"--id\", \"42\", \"--all-day\"]).", i2, defaultConstructorMarker2), new ParamSpec(DshToolRegistry.COMMAND_TOOL, "string", z2, defaultConstructorMarker5, "Whitespace-separated alternative to args.", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry6 = INSTANCE;
        JSONArray $this$DEBUG_ONLY_METHODS_u24lambda_u245 = new JSONArray();
        $this$DEBUG_ONLY_METHODS_u24lambda_u245.put("update");
        $this$DEBUG_ONLY_METHODS_u24lambda_u245.put("--id");
        $this$DEBUG_ONLY_METHODS_u24lambda_u245.put(RoomMasterTable.DEFAULT_ID);
        $this$DEBUG_ONLY_METHODS_u24lambda_u245.put("--all-day");
        Unit unit4 = Unit.INSTANCE;
        boolean z3 = false;
        DEBUG_ONLY_METHODS = CollectionsKt.listOf((Object[]) new MethodSpec[]{new MethodSpec("debug.chatShare.openPicker", "[T-multi-select-share] Open the Share Chat picker on the session shown in the app, exactly as long-pressing a message and choosing \"Share Chat…\" would (its round preselected). Anchors on the last user message unless messageId is given. The session must be on screen. DEBUG only.", listListOf, "{ok, messageId}", debugMethodRegistry.ex(pairArr)), new MethodSpec("debug.chatExport.render", "[T-multi-select-share] Render the Share Chat export headlessly for the session shown in the app (long image or PDF) and report the file. The session must be on screen. DEBUG only.", listListOf2, "{path, bytes, width, height, scale, pages, units, totalUnits, cells, ms, base64?}", debugMethodRegistry2.ex(pairArr2)), new MethodSpec("debug.shizuku.exec", "DEBUG-only: invoke ShizukuOffloadHandler directly with the given argv (T344). Bypasses the agent loop for e2e harness verification of android-shizuku-cli.", listListOf3, "{exitCode, output, argv}", debugMethodRegistry3.ex(pairArr3)), new MethodSpec("debug.modelUse.exec", "DEBUG-only: invoke ModelUseOffloadHandler directly with the given argv. Parallels debug.shizuku.exec — lets harnesses trigger `minis-model-use run/list/search` without an in-shell prompt.", listListOf4, "{exitCode, output, argv}", debugMethodRegistry4.ex(pairArr4)), new MethodSpec("debug.sessions.exec", "DEBUG-only: invoke SessionsOffloadHandler directly with the given argv. Parallels debug.modelUse.exec — lets harnesses trigger `minis-sessions-cli list/search/messages` (incl. --full) without an in-shell prompt.", listListOf5, "{exitCode, output, argv}", debugMethodRegistry5.ex(pairArr5)), new MethodSpec("debug.calendar.exec", "DEBUG-only: invoke CalendarOffloadHandler directly with the given argv (android-calendar list/create/update/delete). Writes hit the device's real calendars.", listListOf6, "{exitCode, output, argv}", debugMethodRegistry6.ex(TuplesKt.to("args", $this$DEBUG_ONLY_METHODS_u24lambda_u245))), new MethodSpec("debug.minisConfig.exec", "DEBUG-only: drive minis-config through the REAL ConfigBridge (same code path as the in-shell CLI), so a harness can exercise every collection, the confirmation gate and the audit log without an in-shell prompt. Subcommands: set, get, topics, topic-help, audit-list.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("subcommand", "string", true, defaultConstructorMarker3, "One of: set, get, topics, topic-help, audit-list.", i2, defaultConstructorMarker2), new ParamSpec("path", "string", z2, defaultConstructorMarker5, "Config path, for get and single-path set (e.g. \"thinkingrules.<inst>:<rule>.label\").", i3, defaultConstructorMarker4), new ParamSpec("value_json", "string", z3, defaultConstructorMarker3, "JSON-encoded new value, for single-path set.", i2, defaultConstructorMarker2), new ParamSpec("items", "[{path,value_json}]", z2, defaultConstructorMarker5, "Multi-path set applied as ONE write batch; alternative to path+value_json.", i3, defaultConstructorMarker4), new ParamSpec("skipConfirmation", "bool", z3, defaultConstructorMarker3, "set only. Default true (unattended). Pass false to drive the real on-device confirmation sheet.", i2, defaultConstructorMarker2), new ParamSpec("filter", "string", z3, defaultConstructorMarker3, "get only. Space-separated terms; filters JSON array values.", i2, defaultConstructorMarker2), new ParamSpec("page", "int", z2, defaultConstructorMarker5, "get only. 1-BASED page number (page=1 and page=0 both mean the first page). Omit together with pageSize for no pagination.", i3, defaultConstructorMarker4), new ParamSpec("pageSize", "int", z3, defaultConstructorMarker3, "get only. 0 = return everything.", i2, defaultConstructorMarker2), new ParamSpec("topic", "string", z3, defaultConstructorMarker3, "topic-help only. Topic name from subcommand=topics.", i2, defaultConstructorMarker2), new ParamSpec("limit", "int", false, null, "audit-list only. 1..1000, default 100.", 8, defaultConstructorMarker3), new ParamSpec("scope", "string", false, null, "audit-list only. Restrict the audit trail to one scope.", 8, defaultConstructorMarker5)}), "get/set -> the bridge's {ok,…} envelope; topics -> {ok, topics:[string]}; topic-help -> {ok, topic, empty, fields:[{path,display_name,description,schema,access,risk,revertable}]} (empty=true means a registered collection with no children yet, e.g. thinkingrules before any rule is authored); audit-list -> {ok, count, capacity, total_used, entries}", INSTANCE.ex(TuplesKt.to("subcommand", "get"), TuplesKt.to("path", "thinkingrules")))});
        List listListOf7 = CollectionsKt.listOf(new ParamSpec("scale", "number", false, Double.valueOf(1.0d), "Render scale (0 < scale <= 1)."));
        DebugMethodRegistry debugMethodRegistry7 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr6 = {TuplesKt.to("scale", Double.valueOf(0.5d))};
        List listListOf8 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("path", "string", false, "/", "Linux path under the proot rootfs."), new ParamSpec("recursive", "bool", false, false, "Recurse into subdirectories."), new ParamSpec("maxDepth", "int", false, 3, "Max recursion depth when recursive=true.")});
        DebugMethodRegistry debugMethodRegistry8 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr7 = {TuplesKt.to("path", "/root"), TuplesKt.to("recursive", true), TuplesKt.to("maxDepth", 2)};
        int i4 = 8;
        DefaultConstructorMarker defaultConstructorMarker6 = null;
        Object obj2 = null;
        List listListOf9 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("path", "string", true, obj2, "Linux path under the proot rootfs.", i4, defaultConstructorMarker6), new ParamSpec("offset", "long", false, 0, "Byte offset to start reading from."), new ParamSpec("limit", "int", false, 524288, "Maximum bytes to read (default 512KB)."), new ParamSpec("base64", "bool", false, false, "Force base64 encoding (otherwise detected from content).")});
        DebugMethodRegistry debugMethodRegistry9 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr8 = {TuplesKt.to("path", "/etc/os-release"), TuplesKt.to("limit", 4096)};
        int i5 = 8;
        DefaultConstructorMarker defaultConstructorMarker7 = null;
        boolean z4 = false;
        Object obj3 = null;
        List listListOf10 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("categories", "array", false, obj2, "Category keys, default [\"providers\"].", i4, defaultConstructorMarker6), new ParamSpec("includeCredentials", "boolean", z4, obj3, "Default false.", i5, defaultConstructorMarker7)});
        JSONObject jSONObjectPut = new JSONObject().put("categories", new JSONArray().put(Routes.PROVIDER_LIST));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        boolean z5 = true;
        List listListOf11 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("path", "string", z5, obj2, "Absolute path of the package on the device.", i4, defaultConstructorMarker6), new ParamSpec("categories", "array", z4, obj3, "Category keys; default = all in the package.", i5, defaultConstructorMarker7)});
        JSONObject jSONObjectPut2 = new JSONObject().put("path", "/data/user/0/com.omegabot.app/files/debug-backup/x.minisbak");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        boolean z6 = true;
        List listListOf12 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("path", "string", z5, obj2, "Package on the device.", i4, defaultConstructorMarker6), new ParamSpec("remote", "string", z6, obj3, "Destination name.", i5, defaultConstructorMarker7), new ParamSpec("cancelAfterMs", "integer", false, obj2, "Flip the cancel flag after this long.", i4, defaultConstructorMarker6)});
        JSONObject jSONObjectPut3 = new JSONObject().put("path", "...").put("remote", "SlowDavTest");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        boolean z7 = true;
        List listListOf13 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", z7, obj2, "Destination name.", i4, defaultConstructorMarker6), new ParamSpec(ImagesContract.URL, "string", z6, obj3, "WebDAV URL.", i5, defaultConstructorMarker7)});
        JSONObject jSONObjectPut4 = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, "SlowDavTest").put(ImagesContract.URL, "http://127.0.0.1:8099");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        List listListOf14 = CollectionsKt.listOf(new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", z7, obj2, "Destination name.", i4, defaultConstructorMarker6));
        JSONObject jSONObjectPut5 = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, "SlowDavTest");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
        boolean z8 = false;
        boolean z9 = false;
        List listListOf15 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(Routes.SESSION_LIST, "integer", z8, obj2, "Agent loop sessions, global, 1..32 (default 6). Raising it admits queued turns. Sub agents do not use these slots.", i4, defaultConstructorMarker6), new ParamSpec("childJobs", "integer", z9, obj3, "Sub agent jobs PER PARENT conversation, 1..32 (default 3). Raising it drains the queues.", i5, defaultConstructorMarker7), new ParamSpec("childJobsPerParent", "integer", z8, obj2, "Alias of childJobs (wins when both are given).", i4, defaultConstructorMarker6), new ParamSpec("shellProcessBudget", "integer", z9, obj3, "Live Omega child processes the shell gate admits up to, 4..64 (default 16).", i5, defaultConstructorMarker7)});
        DebugMethodRegistry debugMethodRegistry10 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr9 = {TuplesKt.to(Routes.SESSION_LIST, 10), TuplesKt.to("childJobs", 10), TuplesKt.to("shellProcessBudget", 32)};
        int i6 = 8;
        DefaultConstructorMarker defaultConstructorMarker8 = null;
        Object obj4 = null;
        Object obj5 = null;
        boolean z10 = false;
        boolean z11 = false;
        List listListOf16 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(ChatSearchUnits.TITLE, "string", true, obj4, "Must start with 'loadtest-'.", i6, defaultConstructorMarker8), new ParamSpec("modelId", "string", true, obj5, "Model id the session row is bound to.", i3, defaultConstructorMarker4), new ParamSpec("turns", "integer", z10, obj4, "User + assistant pairs (0..5000, default 0).", i6, defaultConstructorMarker8), new ParamSpec("chars", "integer", z11, obj5, "Characters per text message (default 400).", i3, defaultConstructorMarker4), new ParamSpec("toolEvery", "integer", z10, obj4, "Every Nth turn also gets a shell tool call + result (0 = never).", i6, defaultConstructorMarker8), new ParamSpec("toolOutputChars", "integer", z10, obj4, "Characters per synthetic tool result (default 4000).", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry11 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr10 = {TuplesKt.to(ChatSearchUnits.TITLE, "loadtest-medium-1"), TuplesKt.to("modelId", "loadtest-mock"), TuplesKt.to("turns", 150), TuplesKt.to("toolEvery", 5)};
        Object obj6 = null;
        List listListOf17 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z10, obj4, "Chat to show it in; defaults to the chat on screen.", i6, defaultConstructorMarker8), new ParamSpec("percent", "integer", false, 75, "Context used, 1-100. <70 normal, 70-79 warning (amber), 80+ critical (red)."), new ParamSpec("windowTokens", "integer", false, 200000, "Context window size."), new ParamSpec("quota", "string", false, "sample", "\"sample\" (fake quota page), \"live\" (the model's real quota, if any), or \"none\" (context page only)."), new ParamSpec("quotaText", "string", z10, obj6, "Custom quota page text (overrides quota).", i6, defaultConstructorMarker8), new ParamSpec("quotaHighlight", "string", z10, obj6, "Substring of quotaText to tint.", i6, defaultConstructorMarker8), new ParamSpec("quotaTier", "string", false, "normal", "normal | warning | critical: the quota figure's tint.")});
        DebugMethodRegistry debugMethodRegistry12 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr11 = {TuplesKt.to("percent", 85), TuplesKt.to("quota", "sample"), TuplesKt.to("quotaTier", "warning")};
        boolean z12 = false;
        List listListOf18 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", true, obj6, "Wire name.", i6, defaultConstructorMarker8), new ParamSpec("description", "string", z11, obj5, "What the main model reads.", i3, defaultConstructorMarker4), new ParamSpec("instructions", "string", z12, obj6, "Appended to the child brief.", i6, defaultConstructorMarker8), new ParamSpec("thinkingLevelOverride", "string", z11, obj5, "off|low|medium|high|xhigh|max|ultra.", i3, defaultConstructorMarker4), new ParamSpec("id", "string", z12, obj6, "Update this definition instead of creating one.", i6, defaultConstructorMarker8)});
        JSONObject jSONObjectPut6 = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, "demo-agent").put("description", "demo");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
        boolean z13 = true;
        List listListOf19 = CollectionsKt.listOf(new ParamSpec("id", "string", z13, obj6, "Definition id.", i6, defaultConstructorMarker8));
        JSONObject jSONObjectPut7 = new JSONObject().put("id", "...");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
        List listListOf20 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", z13, obj6, "Log filename (no '/' or '..').", i6, defaultConstructorMarker8), new ParamSpec("offset", "int", false, 0, "Character offset to start reading from."), new ParamSpec("limit", "int", false, 524288, "Maximum characters to read (default 512KB).")});
        DebugMethodRegistry debugMethodRegistry13 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr12 = {TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, "2026-04-17.log"), TuplesKt.to("limit", 16384)};
        List listListOf21 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("entryId", "string", z13, obj6, "Model entry id from provider.models.list.", i6, defaultConstructorMarker8), new ParamSpec("kinds", "string[]", z11, obj5, "Subset of text/speechOut/transcription/imageGen; omit to auto-detect.", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry14 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr13 = {TuplesKt.to("entryId", "pi_xyz/mimo-v2.5-tts")};
        List listListOf22 = CollectionsKt.listOf(new ParamSpec("limit", "int", false, 20, "Max reports to return (1-200)."));
        DebugMethodRegistry debugMethodRegistry15 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr14 = {TuplesKt.to("limit", 5)};
        List listListOf23 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", false, obj6, "Report filename from debug.crash.list; omit for newest.", i6, defaultConstructorMarker8), new ParamSpec("stackOnly", "bool", false, true, "Trim the trailing logcat/Build dump."), new ParamSpec("limit", "int", false, 262144, "Max characters to return.")});
        DebugMethodRegistry debugMethodRegistry16 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr15 = {TuplesKt.to("stackOnly", true)};
        boolean z14 = true;
        Object obj7 = null;
        boolean z15 = true;
        List listListOf24 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("x", "number", z14, obj7, "Screen x in pixels.", i6, defaultConstructorMarker8), new ParamSpec("y", "number", z15, obj5, "Screen y in pixels.", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry17 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr16 = {TuplesKt.to("x", 300), TuplesKt.to("y", 600)};
        List listListOf25 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("x", "number", z14, obj7, "Start x in pixels.", i6, defaultConstructorMarker8), new ParamSpec("y", "number", z15, obj5, "Start y in pixels.", i3, defaultConstructorMarker4), new ParamSpec("deltaX", "number", false, 0, "Horizontal delta."), new ParamSpec("deltaY", "number", false, 0, "Vertical delta. At least one of deltaX/deltaY must be non-zero.")});
        DebugMethodRegistry debugMethodRegistry18 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr17 = {TuplesKt.to("x", 300), TuplesKt.to("y", 600), TuplesKt.to("deltaY", -400)};
        List listListOf26 = CollectionsKt.listOf(new ParamSpec("text", "string", z14, obj7, "Text to input.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry19 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr18 = {TuplesKt.to("text", "hello world")};
        List listListOf27 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("wavBase64", "string", z14, obj7, "Base64 of the WAV file.", i6, defaultConstructorMarker8), new ParamSpec("engineId", "string", false, "provider", "Engine that retries it.")});
        DebugMethodRegistry debugMethodRegistry20 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr19 = {TuplesKt.to("wavBase64", "<base64>")};
        List listListOf28 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("text", "string", z14, obj7, "Text to place on the clipboard.", i6, defaultConstructorMarker8), new ParamSpec("label", "string", false, "minis-debug", "ClipData label.")});
        DebugMethodRegistry debugMethodRegistry21 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr20 = {TuplesKt.to("text", "a long block of text")};
        List listListOf29 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("last", "int", false, obj7, "Limit to the N most recent entries.", i6, defaultConstructorMarker8), new ParamSpec("formatted", "bool", false, false, "If true, return a single 'text' string (same shape as iOS Copy Requests output) instead of structured JSON."), new ParamSpec("fullLast", "bool", false, false, "If true, return only the newest request body UNTRUNCATED (the ring caps bodies at 64 KB).")});
        DebugMethodRegistry debugMethodRegistry22 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr21 = {TuplesKt.to("last", 5)};
        List listListOf30 = CollectionsKt.listOf(new ParamSpec("last", "bool", false, false, "If true, return only the most recent trace object instead of {traces:[...]}."));
        DebugMethodRegistry debugMethodRegistry23 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr22 = {TuplesKt.to("last", true)};
        boolean z16 = true;
        List listListOf31 = CollectionsKt.listOf(new ParamSpec(ImagesContract.URL, "string", z16, obj7, "Absolute URL to probe.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry24 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr23 = {TuplesKt.to(ImagesContract.URL, "https://example.com")};
        List listListOf32 = CollectionsKt.listOf(new ParamSpec("enabled", "bool", z16, obj7, "true to start capturing, false to stop.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry25 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr24 = {TuplesKt.to("enabled", true)};
        List listListOf33 = CollectionsKt.listOf(new ParamSpec("maxDepth", "int", false, 50, "Maximum tree depth to traverse."));
        DebugMethodRegistry debugMethodRegistry26 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr25 = {TuplesKt.to("maxDepth", 20)};
        List listListOf34 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("keyword", "string", z16, obj7, "Substring matched against text, contentDescription, type, or testTag.", i6, defaultConstructorMarker8), new ParamSpec("scope", "string", false, "all", "'all', 'text', or 'type'.")});
        DebugMethodRegistry debugMethodRegistry27 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr26 = {TuplesKt.to("keyword", "Login"), TuplesKt.to("scope", "text")};
        List listListOf35 = CollectionsKt.listOf(new ParamSpec("address", "string", z16, obj7, "Address returned by viewTree/search.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry28 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr27 = {TuplesKt.to("address", "0x12abcd")};
        List listListOf36 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("address", "string", z16, obj7, "Address returned by viewTree/search.", i6, defaultConstructorMarker8), new ParamSpec("color", "string", false, "red", "Named color: red, green, blue, yellow, purple, orange — or any #RRGGBB."), new ParamSpec(ToolDurationWire.KEY, "number", false, Double.valueOf(2.0d), "Seconds to keep the overlay visible (0.1..10).")});
        DebugMethodRegistry debugMethodRegistry29 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr28 = {TuplesKt.to("address", "0x12abcd"), TuplesKt.to("color", "green"), TuplesKt.to(ToolDurationWire.KEY, Double.valueOf(1.5d))};
        boolean z17 = true;
        Object obj8 = null;
        List listListOf37 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("path", "string", z17, obj8, "Linux path under the proot rootfs (e.g. /tmp/test.sh, /var/minis/skills/example.md).", i6, defaultConstructorMarker8), new ParamSpec("content", "string", z17, obj8, "File content. Encoded per the 'encoding' field.", i6, defaultConstructorMarker8), new ParamSpec("encoding", "string", false, "utf8", "'utf8' or 'base64'."), new ParamSpec("overwrite", "bool", false, true, "Whether to overwrite an existing file."), new ParamSpec("mode", "string", false, "0644", "Octal file mode, e.g. '0644' or '0755'. Setting mode is best-effort on Android.")});
        DebugMethodRegistry debugMethodRegistry30 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr29 = {TuplesKt.to("path", "/tmp/hello.sh"), TuplesKt.to("content", "IyEvYmluL3NoCmVjaG8gaGVsbG8K"), TuplesKt.to("encoding", "base64"), TuplesKt.to("mode", "0755")};
        List listListOf38 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("label", "string", false, "", "Free-form label."), new ParamSpec("scale", "number", false, Double.valueOf(0.5d), "Render scale (0 < scale <= 1).")});
        DebugMethodRegistry debugMethodRegistry31 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr30 = {TuplesKt.to("label", "before-tap")};
        boolean z18 = false;
        List listListOf39 = CollectionsKt.listOf(new ParamSpec("id", "int", z18, obj8, "Entry id; defaults to the latest entry.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry32 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr31 = {TuplesKt.to("id", 3)};
        boolean z19 = false;
        boolean z20 = false;
        List listListOf40 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("action", "string", true, obj8, "get | set | clear", i6, defaultConstructorMarker8), new ParamSpec("domain", "string", z19, obj8, "Site host, for get / clear (e.g. www.example.com).", i6, defaultConstructorMarker8), new ParamSpec(ImagesContract.URL, "string", z20, obj5, "For set: the URL the cookie is set from.", i3, defaultConstructorMarker4), new ParamSpec("cookie", "string", z19, obj8, "For set: a Set-Cookie value, e.g. \"a=1; Path=/; Secure\".", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry33 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr32 = {TuplesKt.to("action", "get"), TuplesKt.to("domain", "www.example.com")};
        boolean z21 = false;
        List listListOf41 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("script", "string", true, obj8, "JS source. The expression's value is stringified and returned.", i6, defaultConstructorMarker8), new ParamSpec("tabId", "int", z21, obj8, "Target tab id; defaults to selected tab.", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry34 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr33 = {TuplesKt.to("script", "document.title")};
        List listListOf42 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("selector", "string", z21, obj8, "CSS selector to scope the extraction.", i6, defaultConstructorMarker8), new ParamSpec("tabId", "int", z21, obj8, "Target tab id; defaults to selected tab.", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry35 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr34 = {TuplesKt.to("selector", "article")};
        boolean z22 = true;
        List listListOf43 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", z22, obj8, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec("includeHidden", "bool", false, false, "Include user-hidden entries.")});
        DebugMethodRegistry debugMethodRegistry36 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr35 = {TuplesKt.to("instanceId", "pi_xyz")};
        List listListOf44 = CollectionsKt.listOf(new ParamSpec("instanceId", "string", z22, obj8, "Target instance UUID.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry37 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr36 = {TuplesKt.to("instanceId", "pi_xyz")};
        List listListOf45 = CollectionsKt.listOf(new ParamSpec("configJson", "string", z22, obj8, "Either the {version,config:{...}} envelope or the raw legacy config JSON.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry38 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr37 = {TuplesKt.to("configJson", "{\"version\":1,\"config\":{...}}")};
        List listListOf46 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("limit", "int", false, 50, "Max sessions to return (1..500)."), new ParamSpec("includeEmpty", "bool", false, false, "If true, include sessions with no messages.")});
        DebugMethodRegistry debugMethodRegistry39 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr38 = {TuplesKt.to("limit", 20)};
        List listListOf47 = CollectionsKt.listOf(new ParamSpec("sessionId", "string", z22, obj8, "Target session id.", i6, defaultConstructorMarker8));
        DebugMethodRegistry debugMethodRegistry40 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr39 = {TuplesKt.to("sessionId", "6D0F…")};
        List listListOf48 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z22, obj8, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("perTurn", "bool", false, false, "If true, include a turns:[] breakdown.")});
        DebugMethodRegistry debugMethodRegistry41 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr40 = {TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("perTurn", true)};
        boolean z23 = false;
        List listListOf49 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z22, obj8, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("limit", "int", false, 200, "Max messages (1..1000)."), new ParamSpec("offset", "int", false, 0, "Skip the first N matched messages."), new ParamSpec("roles", "[string]", z23, obj8, "Filter by role: user/assistant/system/tool.", i6, defaultConstructorMarker8), new ParamSpec("includeTools", "bool", false, true, "Include tool-call/tool-result blocks."), new ParamSpec("includeReasoning", "bool", false, false, "Include captured reasoning_content.")});
        DebugMethodRegistry debugMethodRegistry42 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr41 = {TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("limit", 50)};
        ParamSpec[] paramSpecArr = {new ParamSpec("includeHidden", "bool", false, false, "Include user-hidden entries."), new ParamSpec("includeDisabled", "bool", false, false, "Include entries from disabled provider instances.")};
        int i7 = 8;
        DefaultConstructorMarker defaultConstructorMarker9 = null;
        boolean z24 = true;
        Object obj9 = null;
        boolean z25 = false;
        Object obj10 = null;
        List listListOf50 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("providerType", "string", z24, obj9, "anthropic / gemini / openAI / openRouter", i7, defaultConstructorMarker9), new ParamSpec("label", "string", z24, obj9, "User-visible name.", i7, defaultConstructorMarker9), new ParamSpec("credentialType", "string", false, "apiKey", "apiKey or oauth"), new ParamSpec("apiKey", "string", z25, obj9, "Stored encrypted; never returned by any read.", i7, defaultConstructorMarker9), new ParamSpec("oauthToken", "string", z25, obj9, "Manual OAuth token seed.", i7, defaultConstructorMarker9), new ParamSpec("customBaseURL", "string", z25, obj9, "openAI only.", i7, defaultConstructorMarker9), new ParamSpec("appendV1Suffix", "bool", false, true, "Whether to append /v1 to customBaseURL."), new ParamSpec("useResponsesAPI", "bool", false, false, "openAI only — route via /v1/responses."), new ParamSpec("customUserAgent", "string", z23, obj10, "Override outbound User-Agent. apiKey providers only.", i6, defaultConstructorMarker8), new ParamSpec("isEnabled", "bool", false, true, "Create in enabled state."), new ParamSpec("seedBuiltInModels", "bool", false, true, "If false, create instance with no model entries.")});
        DebugMethodRegistry debugMethodRegistry43 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr42 = {TuplesKt.to("providerType", "openAI"), TuplesKt.to("label", "DeepSeek"), TuplesKt.to("apiKey", "sk-…"), TuplesKt.to("customBaseURL", "https://api.deepseek.com"), TuplesKt.to("seedBuiltInModels", false)};
        boolean z26 = false;
        List listListOf51 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", true, obj10, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec("label", "string", z26, obj10, "New display name.", i6, defaultConstructorMarker8), new ParamSpec("apiKey", "string", z20, obj5, "Replace stored API key. \"\" clears.", i3, defaultConstructorMarker4), new ParamSpec("oauthToken", "string", z26, obj10, "Replace stored OAuth token.", i6, defaultConstructorMarker8), new ParamSpec("customBaseURL", "string", z26, obj10, "null reverts to default.", i6, defaultConstructorMarker8), new ParamSpec("appendV1Suffix", "bool", z26, obj10, "Update suffix behavior.", i6, defaultConstructorMarker8), new ParamSpec("useResponsesAPI", "bool", z26, obj10, "openAI only.", i6, defaultConstructorMarker8), new ParamSpec("customUserAgent", "string", z26, obj10, "Override outbound User-Agent (null/\"\" reverts to default). apiKey providers only.", i6, defaultConstructorMarker8), new ParamSpec("isEnabled", "bool", z26, obj10, "Enable / disable.", i6, defaultConstructorMarker8), new ParamSpec("imageEndpointMode", "string", z26, obj10, "auto | images_generations | chat_completions. Forcing non-auto clears the cached probe result (GH#68).", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry44 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr43 = {TuplesKt.to("instanceId", "pi_xyz"), TuplesKt.to("isEnabled", false)};
        boolean z27 = true;
        List listListOf52 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", z27, obj10, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec(PageDialog.CONFIRM, "bool", true, false, "Must be true.")});
        DebugMethodRegistry debugMethodRegistry45 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr44 = {TuplesKt.to("instanceId", "pi_xyz"), TuplesKt.to(PageDialog.CONFIRM, true)};
        List listListOf53 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", z27, obj10, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec("timeoutMs", "int", false, 10000, "Clamped to [1000, 30000].")});
        DebugMethodRegistry debugMethodRegistry46 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr45 = {TuplesKt.to("instanceId", "pi_xyz")};
        boolean z28 = false;
        List listListOf54 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", z27, obj10, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec("modelId", "string", z27, obj10, "API model id.", i6, defaultConstructorMarker8), new ParamSpec("displayName", "string", z20, obj5, "Defaults to a prettified modelId.", i3, defaultConstructorMarker4), new ParamSpec("contextWindow", "int", z28, obj10, "Tokens.", i6, defaultConstructorMarker8), new ParamSpec("maxOutputTokens", "int", z28, obj10, "Tokens.", i6, defaultConstructorMarker8), new ParamSpec("supportsReasoning", "bool", z28, obj10, "Tri-state — pass null to leave unknown.", i6, defaultConstructorMarker8), new ParamSpec("supportsImageInput", "bool", z28, obj10, "Modality flag.", i6, defaultConstructorMarker8), new ParamSpec("supportsAudioInput", "bool", z28, obj10, "Modality flag.", i6, defaultConstructorMarker8), new ParamSpec("supportsVideoInput", "bool", z28, obj10, "Modality flag.", i6, defaultConstructorMarker8), new ParamSpec("supportsPDFInput", "bool", z28, obj10, "Modality flag.", i6, defaultConstructorMarker8), new ParamSpec("supportsImageOutput", "bool", z20, obj5, "Modality flag.", i3, defaultConstructorMarker4)});
        DebugMethodRegistry debugMethodRegistry47 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr46 = {TuplesKt.to("instanceId", "pi_xyz"), TuplesKt.to("modelId", "deepseek-v4-pro")};
        boolean z29 = false;
        List listListOf55 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("entryId", "string", true, obj10, "Target entry UUID.", i6, defaultConstructorMarker8), new ParamSpec("displayName", "string", z29, obj10, "null clears the override.", i6, defaultConstructorMarker8), new ParamSpec("maxOutputTokens", "int", z20, obj5, "null clears the override.", i3, defaultConstructorMarker4), new ParamSpec("contextWindow", "int", z29, obj10, "null clears the override.", i6, defaultConstructorMarker8), new ParamSpec("isHidden", "bool", z29, obj10, "Toggle picker visibility.", i6, defaultConstructorMarker8), new ParamSpec("modelId", "string", z29, obj10, "Custom entries only.", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry48 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr47 = {TuplesKt.to("entryId", "entry_123"), TuplesKt.to("isHidden", true)};
        boolean z30 = true;
        List listListOf56 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("entryId", "string", z30, obj10, "Target entry UUID.", i6, defaultConstructorMarker8), new ParamSpec(PageDialog.CONFIRM, "bool", true, false, "Must be true.")});
        DebugMethodRegistry debugMethodRegistry49 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr48 = {TuplesKt.to("entryId", "entry_123"), TuplesKt.to(PageDialog.CONFIRM, true)};
        List listListOf57 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("instanceId", "string", z30, obj10, "Target instance UUID.", i6, defaultConstructorMarker8), new ParamSpec("forceRefresh", "bool", false, false, "Bypass the discovery cache, as the in-app Refresh button does. Currently affects the Codex OAuth path only.")});
        DebugMethodRegistry debugMethodRegistry50 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr49 = {TuplesKt.to("instanceId", "pi_xyz")};
        List listListOf58 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("entryId", "string", z30, obj10, "Target entry UUID.", i6, defaultConstructorMarker8), new ParamSpec("inLoop", "bool", z30, obj10, "true to add, false to remove.", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry51 = INSTANCE;
        Pair<String, ? extends Object>[] pairArr50 = {TuplesKt.to("entryId", "entry_123"), TuplesKt.to("inLoop", true)};
        boolean z31 = false;
        List listListOf59 = CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", z30, obj10, "Display name.", i6, defaultConstructorMarker8), new ParamSpec("memberEntryIds", "[string]", z31, obj10, "Initial member entries (order significant for fallback).", i6, defaultConstructorMarker8), new ParamSpec("strategy", "string", false, "fallback", "fallback / loadBalance"), new ParamSpec("fallbackStrategy", "string", false, "default", "default / always"), new ParamSpec("contextLimitTokens", "int", z31, obj10, "Context cap for sessions bound to the group; omit / null / 0 for no cap.", i6, defaultConstructorMarker8)});
        DebugMethodRegistry debugMethodRegistry52 = INSTANCE;
        JSONArray $this$BASE_METHODS_u24lambda_u246 = new JSONArray();
        $this$BASE_METHODS_u24lambda_u246.put("entry_a");
        Unit unit5 = Unit.INSTANCE;
        boolean z32 = false;
        boolean z33 = true;
        boolean z34 = false;
        boolean z35 = false;
        boolean z36 = true;
        int i8 = 8;
        DefaultConstructorMarker defaultConstructorMarker10 = null;
        Object obj11 = null;
        boolean z37 = true;
        BASE_METHODS = CollectionsKt.listOf((Object[]) new MethodSpec[]{new MethodSpec("rpc.discover", "Return the full list of supported methods with parameter schemas and examples.", CollectionsKt.emptyList(), "{platform, version, build, methodCount, methods:[{name, description, params, returns, example}]}", new JSONObject()), new MethodSpec("debug.appInfo", "Return app metadata, device info, and disk usage.", CollectionsKt.emptyList(), "{platform, sdkVersion, device, androidVersion, prootBooted, filesDir, logFiles, totalLogSize, diskUsage:{filesDir, sessions, global}}", new JSONObject()), new MethodSpec("debug.screenshot", "Capture a live screenshot of the foreground Activity as PNG.", listListOf7, "{base64, size, encoding: 'png'}", debugMethodRegistry7.ex(pairArr6)), new MethodSpec("debug.ls", "List directory contents inside the proot-mounted Linux filesystem.", listListOf8, "Array of {name, type, size, modified}; when recursive=true, directories include a 'children' array.", debugMethodRegistry8.ex(pairArr7)), new MethodSpec("debug.readFile", "Read a file from the proot rootfs with optional offset/limit slicing.", listListOf9, "{size, content, encoding, bytesRead, truncated?}", debugMethodRegistry9.ex(pairArr8)), new MethodSpec("debug.backup.export", "Run the real BackupExporter into filesDir/debug-backup (no destination upload). Credentials excluded unless includeCredentials=true.", listListOf10, "{path, bytes, backupId, members:[...]}", jSONObjectPut), new MethodSpec("debug.backup.restore", "Extract a .minisbak on the device and run the real BackupImporter (merge; nothing deleted).", listListOf11, "{backupId, sourcePlatform, integrityChecked, integrityFailed, warnings, categories:[{category, imported, updated, skipped, unreadable, failed}]}", jSONObjectPut2), new MethodSpec("debug.backup.upload", "Upload a package to ONE named destination with the real RcloneChunkedUpload. cancelAfterMs simulates Stop.", listListOf12, "{ok, elapsedMs, cancelRequested, error}", jSONObjectPut3), new MethodSpec("debug.backup.remotes.addWebdav", "Add a WebDAV destination, DISABLED so real backups never deliver to it.", listListOf13, "{added, enabled:false}", jSONObjectPut4), new MethodSpec("debug.backup.remotes.remove", "Remove a destination and its stored credential.", listListOf14, "{removed}", jSONObjectPut5), new MethodSpec("debug.limits.get", "[T-loadtest-limits] The concurrency caps admission uses now, with their defaults: agent loop sessions (global), sub agent jobs (per parent conversation, childJobsScope), shell process budget. DEV_TOOLS builds only.", CollectionsKt.emptyList(), "{sessions, sessionsDefault, childJobs, childJobsDefault, childJobsScope, queuedDelegationsPerParent, shellProcessBudget, shellProcessBudgetDefault}", new JSONObject()), new MethodSpec("debug.limits.set", "[T-loadtest-limits] Override a concurrency cap in memory for a load test (absent = unchanged, null or \"default\" = reset). A process restart resets all. DEV_TOOLS builds only.", listListOf15, "the caps in effect (as debug.limits.get)", debugMethodRegistry10.ex(pairArr9)), new MethodSpec("debug.loadtest.seedSession", "[T-loadtest-seed] Create a titled loadtest-* session (no title request to the title sub-model), optionally with synthetic text / shell-tool history. DEV_TOOLS builds only.", listListOf16, "{sessionId, title, rows}", debugMethodRegistry11.ex(pairArr10)), new MethodSpec("debug.loadtest.snapshot", "[T-loadtest-limits] One sample of the app process for a load test: Java / native heap, PSS, threads, availMem / threshold / lowMemory, onTrimMemory counts, slot and queue counters. DEV_TOOLS builds only.", CollectionsKt.emptyList(), "{tMs, javaHeapUsedKb, javaHeapMaxKb, nativeHeapAllocKb, totalPssKb, dalvikPssKb, nativePssKb, otherPssKb, threads, availMemKb, thresholdKb, lowMemory, trims, runningSessions, suspendedSessions, childJobsActive, limits}", new JSONObject()), new MethodSpec("debug.chat.usageHint", "[T-port-composer-hint-debug] Show the composer's context-usage line with chosen figures in the chat on screen (empty composer only), to test the context / quota carousel (two pages, 5 s x 3 rounds) without filling 70% of a context window. Each call is a new generation. DEV_TOOLS builds only.", listListOf17, "{ok, sessionId, generation, tier, highlights, quotaText, quotaTier, pages:[CONTEXT, QUOTA?], note}", debugMethodRegistry12.ex(pairArr11)), new MethodSpec("debug.subAgents.list", "List the sub agent roster (built-in + custom).", CollectionsKt.emptyList(), "{subAgents:[{id, name, description, instructions, modelGroupId, thinkingLevelOverride, isBuiltIn, sortOrder, updatedAt}]}", new JSONObject()), new MethodSpec("debug.subAgents.upsert", "Create or update a custom sub agent.", listListOf18, "{id, subAgents:[...]}", jSONObjectPut6), new MethodSpec("debug.subAgents.delete", "Delete a custom sub agent (the built-in cannot be deleted).", listListOf19, "{deleted, remaining}", jSONObjectPut7), new MethodSpec("debug.logs.list", "List AppLogger log files on disk.", CollectionsKt.emptyList(), "{totalSize, files:[{name, size, modified}]}", new JSONObject()), new MethodSpec("debug.logs.read", "Read a log file by filename (no path separators allowed).", listListOf20, "{name, size, content, bytesRead, truncated?}", debugMethodRegistry13.ex(pairArr12)), new MethodSpec("provider.quickTest", "Run Quick Test on a model entry (same code path as the UI Quick Test sheet). Tests applicable modalities (text, speechOut, transcription, imageGen) and returns per-kind status. Audio/image results report byte counts, not payloads. Android counterpart of iOS debug.providers.quickTest.", listListOf21, "{entryId, modelId, displayName, providerLabel, results:[{kind, status, elapsedMs, detail, bytes?}]}", debugMethodRegistry14.ex(pairArr13)), new MethodSpec("debug.crash.list", "List on-device crash reports (ACRA Java/Kotlin + native), newest first, each with a one-line summary of the exception and first app frame.", listListOf22, "{count, returned, crashes:[{name, size, modified, native, summary}]}", debugMethodRegistry15.ex(pairArr14)), new MethodSpec("debug.crash.read", "Read a crash report. Omit 'name' to get the NEWEST crash — the usual \"why did it just die?\" call. Returns the stack section only by default; pass stackOnly=false for the full file including the embedded logcat tail.", listListOf23, "{name, modified, native, fileSize, stackOnly, content, truncated?}", debugMethodRegistry16.ex(pairArr15)), new MethodSpec("debug.tap", "Dispatch a tap gesture at the given Activity-space coordinates.", listListOf24, "{ok, point:{x,y}}", debugMethodRegistry17.ex(pairArr16)), new MethodSpec("debug.scroll", "Simulate a scroll gesture from a point by deltaX/deltaY.", listListOf25, "{ok, start:{x,y}, delta:{x,y}}", debugMethodRegistry18.ex(pairArr17)), new MethodSpec("debug.inputText", "Type text into the currently focused field.", listListOf26, "{ok, length}", debugMethodRegistry19.ex(pairArr18)), new MethodSpec("debug.voice.injectFailedAudio", "DEBUG-only: queue a 16 kHz mono PCM16 WAV as a failed voice utterance, as the provider engine does when a transcription fails. The voice panel shows its Retry prompt; Retry runs the real ASR fail-over (stall offer / Switch Model / System fallback) on that audio.", listListOf27, "{ok, bytes, seconds}", debugMethodRegistry20.ex(pairArr19)), new MethodSpec("debug.setClipboard", "Put text on the system clipboard from inside the app process, so `input keyevent PASTE` can trigger a REAL single-shot paste. debug.inputText types per character and therefore cannot exercise paste-detection logic.", listListOf28, "{ok, length, clipboardLength}", debugMethodRegistry21.ex(pairArr20)), new MethodSpec("debug.llmRequests", "Return captured LLM provider requests/responses for debugging.", listListOf29, "{count, requests:[...]}; {count, text} when formatted=true; {timestamp, length, requestBody} when fullLast=true", debugMethodRegistry22.ex(pairArr21)), new MethodSpec("debug.llmRequests.clear", "Clear the captured LLM request log.", CollectionsKt.emptyList(), "{cleared: true}", new JSONObject()), new MethodSpec("debug.agentTrace", "Get agent request traces (alias of debug.llmRequests, iOS-compatible shape).", listListOf30, "{traces:[...]} or a single trace object when last=true", debugMethodRegistry23.ex(pairArr22)), new MethodSpec("debug.fetch", "Diagnostic HTTP probe: runs DNS, HttpURLConnection, OkHttp, and proxy-selector checks against a URL.", listListOf31, "{dns?, dns_error?, httpurlconn_status?, httpurlconn_error?, okhttp_status?, okhttp_error?, proxies?, proxy_error?}", debugMethodRegistry24.ex(pairArr23)), new MethodSpec("debug.logs.setEnabled", "Enable or disable AppLogger file capture at runtime.", listListOf32, "{enabled}", debugMethodRegistry25.ex(pairArr24)), new MethodSpec("debug.viewTree", "Return the foreground Activity's View hierarchy with embedded Compose semantics nodes (shallow). Addresses are good only until the next viewTree/search call.", listListOf33, "Array of root nodes; each node has {address, type, bounds, text?, description?, children?, compose?}.", debugMethodRegistry26.ex(pairArr25)), new MethodSpec("debug.search", "Search the View + Compose semantics tree for nodes matching a keyword (case-insensitive substring).", listListOf34, "Array of matching nodes (shallow describe shape).", debugMethodRegistry27.ex(pairArr26)), new MethodSpec("debug.inspect", "Return full properties of the node at the given address from a prior viewTree/search call.", listListOf35, "Node object with extra detail (alpha, class, idName, actions…), or {error} if not found.", debugMethodRegistry28.ex(pairArr27)), new MethodSpec("debug.highlight", "Flash a colored overlay on a specific node for visual verification.", listListOf36, "{ok: bool}", debugMethodRegistry29.ex(pairArr28)), new MethodSpec("debug.cloudSync", "Return cloud sync status. Android does not implement iCloud sync — this method is a stub returning {enabled: false, status: 'unsupported'} for iOS API compatibility.", CollectionsKt.emptyList(), "{enabled, status, devices, deviceCount}", new JSONObject()), new MethodSpec("debug.writeFile", "Write a file into the app's filesDir-rooted Linux-path namespace (resolved through PRoot bind mounts). Intended for staging test fixtures before debug.shellExecute.", listListOf37, "{ok, path, hostPath, size}", debugMethodRegistry30.ex(pairArr29)), new MethodSpec("debug.screenshot.capture", "Capture a screenshot into the in-memory ring buffer with an optional label.", listListOf38, "{id, label, timestamp, size}", debugMethodRegistry31.ex(pairArr30)), new MethodSpec("debug.screenshot.list", "List entries in the screenshot ring buffer (newest last).", CollectionsKt.emptyList(), "{count, entries:[{id, label, timestamp, size}]}", new JSONObject()), new MethodSpec("debug.screenshot.get", "Return a single screenshot from the ring buffer as base64 PNG.", listListOf39, "{id, label, timestamp, base64, size, encoding: 'png'}", debugMethodRegistry32.ex(pairArr31)), new MethodSpec("debug.screenshot.clear", "Clear the screenshot ring buffer.", CollectionsKt.emptyList(), "{cleared: int}", new JSONObject()), new MethodSpec("debug.browser.listTabs", "List all open browser tabs in the application-scoped pool.", CollectionsKt.emptyList(), "{tabs:[{id, url, title, selected, inUse}]}", new JSONObject()), new MethodSpec("debug.browser.pageInfo", "Get URL/title/loading-state/viewport for a tab.", CollectionsKt.listOf(new ParamSpec("tabId", "int", z18, obj8, "Target tab id; defaults to selected tab.", i6, defaultConstructorMarker8)), "{tabId, url, title, isLoading, canGoBack, canGoForward, viewport, text}", new JSONObject()), new MethodSpec("debug.browser.cookies", "DEV_TOOLS only. WebView cookie store, names only (never values): get a site's cookie names, set one raw Set-Cookie value, or clear a site exactly as the browser settings delete icon does.", listListOf40, "get {domain, names, hasCookies} · set {ok} · clear {domain, cleared, found, remaining}", debugMethodRegistry33.ex(pairArr32)), new MethodSpec("debug.browser.executeJS", "Run arbitrary JavaScript in a tab's WebView and return the evaluated result.", listListOf41, "{result}", debugMethodRegistry34.ex(pairArr33)), new MethodSpec("debug.browser.getReadable", "Run the Readability-style content extraction on a tab.", CollectionsKt.listOf(new ParamSpec("tabId", "int", z21, obj8, "Target tab id; defaults to selected tab.", i6, defaultConstructorMarker8)), "{tabId, text, length}", new JSONObject()), new MethodSpec("debug.browser.getText", "Extract text content from the page, optionally scoped to a CSS selector.", listListOf42, "{tabId, text, length}", debugMethodRegistry35.ex(pairArr34)), new MethodSpec("debug.browser.screenshot", "Capture a JPEG screenshot of a tab's WebView.", CollectionsKt.listOf(new ParamSpec("tabId", "int", z21, obj8, "Target tab id; defaults to selected tab.", i6, defaultConstructorMarker8)), "{base64, size, encoding: 'jpeg', tabId}", new JSONObject()), new MethodSpec("provider.types", "Return the schema of every supported provider type, including built-in model ids and OAuth flows.", CollectionsKt.emptyList(), "{types:[{id, displayName, supportedCredentials, oauthFlow, defaultBaseURL, customBaseURLSupported, appendV1SuffixConfigurable, builtInModelIds}]}", new JSONObject()), new MethodSpec("provider.instances.list", "List all configured provider instances (write-only credential material excluded).", CollectionsKt.listOf(new ParamSpec("includeDisabled", "bool", false, true, "If false, omit instances where isEnabled=false.")), "{count, instances:[{id, label, providerType, credentialType, isEnabled, customBaseURL, appendV1Suffix, useResponsesAPI, createdAt, hasCredential, modelEntryCount}]}", new JSONObject()), new MethodSpec("provider.models.list", "List model entries for a specific provider instance.", listListOf43, "{instanceId, instanceLabel, count, entries:[...]}", debugMethodRegistry36.ex(pairArr35)), new MethodSpec("provider.export", "Export a provider instance (config + models + stored API key) as a portable JSON envelope. Mirrors the in-app Share/Export button. The API key is base64-wrapped to survive JSON string escaping; this is NOT a security boundary — callers of the 5321 RPC are trusted.", listListOf44, "{version, exportedAt, platform, instanceId, instanceLabel, config:{providerType, label, credentialType, apiKey?, customBaseURL?, models:[...]}}", debugMethodRegistry37.ex(pairArr36)), new MethodSpec("provider.import", "Import a provider instance from a JSON document produced by `provider.export` or the in-app Share button. Accepts either the wrapped envelope or the raw legacy config JSON for cross-platform compatibility. Always assigns a new instance UUID; duplicate labels are auto-suffixed.", listListOf45, "{instanceId, instanceLabel, modelEntryCount, success}", debugMethodRegistry38.ex(pairArr37)), new MethodSpec("provider.groups.list", "List all configured model groups.", CollectionsKt.listOf(new ParamSpec("includeMembers", "bool", false, true, "Include resolved member summaries in each group.")), "{defaultGroupId, count, groups:[{id, name, strategy, fallbackStrategy, isDefault, inAgentLoop, memberEntryIds, members?}]}", new JSONObject()), new MethodSpec("chat.sessions.list", "List recent chat sessions sorted by updated_at desc.", listListOf46, "{count, sessions:[...]}", debugMethodRegistry39.ex(pairArr38)), new MethodSpec("chat.sessions.get", "Fetch a single session's metadata.", listListOf47, "{id, title, modelId, modelName, source, isRunning (processing: own loop, sub agents or own scheduled task due), isStreaming, memoryEnabled, category, messageCount, createdAt, updatedAt}", debugMethodRegistry40.ex(pairArr39)), new MethodSpec("chat.sessions.usage", "Aggregate token usage for a session, optionally broken down per assistant turn.", listListOf48, "{sessionId, totals:{...}, turns?}", debugMethodRegistry41.ex(pairArr40)), new MethodSpec("chat.messages.list", "List messages in a session in chronological order, with optional filtering.", listListOf49, "{sessionId, totalCount, count, messages:[...]}", debugMethodRegistry42.ex(pairArr41)), new MethodSpec("chat.models.list", "Return the candidate models and groups visible to the chat picker.", CollectionsKt.listOf((Object[]) paramSpecArr), "{defaultGroupId, groupCount, entryCount, groups:[...], entries:[...]}", new JSONObject()), new MethodSpec("provider.instances.create", "Create a new provider instance. apiKey/oauthToken are write-only.", listListOf50, "{instance:{...}}", debugMethodRegistry43.ex(pairArr42)), new MethodSpec("provider.instances.update", "Patch fields on an existing instance. Omitted fields are untouched. Pass apiKey=\"\" to clear.", listListOf51, "{instance:{...}}", debugMethodRegistry44.ex(pairArr43)), new MethodSpec("provider.instances.delete", "Remove a provider instance, all its model entries, and its stored credential.", listListOf52, "{instanceId, deletedModelEntries, deleted}", debugMethodRegistry45.ex(pairArr44)), new MethodSpec("provider.instances.test", "Probe an instance with the stored credential to verify reachability.", listListOf53, "{ok, httpStatus, latencyMs, reachableModelCount?, error?}", debugMethodRegistry46.ex(pairArr45)), new MethodSpec("provider.models.add", "Add a custom model entry to an instance.", listListOf54, "Entry shape (same as provider.models.list[].entries[i]).", debugMethodRegistry47.ex(pairArr46)), new MethodSpec("provider.models.update", "Patch a model entry. Omitted fields are untouched; pass null to clear an override; modelId only mutable on custom entries.", listListOf55, "Updated entry.", debugMethodRegistry48.ex(pairArr47)), new MethodSpec("provider.models.delete", "Remove a custom model entry. Built-in entries can't be deleted — hide them via update isHidden=true.", listListOf56, "{entryId, deleted}", debugMethodRegistry49.ex(pairArr48)), new MethodSpec("provider.models.refresh", "Re-query the provider's model list for an instance and update the entry list.", listListOf57, "{instanceId, added, disappeared, total, durationMs}", debugMethodRegistry50.ex(pairArr49)), new MethodSpec("provider.models.setAgentLoop", "Toggle whether a model entry is exposed to the in-shell minis-model-use agent.", listListOf58, "{entryId, inLoop}", debugMethodRegistry51.ex(pairArr50)), new MethodSpec("provider.groups.create", "Create a new model group.", listListOf59, "{group:{...}}", debugMethodRegistry52.ex(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, "Coding"), TuplesKt.to("memberEntryIds", $this$BASE_METHODS_u24lambda_u246))), new MethodSpec("provider.groups.update", "Patch fields on an existing group.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("groupId", "string", true, obj10, "Target group UUID.", i6, defaultConstructorMarker8), new ParamSpec(HintConstants.AUTOFILL_HINT_NAME, "string", z32, obj10, "Must be non-empty if supplied.", i6, defaultConstructorMarker8), new ParamSpec("memberEntryIds", "[string]", z20, obj5, "Replace members entirely; order preserved.", i3, defaultConstructorMarker4), new ParamSpec("strategy", "string", z32, obj10, "fallback / loadBalance", i6, defaultConstructorMarker8), new ParamSpec("fallbackStrategy", "string", z32, obj10, "default / always", i6, defaultConstructorMarker8), new ParamSpec("contextLimitTokens", "int", z32, obj10, "Set the group's context cap; null / 0 removes it. Omitted = unchanged.", i6, defaultConstructorMarker8)}), "{group:{...}}", INSTANCE.ex(TuplesKt.to("groupId", "grp_xyz"))), new MethodSpec("provider.groups.delete", "Remove a group. Sessions bound to it fall back to the default group.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("groupId", "string", z33, obj10, "Target group UUID.", i6, defaultConstructorMarker8), new ParamSpec(PageDialog.CONFIRM, "bool", true, false, "Must be true.")}), "{groupId, deleted, wasDefault}", INSTANCE.ex(TuplesKt.to("groupId", "grp_xyz"), TuplesKt.to(PageDialog.CONFIRM, true))), new MethodSpec("provider.groups.setDefault", "Set or clear the global default model group.", CollectionsKt.listOf(new ParamSpec("groupId", "string", z33, obj10, "Target group UUID, or null to clear.", i6, defaultConstructorMarker8)), "{defaultGroupId}", INSTANCE.ex(TuplesKt.to("groupId", "grp_xyz"))), new MethodSpec("provider.groups.setAgentLoop", "Toggle whether a model group is exposed to the in-shell minis-model-use agent.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("groupId", "string", z33, obj10, "Target group UUID.", i6, defaultConstructorMarker8), new ParamSpec("inLoop", "bool", z33, obj10, "true to add, false to remove.", i6, defaultConstructorMarker8)}), "{groupId, inLoop}", INSTANCE.ex(TuplesKt.to("groupId", "grp_xyz"), TuplesKt.to("inLoop", true))), new MethodSpec("chat.prompt", "Send a prompt to a new or existing chat session. wait=true blocks until completion.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec(PageDialog.PROMPT, "string", z33, obj10, "User message text.", i6, defaultConstructorMarker8), new ParamSpec("sessionId", "string", z34, obj10, "Existing session id; omit to create a new one (source=debug).", i6, defaultConstructorMarker8), new ParamSpec("attachments", "[object]", z20, obj5, "Array of {name, data, mime?}; data is base64.", i3, defaultConstructorMarker4), new ParamSpec("modelEntryId", "string", z34, obj10, "Pin to a specific model entry (mutually exclusive with modelGroupId).", i6, defaultConstructorMarker8), new ParamSpec("modelGroupId", "string", z34, obj10, "Pin to a model group.", i6, defaultConstructorMarker8), new ParamSpec("thinkingLevel", "string", z34, obj10, "off / low / medium / high / xhigh / max / ultra — applies before send; leaves the VM setting alone when omitted.", i6, defaultConstructorMarker8), new ParamSpec("wait", "bool", false, false, "Block until completion."), new ParamSpec("waitTimeout", "int", false, 600, "Seconds; clamped to [1, 1800].")}), "{sessionId, isNewSession, modelName, status, prompt, responseText, userMessageId, timedOut?}", INSTANCE.ex(TuplesKt.to(PageDialog.PROMPT, "Hello"), TuplesKt.to("wait", true))), new MethodSpec("chat.retry", "Retry from a specific user message in a session.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", true, obj10, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("messageId", "string", z35, obj10, "User message id; omit to retry from the most recent user message.", i6, defaultConstructorMarker8), new ParamSpec("modelEntryId", "string", z20, obj5, "Pin retry to a specific entry.", i3, defaultConstructorMarker4), new ParamSpec("modelGroupId", "string", z35, obj10, "Pin retry to a group.", i6, defaultConstructorMarker8), new ParamSpec("wait", "bool", false, false, "Block until completion."), new ParamSpec("waitTimeout", "int", false, 600, "Seconds; clamped to [1, 1800].")}), "{sessionId, status, retriedMessageId, deletedMessageCount, modelName, responseText, timedOut?}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("wait", true))), new MethodSpec("chat.rerunFromToolBlock", "Block-boundary re-run: cut at a specific tool_use block (keep earlier blocks in its turn, drop it + everything after) and regenerate. In-app this is the tool-bubble long-press 'Re-run From Here'.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z36, obj10, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("assistantMessageId", "string", z36, obj10, "UI assistant bubble id owning the tool block.", i6, defaultConstructorMarker8), new ParamSpec("blockId", "string", true, obj5, "Tool block id (equals its tool_use id).", i3, defaultConstructorMarker4), new ParamSpec("wait", "bool", false, false, "Block until completion."), new ParamSpec("waitTimeout", "int", false, 600, "Seconds; clamped to [1, 1800].")}), "{sessionId, status, deletedMessageCount, responseText, timedOut?}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("assistantMessageId", "assistant_…"), TuplesKt.to("blockId", "call_…"), TuplesKt.to("wait", true))), new MethodSpec("chat.session.status", "Poll a session's live status (after async chat.prompt / chat.retry).", CollectionsKt.listOf(new ParamSpec("sessionId", "string", z36, obj10, "Target session id.", i6, defaultConstructorMarker8)), "{sessionId, title, modelName, isRunning (processing), isStreaming, messageCount, lastMessageRole, updatedAt}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"))), new MethodSpec("chat.session.cancel", "Cancel an in-progress agent run. No-op if the session isn't running.", CollectionsKt.listOf(new ParamSpec("sessionId", "string", z36, obj10, "Target session id.", i6, defaultConstructorMarker8)), "{sessionId, wasRunning, cancelled}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"))), new MethodSpec("chat.session.selectModel", "Switch the live session's bound model mid-session (same as tapping a model in the in-app picker: ChatViewModel.selectEntry). Unlike chat.prompt's modelEntryId (which only rewrites the DB binding and is ignored by the loaded VM), this re-resolves the live model/provider. The thinking level is preserved across the switch; the response echoes it back.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z36, obj10, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("modelEntryId", "string", z36, obj10, "Model entry id to bind (from chat.models.list).", i6, defaultConstructorMarker8)}), "{sessionId, modelEntryId, modelName, thinkingLevel}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("modelEntryId", "…/gpt-5.6-sol"))), new MethodSpec("chat.compact.markers.list", "List all compact markers on a session, oldest → newest. Includes v2 fields (anchorMessageId, version, summaryLength, summaryPreview).", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z36, obj10, "Target session id.", i6, defaultConstructorMarker8), new ParamSpec("includeFullSummary", "bool", false, false, "Include the full summary string in each marker (default: 120-char preview only).")}), "{sessionId, count, markers:[{id, version, anchorMessageId, firstKeptMessageId, summaryLength, summaryPreview, compactedCount, createdAt}]}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"))), new MethodSpec("chat.compact.before", "Trigger compaction on a session. includesBoundary=true → compactAll semantics (the in-app /compact slash command, anchor = last active message). includesBoundary=false → 'compact up through messageId' (long-press equivalent, anchor = caller-supplied DB message id). In v2 both modes write the same shape of marker — includesBoundary is preserved for ABI compat with iOS.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", true, obj11, "Target session id.", i8, defaultConstructorMarker10), new ParamSpec("messageId", "string", false, obj11, "DB message id to use as the anchor. Required when includesBoundary=false.", i8, defaultConstructorMarker10), new ParamSpec("includesBoundary", "bool", false, false, "true → compactAll mode (auto-anchor on last active message)."), new ParamSpec("waitTimeout", "int", false, 120, "Seconds to wait for compaction LLM call. Clamped [1,1800].")}), "{sessionId, messageId, includesBoundary, beforeMarkerCount, afterMarkerCount, wrote, status, timedOut?, error?, latestMarker:{id, version, anchorMessageId, summaryLength, compactedCount, createdAt}}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to("includesBoundary", true))), new MethodSpec("chat.compact.revert", "Revert the most recent compact on a session. Drops the latest marker; cachedLatestMarker falls back to the previous one (or null), then the UI rebuilds.", CollectionsKt.listOf(new ParamSpec("sessionId", "string", z37, obj11, "Target session id.", i8, defaultConstructorMarker10)), "{sessionId, beforeMarkerCount, afterMarkerCount, removedMarkerId, newLatestMarkerId}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"))), new MethodSpec("scheduled.runAgentChild", "[T-agent-port-round3] Create a scheduled task with target mode CHILD_OF (agent task in a chat) and fire it now — the callback CARD path (no delegate block). Debug/e2e only.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z37, obj11, "Parent chat the agent child belongs to.", i8, defaultConstructorMarker10), new ParamSpec(PageDialog.PROMPT, "string", z37, obj11, "The agent's task.", i8, defaultConstructorMarker10), new ParamSpec("label", "string", false, obj10, "Task label (becomes the agent title).", i6, defaultConstructorMarker8)}), "{taskId, childSessionId}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to(PageDialog.PROMPT, "echo hi"))), new MethodSpec("chat.session.delete", "Permanently delete a session and its messages. Cancels any in-flight run first.", CollectionsKt.listOf((Object[]) new ParamSpec[]{new ParamSpec("sessionId", "string", z37, obj11, "Target session id.", i8, defaultConstructorMarker10), new ParamSpec(PageDialog.CONFIRM, "bool", true, false, "Must be true.")}), "{sessionId, deleted}", INSTANCE.ex(TuplesKt.to("sessionId", "6D0F…"), TuplesKt.to(PageDialog.CONFIRM, true)))});
        $stable = 8;
    }

    public final List<MethodSpec> getMethods() {
        return (List) methods.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List methods_delegate$lambda$1() {
        List $this$methods_delegate_u24lambda_u241_u24lambda_u240 = CollectionsKt.createListBuilder();
        $this$methods_delegate_u24lambda_u241_u24lambda_u240.addAll(BASE_METHODS);
        $this$methods_delegate_u24lambda_u241_u24lambda_u240.addAll(NetDebugMethods.INSTANCE.getSpecs());
        $this$methods_delegate_u24lambda_u241_u24lambda_u240.addAll(DEBUG_ONLY_METHODS);
        return CollectionsKt.build($this$methods_delegate_u24lambda_u241_u24lambda_u240);
    }

    private final JSONObject encode(MethodSpec method) throws JSONException {
        JSONArray params = new JSONArray();
        for (ParamSpec p : method.getParams()) {
            JSONObject $this$encode_u24lambda_u247 = new JSONObject();
            $this$encode_u24lambda_u247.put(HintConstants.AUTOFILL_HINT_NAME, p.getName());
            $this$encode_u24lambda_u247.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, p.getType());
            $this$encode_u24lambda_u247.put("required", p.getRequired());
            $this$encode_u24lambda_u247.put("description", p.getDescription());
            if (p.getDefault() != null) {
                $this$encode_u24lambda_u247.put("default", p.getDefault());
            }
            params.put($this$encode_u24lambda_u247);
        }
        JSONObject $this$encode_u24lambda_u248 = new JSONObject();
        $this$encode_u24lambda_u248.put(HintConstants.AUTOFILL_HINT_NAME, method.getName());
        $this$encode_u24lambda_u248.put("description", method.getDescription());
        $this$encode_u24lambda_u248.put("params", params);
        $this$encode_u24lambda_u248.put("returns", method.getReturns());
        $this$encode_u24lambda_u248.put("example", method.getExample());
        return $this$encode_u24lambda_u248;
    }

    public final JSONObject discover() throws JSONException {
        JSONArray arr = new JSONArray();
        for (MethodSpec m : getMethods()) {
            arr.put(encode(m));
        }
        JSONObject $this$discover_u24lambda_u249 = new JSONObject();
        $this$discover_u24lambda_u249.put("platform", SystemPickers.SYSTEM_PACKAGE);
        $this$discover_u24lambda_u249.put("version", BuildConfig.VERSION_NAME);
        $this$discover_u24lambda_u249.put("build", 11);
        $this$discover_u24lambda_u249.put("device", Build.MANUFACTURER + StringUtils.SPACE + Build.MODEL);
        $this$discover_u24lambda_u249.put("methodCount", INSTANCE.getMethods().size());
        $this$discover_u24lambda_u249.put("methods", arr);
        return $this$discover_u24lambda_u249;
    }

    public final List<String> getMethodNames() {
        Iterable $this$map$iv = getMethods();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MethodSpec it = (MethodSpec) item$iv$iv;
            destination$iv$iv.add(it.getName());
        }
        return (List) destination$iv$iv;
    }
}
