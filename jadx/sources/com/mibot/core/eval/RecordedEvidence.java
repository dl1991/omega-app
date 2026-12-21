package com.mibot.core.eval;

import com.mibot.core.context.StepSummary;
import com.mibot.core.model.ModelCatalog;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.observation.Trust;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolInfo;
import com.mibot.core.tool.Verb;
import com.mibot.core.verify.EvidenceLedger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RecordedEvidence.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u0010\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\\\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\rH\u0002J\u0016\u0010\"\u001a\u0004\u0018\u00010\r*\u00020\u00162\u0006\u0010#\u001a\u00020\rH\u0002J\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007*\u00020\u00162\u0006\u0010#\u001a\u00020\rH\u0002R\u000e\u0010\u001d\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mibot/core/eval/RecordedEvidence;", "", "<init>", "()V", "ledger", "Lcom/mibot/core/verify/EvidenceLedger;", "events", "", "Lcom/mibot/core/record/RunEvent;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "restored", "typed", "", "e", "Lcom/mibot/core/record/RunEvent$ModelReply;", "legacy", "note", "", "l", "Lcom/mibot/core/record/RunEvent$ToolResult;", "r", "Lkotlinx/serialization/json/JsonObject;", "a", "labels", "", "written", "", "site", "TAKEOVER_STATE", "PAGE_CHANGING", "", "Lcom/mibot/core/tool/Verb;", "obj", "s", "k", "list", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordedEvidence {
    public static final RecordedEvidence INSTANCE = new RecordedEvidence();
    private static final Set<Verb> PAGE_CHANGING = SetsKt.setOf(new Verb[]{Verb.Tap, Verb.Back, Verb.PressKey, Verb.TypeText, Verb.Swipe, Verb.Interact, Verb.Script, Verb.OpenLink, Verb.LaunchApp, Verb.ShareText, Verb.ShowAlarms, Verb.AddCalendarEvent, Verb.SetWheel});
    private static final String TAKEOVER_STATE = "waiting_takeover";

    /* JADX INFO: compiled from: RecordedEvidence.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verb.values().length];
            try {
                iArr[Verb.Navigate.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Verb.ReadPage.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Verb.Tabs.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Verb.EvaluateJs.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Verb.SiteCommand.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Verb.Script.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Verb.Downloads.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[Verb.Capture.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[Verb.RunCommand.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[Verb.RunBundledScript.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[Verb.ReadFile.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[Verb.WriteFile.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[Verb.SearchFiles.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[Verb.ShareFile.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr[Verb.ListApps.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr[Verb.LaunchApp.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr[Verb.ShareText.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RecordedEvidence() {
    }

    public final EvidenceLedger ledger(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        List<? extends RunEvent> $this$any$iv = events;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                RunEvent.Observed observed = (RunEvent) element$iv;
                if ((observed instanceof RunEvent.Observed) && observed.getId() > 0) {
                    z = true;
                    break;
                }
            }
        }
        return z ? restored(events, tools) : legacy(events, tools);
    }

    private final EvidenceLedger restored(List<? extends RunEvent> events, ToolIndex tools) {
        EvidenceLedger l = new EvidenceLedger(0, 1, (DefaultConstructorMarker) null);
        Iterator<? extends RunEvent> it = events.iterator();
        while (it.hasNext()) {
            RunEvent.Observed observed = (RunEvent) it.next();
            if (observed instanceof RunEvent.ModelReply) {
                String p0 = typed((RunEvent.ModelReply) observed, tools);
                if (p0 != null) {
                    l.noteTyped(p0);
                }
            } else if (observed instanceof RunEvent.State) {
                if (Intrinsics.areEqual(((RunEvent.State) observed).getName(), TAKEOVER_STATE)) {
                    l.noteTakeover();
                }
            } else if ((observed instanceof RunEvent.Observed) && observed.getId() > 0) {
                l.restore(observed.observation());
            }
        }
        return l;
    }

    private final String typed(RunEvent.ModelReply e, ToolIndex tools) {
        String it;
        if (!e.getActed() || tools.verb(e.getTool()) != Verb.TypeText) {
            return null;
        }
        String argsJson = e.getArgsJson();
        if (argsJson == null) {
            argsJson = "";
        }
        JsonObject jsonObjectObj = obj(argsJson);
        if (jsonObjectObj == null || (it = s(jsonObjectObj, "text")) == null || Intrinsics.areEqual(it, "***")) {
            return null;
        }
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    private final EvidenceLedger legacy(List<? extends RunEvent> events, ToolIndex tools) {
        String p0;
        String head;
        JsonObject r;
        Pair pair;
        Pair title;
        EvidenceLedger l = new EvidenceLedger(0, 1, (DefaultConstructorMarker) null);
        Map args = new LinkedHashMap();
        Map labels = new LinkedHashMap();
        Set written = new LinkedHashSet();
        Pair title2 = null;
        Iterator<? extends RunEvent> it = events.iterator();
        String site = null;
        while (it.hasNext()) {
            RunEvent.ToolResult toolResult = (RunEvent) it.next();
            if (toolResult instanceof RunEvent.ModelReply) {
                if (((RunEvent.ModelReply) toolResult).getActed()) {
                    String argsJson = ((RunEvent.ModelReply) toolResult).getArgsJson();
                    if (argsJson == null) {
                        argsJson = "";
                    }
                    JsonObject a = obj(argsJson);
                    if (a == null) {
                        a = new JsonObject(MapsKt.emptyMap());
                    }
                    String it2 = ((RunEvent.ModelReply) toolResult).getTool();
                    if (it2 != null) {
                        args.put(it2, a);
                    }
                    if (tools.verb(((RunEvent.ModelReply) toolResult).getTool()) == Verb.TypeText && (p0 = s(a, "text")) != null) {
                        l.noteTyped(p0);
                    }
                }
            } else if (toolResult instanceof RunEvent.State) {
                if (Intrinsics.areEqual(((RunEvent.State) toolResult).getName(), TAKEOVER_STATE)) {
                    l.noteTakeover();
                }
            } else if (toolResult instanceof RunEvent.Observed) {
                Place place = ((RunEvent.Observed) toolResult).getPlace();
                boolean onSite = (place != null ? place.getKind() : null) == PlaceKind.Site;
                if (onSite) {
                    Place place2 = ((RunEvent.Observed) toolResult).getPlace();
                    site = place2 != null ? place2.getName() : null;
                }
                if (title2 == null) {
                    head = null;
                } else {
                    Pair pair2 = onSite ? title2 : null;
                    if (pair2 != null) {
                        head = (String) pair2.getFirst();
                    } else {
                        head = null;
                    }
                }
                l.add(Observation.copy$default(((RunEvent.Observed) toolResult).observation(), (ObsKind) null, (String) null, (String) null, (Place) null, head, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4079, (Object) null), ((RunEvent.Observed) toolResult).getStep(), ((RunEvent.Observed) toolResult).getAtMs());
            } else {
                if ((toolResult instanceof RunEvent.ToolResult) && (r = obj(toolResult.getResultJson())) != null) {
                    Verb verb = tools.verb(toolResult.getTool());
                    if (verb == Verb.Navigate || verb == Verb.ReadPage || verb == Verb.Tabs) {
                        String it3 = s(r, "title");
                        if (it3 == null) {
                            pair = null;
                        } else {
                            if (!Intrinsics.areEqual(r.get("ok"), JsonElementKt.JsonPrimitive(true))) {
                                it3 = null;
                            }
                            if (it3 != null) {
                                pair = TuplesKt.to(it3, Integer.valueOf(toolResult.getStep()));
                            } else {
                                pair = null;
                            }
                        }
                        title = pair;
                    } else {
                        title = CollectionsKt.contains(PAGE_CHANGING, verb) ? null : title2;
                    }
                    RunEvent.ToolResult toolResult2 = toolResult;
                    JsonObject jsonObject = (JsonObject) args.get(toolResult.getTool());
                    if (jsonObject == null) {
                        jsonObject = new JsonObject(MapsKt.emptyMap());
                    }
                    note(l, toolResult2, tools, r, jsonObject, labels, written, site);
                    title2 = title;
                }
            }
        }
        return l;
    }

    private final void note(EvidenceLedger l, RunEvent.ToolResult e, ToolIndex tools, JsonObject r, JsonObject a, Map<String, String> labels, Set<String> written, String site) {
        String tool;
        String it;
        String it2;
        String it3;
        String it4;
        String p;
        String it5;
        String p2;
        String it6;
        boolean ok = Intrinsics.areEqual(r.get("ok"), JsonElementKt.JsonPrimitive(true));
        ToolInfo toolInfo = tools.get(e.getTool());
        if (toolInfo == null || (tool = toolInfo.getName()) == null) {
            tool = e.getTool();
        }
        String name = tool;
        Verb verb = tools.verb(e.getTool());
        String str = "title";
        switch (verb == null ? -1 : WhenMappings.$EnumSwitchMapping$0[verb.ordinal()]) {
            case 1:
                if (ok) {
                    note$page(name, r, l, e);
                }
                Unit unit = Unit.INSTANCE;
                break;
            case 2:
                if (ok) {
                    String links = CollectionsKt.joinToString$default(list(r, "links"), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.RecordedEvidence$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return RecordedEvidence.note$lambda$8((JsonObject) obj);
                        }
                    }, 30, (Object) null);
                    Iterable $this$filter$iv = list(r, "images");
                    int $i$f$filter = 0;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        JsonObject it7 = (JsonObject) element$iv$iv;
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        int $i$f$filter2 = $i$f$filter;
                        String strS = INSTANCE.s(it7, "alt");
                        if (!(strS == null || StringsKt.isBlank(strS))) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                    }
                    String images = CollectionsKt.joinToString$default((List) destination$iv$iv, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.RecordedEvidence$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return RecordedEvidence.note$lambda$10((JsonObject) obj);
                        }
                    }, 30, (Object) null);
                    String[] strArr = new String[3];
                    String strS2 = s(r, "text");
                    strArr[0] = strS2 != null ? strS2 : "";
                    strArr[1] = links;
                    strArr[2] = images;
                    Iterable $this$filter$iv3 = CollectionsKt.listOf(strArr);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv3) {
                        String it8 = (String) element$iv$iv2;
                        if (!StringsKt.isBlank(it8)) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    String read = CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    if (!StringsKt.isBlank(read)) {
                        ObsKind obsKind = ObsKind.Read;
                        String strS3 = s(r, "url");
                        String strS4 = s(a, "offset");
                        if (strS4 == null) {
                            strS4 = "0";
                        }
                        String str2 = "网页正文(" + strS3 + ",从第 " + strS4 + " 字起)\n" + read;
                        String p0 = s(r, "url");
                        note$add$default(l, e, obsKind, str2, p0 != null ? Place.Companion.page(p0) : null, null, s(r, str), 32, null);
                    }
                    note$page(name, r, l, e);
                }
                Unit unit2 = Unit.INSTANCE;
                break;
            case 3:
                if (ok) {
                    List<JsonObject> $this$filter$iv4 = list(r, "tabs");
                    if ($this$filter$iv4.isEmpty()) {
                        $this$filter$iv4 = CollectionsKt.listOf(r);
                    }
                    int $i$f$filter3 = 0;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv3 : $this$filter$iv4) {
                        JsonObject it9 = (JsonObject) element$iv$iv3;
                        int $i$f$filter4 = $i$f$filter3;
                        String str3 = str;
                        if (INSTANCE.s(it9, str3) != null) {
                            destination$iv$iv3.add(element$iv$iv3);
                        }
                        str = str3;
                        $i$f$filter3 = $i$f$filter4;
                    }
                    List tabs = (List) destination$iv$iv3;
                    if (!tabs.isEmpty()) {
                        note$add$default(l, e, ObsKind.Fact, CollectionsKt.joinToString$default(tabs, "\n", name + ":\n", (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.RecordedEvidence$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return RecordedEvidence.note$lambda$15((JsonObject) obj);
                            }
                        }, 28, (Object) null), null, null, null, 112, null);
                    }
                }
                Unit unit3 = Unit.INSTANCE;
                break;
            case StepSummary.MAX_FACT_VALUES /* 4 */:
                if (ok && (it = s(r, "result")) != null) {
                    note$add$default(l, e, ObsKind.Read, "网页数据脚本的结果(" + (site == null ? "当前网页" : site) + ")\n" + it, site != null ? Place.Companion.site(site) : null, null, null, 96, null);
                }
                Unit unit4 = Unit.INSTANCE;
                break;
            case StepSummary.MAX_EARLIER_KINDS /* 5 */:
                if (ok && (it2 = s(r, "result")) != null) {
                    note$add$default(l, e, ObsKind.Read, "站点命令 " + INSTANCE.s(a, "name") + " 的结果(" + (site == null ? "当前网页" : site) + ")\n" + it2, site != null ? Place.Companion.site(site) : null, null, null, 96, null);
                }
                Unit unit5 = Unit.INSTANCE;
                break;
            case 6:
                String it10 = s(r, "result");
                if (it10 != null) {
                    if (Intrinsics.areEqual(it10, "null")) {
                        it10 = null;
                    }
                    if (it10 != null) {
                        note$add$default(l, e, ObsKind.Read, "页面脚本的结果(" + (site == null ? "当前网页" : site) + ")\n" + it10, site != null ? Place.Companion.site(site) : null, null, null, 96, null);
                    }
                }
                break;
            case 7:
                if (ok) {
                    Place list = list(r, "downloads");
                    Place place = ((Collection) list).isEmpty() ? null : list;
                    if (place != null) {
                        note$add$default(l, e, ObsKind.Read, CollectionsKt.joinToString$default((Iterable) place, "\n", "下载列表(文件名来自网页):\n", (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.RecordedEvidence$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return RecordedEvidence.note$lambda$27$lambda$26((JsonObject) obj);
                            }
                        }, 28, (Object) null), null, null, null, 112, null);
                    }
                }
                Unit unit6 = Unit.INSTANCE;
                break;
            case 8:
                if (ok && (it3 = s(r, "body")) != null) {
                    ObsKind obsKind2 = ObsKind.Read;
                    String str4 = "网络响应(" + INSTANCE.s(r, "url") + ",HTTP " + INSTANCE.s(r, "status") + ")\n" + it3;
                    String p1 = INSTANCE.s(r, "url");
                    note$add$default(l, e, obsKind2, str4, p1 != null ? Place.Companion.page(p1) : null, null, null, 96, null);
                }
                Unit unit7 = Unit.INSTANCE;
                break;
            case 9:
                String it11 = s(r, "output");
                if (it11 != null) {
                    ObsKind obsKind3 = ObsKind.Output;
                    String str5 = "退出码 " + INSTANCE.s(r, "exitCode") + ":\n" + it11;
                    Place.Companion companion = Place.Companion;
                    String strS5 = INSTANCE.s(a, "command");
                    note$add$default(l, e, obsKind3, str5, companion.command("run_command「" + ((String) (strS5 != null ? StringsKt.take(strS5, 200) : null)) + "」"), INSTANCE.s(a, "command"), null, 64, null);
                }
                break;
            case ModelCatalog.MAX_PAGES /* 10 */:
                String it12 = s(r, "output");
                if (it12 != null) {
                    ObsKind obsKind4 = ObsKind.Output;
                    String str6 = "退出码 " + INSTANCE.s(r, "exitCode") + ":\n" + it12;
                    Place.Companion companion2 = Place.Companion;
                    String strS6 = INSTANCE.s(a, "source");
                    if (strS6 == null) {
                        strS6 = INSTANCE.s(a, "skill");
                    }
                    Place placeCommand = companion2.command("run_bundled_script " + strS6 + "/" + INSTANCE.s(a, "script"));
                    JsonElement jsonElement = (JsonElement) a.get("args");
                    note$add$default(l, e, obsKind4, str6, placeCommand, jsonElement != null ? jsonElement.toString() : null, null, 64, null);
                }
                break;
            case 11:
                if (ok && !CollectionsKt.contains(written, s(r, "path")) && (it4 = s(r, "content")) != null) {
                    note$add$default(l, e, ObsKind.Output, it4, Place.Companion.file("read_file " + INSTANCE.s(r, "path")), null, null, 96, null);
                }
                Unit unit8 = Unit.INSTANCE;
                break;
            case 12:
                if (ok) {
                    String it13 = s(r, "path");
                    if (it13 != null) {
                        written.add(it13);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    note$add$default(l, e, ObsKind.Output, "write_file 写入 " + s(r, "path") + "(" + s(r, "bytesWritten") + " 字节,文件现为 " + s(r, "size") + " 字节)", null, null, null, 112, null);
                }
                Unit unit11 = Unit.INSTANCE;
                break;
            case 13:
                if (ok) {
                    List<JsonObject> list2 = list(r, "matches");
                    ObsKind obsKind5 = ObsKind.Output;
                    String strJoinToString$default = CollectionsKt.joinToString$default(list2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.eval.RecordedEvidence$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return RecordedEvidence.note$lambda$35$lambda$34((JsonObject) obj);
                        }
                    }, 30, (Object) null);
                    Place.Companion companion3 = Place.Companion;
                    String strS7 = INSTANCE.s(a, "pattern");
                    note$add$default(l, e, obsKind5, strJoinToString$default, companion3.command("search_files「" + ((String) (strS7 != null ? StringsKt.take(strS7, 100) : null)) + "」"), null, null, 96, null);
                }
                Unit unit12 = Unit.INSTANCE;
                break;
            case 14:
                if (ok) {
                    note$add$default(l, e, ObsKind.Output, "share_file 已存到 " + s(r, "savedAs"), null, null, null, 112, null);
                }
                Unit unit13 = Unit.INSTANCE;
                break;
            case StepSummary.MAX_PROGRESS /* 15 */:
                if (ok) {
                    Iterable $this$forEach$iv = list(r, "apps");
                    for (Object element$iv : $this$forEach$iv) {
                        JsonObject app = (JsonObject) element$iv;
                        String p3 = INSTANCE.s(app, "package");
                        if (p3 != null) {
                            String it14 = INSTANCE.s(app, "label");
                            if (it14 != null) {
                                labels.put(p3, it14);
                                Unit unit14 = Unit.INSTANCE;
                                Unit unit15 = Unit.INSTANCE;
                            }
                            Unit unit16 = Unit.INSTANCE;
                            Unit unit17 = Unit.INSTANCE;
                        }
                    }
                }
                Unit unit18 = Unit.INSTANCE;
                break;
            case 16:
                if (ok && (p = s(a, "package")) != null) {
                    ObsKind obsKind6 = ObsKind.Fact;
                    String it15 = labels.get(p);
                    if (it15 == null || (it5 = "(App 名字「" + it15 + "」)") == null) {
                        it5 = "";
                    }
                    note$add$default(l, e, obsKind6, name + " 打开了 " + p + it5, null, null, null, 112, null);
                }
                Unit unit19 = Unit.INSTANCE;
                break;
            case 17:
                if (ok && (p2 = s(a, "package")) != null) {
                    ObsKind obsKind7 = ObsKind.Fact;
                    String it16 = labels.get(p2);
                    if (it16 == null || (it6 = "(App 名字「" + it16 + "」)") == null) {
                        it6 = "";
                    }
                    note$add$default(l, e, obsKind7, name + " 打开了 " + p2 + " 的分享页(还没发出)" + it6, null, null, null, 112, null);
                }
                Unit unit20 = Unit.INSTANCE;
                break;
            default:
                Unit unit21 = Unit.INSTANCE;
                break;
        }
    }

    static /* synthetic */ Observation note$add$default(EvidenceLedger evidenceLedger, RunEvent.ToolResult toolResult, ObsKind obsKind, String str, Place place, String str2, String str3, int i, Object obj) {
        return note$add(evidenceLedger, toolResult, obsKind, str, (i & 16) != 0 ? null : place, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3);
    }

    private static final Observation note$add(EvidenceLedger $l, RunEvent.ToolResult $e, ObsKind kind, String text, Place place, String authored, String title) {
        return $l.add(new Observation(kind, text, (String) null, place, title, (List) null, (Trust) null, authored, (InputHints) null, 0, 0L, 0, 3940, (DefaultConstructorMarker) null), $e.getStep(), $e.getAtMs());
    }

    private static final Observation note$page(String name, JsonObject $r, EvidenceLedger $l, RunEvent.ToolResult $e) {
        String it;
        ObsKind obsKind = ObsKind.Fact;
        String strS = INSTANCE.s($r, "url");
        String strS2 = INSTANCE.s($r, "title");
        String str = "";
        if (strS2 == null) {
            strS2 = "";
        }
        String it2 = INSTANCE.s($r, "httpStatus");
        if (it2 != null && (it = ",HTTP 状态 " + it2) != null) {
            str = it;
        }
        return note$add$default($l, $e, obsKind, name + ":网址 " + strS + ",网页标题「" + strS2 + "」" + str, null, null, null, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$8(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "链接「" + INSTANCE.s(it, "text") + "」" + INSTANCE.s(it, "url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$10(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "图片「" + INSTANCE.s(it, "alt") + "」" + INSTANCE.s(it, "url");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$15(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "标签 " + INSTANCE.s(it, "tabId") + ":网址 " + INSTANCE.s(it, "url") + ",网页标题「" + INSTANCE.s(it, "title") + "」";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$27$lambda$26(JsonObject d) {
        JsonObject jsonObject = d;
        Intrinsics.checkNotNullParameter(jsonObject, "d");
        Iterable $this$mapNotNull$iv = CollectionsKt.listOf(new String[]{"file", "status", "bytes", "error"});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String k = (String) element$iv$iv$iv;
            String it = INSTANCE.s(jsonObject, k);
            String str = it != null ? k + "=" + it : null;
            if (str != null) {
                destination$iv$iv.add(str);
            }
            jsonObject = d;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$35$lambda$34(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.s(it, "file") + ":" + INSTANCE.s(it, "line") + ": " + INSTANCE.s(it, "text");
    }

    private final JsonObject obj(String s) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            RecordedEvidence recordedEvidence = this;
            JsonObject toJsonElement = Json.Default.parseToJsonElement(s);
            obj = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final String s(JsonObject $this$s, String k) {
        Object obj = $this$s.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final List<JsonObject> list(JsonObject $this$list, String k) {
        Object obj = $this$list.get(k);
        ArrayList arrayList = null;
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            Iterable $this$mapNotNull$iv = (Iterable) jsonArray;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
                JsonObject jsonObject2 = jsonObject instanceof JsonObject ? jsonObject : null;
                if (jsonObject2 != null) {
                    destination$iv$iv.add(jsonObject2);
                }
            }
            arrayList = (List) destination$iv$iv;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}
