package com.mibot.core.skills;

import com.mibot.core.gate.ConfirmationGate;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/skills/ActionDigest;", "", "<init>", "()V", "ELEMENT", "Lkotlin/text/Regex;", "CURRENT_APP", "CURRENT_SITE", "READS", "", "Lcom/mibot/core/tool/Verb;", "of", "", "Lcom/mibot/core/skills/ActionLine;", "events", "Lcom/mibot/core/record/RunEvent;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "maxLines", "", "render", "", "lines", "parse", "Lkotlinx/serialization/json/JsonObject;", "s", "unquote", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionDigest {
    public static final ActionDigest INSTANCE = new ActionDigest();
    private static final Regex ELEMENT = new Regex("\"ref\":\"(@e\\d+)\",\"role\":\"[^\"]*\",\"name\":(\"(?:[^\"\\\\]|\\\\.)*\")");
    private static final Regex CURRENT_APP = new Regex("\"currentApp\":\"([^\"]+)\"");
    private static final Regex CURRENT_SITE = new Regex("\"currentSite\":\"([^\"]+)\"");
    private static final Set<Verb> READS = SetsKt.setOf(new Verb[]{Verb.Observe, Verb.ListElements});

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(k = ConfirmationGate.MAX_STEPS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlaceKind.values().length];
            try {
                iArr[PlaceKind.Site.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PlaceKind.Page.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PlaceKind.App.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Verb.values().length];
            try {
                iArr2[Verb.LaunchApp.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Verb.ShareText.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Verb.PressKey.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[Verb.Navigate.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[Verb.Tabs.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[Verb.RunCommand.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[Verb.RunBundledScript.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[Verb.WriteFile.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[Verb.ShareFile.ordinal()] = 9;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr2[Verb.Upload.ordinal()] = 10;
            } catch (NoSuchFieldError e13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ActionDigest() {
    }

    public static /* synthetic */ List of$default(ActionDigest actionDigest, List list, ToolIndex toolIndex, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 60;
        }
        return actionDigest.of(list, toolIndex, i);
    }

    public final List<ActionLine> of(List<? extends RunEvent> events, ToolIndex tools, int maxLines) {
        JsonObject it;
        String it2;
        HashMap args;
        String target;
        String where;
        String it3;
        String p0;
        ActionDigest actionDigest = this;
        ToolIndex toolIndex = tools;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolIndex, "tools");
        HashMap args2 = new HashMap();
        Map mapEmptyMap = MapsKt.emptyMap();
        Object app = null;
        Object site = null;
        boolean onWeb = false;
        List out = new ArrayList();
        Iterator<? extends RunEvent> it4 = events.iterator();
        while (it4.hasNext()) {
            RunEvent.ToolResult toolResult = (RunEvent) it4.next();
            if (toolResult instanceof RunEvent.ModelReply) {
                String p1 = ((RunEvent.ModelReply) toolResult).getArgsJson();
                if (p1 != null && (it = actionDigest.parse(p1)) != null) {
                    args2.put(Integer.valueOf(((RunEvent.ModelReply) toolResult).getStep()), it);
                }
            } else if (toolResult instanceof RunEvent.Observed) {
                if (Intrinsics.areEqual(((RunEvent.Observed) toolResult).getKind(), ObsKind.Read.getWire())) {
                    Place place = ((RunEvent.Observed) toolResult).getPlace();
                    PlaceKind kind = place != null ? place.getKind() : null;
                    switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                        case 1:
                            site = ((RunEvent.Observed) toolResult).getPlace().getName();
                            onWeb = true;
                            continue;
                        case 2:
                            String it5 = UrlHost.INSTANCE.of(((RunEvent.Observed) toolResult).getPlace().getName());
                            if (it5 != null) {
                                site = it5;
                                onWeb = true;
                            }
                            break;
                        case ConfirmationGate.MAX_STEPS /* 3 */:
                            app = ((RunEvent.Observed) toolResult).getPlace().getName();
                            onWeb = false;
                            continue;
                    }
                }
            } else if (toolResult instanceof RunEvent.ToolResult) {
                Verb verb = toolIndex.verb(toolResult.getTool());
                if (CollectionsKt.contains(READS, verb)) {
                    Sequence $this$associate$iv = Regex.findAll$default(ELEMENT, toolResult.getResultJson(), 0, 2, (Object) null);
                    Map destination$iv$iv = new LinkedHashMap();
                    for (Object element$iv$iv : $this$associate$iv) {
                        MatchResult m = (MatchResult) element$iv$iv;
                        Sequence $this$associate$iv2 = $this$associate$iv;
                        Pair pair = TuplesKt.to(m.getGroupValues().get(1), INSTANCE.unquote((String) m.getGroupValues().get(2)));
                        destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                        $this$associate$iv = $this$associate$iv2;
                    }
                    MatchResult it6 = Regex.find$default(CURRENT_APP, toolResult.getResultJson(), 0, 2, (Object) null);
                    if (it6 != null) {
                        app = it6.getGroupValues().get(1);
                        onWeb = false;
                    }
                    MatchResult it7 = Regex.find$default(CURRENT_SITE, toolResult.getResultJson(), 0, 2, (Object) null);
                    if (it7 != null) {
                        site = it7.getGroupValues().get(1);
                        onWeb = true;
                        mapEmptyMap = destination$iv$iv;
                    } else {
                        mapEmptyMap = destination$iv$iv;
                    }
                } else {
                    MatchResult it8 = Regex.find$default(CURRENT_SITE, toolResult.getResultJson(), 0, 2, (Object) null);
                    if (it8 != null) {
                        site = it8.getGroupValues().get(1);
                        onWeb = true;
                    } else {
                        MatchResult it9 = Regex.find$default(CURRENT_APP, toolResult.getResultJson(), 0, 2, (Object) null);
                        if (it9 != null) {
                            app = it9.getGroupValues().get(1);
                            onWeb = false;
                        }
                    }
                }
                if (!CollectionsKt.contains(SkillDrafterKt.ACTION_VERBS, verb) || out.size() >= maxLines) {
                    actionDigest = this;
                    toolIndex = tools;
                    args2 = args2;
                } else {
                    JsonObject a = (JsonObject) args2.get(Integer.valueOf(toolResult.getStep()));
                    if ((verb == Verb.LaunchApp || verb == Verb.ShareText) && (it2 = of$arg(a, "package")) != null) {
                        app = it2;
                        onWeb = false;
                    }
                    if (verb != Verb.Navigate || (p0 = of$arg(a, "url")) == null) {
                        args = args2;
                    } else {
                        args = args2;
                        String it10 = UrlHost.INSTANCE.of(p0);
                        if (it10 != null) {
                            site = it10;
                            onWeb = true;
                        }
                    }
                    switch (verb == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verb.ordinal()]) {
                        case 1:
                        case 2:
                            target = of$arg(a, "package");
                            break;
                        case ConfirmationGate.MAX_STEPS /* 3 */:
                            String strOf$arg = of$arg(a, "key");
                            if (strOf$arg == null) {
                                strOf$arg = of$arg(a, "keys");
                            }
                            target = strOf$arg;
                            break;
                        case 4:
                            String p2 = of$arg(a, "url");
                            target = p2 != null ? UrlHost.INSTANCE.of(p2) : null;
                            break;
                        case 5:
                            target = of$arg(a, "action");
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            target = null;
                            break;
                        default:
                            String it11 = of$arg(a, "ref");
                            target = (it11 != null && (it3 = (String) mapEmptyMap.get(it11)) != null && !StringsKt.isBlank(it3)) ? it3 : null;
                            break;
                    }
                    JsonObject result = actionDigest.parse(toolResult.getResultJson());
                    JsonElement jsonElement = result != null ? (JsonElement) result.get("error") : null;
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    String error = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    if (onWeb) {
                        String it12 = (String) site;
                        where = it12 != null ? "网站 " + it12 : null;
                    } else {
                        where = (String) app;
                    }
                    out.add(new ActionLine(toolResult.getStep(), toolResult.getTool(), target, where, toolResult.getChanged(), error, verb == Verb.TypeText));
                    actionDigest = this;
                    toolIndex = tools;
                    args2 = args;
                }
            }
            actionDigest = this;
            toolIndex = tools;
            args2 = args2;
        }
        return out;
    }

    private static final String of$arg(JsonObject a, String k) {
        JsonElement jsonElement = a != null ? (JsonElement) a.get(k) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public final String render(List<ActionLine> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        return CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.skills.ActionDigest$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ActionDigest.render$lambda$17((ActionLine) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$17(ActionLine l) {
        Intrinsics.checkNotNullParameter(l, "l");
        StringBuilder $this$render_u24lambda_u2417_u24lambda_u2416 = new StringBuilder();
        $this$render_u24lambda_u2417_u24lambda_u2416.append(l.getStep()).append(". ").append(l.getTool());
        String it = l.getTarget();
        if (it != null) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 「").append(it).append("」");
        }
        if (l.getTyped()) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 输入 <输入内容>");
        }
        String it2 = l.getWhere();
        if (it2 != null) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 在 ").append(it2);
        }
        if (l.getError() != null) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 出错:").append(l.getError());
        } else if (Intrinsics.areEqual(l.getChanged(), true)) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 生效");
        } else if (Intrinsics.areEqual(l.getChanged(), false)) {
            $this$render_u24lambda_u2417_u24lambda_u2416.append(" 画面没变");
        }
        return $this$render_u24lambda_u2417_u24lambda_u2416.toString();
    }

    private final JsonObject parse(String s) {
        try {
            JsonObject toJsonElement = Json.Default.parseToJsonElement(s);
            if (toJsonElement instanceof JsonObject) {
                return toJsonElement;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private final String unquote(String s) {
        String contentOrNull;
        try {
            JsonPrimitive toJsonElement = Json.Default.parseToJsonElement(s);
            JsonPrimitive jsonPrimitive = toJsonElement instanceof JsonPrimitive ? toJsonElement : null;
            return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? "" : contentOrNull;
        } catch (Exception e) {
            return "";
        }
    }
}
