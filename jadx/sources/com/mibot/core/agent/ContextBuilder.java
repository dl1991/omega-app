package com.mibot.core.agent;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeEntry;
import com.mibot.core.knowledge.Link;
import com.mibot.core.knowledge.SiteCommandDecl;
import com.mibot.core.knowledge.SiteCommandFile;
import com.mibot.core.knowledge.Surface;
import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.tool.ToolGroups;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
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
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContextBuilder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u00039:;B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u008e\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00192\u001a\b\u0002\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u0019J\"\u0010\u0018\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\u001a2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0010J\u0016\u0010(\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010JH\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010\u00102\b\u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u0002032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0010J \u00105\u001a\u0002062\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00192\f\u00108\u001a\b\u0012\u0004\u0012\u0002060\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/mibot/core/agent/ContextBuilder;", "", "budget", "Lcom/mibot/core/agent/ContextBudget;", "zone", "Ljava/time/ZoneId;", "<init>", "(Lcom/mibot/core/agent/ContextBudget;Ljava/time/ZoneId;)V", "used", "", "Lcom/mibot/core/agent/ContextLayer;", "", "usedTotal", "injected", "", "Lkotlin/Pair;", "", "Lcom/mibot/core/knowledge/Surface;", RootControl.KEY_START, "Lcom/mibot/core/agent/ContextBuilder$Start;", MainScreenWatch.KEY_TASK, "priorTurns", Routes.MEMORY, "channel", "knowledge", "", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "knowledgeNote", "withLinks", "", "skillsIndex", "taskImages", "Lcom/mibot/core/model/Part;", ToolGroups.SCREENS, "Lcom/mibot/core/model/Message;", "e", AppsAfterTask.KEY_NOTE, "userScreen", "source", ChatSearchUnits.BODY, "notice", "text", "runtimeState", "Lcom/mibot/core/model/Part$Text;", "place", "Lcom/mibot/core/observation/Place;", "label", "siteMode", "step", "maxSteps", "nowMs", "", "userWords", "knowledgePiece", "Lcom/mibot/core/agent/ContextBuilder$Piece;", "fit", "pieces", "Start", "Piece", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextBuilder {
    public static final String CLIPPED_HINT = "…(truncated)";
    private static final String CLOSE = "</context>";
    public static final String COMMANDS_HEADER = "Site commands for this site (they run read-only on the current page; call one by name with web_run_site_command; if the page is not the right one, open that page first):";
    private static final int EXCERPT_CHARS = 60;
    public static final String LINKS_HEADER = "Pages phone_open_link can open directly (after opening one, look at the screen before acting):";
    private static final String OPEN = "<context kind=\"";
    private final ContextBudget budget;
    private final Set<Pair<String, Surface>> injected;
    private final Map<ContextLayer, Integer> used;
    private int usedTotal;
    private final ZoneId zone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<ContextLayer> PRIORITY = CollectionsKt.listOf((Object[]) new ContextLayer[]{ContextLayer.Task, ContextLayer.Knowledge, ContextLayer.Skills});
    private static final List<ContextKind> RANK = CollectionsKt.listOf((Object[]) new ContextKind[]{ContextKind.Memory, ContextKind.PriorTurns, ContextKind.AppKnowledge, ContextKind.SiteKnowledge, ContextKind.SkillsIndex});
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final List<String> WEEKDAYS = CollectionsKt.listOf((Object[]) new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"});

    /* JADX WARN: Multi-variable type inference failed */
    public ContextBuilder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ContextBuilder(ContextBudget budget, ZoneId zone) {
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.budget = budget;
        this.zone = zone;
        this.used = new LinkedHashMap();
        this.injected = new LinkedHashSet();
    }

    public /* synthetic */ ContextBuilder(ContextBudget contextBudget, ZoneId zoneId, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ContextBudget(0, null, 0, 0, 0, 31, null) : contextBudget, (i & 2) != 0 ? ZoneId.systemDefault() : zoneId);
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/mibot/core/agent/ContextBuilder$Start;", "", "messages", "", "Lcom/mibot/core/model/Message;", "knowledge", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getMessages", "()Ljava/util/List;", "getKnowledge", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Start {
        private final List<KnowledgeEntry> knowledge;
        private final List<Message> messages;

        public Start(List<Message> messages, List<KnowledgeEntry> knowledge) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(knowledge, "knowledge");
            this.messages = messages;
            this.knowledge = knowledge;
        }

        public final List<KnowledgeEntry> getKnowledge() {
            return this.knowledge;
        }

        public final List<Message> getMessages() {
            return this.messages;
        }
    }

    public final Start start(String task, String priorTurns, String memory, String channel, List<KnowledgeEntry> knowledge, String knowledgeNote, boolean withLinks, String skillsIndex, List<? extends Part> taskImages, List<Pair<String, String>> screens) {
        boolean z;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(knowledge, "knowledge");
        Intrinsics.checkNotNullParameter(knowledgeNote, "knowledgeNote");
        Intrinsics.checkNotNullParameter(taskImages, "taskImages");
        Intrinsics.checkNotNullParameter(screens, "screens");
        List pieces = new ArrayList();
        if (priorTurns != null) {
            pieces.add(new Piece(ContextKind.PriorTurns, "earlier turns of this conversation", null, priorTurns, null, Integer.MAX_VALUE, null, null, 212, null));
        }
        if (memory != null) {
            pieces.add(new Piece(ContextKind.Memory, Routes.MEMORY, null, memory, null, null, null, null, 244, null));
        }
        if (channel != null) {
            pieces.add(new Piece(ContextKind.Channel, "installed apps and websites", null, channel, null, null, null, null, 244, null));
        }
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : knowledge) {
            KnowledgeEntry it = (KnowledgeEntry) element$iv$iv;
            if (it.getBody() != null && this.injected.size() < this.budget.getMaxKnowledge() && this.injected.add(TuplesKt.to(it.getName(), it.getSurface()))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable fresh = (List) destination$iv$iv;
        Iterable $this$forEach$iv = fresh;
        for (Object element$iv : $this$forEach$iv) {
            pieces.add(knowledgePiece((KnowledgeEntry) element$iv, knowledgeNote, withLinks));
        }
        if (skillsIndex != null) {
            pieces.add(new Piece(ContextKind.SkillsIndex, "knowledge and skills index", null, skillsIndex, null, null, null, null, 244, null));
        }
        List<Piece> listFit = fit(pieces);
        int index$iv = 0;
        Iterator<Piece> it2 = listFit.iterator();
        while (true) {
            if (!it2.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it2.next();
            Piece it3 = (Piece) item$iv;
            List pieces2 = pieces;
            if ((it3.getKind() == ContextKind.PriorTurns || it3.getKind() == ContextKind.Memory) ? false : true) {
                break;
            }
            index$iv++;
            pieces = pieces2;
        }
        int it4 = index$iv;
        if (it4 < 0) {
            it4 = listFit.size();
        }
        List<Piece> $this$map$iv = listFit;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((Piece) item$iv$iv).message());
        }
        List messages = CollectionsKt.toMutableList(destination$iv$iv2);
        messages.add(it4, new Message(Role.User, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.Text(task)), (Iterable) taskImages), Author.User));
        int i = it4 + 1;
        List<Pair<String, String>> $this$map$iv2 = screens;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair pair = (Pair) item$iv$iv2;
            String source = (String) pair.component1();
            int at = it4;
            String body = (String) pair.component2();
            destination$iv$iv3.add(userScreen(source, body));
            it4 = at;
        }
        messages.addAll(i, (List) destination$iv$iv3);
        Iterable $this$filter$iv = fresh;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            KnowledgeEntry e = (KnowledgeEntry) element$iv$iv2;
            List<Piece> $this$any$iv = listFit;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                z = false;
            } else {
                Iterator it5 = $this$any$iv.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it5.next();
                    Iterable $this$any$iv2 = $this$any$iv;
                    if (((Piece) element$iv2).getEntry() == e) {
                        z = true;
                        break;
                    }
                    $this$any$iv = $this$any$iv2;
                }
            }
            if (z) {
                destination$iv$iv4.add(element$iv$iv2);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        List keptKnowledge = (List) destination$iv$iv4;
        return new Start(messages, keptKnowledge);
    }

    public final Message knowledge(KnowledgeEntry e, String note, boolean withLinks) {
        Piece piece;
        Intrinsics.checkNotNullParameter(note, "note");
        if (e == null || e.getBody() == null || this.injected.size() >= this.budget.getMaxKnowledge() || !this.injected.add(TuplesKt.to(e.getName(), e.getSurface())) || (piece = (Piece) CollectionsKt.firstOrNull((List) fit(CollectionsKt.listOf(knowledgePiece(e, note, withLinks))))) == null) {
            return null;
        }
        return piece.message();
    }

    public final Message userScreen(String source, String body) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(body, "body");
        return new Piece(ContextKind.UserScreen, source, null, body, null, null, null, null, 244, null).message();
    }

    public final Message notice(String source, String text) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Piece(ContextKind.Notice, source, null, text, null, null, null, null, 244, null).message();
    }

    public final Part.Text runtimeState(Place place, String label, String siteMode, int step, int maxSteps, long nowMs, String userWords) {
        String surface;
        String str;
        String steps;
        String it;
        if (place == null) {
            surface = "no screen or page read yet";
        } else if (place.getKind() != PlaceKind.Site) {
            if (label != null && !Intrinsics.areEqual(label, place.getName())) {
                surface = "app " + label + " (" + place.getName() + ")";
            } else {
                surface = "app " + place.getName();
            }
        } else {
            String name = place.getName();
            if (Intrinsics.areEqual(siteMode, "mobile")) {
                str = " (mobile version)";
            } else {
                str = Intrinsics.areEqual(siteMode, "desktop") ? " (desktop version)" : "";
            }
            surface = "website " + name + str;
        }
        if (maxSteps == Integer.MAX_VALUE) {
            steps = String.valueOf(step);
        } else {
            steps = step > maxSteps ? "used up (limit " + maxSteps + " steps)" : step + " of at most " + maxSteps;
        }
        ZonedDateTime at = Instant.ofEpochMilli(nowMs).atZone(this.zone);
        String time = TIME.format(at) + StringUtils.SPACE + ((Object) WEEKDAYS.get(at.getDayOfWeek().getValue() - 1));
        String it2 = (userWords == null || (it = INSTANCE.excerpt$core(userWords)) == null) ? null : "\nWrite to the user in the language of their latest message: \"" + it + "\"";
        String language = it2 != null ? it2 : "";
        return new Part.Text(INSTANCE.envelope(ContextKind.RuntimeState, "runtime", "Current place: " + surface + "\nStep: " + steps + "\nLocal time: " + time + language));
    }

    private final Piece knowledgePiece(KnowledgeEntry e, String note, boolean withLinks) {
        List<Link> links = e.getLinks();
        String it = null;
        if (!(withLinks && !links.isEmpty())) {
            links = null;
        }
        String strJoinToString$default = links != null ? CollectionsKt.joinToString$default(links, StringUtils.LF, "\n\nPages phone_open_link can open directly (after opening one, look at the screen before acting):\n", null, 0, null, new Function1() { // from class: com.mibot.core.agent.ContextBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.knowledgePiece$lambda$15((Link) obj);
            }
        }, 28, null) : null;
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        List<SiteCommandDecl> commands = e.getCommands();
        if (commands.isEmpty()) {
            commands = null;
        }
        String strJoinToString$default2 = commands != null ? CollectionsKt.joinToString$default(commands, StringUtils.LF, "\n\nSite commands for this site (they run read-only on the current page; call one by name with web_run_site_command; if the page is not the right one, open that page first):\n", null, 0, null, new Function1() { // from class: com.mibot.core.agent.ContextBuilder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.knowledgePiece$lambda$17((SiteCommandDecl) obj);
            }
        }, 28, null) : null;
        if (strJoinToString$default2 == null) {
            strJoinToString$default2 = "";
        }
        String links2 = strJoinToString$default + strJoinToString$default2;
        String it2 = (String) CollectionsKt.firstOrNull((List) e.getPackages());
        if (it2 == null) {
            it2 = (String) CollectionsKt.firstOrNull((List) e.getDomains());
        }
        String it3 = it2 != null ? ScheduledTaskDetailModel.CARD_SEPARATOR + it2 : null;
        if (it3 == null) {
            it3 = "";
        }
        ContextKind kind = e.getSurface() == Surface.Web ? ContextKind.SiteKnowledge : ContextKind.AppKnowledge;
        String str = e.getDisplay() + it3;
        String str2 = note.length() > 0 ? note : null;
        if (str2 != null) {
            String it4 = str2;
            it = it4 + StringUtils.LF;
        }
        String str3 = it == null ? "" : it;
        String body = e.getBody();
        return new Piece(kind, str, str3, body == null ? "" : body, links2, Integer.valueOf(this.budget.getKnowledgeItem()), ContextBuilderKt.KNOWLEDGE_TRUNCATED_HINT, e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence knowledgePiece$lambda$15(Link l) {
        String it;
        Intrinsics.checkNotNullParameter(l, "l");
        String name = l.getName();
        String uri = l.getUri();
        String it2 = l.getPackageName();
        if (it2 == null || (it = " (package " + it2 + ")") == null) {
            it = "";
        }
        return "- " + name + ": " + uri + it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence knowledgePiece$lambda$17(SiteCommandDecl it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SiteCommandFile.INSTANCE.line(it);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    private final List<Piece> fit(final List<Piece> pieces) {
        Piece fitted;
        Piece[] out = new Piece[pieces.size()];
        Iterable $this$filter$iv = CollectionsKt.getIndices(pieces);
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Integer next = it.next();
            int it2 = next.intValue();
            if (pieces.get(it2).getKind().getLayer() != ContextLayer.Runtime) {
                destination$iv$iv.add(next);
            }
        }
        List budgeted = CollectionsKt.sortedWith((List) destination$iv$iv, ComparisonsKt.compareBy(new Function1() { // from class: com.mibot.core.agent.ContextBuilder$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.fit$lambda$22(pieces, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.mibot.core.agent.ContextBuilder$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.fit$lambda$23(pieces, ((Integer) obj).intValue());
            }
        }));
        int size = pieces.size();
        for (int i = 0; i < size; i++) {
            if (!budgeted.contains(Integer.valueOf(i))) {
                out[i] = pieces.get(i);
            }
        }
        Iterator it3 = budgeted.iterator();
        while (it3.hasNext()) {
            int i2 = ((Number) it3.next()).intValue();
            Piece p = pieces.get(i2).capped();
            ContextLayer layer = p.getKind().getLayer();
            Integer num = this.budget.getLayers().get(layer);
            int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
            Integer num2 = this.used.get(layer);
            int allowance = Math.min(iIntValue - (num2 != null ? num2.intValue() : 0), this.budget.getTotal() - this.usedTotal);
            if (p.getSize() <= allowance) {
                fitted = p;
            } else if (p.getClip() != null && allowance - p.getFixed() >= this.budget.getMinKeep()) {
                fitted = p.clipTo(allowance);
            } else if (layer == ContextLayer.Task || p.getKind() == ContextKind.SkillsIndex) {
                fitted = p;
            } else {
                fitted = null;
            }
            if (fitted != null) {
                Map<ContextLayer, Integer> map = this.used;
                Integer num3 = this.used.get(layer);
                map.put(layer, Integer.valueOf((num3 != null ? num3.intValue() : 0) + fitted.getSize()));
                this.usedTotal += fitted.getSize();
                out[i2] = fitted;
            }
        }
        return ArraysKt.filterNotNull(out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable fit$lambda$22(List $pieces, int it) {
        return Integer.valueOf(PRIORITY.indexOf(((Piece) $pieces.get(it)).getKind().getLayer()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable fit$lambda$23(List $pieces, int it) {
        return Integer.valueOf(RANK.indexOf(((Piece) $pieces.get(it)).getKind()));
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\"\u001a\u00020\u0000J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\nJ\u0010\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0006\u0010'\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006)"}, d2 = {"Lcom/mibot/core/agent/ContextBuilder$Piece;", "", "kind", "Lcom/mibot/core/agent/ContextKind;", "source", "", "head", ChatSearchUnits.BODY, "tail", "clip", "", "hint", "entry", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "<init>", "(Lcom/mibot/core/agent/ContextKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/mibot/core/knowledge/KnowledgeEntry;)V", "getKind", "()Lcom/mibot/core/agent/ContextKind;", "getSource", "()Ljava/lang/String;", "getHead", "getBody", "getTail", "getClip", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHint", "getEntry", "()Lcom/mibot/core/knowledge/KnowledgeEntry;", "fixed", "getFixed", "()I", "size", "getSize", "capped", "clipTo", "n", "withBody", "b", "message", "Lcom/mibot/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Piece {
        private final String body;
        private final Integer clip;
        private final KnowledgeEntry entry;
        private final String head;
        private final String hint;
        private final ContextKind kind;
        private final String source;
        private final String tail;

        public Piece(ContextKind kind, String source, String head, String body, String tail, Integer clip, String hint, KnowledgeEntry entry) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(head, "head");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(tail, "tail");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.kind = kind;
            this.source = source;
            this.head = head;
            this.body = body;
            this.tail = tail;
            this.clip = clip;
            this.hint = hint;
            this.entry = entry;
        }

        public /* synthetic */ Piece(ContextKind contextKind, String str, String str2, String str3, String str4, Integer num, String str5, KnowledgeEntry knowledgeEntry, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(contextKind, str, (i & 4) != 0 ? "" : str2, str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? ContextBuilder.CLIPPED_HINT : str5, (i & 128) != 0 ? null : knowledgeEntry);
        }

        public final String getBody() {
            return this.body;
        }

        public final String getHead() {
            return this.head;
        }

        public final ContextKind getKind() {
            return this.kind;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTail() {
            return this.tail;
        }

        public final Integer getClip() {
            return this.clip;
        }

        public final KnowledgeEntry getEntry() {
            return this.entry;
        }

        public final String getHint() {
            return this.hint;
        }

        public final int getFixed() {
            return TokenEstimate.INSTANCE.of(this.head) + TokenEstimate.INSTANCE.of(this.tail);
        }

        public final int getSize() {
            return getFixed() + TokenEstimate.INSTANCE.of(this.body);
        }

        public final Piece capped() {
            if (this.clip == null || TokenEstimate.INSTANCE.of(this.body) <= this.clip.intValue()) {
                return this;
            }
            return withBody(TokenEstimate.INSTANCE.clip(this.body, this.clip.intValue(), StringUtils.LF + this.hint));
        }

        public final Piece clipTo(int n) {
            int room = n - getFixed();
            if (TokenEstimate.INSTANCE.of(this.body) <= room) {
                return this;
            }
            return withBody(TokenEstimate.INSTANCE.clip(this.body, room, StringUtils.LF + this.hint));
        }

        private final Piece withBody(String b) {
            return new Piece(this.kind, this.source, this.head, b, this.tail, this.clip, this.hint, this.entry);
        }

        public final Message message() {
            return new Message(Role.User, CollectionsKt.listOf(new Part.Text(ContextBuilder.INSTANCE.envelope(this.kind, this.source, this.head + this.body + this.tail))), Author.Mika);
        }
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0017J\u001e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mibot/core/agent/ContextBuilder$Companion;", "", "<init>", "()V", "COMMANDS_HEADER", "", "LINKS_HEADER", "CLIPPED_HINT", "OPEN", "CLOSE", "PRIORITY", "", "Lcom/mibot/core/agent/ContextLayer;", "RANK", "Lcom/mibot/core/agent/ContextKind;", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Ljava/time/format/DateTimeFormatter;", "EXCERPT_CHARS", "", "excerpt", "words", "excerpt$core", "WEEKDAYS", "envelope", "kind", "source", ChatSearchUnits.BODY, "kindOf", "m", "Lcom/mibot/core/model/Message;", "text", "withoutRuntimeState", "bodyOf", "sourceOf", "attr", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String excerpt$core(String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            String flat = new Regex("\\s+").replace(StringsKt.trim((CharSequence) words).toString(), StringUtils.SPACE);
            if (!(flat.length() > 0)) {
                flat = null;
            }
            if (flat == null) {
                return null;
            }
            if (flat.length() <= 60) {
                return flat;
            }
            return StringsKt.trimEnd((CharSequence) StringsKt.take(flat, 60)).toString() + ToolTextTail.ELLIPSIS;
        }

        public final String envelope(ContextKind kind, String source, String body) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(body, "body");
            return ContextBuilder.OPEN + kind.getWire() + "\" source=\"" + attr(source) + "\" trust=\"" + kind.getTrust().getLabel() + "\">\n" + StringsKt.replace$default(body, ContextBuilder.CLOSE, "<\\/context>", false, 4, (Object) null) + "\n</context>";
        }

        public final ContextKind kindOf(Message m) {
            String text;
            Intrinsics.checkNotNullParameter(m, "m");
            if (m.getRole() != Role.User) {
                return null;
            }
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) m.getParts());
            Part.Text text2 = objFirstOrNull instanceof Part.Text ? (Part.Text) objFirstOrNull : null;
            if (text2 == null || (text = text2.getText()) == null) {
                return null;
            }
            return kindOf(text);
        }

        public final ContextKind kindOf(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            if (!StringsKt.startsWith$default(text, ContextBuilder.OPEN, false, 2, (Object) null)) {
                return null;
            }
            ContextKind.Companion companion = ContextKind.INSTANCE;
            String strSubstring = text.substring(15);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return companion.ofWire(StringsKt.substringBefore$default(strSubstring, '\"', (String) null, 2, (Object) null));
        }

        public final Message withoutRuntimeState(Message m) {
            boolean z;
            Intrinsics.checkNotNullParameter(m, "m");
            Iterable $this$none$iv = m.getParts();
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        Part it2 = (Part) element$iv;
                        if ((it2 instanceof Part.Text) && ContextBuilder.INSTANCE.kindOf(((Part.Text) it2).getText()) == ContextKind.RuntimeState) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                return m;
            }
            Iterable $this$filterNot$iv = m.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                Part it3 = (Part) element$iv$iv;
                if (!((it3 instanceof Part.Text) && ContextBuilder.INSTANCE.kindOf(((Part.Text) it3).getText()) == ContextKind.RuntimeState)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return Message.copy$default(m, null, (List) destination$iv$iv, null, 5, null);
        }

        public final String bodyOf(Message m) {
            Intrinsics.checkNotNullParameter(m, "m");
            if (kindOf(m) == null) {
                return null;
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) m.getParts());
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.mibot.core.model.Part.Text");
            return StringsKt.removeSuffix(StringsKt.substringAfter$default(((Part.Text) objFirst).getText(), ">\n", (String) null, 2, (Object) null), (CharSequence) "\n</context>");
        }

        public final String sourceOf(Message m) {
            Intrinsics.checkNotNullParameter(m, "m");
            if (kindOf(m) == null) {
                return null;
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) m.getParts());
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.mibot.core.model.Part.Text");
            return StringsKt.substringBefore$default(StringsKt.substringAfter$default(((Part.Text) objFirst).getText(), " source=\"", (String) null, 2, (Object) null), '\"', (String) null, 2, (Object) null);
        }

        private final String attr(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(s, "\"", "'", false, 4, (Object) null), StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
        }
    }
}
