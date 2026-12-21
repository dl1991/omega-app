package com.mibot.core.agent;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObsForm;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.ReadTag;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: HistoryPruner.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002=>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001aJ4\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0004\u0012\u00020(0'J\"\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010*\u001a\u00020\tJ:\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000eH\u0002J.\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u00132\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000eH\u0002J\u0018\u00103\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J,\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\"\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u00109\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010;2\u0006\u00104\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006?"}, d2 = {"Lcom/mibot/core/agent/HistoryPruner;", "", "<init>", "()V", "OMITTED", "", "OMITTED_IMAGE", "olderImage", "imageId", "", "OMITTED_READ", "OBS_IDS", "BIG_RESULT_TOKENS", "BY_FORM", "", "Lcom/mibot/core/observation/ObsForm;", "Lcom/mibot/core/agent/HistoryPruner$Shrink;", "REFERENCE_VERBS", "", "Lcom/mibot/core/tool/Verb;", "INTERFACE_VERBS", "LONG_TEXT", "FULL_VERBS", "SCREEN", "OUTCOME", "LAST", "Lcom/mibot/core/agent/HistoryPruner$Cut;", "getLAST", "()Lcom/mibot/core/agent/HistoryPruner$Cut;", "prune", "", "Lcom/mibot/core/model/Message;", "input", "tools", "Lcom/mibot/core/tool/ToolIndex;", "cut", "shrinkOversized", "messages", "fits", "Lkotlin/Function1;", "", "limitImages", "maxImages", "shrinkMessage", "m", "names", ToolGroups.SCREENS, "shrinkResult", "Lcom/mibot/core/model/Part$ToolResult;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "verb", "withObsIds", "content", "shrinkRead", "callVerbs", "screenResults", "shrinkRecall", "shrinkScreen", "parse", "Lkotlinx/serialization/json/JsonObject;", "shrinkInterface", "Shrink", "Cut", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryPruner {
    public static final int BIG_RESULT_TOKENS = 1000;
    private static final int LONG_TEXT = 300;
    public static final String OBS_IDS = "obsIds";
    public static final String OMITTED = "(screen read earlier, omitted; read it again if needed)";
    public static final String OMITTED_IMAGE = "(old image omitted)";
    public static final String OMITTED_READ = "(content read earlier, omitted; read it again with nextOffset, path and so on if needed)";
    private static final String SCREEN = "screen";
    public static final HistoryPruner INSTANCE = new HistoryPruner();
    private static final Map<ObsForm, Shrink> BY_FORM = MapsKt.mapOf(TuplesKt.to(ObsForm.Interface, Shrink.Interface), TuplesKt.to(ObsForm.Page, Shrink.IfBig), TuplesKt.to(ObsForm.Command, Shrink.IfBig), TuplesKt.to(ObsForm.File, Shrink.IfBig), TuplesKt.to(ObsForm.Reply, Shrink.IfBig), TuplesKt.to(ObsForm.Fact, Shrink.IfBig), TuplesKt.to(ObsForm.Image, Shrink.IfBig), TuplesKt.to(ObsForm.UserSaid, Shrink.Never));
    private static final Set<Verb> REFERENCE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.KnowledgeSearch, Verb.KnowledgeRead, Verb.SkillSearch, Verb.SkillRead, Verb.MemorySearch});
    private static final Set<Verb> INTERFACE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Diagnose});
    private static final Set<Verb> FULL_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements});
    private static final Set<String> OUTCOME = SetsKt.setOf((Object[]) new String[]{"ok", "error", "message", "recoverable", "exitCode"});
    private static final Cut LAST = new Cut(1);

    private HistoryPruner() {
    }

    public final String olderImage(int imageId) {
        return "(earlier screen image omitted; to see it again use view_past_screens with ids [" + imageId + "])";
    }

    /* JADX INFO: compiled from: HistoryPruner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/agent/HistoryPruner$Shrink;", "", "<init>", "(Ljava/lang/String;I)V", "Interface", "IfBig", "Never", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Shrink {
        Interface,
        IfBig,
        Never;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Shrink> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HistoryPruner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/HistoryPruner$Cut;", "", "window", "", "<init>", "(I)V", "getWindow", "()I", "before", "rounds", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cut {
        private final int window;

        public static /* synthetic */ Cut copy$default(Cut cut, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cut.window;
            }
            return cut.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWindow() {
            return this.window;
        }

        public final Cut copy(int window) {
            return new Cut(window);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cut) && this.window == ((Cut) other).window;
        }

        public int hashCode() {
            return Integer.hashCode(this.window);
        }

        public String toString() {
            return "Cut(window=" + this.window + ")";
        }

        public Cut(int window) {
            this.window = window;
            if (!(this.window >= 1)) {
                throw new IllegalArgumentException("need window >= 1".toString());
            }
        }

        public final int getWindow() {
            return this.window;
        }

        public final int before(int rounds) {
            return RangesKt.coerceAtLeast(rounds - this.window, 0);
        }
    }

    public final Cut getLAST() {
        return LAST;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a A[LOOP:3: B:36:0x00f6->B:51:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x0148 A[SYNTHETIC] */
    public final List<Message> prune(List<Message> input, ToolIndex tools, Cut cut) {
        Integer anchor;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(cut, "cut");
        Iterable $this$filter$iv = CollectionsKt.getIndices(input);
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int i = num.intValue();
            if (input.get(i).getRole() == Role.Assistant) {
                Iterable $this$any$iv = input.get(i).getParts();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z5 = false;
                            break;
                        }
                        if (((Part) it.next()) instanceof Part.ToolCall) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (z4) {
                destination$iv$iv.add(num);
            }
        }
        List starts = (List) destination$iv$iv;
        int k = cut.before(starts.size());
        if (k == 0) {
            return input;
        }
        int line = ((Number) starts.get(k)).intValue();
        Map<String, Verb> mapCallVerbs = callVerbs(input, tools);
        Map<String, Boolean> mapScreenResults = screenResults(input);
        Iterable $this$lastOrNull$iv = RangesKt.until(0, line);
        Object last$iv = null;
        for (Object element$iv : $this$lastOrNull$iv) {
            Iterable $this$any$iv2 = input.get(((Number) element$iv).intValue()).getParts();
            if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                starts = starts;
                z = false;
            } else {
                Iterator it2 = $this$any$iv2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        starts = starts;
                        z = false;
                        break;
                    }
                    Iterator it3 = it2;
                    Part it4 = (Part) it2.next();
                    starts = starts;
                    if (it4 instanceof Part.ToolResult) {
                        if (CollectionsKt.contains(FULL_VERBS, mapCallVerbs.get(((Part.ToolResult) it4).getCallId()))) {
                            z2 = true;
                        } else {
                            z2 = true;
                            if (Intrinsics.areEqual((Object) mapScreenResults.get(((Part.ToolResult) it4).getCallId()), (Object) true)) {
                            }
                            if (z3) {
                                z = z2;
                                break;
                            }
                            it2 = it3;
                            starts = starts;
                        }
                        z3 = z2;
                        if (z3) {
                            z = z2;
                            break;
                        }
                        it2 = it3;
                        starts = starts;
                    } else {
                        z2 = true;
                    }
                    z3 = false;
                    if (z3) {
                        z = z2;
                        break;
                    }
                    it2 = it3;
                    starts = starts;
                }
            }
            if (z) {
                last$iv = element$iv;
            }
        }
        Integer anchor2 = (Integer) last$iv;
        List<Message> $this$mapIndexed$iv = input;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Message m = (Message) item$iv$iv;
            if (index$iv$iv >= line || (anchor2 != null && index$iv$iv == anchor2.intValue())) {
                anchor = anchor2;
            } else {
                anchor = anchor2;
                if (m.getAuthor() != Author.User) {
                    m = INSTANCE.shrinkMessage(m, mapCallVerbs, mapScreenResults);
                }
            }
            destination$iv$iv2.add(m);
            index$iv$iv = index$iv$iv2;
            anchor2 = anchor;
        }
        return (List) destination$iv$iv2;
    }

    public final List<Message> shrinkOversized(List<Message> messages, Function1<? super List<Message>, Boolean> fits) {
        boolean z;
        Function1<? super List<Message>, Boolean> fits2 = fits;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(fits2, "fits");
        List<Message> mutableList = CollectionsKt.toMutableList((Collection) messages);
        int size = mutableList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size;
                size--;
                if (fits2.invoke(mutableList).booleanValue()) {
                    break;
                }
                Message m = mutableList.get(i);
                if (m.getAuthor() != Author.User) {
                    Iterable $this$none$iv = m.getParts();
                    if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        Iterator it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                Part it2 = (Part) element$iv;
                                if ((it2 instanceof Part.ToolResult) && TokenEstimate.INSTANCE.of(((Part.ToolResult) it2).getContent()) > 1000) {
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
                    if (!z) {
                        Iterable $this$map$iv = m.getParts();
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            Part p = (Part) item$iv$iv;
                            if ((p instanceof Part.ToolResult) && TokenEstimate.INSTANCE.of(((Part.ToolResult) p).getContent()) > 1000) {
                                p = INSTANCE.withObsIds((Part.ToolResult) p, INSTANCE.shrinkRead(((Part.ToolResult) p).getContent()));
                            }
                            destination$iv$iv.add(p);
                            $this$map$iv = $this$map$iv;
                        }
                        mutableList.set(i, Message.copy$default(m, null, (List) destination$iv$iv, null, 5, null));
                    }
                }
                if (size < 0) {
                    break;
                }
                fits2 = fits;
            }
        }
        return mutableList;
    }

    public final List<Message> limitImages(List<Message> messages, int maxImages) {
        Message messageCopy$default;
        Iterable $this$map$iv;
        String strOlderImage;
        int count$iv;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (!(maxImages >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Iterator<T> it = messages.iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterable $this$count$iv = ((Message) it.next()).getParts();
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    Part it2 = (Part) element$iv;
                    if ((it2 instanceof Part.Image) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i += count$iv;
        }
        int excess = i - maxImages;
        if (excess <= 0) {
            return messages;
        }
        List<Message> $this$map$iv2 = messages;
        int i2 = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            Message m = (Message) item$iv$iv;
            if (m.getAuthor() == Author.User || excess <= 0) {
                messageCopy$default = m;
            } else {
                Iterable $this$map$iv3 = m.getParts();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, i2));
                for (Object item$iv$iv2 : $this$map$iv3) {
                    Part p = (Part) item$iv$iv2;
                    if (!(p instanceof Part.Image) || excess <= 0) {
                        $this$map$iv = $this$map$iv2;
                    } else {
                        excess--;
                        Integer screenshotId = ((Part.Image) p).getScreenshotId();
                        if (screenshotId != null) {
                            $this$map$iv = $this$map$iv2;
                            HistoryPruner historyPruner = INSTANCE;
                            int p0 = screenshotId.intValue();
                            strOlderImage = historyPruner.olderImage(p0);
                            if (strOlderImage == null) {
                            }
                            p = new Part.Text(strOlderImage);
                        } else {
                            $this$map$iv = $this$map$iv2;
                        }
                        strOlderImage = OMITTED_IMAGE;
                        p = new Part.Text(strOlderImage);
                    }
                    destination$iv$iv2.add(p);
                    $this$map$iv2 = $this$map$iv;
                }
                $this$map$iv2 = $this$map$iv2;
                List parts = (List) destination$iv$iv2;
                messageCopy$default = Intrinsics.areEqual(parts, m.getParts()) ? m : Message.copy$default(m, null, parts, null, 5, null);
            }
            destination$iv$iv.add(messageCopy$default);
            $this$map$iv2 = $this$map$iv2;
            i2 = 10;
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0045  */
    private final Message shrinkMessage(Message m, Map<String, ? extends Verb> names, Map<String, Boolean> screens) {
        Part.ToolResult toolResultShrinkResult;
        String strOlderImage;
        Iterable $this$map$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Part p = (Part) item$iv$iv;
            if (p instanceof Part.Image) {
                Integer screenshotId = ((Part.Image) p).getScreenshotId();
                if (screenshotId != null) {
                    HistoryPruner historyPruner = INSTANCE;
                    int p0 = screenshotId.intValue();
                    strOlderImage = historyPruner.olderImage(p0);
                    if (strOlderImage == null) {
                        strOlderImage = OMITTED_IMAGE;
                    }
                } else {
                    strOlderImage = OMITTED_IMAGE;
                }
                toolResultShrinkResult = new Part.Text(strOlderImage);
            } else {
                toolResultShrinkResult = p instanceof Part.ToolResult ? INSTANCE.shrinkResult((Part.ToolResult) p, names.get(((Part.ToolResult) p).getCallId()), screens) : p;
            }
            destination$iv$iv.add(toolResultShrinkResult);
        }
        List parts = (List) destination$iv$iv;
        return Intrinsics.areEqual(parts, m.getParts()) ? m : Message.copy$default(m, null, parts, null, 5, null);
    }

    private final Part.ToolResult shrinkResult(Part.ToolResult p, Verb verb, Map<String, Boolean> screens) {
        String content;
        Iterable $this$mapNotNull$iv = p.getReads();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ReadTag it = (ReadTag) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Shrink shrink = BY_FORM.get(it.getForm());
            if (shrink != null) {
                destination$iv$iv.add(shrink);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        Set ways = CollectionsKt.toSet((List) destination$iv$iv);
        if (ways.contains(Shrink.Never) || CollectionsKt.contains(REFERENCE_VERBS, verb)) {
            content = p.getContent();
        } else if (screens.containsKey(p.getCallId())) {
            content = shrinkScreen(p.getContent());
        } else if (ways.contains(Shrink.Interface) || CollectionsKt.contains(INTERFACE_VERBS, verb)) {
            content = shrinkInterface(p.getContent());
        } else if (verb == Verb.ViewPastScreens) {
            content = shrinkRecall(p.getContent());
        } else {
            content = TokenEstimate.INSTANCE.of(p.getContent()) > 1000 ? shrinkRead(p.getContent()) : p.getContent();
        }
        return Intrinsics.areEqual(content, p.getContent()) ? p : withObsIds(p, content);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    private final Part.ToolResult withObsIds(Part.ToolResult p, String content) {
        String withIds;
        JsonObject o;
        Iterable $this$map$iv = p.getReads();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReadTag it = (ReadTag) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(it.getObsId()));
        }
        List ids = CollectionsKt.distinct((List) destination$iv$iv);
        if (ids.isEmpty() || (o = parse(content)) == null) {
            withIds = content;
        } else {
            JsonObject jsonObject = o;
            List $this$map$iv2 = ids;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Number p0 = (Number) item$iv$iv2;
                destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p0));
            }
            String string = new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to(OBS_IDS, new JsonArray((List) destination$iv$iv2)))).toString();
            if (string == null) {
                withIds = content;
            } else {
                withIds = string;
            }
        }
        return Part.ToolResult.copy$default(p, null, withIds, false, null, 13, null);
    }

    private final String shrinkRead(String content) {
        JsonObject obj = parse(content);
        if (obj == null) {
            return OMITTED_READ;
        }
        JsonObject $this$mapValues$iv = obj;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String k = (String) entry.getKey();
            JsonElement v = (JsonElement) entry.getValue();
            boolean z = true;
            JsonObject obj2 = obj;
            if (!(v instanceof JsonPrimitive) ? v.toString().length() <= 300 : !((JsonPrimitive) v).getIsString() || ((JsonPrimitive) v).getContent().length() <= 300) {
                z = false;
            }
            if (z && !OUTCOME.contains(k)) {
                v = JsonElementKt.JsonPrimitive(OMITTED_READ);
            }
            destination$iv$iv.put(key, v);
            obj = obj2;
        }
        return new JsonObject(destination$iv$iv).toString();
    }

    private final Map<String, Verb> callVerbs(List<Message> messages, ToolIndex tools) {
        HashMap verbs = new HashMap();
        List<Message> $this$forEach$iv = messages;
        for (Object element$iv : $this$forEach$iv) {
            Message m = (Message) element$iv;
            Iterable $this$filterIsInstance$iv = m.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof Part.ToolCall) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (Object element$iv2 : (List) destination$iv$iv) {
                Part.ToolCall it = (Part.ToolCall) element$iv2;
                verbs.put(it.getId(), tools.verb(it.getName()));
                $this$forEach$iv = $this$forEach$iv;
            }
            $this$forEach$iv = $this$forEach$iv;
        }
        return verbs;
    }

    private final Map<String, Boolean> screenResults(List<Message> messages) {
        HashMap out = new HashMap();
        List<Message> $this$forEach$iv = messages;
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv.iterator();
        while (it.hasNext()) {
            Object element$iv = it.next();
            Message m = (Message) element$iv;
            Iterable $this$filterIsInstance$iv = m.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof Part.ToolResult) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                Iterator it2 = it;
                Object element$iv2 = element$iv;
                if (StringsKt.contains$default((CharSequence) ((Part.ToolResult) element$iv$iv2).getContent(), (CharSequence) "\"screen\":{", false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv2;
                it = it2;
                element$iv = element$iv2;
            }
            Iterable $this$forEach$iv3 = $this$forEach$iv;
            int $i$f$forEach3 = $i$f$forEach;
            Iterator it3 = it;
            for (Part.ToolResult r : (List) destination$iv$iv2) {
                JsonObject jsonObject = INSTANCE.parse(r.getContent());
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) SCREEN) : null;
                JsonObject it4 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (it4 != null) {
                    out.put(r.getCallId(), Boolean.valueOf(Intrinsics.areEqual(it4.get((Object) "full"), JsonElementKt.JsonPrimitive((Boolean) true))));
                }
            }
            $i$f$forEach = $i$f$forEach3;
            $this$forEach$iv = $this$forEach$iv3;
            it = it3;
        }
        return out;
    }

    private final String shrinkRecall(String content) {
        JsonObject obj = parse(content);
        if (obj == null) {
            return content;
        }
        Object obj2 = obj.get("screenshots");
        JsonArray shots = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (shots == null) {
            return content;
        }
        JsonArray $this$map$iv = shots;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement e = (JsonElement) item$iv$iv;
            JsonObject o = e instanceof JsonObject ? (JsonObject) e : null;
            if (o != null && o.containsKey((Object) "elementsText")) {
                e = new JsonObject(MapsKt.plus(o, TuplesKt.to("elementsText", JsonElementKt.JsonPrimitive(OMITTED))));
            }
            destination$iv$iv.add(e);
            shots = shots;
        }
        JsonArray small = new JsonArray((List) destination$iv$iv);
        return new JsonObject(MapsKt.plus(obj, TuplesKt.to("screenshots", small))).toString();
    }

    private final String shrinkScreen(String content) {
        JsonObject obj = parse(content);
        return obj == null ? content : new JsonObject(MapsKt.plus(obj, TuplesKt.to(SCREEN, JsonElementKt.JsonPrimitive(OMITTED)))).toString();
    }

    private final JsonObject parse(String content) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(content);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException e) {
            return null;
        }
    }

    private final String shrinkInterface(String content) {
        Map obj = parse(content);
        if (obj == null) {
            return content;
        }
        Map $this$mapValues$iv = obj;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String k = (String) entry.getKey();
            JsonElement v = (JsonElement) entry.getValue();
            boolean z = !(v instanceof JsonPrimitive) ? v.toString().length() <= 300 : !((JsonPrimitive) v).getIsString() || ((JsonPrimitive) v).getContent().length() <= 300;
            if (Intrinsics.areEqual(k, "elements") || Intrinsics.areEqual(k, "tree") || (z && !OUTCOME.contains(k))) {
                v = JsonElementKt.JsonPrimitive(OMITTED);
            }
            destination$iv$iv.put(key, v);
        }
        return new JsonObject(destination$iv$iv).toString();
    }
}
