package com.openminis.app.mibot.plugins;

import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.core.OmegaControl;
import com.openminis.app.data.model.AgentSchemaNode;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001WB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J(\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u001f\u001a\u00020\u0015J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0016\u001a\u00020\u0005J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00182\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0013J/\u0010#\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0%H\u0082\bJ\b\u0010&\u001a\u00020\u0015H\u0002J\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J0\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0019H\u0002J6\u0010.\u001a\u00020(2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018H\u0002J \u00101\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005H\u0002J\u000e\u00107\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u001e\u00108\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050:H\u0002J\u000e\u0010;\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005J$\u0010<\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050:J\u0010\u0010?\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005H\u0002J\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJ \u0010D\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020CH\u0002J\u0010\u0010G\u001a\u0004\u0018\u00010\u00052\u0006\u0010F\u001a\u00020CJ\u0018\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00182\u0006\u0010F\u001a\u00020CH\u0002J\u0018\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010F\u001a\u00020C2\u0006\u0010K\u001a\u00020\bJ\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010=\u001a\u00020(2\u0006\u0010M\u001a\u00020CJ\u0016\u0010N\u001a\u00020C2\u0006\u0010=\u001a\u00020(2\u0006\u0010M\u001a\u00020CJ\f\u0010O\u001a\u00020P*\u00020(H\u0002J\u0010\u0010Q\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002J\u001a\u0010R\u001a\u00020P2\u0006\u0010-\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010T\u001a\u00020P2\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010U\u001a\u00020P2\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010\u00012\u0006\u00106\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolRegistry;", "", "<init>", "()V", "PREFIX", "", "SEP", "MAX_NAME", "", "COMMAND_TOOL", "TITLE", "lock", "plugins", "Ljava/util/LinkedHashMap;", "Lcom/openminis/app/mibot/plugins/DshPluginTools;", "Lkotlin/collections/LinkedHashMap;", "version", "Ljava/util/concurrent/atomic/AtomicLong;", "cached", "Lcom/openminis/app/mibot/plugins/DshToolSnapshot;", "updateTools", "", "fullName", "tools", "", "Lcom/openminis/app/mibot/plugins/DshToolSpec;", "label", "updateCommands", RootControl.KEY_COMMANDS, "Lcom/openminis/app/mibot/plugins/DshCommandSpec;", "clear", "clearAll", "toolsOf", "commandsOf", "snapshot", "mutate", "f", "Lkotlin/Function1;", "bump", "build", "Lcom/openminis/app/mibot/plugins/DshAgentTool;", "entries", "toolFor", "agentName", "slug", "t", "commandToolFor", "titleParam", "Lcom/openminis/app/data/model/AgentToolParam;", "describe", "desc", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "clipDesc", "s", "slugOf", "uniqueSlug", "used", "", "sanitize", "mangle", "tool", "taken", "stableHash", "convertSchema", "Lcom/openminis/app/mibot/plugins/DshToolRegistry$Converted;", "schema", "Lorg/json/JSONObject;", "jsonStringDesc", "type", "p", "typeOf", "stringEnum", "toNode", "Lcom/openminis/app/data/model/AgentSchemaNode;", "depth", "validateArgs", "args", "prepareArgs", "ownsTitle", "", "article", "jsonTypeOk", "v", "isInteger", "isNumber", "parseJson", "Converted", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class DshToolRegistry {
    public static final String COMMAND_TOOL = "command";
    public static final int MAX_NAME = 64;
    public static final String PREFIX = "plugin__";
    public static final String SEP = "__";
    public static final String TITLE = "tool_title";
    public static final DshToolRegistry INSTANCE = new DshToolRegistry();
    private static final Object lock = new Object();
    private static final LinkedHashMap<String, DshPluginTools> plugins = new LinkedHashMap<>();
    private static final AtomicLong version = new AtomicLong(0);
    private static volatile DshToolSnapshot cached = DshToolSnapshot.INSTANCE.getEMPTY();
    private static final AgentToolParam titleParam = new AgentToolParam("string", "A concise 5-10 word summary shown to the user. Use the user's language.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DshToolRisk.values().length];
            try {
                iArr[DshToolRisk.READ.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[DshToolRisk.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[DshToolRisk.EXTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DshToolRegistry() {
    }

    public static /* synthetic */ void updateTools$default(DshToolRegistry dshToolRegistry, String str, List list, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        dshToolRegistry.updateTools(str, list, str2);
    }

    public final void updateTools(String fullName, List<DshToolSpec> tools, String label) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(tools, "tools");
        synchronized (lock) {
            DshPluginTools it = plugins.get(fullName);
            if (it == null) {
                it = new DshPluginTools(fullName, label == null ? fullName : label, null, null, 12, null);
            }
            DshPluginTools cur$iv = it;
            DshPluginTools it$iv = DshPluginTools.copy$default(it, null, null, tools, null, 11, null);
            DshPluginTools it$iv2 = label != null ? DshPluginTools.copy$default(it$iv, null, label, null, null, 13, null) : it$iv;
            if (!Intrinsics.areEqual(it$iv2, cur$iv)) {
                plugins.put(fullName, it$iv2);
                INSTANCE.bump();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void updateCommands$default(DshToolRegistry dshToolRegistry, String str, List list, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        dshToolRegistry.updateCommands(str, list, str2);
    }

    public final void updateCommands(String fullName, List<DshCommandSpec> commands, String label) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(commands, RootControl.KEY_COMMANDS);
        synchronized (lock) {
            DshPluginTools it = plugins.get(fullName);
            if (it == null) {
                it = new DshPluginTools(fullName, label == null ? fullName : label, null, null, 12, null);
            }
            DshPluginTools cur$iv = it;
            DshPluginTools it$iv = DshPluginTools.copy$default(it, null, null, null, commands, 7, null);
            DshPluginTools it$iv2 = label != null ? DshPluginTools.copy$default(it$iv, null, label, null, null, 13, null) : it$iv;
            if (!Intrinsics.areEqual(it$iv2, cur$iv)) {
                plugins.put(fullName, it$iv2);
                INSTANCE.bump();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clear(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        synchronized (lock) {
            if (plugins.remove(fullName) != null) {
                INSTANCE.bump();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clearAll() {
        synchronized (lock) {
            if (!plugins.isEmpty()) {
                plugins.clear();
                INSTANCE.bump();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final List<DshToolSpec> toolsOf(String fullName) {
        List<DshToolSpec> tools;
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        synchronized (lock) {
            DshPluginTools dshPluginTools = plugins.get(fullName);
            tools = dshPluginTools != null ? dshPluginTools.getTools() : null;
            if (tools == null) {
                tools = CollectionsKt.emptyList();
            }
        }
        return tools;
    }

    public final List<DshCommandSpec> commandsOf(String fullName) {
        List<DshCommandSpec> commands;
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        synchronized (lock) {
            DshPluginTools dshPluginTools = plugins.get(fullName);
            commands = dshPluginTools != null ? dshPluginTools.getCommands() : null;
            if (commands == null) {
                commands = CollectionsKt.emptyList();
            }
        }
        return commands;
    }

    public final DshToolSnapshot snapshot() {
        DshToolSnapshot it;
        synchronized (lock) {
            long v = version.get();
            it = cached;
            if (!(it.getVersion() == v)) {
                it = null;
            }
            if (it == null) {
                DshToolRegistry dshToolRegistry = INSTANCE;
                Collection<DshPluginTools> collectionValues = plugins.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                it = new DshToolSnapshot(v, dshToolRegistry.build(CollectionsKt.toList(collectionValues)));
                cached = it;
            }
        }
        return it;
    }

    private final void mutate(String fullName, String label, Function1<? super DshPluginTools, DshPluginTools> f) throws Throwable {
        synchronized (lock) {
            try {
                DshPluginTools dshPluginTools = plugins.get(fullName);
                if (dshPluginTools == null) {
                    dshPluginTools = new DshPluginTools(fullName, label == null ? fullName : label, null, null, 12, null);
                }
                DshPluginTools cur = dshPluginTools;
                try {
                    DshPluginTools it = (DshPluginTools) f.invoke(cur);
                    DshPluginTools it2 = label != null ? DshPluginTools.copy$default(it, null, label, null, null, 13, null) : it;
                    if (!Intrinsics.areEqual(it2, cur)) {
                        plugins.put(fullName, it2);
                        INSTANCE.bump();
                    }
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                } catch (Throwable th) {
                    th = th;
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private final void bump() {
        version.incrementAndGet();
    }

    public final List<DshAgentTool> build(List<DshPluginTools> entries) {
        this = this;
        Intrinsics.checkNotNullParameter(entries, "entries");
        HashSet taken = new HashSet();
        HashSet slugs = new HashSet();
        ArrayList out = new ArrayList();
        List<DshPluginTools> $this$sortedBy$iv = entries;
        for (DshPluginTools dshPluginTools : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.mibot.plugins.DshToolRegistry$build$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                DshPluginTools it = (DshPluginTools) t;
                String lowerCase = it.getFullName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                DshPluginTools it2 = (DshPluginTools) t2;
                String lowerCase2 = it2.getFullName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        })) {
            String fullName = dshPluginTools.getFullName();
            String label = dshPluginTools.getLabel();
            List<DshToolSpec> listComponent3 = dshPluginTools.component3();
            List<DshCommandSpec> listComponent4 = dshPluginTools.component4();
            if (!listComponent3.isEmpty() || !listComponent4.isEmpty()) {
                String slug = this.uniqueSlug(this.slugOf(fullName), slugs);
                String commandName = !listComponent4.isEmpty() ? this.mangle(slug, COMMAND_TOOL, taken) : null;
                HashSet hostNames = new HashSet();
                List<DshToolSpec> $this$sortedBy$iv2 = listComponent3;
                for (DshToolSpec t : CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.mibot.plugins.DshToolRegistry$build$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        DshToolSpec it = (DshToolSpec) t2;
                        DshToolSpec it2 = (DshToolSpec) t3;
                        return ComparisonsKt.compareValues(it.getName(), it2.getName());
                    }
                })) {
                    if (hostNames.add(t.getName())) {
                        String name = this.mangle(slug, t.getName(), taken);
                        out.add(toolFor(name, fullName, label, slug, t));
                        hostNames = hostNames;
                        slug = slug;
                    }
                }
                String slug2 = slug;
                if (commandName != null) {
                    ArrayList arrayList = out;
                    List<DshCommandSpec> $this$distinctBy$iv = listComponent4;
                    HashSet set$iv = new HashSet();
                    ArrayList list$iv = new ArrayList();
                    for (Object e$iv : $this$distinctBy$iv) {
                        DshCommandSpec it = (DshCommandSpec) e$iv;
                        String name2 = it.getName();
                        $this$distinctBy$iv = $this$distinctBy$iv;
                        if (set$iv.add(name2)) {
                            list$iv.add(e$iv);
                        }
                    }
                    arrayList.add(commandToolFor(commandName, fullName, label, slug2, list$iv));
                }
                this = this;
            }
        }
        return out;
    }

    private final DshAgentTool toolFor(String agentName, String fullName, String label, String slug, DshToolSpec t) throws JSONException {
        Object objPut;
        try {
            Result.Companion companion = Result.Companion;
            DshToolRegistry dshToolRegistry = this;
            objPut = Result.constructor-impl(new JSONObject(t.getParametersJson()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objPut = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objPut) != null) {
            objPut = new JSONObject().put("type", "object");
        }
        JSONObject schema = (JSONObject) objPut;
        Intrinsics.checkNotNull(schema);
        Converted conv = convertSchema(schema);
        boolean ownTitle = conv.getParams().containsKey(TITLE);
        Map params = ownTitle ? conv.getParams() : MapsKt.plus(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(TITLE, titleParam)}), conv.getParams());
        AgentToolDefinition def = new AgentToolDefinition(agentName, describe(label, t.getDescription(), t.getRisk()), params, ownTitle ? conv.getRequired() : CollectionsKt.plus(CollectionsKt.listOf(TITLE), conv.getRequired()), CollectionsKt.toList(params.keySet()));
        return new DshAgentTool(agentName, fullName, slug, t.getName(), t.getRisk(), def, conv.getJsonStrings(), t.getParametersJson(), null, t.getTimeoutMs(), 256, null);
    }

    private final DshAgentTool commandToolFor(String agentName, String fullName, String label, String slug, List<DshCommandSpec> commands) {
        List<DshCommandSpec> $this$map$iv = commands;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DshCommandSpec it = (DshCommandSpec) item$iv$iv;
            destination$iv$iv.add(it.getName());
        }
        List names = (List) destination$iv$iv;
        String list = CollectionsKt.joinToString$default(commands, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.plugins.DshToolRegistry$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return DshToolRegistry.commandToolFor$lambda$17((DshCommandSpec) obj);
            }
        }, 30, (Object) null);
        LinkedHashMap params = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(TITLE, titleParam), TuplesKt.to("action", new AgentToolParam("string", "list = show this plugin's commands; run = run one.", CollectionsKt.listOf(new String[]{"list", "run"}), (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to(COMMAND_TOOL, new AgentToolParam("string", "Command to run (required for action=run).", names, (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null)), TuplesKt.to("args", new AgentToolParam("string", "Optional JSON object of command arguments, e.g. {\"who\":\"me\"}.", (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null))});
        List listListOf = CollectionsKt.listOf(new String[]{TITLE, "action"});
        Set setKeySet = params.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        AgentToolDefinition def = new AgentToolDefinition(agentName, clipDesc("[Plugin " + label + "] Run one of this plugin's commands. Commands: " + list), params, listListOf, CollectionsKt.toList(setKeySet));
        return new DshAgentTool(agentName, fullName, slug, null, DshToolRisk.WRITE, def, MapsKt.mapOf(TuplesKt.to("args", "object")), null, names, null, 640, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence commandToolFor$lambda$17(DshCommandSpec c) {
        String name;
        Intrinsics.checkNotNullParameter(c, "c");
        if (StringsKt.isBlank(c.getDescription())) {
            name = c.getName();
        } else {
            name = c.getName() + ": " + StringsKt.take(c.getDescription(), 120);
        }
        return name;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String describe(String label, String desc, DshToolRisk risk) throws NoWhenBranchMatchedException {
        String tag;
        switch (WhenMappings.$EnumSwitchMapping$0[risk.ordinal()]) {
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                tag = "read-only";
                break;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                tag = "may change things";
                break;
            case 3:
                tag = "acts outside the phone";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return clipDesc(StringsKt.trim("[Plugin " + label + " · " + tag + "] " + StringsKt.trim(desc).toString()).toString());
    }

    private final String clipDesc(String s) {
        if (s.length() <= 2000) {
            return s;
        }
        return StringsKt.take(s, 1999) + "…";
    }

    public final String slugOf(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        String base = StringsKt.substringAfterLast$default(fullName, '/', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(base, "toLowerCase(...)");
        String s = StringsKt.trim(new Regex("-+").replace(StringsKt.replace$default(sanitize(base), '_', '-', false, 4, (Object) null), "-"), new char[]{'-'});
        String strTrim = StringsKt.trim(StringsKt.take(s, 24), new char[]{'-'});
        if (strTrim.length() == 0) {
            strTrim = "plugin";
        }
        return strTrim;
    }

    private final String uniqueSlug(String slug, Set<String> used) {
        if (used.add(slug)) {
            return slug;
        }
        int i = 2;
        while (true) {
            String c = StringsKt.take(slug, 21) + "-" + i;
            if (used.add(c)) {
                return c;
            }
            i++;
        }
    }

    public final String sanitize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.trim(new Regex("_{2,}").replace(new Regex("[^A-Za-z0-9_-]").replace(s, "_"), "_"), new char[]{'_'});
    }

    public final String mangle(String slug, String tool, Set<String> taken) {
        Intrinsics.checkNotNullParameter(slug, "slug");
        String str = "tool";
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(taken, "taken");
        String strSanitize = sanitize(slug);
        if (strSanitize.length() == 0) {
            strSanitize = "plugin";
        }
        String s = strSanitize;
        String strSanitize2 = sanitize(tool);
        if (!(strSanitize2.length() == 0)) {
            str = strSanitize2;
        }
        String t = str;
        String name = PREFIX + s + SEP + t;
        if (name.length() > 64) {
            String hash = stableHash(tool);
            String head = PREFIX + StringsKt.trimEnd(StringsKt.take(s, 20), new char[]{'_'}) + SEP;
            int room = ((64 - head.length()) - hash.length()) - 1;
            name = head + StringsKt.trimEnd(StringsKt.take(t, room), new char[]{'_'}) + "_" + hash;
        }
        if (taken.add(name)) {
            return name;
        }
        int i = 2;
        while (true) {
            String suffix = "_" + i;
            String c = (name.length() + suffix.length() <= 64 ? new StringBuilder().append(name) : new StringBuilder().append(StringsKt.take(name, 64 - suffix.length()))).append(suffix).toString();
            if (taken.add(c)) {
                return c;
            }
            i++;
        }
    }

    private final String stableHash(String s) {
        int h = -2128831035;
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            h = (h ^ (b & 255)) * 16777619;
        }
        String hexString = Integer.toHexString(h);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return StringsKt.take(StringsKt.padStart(hexString, 8, '0'), 6);
    }

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003JU\u0010\u0016\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolRegistry$Converted;", "", "params", "Ljava/util/LinkedHashMap;", "", "Lcom/openminis/app/data/model/AgentToolParam;", "Lkotlin/collections/LinkedHashMap;", "required", "", "jsonStrings", "", "<init>", "(Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/util/Map;)V", "getParams", "()Ljava/util/LinkedHashMap;", "getRequired", "()Ljava/util/List;", "getJsonStrings", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Converted {
        public static final int $stable = 8;
        private final Map<String, String> jsonStrings;
        private final LinkedHashMap<String, AgentToolParam> params;
        private final List<String> required;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Converted copy$default(Converted converted, LinkedHashMap linkedHashMap, List list, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                linkedHashMap = converted.params;
            }
            if ((i & 2) != 0) {
                list = converted.required;
            }
            if ((i & 4) != 0) {
                map = converted.jsonStrings;
            }
            return converted.copy(linkedHashMap, list, map);
        }

        public final LinkedHashMap<String, AgentToolParam> component1() {
            return this.params;
        }

        public final List<String> component2() {
            return this.required;
        }

        public final Map<String, String> component3() {
            return this.jsonStrings;
        }

        public final Converted copy(LinkedHashMap<String, AgentToolParam> params, List<String> required, Map<String, String> jsonStrings) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(required, "required");
            Intrinsics.checkNotNullParameter(jsonStrings, "jsonStrings");
            return new Converted(params, required, jsonStrings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Converted)) {
                return false;
            }
            Converted converted = (Converted) other;
            return Intrinsics.areEqual(this.params, converted.params) && Intrinsics.areEqual(this.required, converted.required) && Intrinsics.areEqual(this.jsonStrings, converted.jsonStrings);
        }

        public int hashCode() {
            return (((this.params.hashCode() * 31) + this.required.hashCode()) * 31) + this.jsonStrings.hashCode();
        }

        public String toString() {
            return "Converted(params=" + this.params + ", required=" + this.required + ", jsonStrings=" + this.jsonStrings + ")";
        }

        public Converted(LinkedHashMap<String, AgentToolParam> linkedHashMap, List<String> list, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "params");
            Intrinsics.checkNotNullParameter(list, "required");
            Intrinsics.checkNotNullParameter(map, "jsonStrings");
            this.params = linkedHashMap;
            this.required = list;
            this.jsonStrings = map;
        }

        public final LinkedHashMap<String, AgentToolParam> getParams() {
            return this.params;
        }

        public final List<String> getRequired() {
            return this.required;
        }

        public final Map<String, String> getJsonStrings() {
            return this.jsonStrings;
        }
    }

    public final Converted convertSchema(JSONObject schema) {
        int i;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject props = schema.optJSONObject("properties");
        if (props == null) {
            props = new JSONObject();
        }
        LinkedHashMap params = new LinkedHashMap();
        LinkedHashMap jsonStrings = new LinkedHashMap();
        Iterator<String> itKeys = props.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Iterator it = SequencesKt.toList(SequencesKt.asSequence(itKeys)).iterator();
        while (true) {
            arrayListEmptyList = null;
            if (!it.hasNext()) {
                break;
            }
            String key = (String) it.next();
            JSONObject p = props.optJSONObject(key);
            if (p == null) {
                p = new JSONObject();
            }
            String strOptString = p.optString("description");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = p.optString("title");
            }
            String desc = strOptString;
            String type = typeOf(p);
            List<String> listStringEnum = stringEnum(p);
            if (Intrinsics.areEqual(type, "string") || (type == null && listStringEnum != null)) {
                Intrinsics.checkNotNull(desc);
                params.put(key, new AgentToolParam("string", desc, listStringEnum, (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null));
            } else if (Intrinsics.areEqual(type, "integer") || Intrinsics.areEqual(type, "number") || Intrinsics.areEqual(type, "boolean")) {
                Intrinsics.checkNotNull(desc);
                params.put(key, new AgentToolParam(type, desc, (List) null, (AgentSchemaNode) null, 8, (DefaultConstructorMarker) null));
            } else if (Intrinsics.areEqual(type, "array") || Intrinsics.areEqual(type, "object")) {
                AgentSchemaNode node = toNode(p, 0);
                if (node != null) {
                    Intrinsics.checkNotNull(desc);
                    params.put(key, new AgentToolParam(type, desc, (List) null, node));
                } else {
                    jsonStrings.put(key, type);
                    Intrinsics.checkNotNull(desc);
                    params.put(key, new AgentToolParam("string", jsonStringDesc(desc, type, p), (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null));
                }
            } else {
                jsonStrings.put(key, "any");
                Intrinsics.checkNotNull(desc);
                params.put(key, new AgentToolParam("string", jsonStringDesc(desc, "any", p), (List) null, (AgentSchemaNode) null, 12, (DefaultConstructorMarker) null));
            }
        }
        JSONArray a = schema.optJSONArray("required");
        if (a != null) {
            int length = a.length();
            ArrayList arrayList = new ArrayList(length);
            for (i = 0; i < length; i++) {
                int it2 = i;
                arrayList.add(a.optString(it2));
            }
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv = arrayListEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (params.containsKey(it3)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List req = (List) destination$iv$iv;
        return new Converted(params, req, jsonStrings);
    }

    private final String jsonStringDesc(String desc, String type, JSONObject p) {
        String what;
        JSONObject $this$jsonStringDesc_u24lambda_u2425 = new JSONObject(p.toString());
        $this$jsonStringDesc_u24lambda_u2425.remove("description");
        String it = $this$jsonStringDesc_u24lambda_u2425.toString();
        int length = it.length();
        Intrinsics.checkNotNull(it);
        if (length > 300) {
            it = StringsKt.take(it, 299) + "…";
        }
        if (Intrinsics.areEqual(type, "object")) {
            what = "a JSON object";
        } else {
            what = Intrinsics.areEqual(type, "array") ? "a JSON array" : "a JSON value";
        }
        return StringsKt.trim(StringsKt.trim(desc).toString() + " (Pass " + what + " encoded as a string; schema: " + it + ")").toString();
    }

    public final String typeOf(JSONObject p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Object t = p.opt("type");
        if (t instanceof String) {
            return (String) t;
        }
        if (!(t instanceof JSONArray)) {
            return null;
        }
        Iterable $this$map$iv = RangesKt.until(0, ((JSONArray) t).length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            destination$iv$iv.add(((JSONArray) t).optString(item$iv$iv));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it2, "null")) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (String) CollectionsKt.singleOrNull((List) destination$iv$iv2);
    }

    private final List<String> stringEnum(JSONObject p) {
        Object element$iv;
        JSONArray a = p.optJSONArray("enum");
        if (a == null) {
            return null;
        }
        boolean z = false;
        Iterable $this$map$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            destination$iv$iv.add(a.opt(it.nextInt()));
        }
        Iterable vals = (List) destination$iv$iv;
        if (((Collection) vals).isEmpty()) {
            return null;
        }
        Iterable $this$all$iv = vals;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            Iterator it2 = $this$all$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                element$iv = it2.next();
            } while (element$iv instanceof String);
        }
        if (!z) {
            return null;
        }
        Iterable $this$map$iv2 = vals;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            Intrinsics.checkNotNull(item$iv$iv, "null cannot be cast to non-null type kotlin.String");
            destination$iv$iv2.add((String) item$iv$iv);
        }
        return (List) destination$iv$iv2;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final AgentSchemaNode toNode(JSONObject p, int depth) {
        JSONObject props;
        Iterable iterableEmptyList;
        boolean z;
        AgentSchemaNode node;
        Intrinsics.checkNotNullParameter(p, "p");
        Integer num = null;
        if (depth > 8) {
            return null;
        }
        if (p.has("anyOf") || p.has("oneOf") || p.has("allOf")) {
            return null;
        }
        if (p.has("$ref")) {
            return null;
        }
        String strOptString = p.optString("description");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = null;
        }
        String desc = strOptString;
        String strTypeOf = typeOf(p);
        if (strTypeOf == null) {
            strTypeOf = stringEnum(p) != null ? "string" : null;
        }
        if (strTypeOf != null) {
            switch (strTypeOf.hashCode()) {
                case -1023368385:
                    if (!strTypeOf.equals("object") || (props = p.optJSONObject("properties")) == null || (p.opt("additionalProperties") instanceof JSONObject)) {
                        return null;
                    }
                    Iterator<String> itKeys = props.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    Iterable $this$map$iv = SequencesKt.toList(SequencesKt.asSequence(itKeys));
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String k = (String) item$iv$iv;
                        DshToolRegistry dshToolRegistry = INSTANCE;
                        JSONObject jSONObjectOptJSONObject = props.optJSONObject(k);
                        if (jSONObjectOptJSONObject == null) {
                            return num;
                        }
                        AgentSchemaNode node2 = dshToolRegistry.toNode(jSONObjectOptJSONObject, depth + 1);
                        if (node2 == null) {
                            return null;
                        }
                        destination$iv$iv.add(TuplesKt.to(k, node2));
                        num = null;
                    }
                    List list = (List) destination$iv$iv;
                    JSONArray a = p.optJSONArray("required");
                    if (a != null) {
                        int length = a.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            int it = i;
                            arrayList.add(a.optString(it));
                        }
                        iterableEmptyList = arrayList;
                    } else {
                        iterableEmptyList = null;
                    }
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$filter$iv = iterableEmptyList;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String r = (String) element$iv$iv;
                        List $this$any$iv = list;
                        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv = it2.next();
                                    Pair it3 = (Pair) element$iv;
                                    Iterator it4 = it2;
                                    if (Intrinsics.areEqual(it3.getFirst(), r)) {
                                        z = true;
                                    } else {
                                        it2 = it4;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        if (z) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    List req = (List) destination$iv$iv2;
                    return new AgentSchemaNode.Obj(desc, list, req);
                case -891985903:
                    if (strTypeOf.equals("string")) {
                        return new AgentSchemaNode.Str(desc, stringEnum(p));
                    }
                    break;
                case 64711720:
                    if (strTypeOf.equals("boolean")) {
                        return new AgentSchemaNode.Bool(desc);
                    }
                    break;
                case 93090393:
                    if (strTypeOf.equals("array")) {
                        JSONObject items = p.optJSONObject("items");
                        if (items == null || (node = toNode(items, depth + 1)) == null) {
                            return null;
                        }
                        Integer numValueOf = Integer.valueOf(p.optInt("minItems", -1));
                        int it5 = numValueOf.intValue();
                        int it6 = it5 >= 0 ? 1 : 0;
                        if (it6 == 0) {
                            numValueOf = null;
                        }
                        Integer numValueOf2 = Integer.valueOf(p.optInt("maxItems", -1));
                        int it7 = numValueOf2.intValue();
                        return new AgentSchemaNode.Arr(desc, node, numValueOf, it7 >= 0 ? numValueOf2 : null);
                    }
                    break;
                case 1958052158:
                    if (strTypeOf.equals("integer")) {
                        return new AgentSchemaNode.Integer(desc);
                    }
                    break;
                default:
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<String> validateArgs(DshAgentTool tool, JSONObject args) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList errors = new ArrayList();
        AgentToolDefinition def = tool.getDefinition();
        for (String r : def.getRequired()) {
            if (!Intrinsics.areEqual(r, TITLE) && (!args.has(r) || args.isNull(r))) {
                errors.add("missing required argument \"" + r + "\"");
            }
        }
        for (Map.Entry entry : def.getParameters().entrySet()) {
            String key = (String) entry.getKey();
            AgentToolParam p = (AgentToolParam) entry.getValue();
            if (!Intrinsics.areEqual(key, TITLE) || ownsTitle(tool)) {
                if (args.has(key) && !args.isNull(key)) {
                    Object v = args.opt(key);
                    String js = tool.getJsonStringParams().get(key);
                    if (js == null) {
                        String type = p.getType();
                        switch (type.hashCode()) {
                            case -1034364087:
                                if (type.equals("number")) {
                                    if (!isNumber(v)) {
                                        errors.add("\"" + key + "\" must be a number");
                                    }
                                }
                                break;
                            case -1023368385:
                                if (type.equals("object")) {
                                    if (!(v instanceof JSONObject) && (!(v instanceof String) || !(parseJson((String) v) instanceof JSONObject))) {
                                        errors.add("\"" + key + "\" must be an object");
                                    }
                                }
                                break;
                            case -891985903:
                                if (type.equals("string")) {
                                    if (!(v instanceof String)) {
                                        errors.add("\"" + key + "\" must be a string");
                                    } else if (p.getEnumValues() != null) {
                                        List enumValues = p.getEnumValues();
                                        Intrinsics.checkNotNull(enumValues);
                                        if (!enumValues.contains(v)) {
                                            List enumValues2 = p.getEnumValues();
                                            Intrinsics.checkNotNull(enumValues2);
                                            errors.add("\"" + key + "\" must be one of " + CollectionsKt.joinToString$default(enumValues2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                                        }
                                    }
                                }
                                break;
                            case 64711720:
                                if (type.equals("boolean")) {
                                    if (!(v instanceof Boolean) && !Intrinsics.areEqual(v, "true") && !Intrinsics.areEqual(v, "false")) {
                                        errors.add("\"" + key + "\" must be a boolean");
                                    }
                                }
                                break;
                            case 93090393:
                                if (type.equals("array")) {
                                    if (!(v instanceof JSONArray) && (!(v instanceof String) || !(parseJson((String) v) instanceof JSONArray))) {
                                        errors.add("\"" + key + "\" must be an array");
                                    }
                                }
                                break;
                            case 1958052158:
                                if (type.equals("integer")) {
                                    if (!isInteger(v)) {
                                        errors.add("\"" + key + "\" must be an integer");
                                    }
                                }
                                break;
                            default:
                                break;
                        }
                    } else if (v instanceof String) {
                        Object parsed = parseJson((String) v);
                        if (parsed == null) {
                            errors.add("\"" + key + "\" must be " + article(js) + " JSON-encoded as a string (did not parse)");
                        } else if (!jsonTypeOk(js, parsed)) {
                            errors.add("\"" + key + "\" must decode to " + article(js));
                        }
                    } else if (!jsonTypeOk(js, v)) {
                        errors.add("\"" + key + "\" must be " + article(js));
                    }
                }
            }
        }
        if (tool.isCommand()) {
            String action = args.optString("action");
            if (Intrinsics.areEqual(action, "run")) {
                String c = args.optString(COMMAND_TOOL);
                Intrinsics.checkNotNull(c);
                if (StringsKt.isBlank(c)) {
                    errors.add("\"command\" is required for action=run");
                }
            }
        }
        return errors;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final JSONObject prepareArgs(DshAgentTool tool, JSONObject args) throws JSONException {
        Double doubleOrNull;
        Long longOrNull;
        Object it;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        JSONObject out = new JSONObject(tool.getDefinition().coerceNestedJsonStrings(args).toString());
        if (!ownsTitle(tool)) {
            out.remove(TITLE);
        }
        Iterator<Map.Entry<String, String>> it2 = tool.getJsonStringParams().entrySet().iterator();
        while (it2.hasNext()) {
            String key = it2.next().getKey();
            Object v = out.opt(key);
            if ((v instanceof String) && (it = parseJson((String) v)) != null) {
                out.put(key, it);
            }
        }
        for (Map.Entry entry : tool.getDefinition().getParameters().entrySet()) {
            String key2 = (String) entry.getKey();
            AgentToolParam p = (AgentToolParam) entry.getValue();
            Object objOpt = out.opt(key2);
            String v2 = objOpt instanceof String ? (String) objOpt : null;
            if (v2 != null) {
                String type = p.getType();
                switch (type.hashCode()) {
                    case -1034364087:
                        if (type.equals("number") && (doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim(v2).toString())) != null) {
                            double it3 = doubleOrNull.doubleValue();
                            out.put(key2, it3);
                        }
                        break;
                    case 64711720:
                        if (type.equals("boolean") && (Intrinsics.areEqual(v2, "true") || Intrinsics.areEqual(v2, "false"))) {
                            out.put(key2, Intrinsics.areEqual(v2, "true"));
                        }
                        break;
                    case 1958052158:
                        if (type.equals("integer") && (longOrNull = StringsKt.toLongOrNull(StringsKt.trim(v2).toString())) != null) {
                            long it4 = longOrNull.longValue();
                            out.put(key2, it4);
                        }
                        break;
                }
            }
        }
        return out;
    }

    private final boolean ownsTitle(DshAgentTool $this$ownsTitle) {
        Object obj;
        if ($this$ownsTitle.getHostTool() == null || $this$ownsTitle.getSchemaJson() == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObjectOptJSONObject = new JSONObject($this$ownsTitle.getSchemaJson()).optJSONObject("properties");
            obj = Result.constructor-impl(Boolean.valueOf(jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(TITLE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final String article(String t) {
        if (Intrinsics.areEqual(t, "object")) {
            return "a JSON object";
        }
        return Intrinsics.areEqual(t, "array") ? "a JSON array" : "a JSON value";
    }

    private final boolean jsonTypeOk(String t, Object v) {
        if (Intrinsics.areEqual(t, "object")) {
            return v instanceof JSONObject;
        }
        if (Intrinsics.areEqual(t, "array")) {
            return v instanceof JSONArray;
        }
        return true;
    }

    private final boolean isInteger(Object v) {
        if ((v instanceof Integer) || (v instanceof Long) || (v instanceof Short) || (v instanceof Byte)) {
            return true;
        }
        if (v instanceof Double) {
            return ((Number) v).doubleValue() % 1.0d == 0.0d;
        }
        if (v instanceof Float) {
            return ((Number) v).floatValue() % 1.0f == 0.0f;
        }
        if (v instanceof BigInteger) {
            return true;
        }
        if (v instanceof BigDecimal) {
            return DshToolRegistry$$ExternalSyntheticBackportWithForwarding0.m((BigDecimal) v).scale() <= 0;
        }
        return (v instanceof String) && StringsKt.toLongOrNull(StringsKt.trim((String) v).toString()) != null;
    }

    private final boolean isNumber(Object v) {
        return (v instanceof Number) || ((v instanceof String) && StringsKt.toDoubleOrNull(StringsKt.trim((String) v).toString()) != null);
    }

    private final Object parseJson(String s) {
        Object obj;
        Object jSONArray;
        String t = StringsKt.trim(s).toString();
        boolean z = true;
        if (t.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            DshToolRegistry dshToolRegistry = this;
            if (StringsKt.startsWith$default(t, "{", false, 2, (Object) null)) {
                jSONArray = new JSONObject(t);
            } else if (StringsKt.startsWith$default(t, "[", false, 2, (Object) null)) {
                jSONArray = new JSONArray(t);
            } else {
                Object it = new JSONTokener(t).nextValue();
                if ((it instanceof String) && !StringsKt.startsWith$default(t, "\"", false, 2, (Object) null)) {
                    z = false;
                }
                jSONArray = z ? it : null;
            }
            obj = Result.constructor-impl(jSONArray);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }
}
