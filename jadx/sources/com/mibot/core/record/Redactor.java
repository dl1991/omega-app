package com.mibot.core.record;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.Verb;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.TailscaleLoginFlow;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Redactor.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u0015J\u001e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0002J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J6\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010)J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J\u0015\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0005H\u0000¢\u0006\u0002\b1J\u0018\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0011H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H\u0002J\u0018\u0010@\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/mibot/core/record/Redactor;", "", "<init>", "()V", "MASK", "", "SK_KEY", "Lkotlin/text/Regex;", "BEARER", "GOOGLE_KEY", "GOOGLE_AUTH_KEY", "GITHUB_TOKEN", "args", "verb", "Lcom/mibot/core/tool/Verb;", "argsJson", "secretField", "", "phoneRun", "script", "result", "Lkotlinx/serialization/json/JsonObject;", "content", "maskFields", "fields", "", "STRING_LITERAL", "TEMPLATE_HOLE", "MEMORY_ARGS", "CODE_WORD", "CODE_DIGITS", "CODE_WINDOW", "", "evidence", "s", "text", Routes.NETWORK, "Lcom/mibot/core/record/Redactor$Network;", ImagesContract.URL, ChatSearchUnits.BODY, "headers", "", "pageData", "SECRET_WORDS", "SECRET_COMPOUNDS", "CASE_BOUNDARY", "WORD_SPLIT", "secretName", HintConstants.AUTOFILL_HINT_NAME, "secretName$core", "OAUTH_MARKERS", "OAUTH_RESULTS", "maskParams", "q", "bareKey", "maskUrl", "u", "JSON_PAIR", "FORM", "maskBody", "b", "JWT", "LONG_WITH_SLASH", "LONG", "values", "slash", TailscaleLoginFlow.TAG, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Redactor {
    private static final int CODE_WINDOW = 24;
    public static final String MASK = "***";
    public static final Redactor INSTANCE = new Redactor();
    private static final Regex SK_KEY = new Regex("\\bsk-[A-Za-z0-9_\\-]{16,}");
    private static final Regex BEARER = new Regex("\\bBearer\\s+[A-Za-z0-9._~+/=\\-]{8,}");
    private static final Regex GOOGLE_KEY = new Regex("\\bAIza[0-9A-Za-z_\\-]{30,}");
    private static final Regex GOOGLE_AUTH_KEY = new Regex("\\bAQ\\.[0-9A-Za-z_\\-]{20,}");
    private static final Regex GITHUB_TOKEN = new Regex("\\bgh[pousr]_[A-Za-z0-9]{20,}");
    private static final Regex STRING_LITERAL = new Regex("'(?:\\\\.|[^'\\\\])*'|\"(?:\\\\.|[^\"\\\\])*\"|`(?:\\\\.|[^`\\\\])*`");
    private static final Regex TEMPLATE_HOLE = new Regex("\\$\\{[^}]*\\}");
    private static final Set<String> MEMORY_ARGS = SetsKt.setOf((Object[]) new String[]{"content", "quote", "keywords"});
    private static final Regex CODE_WORD = new Regex("验证|校验码|动态码|动态密码|确认码|安全码|短信|口令|(?i:\\b(?:code|otp|passcode|pin|2fa)\\b)");
    private static final Regex CODE_DIGITS = new Regex("(?<![\\d.¥$€£])(?<!\\d,)(?<![¥$€£] )\\d(?:[ \\-]?\\d){3,7}(?!\\d)(?!\\.\\d)(?!,\\d{3}(?!\\d))(?!\\s*(?:年|元|块|角|分钟|小时|秒|天|月|日|号|次|个|人|件|条|米|公里|千米|克|公斤|千克|斤|吨|度|℃|°|%|‰|[¥$€£]|(?i:km|kg|mb|gb|kb|ms|cm|mm|mah|rmb|usd|cny)\\b))");
    private static final Set<String> SECRET_WORDS = SetsKt.setOf((Object[]) new String[]{HelperHandoff.KEY_TOKEN, "tokens", "secret", HintConstants.AUTOFILL_HINT_PASSWORD, "passwd", "pwd", "passcode", "session", "sessionid", "sessid", "sid", "auth", "authorization", "csrf", "xsrf", "signature", "sig", "otp", "cookie", "credential", "credentials", "apikey", "jwt", "bearer", "pin", "privatekey"});
    private static final Set<String> SECRET_COMPOUNDS = SetsKt.setOf((Object[]) new String[]{"apikey", "accesskey", "secretkey", "privatekey", "clientsecret", "sessionkey", "authkey"});
    private static final Regex CASE_BOUNDARY = new Regex("(?<=[a-z0-9])(?=[A-Z])");
    private static final Regex WORD_SPLIT = new Regex("[^A-Za-z0-9]+");
    private static final Set<String> OAUTH_MARKERS = SetsKt.setOf((Object[]) new String[]{"state", "redirect_uri", "client_id", "code_verifier"});
    private static final Set<String> OAUTH_RESULTS = SetsKt.setOf((Object[]) new String[]{"code", "state"});
    private static final Regex JSON_PAIR = new Regex("\"((?:[^\"\\\\]|\\\\.){1,100})\"(\\s*:\\s*)(\"(?:[^\"\\\\]|\\\\.)*\"|-?\\d[\\d.eE+\\-]*|true|false|null)");
    private static final Regex FORM = new Regex("^[^\\s{}\\[\\]\"<>]+=[^\\s]*$");
    private static final Regex JWT = new Regex("\\beyJ[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}");
    private static final Regex LONG_WITH_SLASH = new Regex("[A-Za-z0-9_\\-+/=]{32,}");
    private static final Regex LONG = new Regex("[A-Za-z0-9_\\-+=]{32,}");

    /* JADX INFO: compiled from: Redactor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verb.values().length];
            try {
                iArr[Verb.MemorySearch.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Verb.HandToUser.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Verb.PhoneCommand.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Redactor() {
    }

    public final String args(Verb verb, String argsJson, boolean secretField) {
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        if (verb == Verb.MemorySave || verb == Verb.MemoryEdit) {
            return maskFields(argsJson, MEMORY_ARGS);
        }
        if (verb == Verb.Script) {
            return script(argsJson);
        }
        if (verb == Verb.PhoneCommand) {
            return maskFields(argsJson, SetsKt.setOf(DshToolRegistry.COMMAND_TOOL));
        }
        if (verb == Verb.PhoneRun) {
            return phoneRun(argsJson);
        }
        if (verb != Verb.TypeText || !secretField) {
            return text(argsJson);
        }
        JsonObject o = null;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            if (toJsonElement instanceof JsonObject) {
                o = (JsonObject) toJsonElement;
            }
        } catch (SerializationException e) {
        }
        if (o == null) {
            return "***";
        }
        JsonObject masked = o.containsKey((Object) "text") ? new JsonObject(MapsKt.plus(o, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***")))) : o;
        return text(masked.toString());
    }

    private final String phoneRun(String argsJson) {
        JsonObject o;
        JsonArray commands;
        JsonObject jsonObject;
        try {
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
                o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (SerializationException e) {
                o = null;
            }
        } catch (SerializationException e2) {
        }
        if (o == null) {
            return "***";
        }
        Object obj = o.get((Object) RootControl.KEY_COMMANDS);
        JsonArray commands2 = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (commands2 == null) {
            return text(argsJson);
        }
        JsonArray $this$map$iv = commands2;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement command = (JsonElement) item$iv$iv;
            JsonObject item = command instanceof JsonObject ? (JsonObject) command : null;
            if (item == null) {
                commands = commands2;
                $this$map$iv = $this$map$iv;
            } else {
                if (!item.containsKey((Object) "text")) {
                    commands = commands2;
                } else {
                    commands = commands2;
                    if (Intrinsics.areEqual(item.get((Object) "op"), JsonElementKt.JsonPrimitive(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY))) {
                        $this$map$iv = $this$map$iv;
                        jsonObject = new JsonObject(MapsKt.plus(item, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***"))));
                    }
                    command = jsonObject;
                }
                jsonObject = item;
                command = jsonObject;
            }
            destination$iv$iv.add(command);
            $this$map$iv = $this$map$iv;
            commands2 = commands;
        }
        JsonArray hidden = new JsonArray((List) destination$iv$iv);
        return text(new JsonObject(MapsKt.plus(o, TuplesKt.to(RootControl.KEY_COMMANDS, hidden))).toString());
    }

    private final String script(String argsJson) {
        JsonObject o;
        String code;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (SerializationException e) {
            o = null;
        }
        if (o == null) {
            return "***";
        }
        Object obj = o.get((Object) "code");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive it = jsonPrimitive;
            JsonPrimitive jsonPrimitive2 = it.getIsString() ? jsonPrimitive : null;
            if (jsonPrimitive2 != null && (code = jsonPrimitive2.getContent()) != null) {
                String masked = STRING_LITERAL.replace(code, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Redactor.script$lambda$4((MatchResult) obj2);
                    }
                });
                return text(new JsonObject(MapsKt.plus(o, TuplesKt.to("code", JsonElementKt.JsonPrimitive(masked)))).toString());
            }
        }
        return text(argsJson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        char q = StringsKt.first(m.getValue());
        String body = m.getValue().substring(1, m.getValue().length() - 1);
        Intrinsics.checkNotNullExpressionValue(body, "substring(...)");
        if (body.length() == 0) {
            return m.getValue();
        }
        if (q == '`') {
            return "`" + SequencesKt.joinToString$default(Regex.findAll$default(TEMPLATE_HOLE, body, 0, 2, null), "", null, null, 0, null, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Redactor.script$lambda$4$lambda$3((MatchResult) obj);
                }
            }, 30, null) + "***`";
        }
        return q + "***" + q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4$lambda$3(MatchResult h) {
        Intrinsics.checkNotNullParameter(h, "h");
        return "***" + STRING_LITERAL.replace(h.getValue(), new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.script$lambda$4$lambda$3$lambda$2((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4$lambda$3$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "'***'";
    }

    public final JsonObject result(Verb verb, JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        switch (verb == null ? -1 : WhenMappings.$EnumSwitchMapping$0[verb.ordinal()]) {
            case 1:
                Object obj = content.get("memories");
                JsonArray arr = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (arr != null) {
                    int i = 0;
                    JsonObject jsonObject = content;
                    JsonArray $this$map$iv = arr;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        JsonElement m = (JsonElement) item$iv$iv;
                        JsonElement jsonElementJsonPrimitive = m instanceof JsonObject ? (JsonObject) m : null;
                        if (jsonElementJsonPrimitive != null) {
                            if (((Map) jsonElementJsonPrimitive).containsKey("content")) {
                                jsonElementJsonPrimitive = new JsonObject(MapsKt.plus((Map) jsonElementJsonPrimitive, TuplesKt.to("content", JsonElementKt.JsonPrimitive("***"))));
                            }
                            if (jsonElementJsonPrimitive != null) {
                            }
                            destination$iv$iv.add(jsonElementJsonPrimitive);
                            arr = arr;
                            i = i;
                        } else {
                            arr = arr;
                            i = i;
                        }
                        jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive("***");
                        destination$iv$iv.add(jsonElementJsonPrimitive);
                        arr = arr;
                        i = i;
                    }
                    return new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("memories", new JsonArray((List) destination$iv$iv))));
                }
                return content;
            case 2:
                return content.containsKey((Object) "userNote") ? new JsonObject(MapsKt.plus(content, TuplesKt.to("userNote", JsonElementKt.JsonPrimitive("***")))) : content;
            case 3:
                return content.containsKey((Object) "output") ? new JsonObject(MapsKt.plus(content, TuplesKt.to("output", JsonElementKt.JsonPrimitive("***")))) : content;
            default:
                return content;
        }
    }

    private final String maskFields(String argsJson, Set<String> fields) {
        JsonObject o = null;
        try {
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
                if (toJsonElement instanceof JsonObject) {
                    o = (JsonObject) toJsonElement;
                }
            } catch (SerializationException e) {
            }
        } catch (SerializationException e2) {
        }
        if (o == null) {
            return "***";
        }
        JsonObject $this$mapValues$iv = o;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String k = (String) entry.getKey();
            JsonElement v = (JsonElement) entry.getValue();
            JsonObject o2 = o;
            if (fields.contains(k)) {
                v = JsonElementKt.JsonPrimitive("***");
            }
            destination$iv$iv.put(key, v);
            o = o2;
        }
        return text(new JsonObject(destination$iv$iv).toString());
    }

    public final String evidence(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String t = text(s);
        final List words = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(CODE_WORD, t, 0, 2, null), new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.evidence$lambda$9((MatchResult) obj);
            }
        }));
        return words.isEmpty() ? t : CODE_DIGITS.replace(t, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.evidence$lambda$11(words, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRange evidence$lambda$9(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    public static final CharSequence evidence$lambda$11(List $words, MatchResult m) {
        boolean z;
        Intrinsics.checkNotNullParameter(m, "m");
        List $this$any$iv = $words;
        boolean z2 = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                IntRange w = (IntRange) element$iv;
                int first = m.getRange().getFirst() - w.getLast();
                if (1 <= first && first < 26) {
                    z = true;
                } else {
                    int first2 = w.getFirst() - m.getRange().getLast();
                    if (1 <= first2 && first2 < 26) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    z2 = true;
                    break;
                }
            }
        }
        boolean near = z2;
        return near ? "***" : m.getValue();
    }

    public final String text(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String out = s;
        for (Regex re : CollectionsKt.listOf((Object[]) new Regex[]{SK_KEY, GOOGLE_KEY, GOOGLE_AUTH_KEY, GITHUB_TOKEN})) {
            out = re.replace(out, "***");
        }
        return BEARER.replace(out, "Bearer ***");
    }

    /* JADX INFO: compiled from: Redactor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/record/Redactor$Network;", "", ImagesContract.URL, "", ChatSearchUnits.BODY, "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getBody", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Network {
        private final String body;
        private final Map<String, String> headers;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Network copy$default(Network network, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = network.url;
            }
            if ((i & 2) != 0) {
                str2 = network.body;
            }
            if ((i & 4) != 0) {
                map = network.headers;
            }
            return network.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Map<String, String> component3() {
            return this.headers;
        }

        public final Network copy(String url, String body, Map<String, String> headers) {
            return new Network(url, body, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Network)) {
                return false;
            }
            Network network = (Network) other;
            return Intrinsics.areEqual(this.url, network.url) && Intrinsics.areEqual(this.body, network.body) && Intrinsics.areEqual(this.headers, network.headers);
        }

        public int hashCode() {
            return ((((this.url == null ? 0 : this.url.hashCode()) * 31) + (this.body == null ? 0 : this.body.hashCode())) * 31) + (this.headers != null ? this.headers.hashCode() : 0);
        }

        public String toString() {
            return "Network(url=" + this.url + ", body=" + this.body + ", headers=" + this.headers + ")";
        }

        public Network(String url, String body, Map<String, String> map) {
            this.url = url;
            this.body = body;
            this.headers = map;
        }

        public final String getBody() {
            return this.body;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Network network$default(Redactor redactor, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return redactor.network(str, str2, map);
    }

    public final Network network(String url, String body, Map<String, String> headers) {
        String it;
        boolean z;
        String strValues;
        Map map = null;
        String it2 = url != null ? INSTANCE.values(INSTANCE.maskUrl(url), false) : null;
        if (body == null) {
            it = null;
        } else {
            it = INSTANCE.values(INSTANCE.maskBody(body), true);
        }
        if (headers != null) {
            Map<String, String> map2 = headers;
            Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
            Iterable $this$associateByTo$iv$iv$iv = map2.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                Map.Entry entry = (Map.Entry) element$iv$iv$iv;
                String k = (String) entry.getKey();
                String v = (String) entry.getValue();
                if (INSTANCE.secretName$core(k)) {
                    strValues = "***";
                    z = true;
                } else {
                    z = true;
                    strValues = INSTANCE.values(v, true);
                }
                destination$iv$iv.put(key, strValues);
                map2 = map2;
            }
            map = destination$iv$iv;
        }
        return new Network(it2, it, map);
    }

    public final String pageData(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return values(maskBody(s), false);
    }

    public final boolean secretName$core(String name) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable<String> $this$flatMap$iv = WORD_SPLIT.split(name, 0);
        Collection destination$iv$iv = new ArrayList();
        for (String it : $this$flatMap$iv) {
            Iterable list$iv$iv = CASE_BOUNDARY.split(it, 0);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            String lowerCase = it2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv2.add(lowerCase);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        Iterator it3 = $this$filter$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv$iv = it3.next();
            String it4 = (String) element$iv$iv;
            if (it4.length() > 0) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Iterable words = (List) destination$iv$iv3;
        Iterable $this$any$iv = words;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it5 = $this$any$iv.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it5.next();
                String it6 = (String) element$iv;
                if (SECRET_WORDS.contains(it6)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z || SECRET_COMPOUNDS.contains(CollectionsKt.joinToString$default(words, "", null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    private final String maskParams(String q, final boolean bareKey) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        Iterable parts = StringsKt.split$default((CharSequence) q, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        Iterable $this$map$iv = parts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase = StringsKt.substringBefore$default(it, '=', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        List names = (List) destination$iv$iv;
        List $this$any$iv = names;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it2.next();
                String it3 = (String) element$iv;
                if (OAUTH_MARKERS.contains(it3)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            z3 = false;
        } else if (!names.contains("code")) {
            List $this$any$iv2 = names;
            if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                Iterator it4 = $this$any$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    String it5 = (String) element$iv2;
                    if (INSTANCE.secretName$core(it5)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                z3 = false;
            }
        }
        final boolean oauth = z3;
        return CollectionsKt.joinToString$default(parts, "&", null, null, 0, null, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.maskParams$lambda$22(bareKey, oauth, (String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maskParams$lambda$22(boolean $bareKey, boolean $oauth, String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        int eq = StringsKt.indexOf$default((CharSequence) p, '=', 0, false, 6, (Object) null);
        if (eq <= 0) {
            return p;
        }
        boolean hide = false;
        String name = p.substring(0, eq);
        Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
        String n = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        if (INSTANCE.secretName$core(name) || (($bareKey && Intrinsics.areEqual(n, "key")) || ($oauth && OAUTH_RESULTS.contains(n)))) {
            hide = true;
        }
        return hide ? name + "=***" : p;
    }

    private final String maskUrl(String u) {
        String beforeHash;
        String fragment;
        String base;
        int hash = StringsKt.indexOf$default((CharSequence) u, '#', 0, false, 6, (Object) null);
        if (hash >= 0) {
            beforeHash = u.substring(0, hash);
            Intrinsics.checkNotNullExpressionValue(beforeHash, "substring(...)");
        } else {
            beforeHash = u;
        }
        if (hash >= 0) {
            fragment = u.substring(hash + 1);
            Intrinsics.checkNotNullExpressionValue(fragment, "substring(...)");
        } else {
            fragment = null;
        }
        int q = StringsKt.indexOf$default((CharSequence) beforeHash, '?', 0, false, 6, (Object) null);
        if (q >= 0) {
            String strSubstring = beforeHash.substring(0, q + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = beforeHash.substring(q + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            base = strSubstring + maskParams(strSubstring2, true);
        } else {
            base = beforeHash;
        }
        if (fragment == null) {
            return base;
        }
        return base + "#" + (StringsKt.contains$default((CharSequence) fragment, '=', false, 2, (Object) null) ? maskParams(fragment, true) : fragment);
    }

    private final String maskBody(String b) {
        return FORM.matches(b) ? maskParams(b, false) : JSON_PAIR.replace(b, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.maskBody$lambda$23((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maskBody$lambda$23(MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        if (INSTANCE.secretName$core(m.getGroupValues().get(1))) {
            value = "\"" + ((Object) m.getGroupValues().get(1)) + "\"" + ((Object) m.getGroupValues().get(2)) + "\"***\"";
        } else {
            value = m.getValue();
        }
        return value;
    }

    private final String values(String s, boolean slash) {
        String out = JWT.replace(s, "***");
        return text((slash ? LONG_WITH_SLASH : LONG).replace(out, new Function1() { // from class: com.mibot.core.record.Redactor$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.values$lambda$26((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    public static final CharSequence values$lambda$26(MatchResult m) {
        boolean z;
        CharSequence charSequence;
        boolean z2;
        Intrinsics.checkNotNullParameter(m, "m");
        CharSequence v = m.getValue();
        CharSequence $this$any$iv = v;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= $this$any$iv.length()) {
                z = false;
                break;
            }
            char element$iv = $this$any$iv.charAt(i);
            if (Character.isUpperCase(element$iv)) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            CharSequence $this$any$iv2 = v;
            int i2 = 0;
            while (true) {
                if (i2 >= $this$any$iv2.length()) {
                    z2 = false;
                    break;
                }
                char element$iv2 = $this$any$iv2.charAt(i2);
                if (Character.isLowerCase(element$iv2)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                CharSequence $this$any$iv3 = v;
                for (int i3 = 0; i3 < $this$any$iv3.length(); i3++) {
                    char element$iv3 = $this$any$iv3.charAt(i3);
                    if (Character.isDigit(element$iv3)) {
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    charSequence = "***";
                } else {
                    charSequence = v;
                }
            } else {
                charSequence = v;
            }
        } else {
            charSequence = v;
        }
        return charSequence;
    }
}
