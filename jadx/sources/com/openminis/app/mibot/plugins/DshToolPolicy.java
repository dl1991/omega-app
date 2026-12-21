package com.openminis.app.mibot.plugins;

import com.mibot.core.eval.RunFacts;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshToolPolicy.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003456B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J*\u0010\u0011\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J>\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000eJ\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0007J.\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00012\n\u0010&\u001a\u00060'j\u0002`(2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J\u001c\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010)\u001a\u00020\u0007H\u0002J\u001c\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050/J\u0018\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u0007J&\u00103\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050/2\b\b\u0002\u00102\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolPolicy;", "", "<init>", "()V", "COMMAND_KEY", "", "OUTPUT_CAP", "", "PREVIEW_CHARS", "MASK", "keyOf", "tool", "Lcom/openminis/app/mibot/plugins/DshAgentTool;", "defaultFor", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "settingOf", "stored", "", "key", "switchOf", "setting", "decide", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$Decision;", "declinedThisRun", "", "afterAlways", "withSetting", "SENSITIVE_KEY", "Lkotlin/text/Regex;", "preview", "args", "Lorg/json/JSONObject;", "max", "render", "", "v", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "depth", "limit", "mask", "scrub", "output", "secrets", "", "clip", "s", "cap", RunFacts.LEGACY_FINISH, "Setting", "Decision", "RunMemory", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshToolPolicy {
    public static final String COMMAND_KEY = "/command";
    public static final String MASK = "••••••";
    public static final int OUTPUT_CAP = 65536;
    public static final int PREVIEW_CHARS = 200;
    public static final DshToolPolicy INSTANCE = new DshToolPolicy();
    private static final Regex SENSITIVE_KEY = new Regex("(?i)(pass(word|wd)?|secret|token|api[_-]?key|apikey|cookie|auth|credential|private[_-]?key|otp|pin)");
    public static final int $stable = 8;

    private DshToolPolicy() {
    }

    /* JADX INFO: compiled from: DshToolPolicy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "ALLOW", "ASK", "DENY", "ALWAYS", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Setting {
        ALLOW("allow"),
        ASK("ask"),
        DENY("deny"),
        ALWAYS("always");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Setting(String wire) {
            this.wire = wire;
        }

        public final String getWire() {
            return this.wire;
        }

        /* JADX INFO: compiled from: DshToolPolicy.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$Setting;", "s", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Setting parse(String s) {
                Setting[] settingArrValues = Setting.values();
                int length = settingArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        return null;
                    }
                    Setting setting = settingArrValues[i];
                    if (StringsKt.equals(setting.getWire(), s != null ? StringsKt.trim((CharSequence) s).toString() : null, true)) {
                        return setting;
                    }
                    i++;
                }
            }
        }

        public static EnumEntries<Setting> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: DshToolPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolPolicy$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "RUN", "ASK", "DENY", "DECLINED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Decision {
        RUN,
        ASK,
        DENY,
        DECLINED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }
    }

    public final String keyOf(DshAgentTool tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        String hostTool = tool.getHostTool();
        return hostTool == null ? COMMAND_KEY : hostTool;
    }

    public final Setting defaultFor(DshToolRisk risk) {
        Intrinsics.checkNotNullParameter(risk, "risk");
        return risk == DshToolRisk.READ ? Setting.ALLOW : Setting.ASK;
    }

    public final Setting settingOf(Map<String, String> stored, String key, DshToolRisk risk) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Setting setting = Setting.INSTANCE.parse(stored.get(key));
        return setting == null ? defaultFor(risk) : setting;
    }

    public final Setting switchOf(Setting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        return setting == Setting.ALWAYS ? Setting.ALLOW : setting;
    }

    public final Decision decide(Setting setting, DshToolRisk risk, boolean declinedThisRun) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(risk, "risk");
        if (setting == Setting.DENY) {
            return Decision.DENY;
        }
        if (declinedThisRun) {
            return Decision.DECLINED;
        }
        if (setting == Setting.ALWAYS) {
            return Decision.RUN;
        }
        if (setting == Setting.ALLOW) {
            return risk == DshToolRisk.EXTERNAL ? Decision.ASK : Decision.RUN;
        }
        return Decision.ASK;
    }

    public final Setting afterAlways(DshToolRisk risk) {
        Intrinsics.checkNotNullParameter(risk, "risk");
        return risk == DshToolRisk.EXTERNAL ? Setting.ALWAYS : Setting.ALLOW;
    }

    public final Map<String, String> withSetting(Map<String, String> stored, String key, DshToolRisk risk, Setting setting) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(setting, "setting");
        return setting == defaultFor(risk) ? MapsKt.minus(stored, key) : MapsKt.plus(stored, TuplesKt.to(key, setting.getWire()));
    }

    /* JADX INFO: compiled from: DshToolPolicy.kt */
    @Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolPolicy$RunMemory;", "", "maxRuns", "", "<init>", "(I)V", "runs", "com/openminis/app/mibot/plugins/DshToolPolicy$RunMemory$runs$1", "Lcom/openminis/app/mibot/plugins/DshToolPolicy$RunMemory$runs$1;", "declined", "", "run", "", "tool", "decline", "", "forget", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RunMemory {
        public static final int $stable = 0;
        private final int maxRuns;
        private final DshToolPolicy$RunMemory$runs$1 runs;

        public RunMemory() {
            this(0, 1, null);
        }

        public RunMemory(int maxRuns) {
            this.maxRuns = maxRuns;
            this.runs = new DshToolPolicy$RunMemory$runs$1(this);
        }

        public /* synthetic */ RunMemory(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 32 : i);
        }

        public final synchronized boolean declined(String run, String tool) {
            boolean z;
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Set set = (Set) this.runs.get((Object) run);
            z = false;
            if (set != null && set.contains(tool)) {
                z = true;
            }
            return z;
        }

        public final synchronized void decline(String run, String tool) {
            Set<String> hashSet;
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Map $this$getOrPut$iv = this.runs;
            Set<String> set = $this$getOrPut$iv.get(run);
            if (set == null) {
                hashSet = new HashSet();
                $this$getOrPut$iv.put(run, hashSet);
            } else {
                hashSet = set;
            }
            hashSet.add(tool);
        }

        public final synchronized void forget(String tool) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Iterable iterableValues = this.runs.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$forEach$iv = iterableValues;
            for (Object element$iv : $this$forEach$iv) {
                Set it = (Set) element$iv;
                it.remove(tool);
            }
        }
    }

    public static /* synthetic */ String preview$default(DshToolPolicy dshToolPolicy, JSONObject jSONObject, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 200;
        }
        return dshToolPolicy.preview(jSONObject, i);
    }

    public final String preview(JSONObject args, int max) throws JSONException {
        Intrinsics.checkNotNullParameter(args, "args");
        JSONObject $this$preview_u24lambda_u240 = new JSONObject(args.toString());
        $this$preview_u24lambda_u240.remove(DshToolRegistry.TITLE);
        Object copy = mask($this$preview_u24lambda_u240, 0);
        StringBuilder sb = new StringBuilder();
        render(copy, sb, 0, max + 1);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String flat = new Regex("\\s{2,}").replace(new Regex("[\\p{Cntrl}\\u2028\\u2029]").replace(string, StringUtils.SPACE), StringUtils.SPACE);
        if (flat.length() <= max) {
            return flat;
        }
        return StringsKt.take(flat, max - 1) + ToolTextTail.ELLIPSIS;
    }

    private final void render(Object v, StringBuilder sb, int depth, int limit) {
        if (sb.length() > limit) {
            return;
        }
        if (v instanceof JSONObject) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            Iterator<String> itKeys = ((JSONObject) v).keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Iterable $this$forEachIndexed$iv = SequencesKt.toList(SequencesKt.asSequence(itKeys));
            int i = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String k = (String) item$iv;
                if (sb.length() > limit) {
                    return;
                }
                if (i > 0) {
                    sb.append(ReadableCore.listSeparatorKey);
                }
                sb.append(k).append(": ");
                INSTANCE.render(((JSONObject) v).opt(k), sb, depth + 1, limit);
                i = index$iv;
            }
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return;
        }
        if (!(v instanceof JSONArray)) {
            if (!(v instanceof String)) {
                if (v == null || Intrinsics.areEqual(v, JSONObject.NULL)) {
                    sb.append(AbstractJsonLexerKt.NULL);
                    return;
                } else {
                    sb.append(v.toString());
                    return;
                }
            }
            sb.append('\"').append(((String) v).length() > limit ? StringsKt.take((String) v, limit) : (String) v).append('\"');
            return;
        }
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        int length = ((JSONArray) v).length();
        for (int i2 = 0; i2 < length; i2++) {
            if (sb.length() > limit) {
                return;
            }
            if (i2 > 0) {
                sb.append(ReadableCore.listSeparatorKey);
            }
            render(((JSONArray) v).opt(i2), sb, depth + 1, limit);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
    }

    private final Object mask(Object v, int depth) throws JSONException {
        if (depth > 8) {
            return ToolTextTail.ELLIPSIS;
        }
        if (v instanceof JSONObject) {
            JSONObject o = new JSONObject();
            Iterator<String> itKeys = ((JSONObject) v).keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            for (String k : SequencesKt.toList(SequencesKt.asSequence(itKeys))) {
                Regex regex = SENSITIVE_KEY;
                Intrinsics.checkNotNull(k);
                o.put(k, (!regex.containsMatchIn(k) || (((JSONObject) v).opt(k) instanceof JSONObject) || (((JSONObject) v).opt(k) instanceof JSONArray)) ? INSTANCE.mask(((JSONObject) v).opt(k), depth + 1) : MASK);
            }
            return o;
        }
        if (v instanceof JSONArray) {
            JSONArray a = new JSONArray();
            int length = ((JSONArray) v).length();
            for (int i = 0; i < length; i++) {
                a.put(INSTANCE.mask(((JSONArray) v).opt(i), depth + 1));
            }
            return a;
        }
        if (!(v instanceof String) || StringsKt.contains$default((CharSequence) v, (CharSequence) "{{vault:", false, 2, (Object) null)) {
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scrub$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() >= 4;
    }

    public final String scrub(String output, Collection<String> secrets) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        Sequence $this$sortedByDescending$iv = SequencesKt.distinct(SequencesKt.filter(SequencesKt.flatMap(SequencesKt.filter(CollectionsKt.asSequence(secrets), new Function1() { // from class: com.openminis.app.mibot.plugins.DshToolPolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DshToolPolicy.scrub$lambda$4((String) obj));
            }
        }), new Function1() { // from class: com.openminis.app.mibot.plugins.DshToolPolicy$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DshToolPolicy.scrub$lambda$6((String) obj);
            }
        }), new Function1() { // from class: com.openminis.app.mibot.plugins.DshToolPolicy$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DshToolPolicy.scrub$lambda$7((String) obj));
            }
        }));
        Iterable forms = SequencesKt.toList(SequencesKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.mibot.plugins.DshToolPolicy$scrub$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it = (String) t2;
                String it2 = (String) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it.length()), Integer.valueOf(it2.length()));
            }
        }));
        Iterable $this$fold$iv = forms;
        String strReplace$default = output;
        for (Object element$iv : $this$fold$iv) {
            String s = (String) element$iv;
            String acc = strReplace$default;
            strReplace$default = StringsKt.replace$default(acc, s, MASK, false, 4, (Object) null);
        }
        return strReplace$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence scrub$lambda$6(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String q = JSONObject.quote(s);
        Intrinsics.checkNotNull(q);
        String strSubstring = q.substring(1, q.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return SequencesKt.sequenceOf(s, strSubstring);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scrub$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() >= 4;
    }

    public static /* synthetic */ String clip$default(DshToolPolicy dshToolPolicy, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 65536;
        }
        return dshToolPolicy.clip(str, i);
    }

    public final String clip(String s, int cap) {
        Intrinsics.checkNotNullParameter(s, "s");
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length <= cap) {
            return s;
        }
        String marker = "\n…[output truncated: " + bytes.length + " bytes, limit " + cap + "]";
        byte[] bytes2 = marker.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        int cut = cap - bytes2.length;
        while (cut > 0 && (bytes[cut] & 192) == 128) {
            cut--;
        }
        return new String(bytes, 0, RangesKt.coerceAtLeast(cut, 0), Charsets.UTF_8) + marker;
    }

    public static /* synthetic */ String finish$default(DshToolPolicy dshToolPolicy, String str, Collection collection, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 65536;
        }
        return dshToolPolicy.finish(str, collection, i);
    }

    public final String finish(String output, Collection<String> secrets, int cap) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        return clip(scrub(output, secrets), cap);
    }
}
