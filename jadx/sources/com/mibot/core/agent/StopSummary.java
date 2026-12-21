package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.ToolsKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StopSummary.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJZ\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011H\u0086@¢\u0006\u0002\u0010\u0013R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/StopSummary;", "", "writer", "Lcom/mibot/core/model/ChatModel;", "fallback", "timeoutMs", "", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/model/ChatModel;J)V", "summarize", "", "goal", "events", "", "Lcom/mibot/core/record/RunEvent;", "draft", "label", "Lkotlin/Function1;", "appLabel", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopSummary {
    public static final long DEFAULT_TIMEOUT_MS = 12000;
    private static final int DRAFT_CHARS = 1200;
    private static final int MAX_LINES = 60;
    private static final int MAX_READS = 2;
    private static final int MAX_REPLY = 1200;
    private static final int NOTE_CHARS = 120;
    private static final int READ_CHARS = 800;
    private static final String SITE_PREFIX = "网站 ";
    private final ChatModel fallback;
    private final long timeoutMs;
    private final ChatModel writer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("</?\\s*(request|actions|acceptance|progress|last_read|draft)\\s*>", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.mibot.core.agent.StopSummary$summarize$1, reason: invalid class name */
    /* JADX INFO: compiled from: StopSummary.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.StopSummary", f = "StopSummary.kt", i = {0, 0, 0, 0, 0}, l = {40}, m = "summarize", n = {"goal", "events", "draft", "label", "appLabel"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StopSummary.this.summarize(null, null, null, null, null, this);
        }
    }

    public StopSummary(ChatModel writer, ChatModel fallback, long timeoutMs) {
        this.writer = writer;
        this.fallback = fallback;
        this.timeoutMs = timeoutMs;
    }

    public /* synthetic */ StopSummary(ChatModel chatModel, ChatModel chatModel2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? DEFAULT_TIMEOUT_MS : j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object summarize$default(StopSummary stopSummary, String str, List list, String str2, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        Function1 function3;
        Function1 function4;
        if ((i & 8) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.mibot.core.agent.StopSummary$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return StopSummary.summarize$lambda$0((String) obj2);
                }
            };
        }
        if ((i & 16) == 0) {
            function4 = function2;
        } else {
            function4 = new Function1() { // from class: com.mibot.core.agent.StopSummary$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return StopSummary.summarize$lambda$1((String) obj2);
                }
            };
        }
        return stopSummary.summarize(str, list, str2, function3, function4, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object summarize(String goal, List<? extends RunEvent> list, String draft, Function1<? super String, String> function1, Function1<? super String, String> function2, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Function1<? super String, String> function3;
        Object objWithTimeoutOrNull;
        Function1<? super String, String> function4;
        List<? extends RunEvent> list2;
        String goal2;
        String draft2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                function3 = function1;
                String input = INSTANCE.facts(goal, list, draft, function3, function2);
                List messages = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(input)), Author.User));
                long j = this.timeoutMs;
                StopSummary$summarize$written$1 stopSummary$summarize$written$1 = new StopSummary$summarize$written$1(this, messages, null);
                anonymousClass1.L$0 = goal;
                anonymousClass1.L$1 = list;
                anonymousClass1.L$2 = draft;
                anonymousClass1.L$3 = function3;
                anonymousClass1.L$4 = function2;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, stopSummary$summarize$written$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function4 = function2;
                list2 = list;
                goal2 = goal;
                draft2 = draft;
                break;
                break;
            case 1:
                function4 = (Function1) anonymousClass1.L$4;
                Function1<? super String, String> function5 = (Function1) anonymousClass1.L$3;
                draft2 = (String) anonymousClass1.L$2;
                list2 = (List) anonymousClass1.L$1;
                goal2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                function3 = function5;
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String written = (String) objWithTimeoutOrNull;
        return written == null ? INSTANCE.plain(goal2, list2, draft2, function3, function4) : written;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summarize$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summarize$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: compiled from: StopSummary.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013JR\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017JR\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017J&\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002J&\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002J\u001e\u0010\u001e\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010 \u001a\u00020\u0007H\u0002J\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130\"2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0013H\u0002J\u0014\u0010,\u001a\u00020\u0013*\u00020\u00132\u0006\u0010 \u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/mibot/core/agent/StopSummary$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "MAX_REPLY", "", "MAX_LINES", "MAX_READS", "READ_CHARS", "NOTE_CHARS", "DRAFT_CHARS", "worthSaying", "", "events", "", "Lcom/mibot/core/record/RunEvent;", "draft", "", "facts", "goal", "label", "Lkotlin/Function1;", "appLabel", "plain", "where", "target", "placeOf", "SITE_PREFIX", "list", "items", "max", "notes", "", HelperHandoff.KEY_REASON, "argsJson", NotificationCompat.CATEGORY_PROGRESS, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/record/RunEvent$Progress;", "TAG", "Lkotlin/text/Regex;", "untag", "s", "clip", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean worthSaying(List<? extends RunEvent> events, String draft) {
            boolean z;
            Intrinsics.checkNotNullParameter(events, "events");
            List<? extends RunEvent> $this$any$iv = events;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        RunEvent it2 = (RunEvent) element$iv;
                        if ((it2 instanceof RunEvent.Activity) || ((it2 instanceof RunEvent.Criteria) && !(((RunEvent.Criteria) it2).getCriteria().isEmpty() && ((RunEvent.Criteria) it2).getProgress() == null))) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
            String str = draft;
            return !(str == null || StringsKt.isBlank(str));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String facts$default(Companion companion, String str, List list, String str2, Function1 function1, Function1 function2, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.facts$lambda$1((String) obj2);
                    }
                };
            }
            Function1 function3 = function1;
            if ((i & 16) != 0) {
                function2 = new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.facts$lambda$2((String) obj2);
                    }
                };
            }
            return companion.facts(str, list, str2, function3, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String facts$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String facts$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        public final String facts(String goal, List<? extends RunEvent> events, String draft, Function1<? super String, String> label, Function1<? super String, String> appLabel) {
            Object element$iv;
            String p0;
            RunEvent.Criteria it;
            label = label;
            Function1<? super String, String> appLabel2 = appLabel;
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(appLabel2, "appLabel");
            Map<Integer, String> mapNotes = notes(events);
            List lines = new ArrayList();
            Set said = new LinkedHashSet();
            String lastObserve = null;
            List<? extends RunEvent> $this$filterIsInstance$iv = events;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof RunEvent.Activity) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (RunEvent.Activity a : (List) destination$iv$iv) {
                String it2 = a.getTarget();
                String where = it2 != null ? StopSummary.INSTANCE.where(it2, appLabel2) : null;
                String[] strArr = new String[3];
                strArr[0] = label.invoke(a.getLabel());
                strArr[1] = where;
                String p1 = a.getTitle();
                if (p1 == null || StringsKt.isBlank(p1)) {
                    p1 = null;
                }
                strArr[2] = p1;
                String what = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                String[] strArr2 = new String[2];
                strArr2[0] = a.getOutward() && !a.getFailed() ? "对外发出" : null;
                strArr2[1] = a.getFailed() ? "没成功" : null;
                List tags = CollectionsKt.listOfNotNull((Object[]) strArr2);
                String line = "第 " + a.getStep() + " 步 " + what + (tags.isEmpty() ? "" : "(" + CollectionsKt.joinToString$default(tags, "、", null, null, 0, null, null, 62, null) + ")");
                if (!Intrinsics.areEqual(a.getKind(), "observe") || !Intrinsics.areEqual(line, lastObserve)) {
                    lastObserve = Intrinsics.areEqual(a.getKind(), "observe") ? line : null;
                    String str = mapNotes.get(Integer.valueOf(a.getStep()));
                    String note = (str == null || !said.add(Integer.valueOf(a.getStep()))) ? null : str;
                    lines.add(note == null ? line : line + " —— 用意:" + note);
                    appLabel2 = appLabel;
                }
            }
            List shown = lines.size() <= 60 ? lines : CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends String>) CollectionsKt.take(lines, 20), "…(中间省略 " + (lines.size() - 60) + " 件)…"), (Iterable) CollectionsKt.takeLast(lines, 40));
            List<? extends RunEvent> $this$filterIsInstance$iv2 = events;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
                if (element$iv$iv2 instanceof RunEvent.Observed) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable $this$filter$iv = (List) destination$iv$iv2;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv) {
                RunEvent.Observed it3 = (RunEvent.Observed) element$iv$iv3;
                Iterable $this$filter$iv2 = $this$filter$iv;
                if (Intrinsics.areEqual(it3.getKind(), ObsKind.Read.getWire()) && !StringsKt.isBlank(it3.getText())) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            Iterable $this$map$iv = CollectionsKt.takeLast((List) destination$iv$iv3, 2);
            int $i$f$map = 0;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv4.add(StopSummary.INSTANCE.clip(((RunEvent.Observed) item$iv$iv).getText(), 800));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                mapNotes = mapNotes;
            }
            List reads = (List) destination$iv$iv4;
            List<? extends RunEvent> $this$filterIsInstance$iv3 = events;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv4 : $this$filterIsInstance$iv3) {
                if (element$iv$iv4 instanceof RunEvent.Criteria) {
                    destination$iv$iv5.add(element$iv$iv4);
                }
            }
            List $this$lastOrNull$iv = (List) destination$iv$iv5;
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            do {
                if (!iterator$iv.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = iterator$iv.previous();
                it = (RunEvent.Criteria) element$iv;
            } while (!((it.getCriteria().isEmpty() && it.getProgress() == null) ? false : true));
            RunEvent.Criteria checkpoint = (RunEvent.Criteria) element$iv;
            StringBuilder $this$facts_u24lambda_u2415 = new StringBuilder();
            $this$facts_u24lambda_u2415.append("<request>\n").append(StopSummary.INSTANCE.untag(goal)).append("\n</request>\n\n");
            StringBuilder sbAppend = $this$facts_u24lambda_u2415.append("<actions>\n");
            Companion companion = StopSummary.INSTANCE;
            String strJoinToString$default = CollectionsKt.joinToString$default(shown, StringUtils.LF, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "(还没做任何操作)";
            }
            sbAppend.append(companion.untag(strJoinToString$default)).append("\n</actions>");
            if (checkpoint != null) {
                if (!checkpoint.getCriteria().isEmpty()) {
                    $this$facts_u24lambda_u2415.append("\n\n<acceptance>\n").append(StopSummary.INSTANCE.untag(CollectionsKt.joinToString$default(checkpoint.getCriteria(), StringUtils.LF, null, null, 0, null, null, 62, null))).append("\n</acceptance>");
                }
                RunEvent.Progress p = checkpoint.getProgress();
                if (p != null) {
                    $this$facts_u24lambda_u2415.append("\n\n<progress>\n").append(StopSummary.INSTANCE.untag(StopSummary.INSTANCE.progress(p))).append("\n</progress>");
                }
            }
            if (!reads.isEmpty()) {
                $this$facts_u24lambda_u2415.append("\n\n<last_read>\n").append(StopSummary.INSTANCE.untag(CollectionsKt.joinToString$default(reads, "\n----\n", null, null, 0, null, null, 62, null))).append("\n</last_read>");
            }
            if (draft != null && (p0 = StringsKt.trim((CharSequence) draft).toString()) != null) {
                String it4 = p0.length() > 0 ? p0 : null;
                if (it4 != null) {
                    $this$facts_u24lambda_u2415.append("\n\n<draft>\n").append(StopSummary.INSTANCE.untag(StopSummary.INSTANCE.clip(it4, 1200))).append("\n</draft>");
                }
            }
            return $this$facts_u24lambda_u2415.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String plain$default(Companion companion, String str, List list, String str2, Function1 function1, Function1 function2, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.plain$lambda$16((String) obj2);
                    }
                };
            }
            Function1 function3 = function1;
            if ((i & 16) != 0) {
                function2 = new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return StopSummary.Companion.plain$lambda$17((String) obj2);
                    }
                };
            }
            return companion.plain(str, list, str2, function3, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String plain$lambda$16(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String plain$lambda$17(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0101  */
        public final String plain(String goal, List<? extends RunEvent> events, String draft, final Function1<? super String, String> label, Function1<? super String, String> appLabel) {
            String it;
            int count$iv;
            Object element$iv;
            String p0;
            RunEvent.Criteria it2;
            boolean z;
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : events) {
                if (element$iv$iv instanceof RunEvent.Activity) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List acts = (List) destination$iv$iv;
            Map<Integer, String> mapNotes = notes(events);
            List lines = new ArrayList();
            List $this$mapNotNull$iv = acts;
            int $i$f$mapNotNull = 0;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it3 = $this$mapNotNull$iv.iterator();
            while (true) {
                it = null;
                if (!it3.hasNext()) {
                    break;
                }
                Object element$iv$iv$iv = it3.next();
                RunEvent.Activity a = (RunEvent.Activity) element$iv$iv$iv;
                String it4 = a.getTarget();
                if (it4 != null) {
                    it = StopSummary.INSTANCE.placeOf(it4, appLabel);
                }
                if (it != null) {
                    destination$iv$iv2.add(it);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv;
                $i$f$mapNotNull = $i$f$mapNotNull;
            }
            List<String> listDistinct = CollectionsKt.distinct((List) destination$iv$iv2);
            List $this$filter$iv = acts;
            int $i$f$filter = 0;
            Collection destination$iv$iv3 = new ArrayList();
            Iterator it5 = $this$filter$iv.iterator();
            while (true) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                int $i$f$filter2 = $i$f$filter;
                if (!it5.hasNext()) {
                    break;
                }
                Object element$iv$iv2 = it5.next();
                RunEvent.Activity it6 = (RunEvent.Activity) element$iv$iv2;
                if (!Intrinsics.areEqual(it6.getKind(), "observe") || it6.getFailed()) {
                    z = false;
                } else {
                    String title = it6.getTitle();
                    if (title == null || StringsKt.isBlank(title)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            }
            Iterable $this$map$iv = (List) destination$iv$iv3;
            int $i$f$map = 0;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                RunEvent.Activity it7 = (RunEvent.Activity) item$iv$iv;
                String[] strArr = new String[2];
                String t = it7.getTarget();
                strArr[0] = t != null ? StopSummary.INSTANCE.where(t, appLabel) : null;
                strArr[1] = it7.getTitle();
                destination$iv$iv4.add(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "的", null, null, 0, null, null, 62, null));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
            }
            List<String> listDistinct2 = CollectionsKt.distinct((List) destination$iv$iv4);
            List $this$filter$iv3 = acts;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                RunEvent.Activity it8 = (RunEvent.Activity) element$iv$iv3;
                Iterable $this$filter$iv4 = $this$filter$iv3;
                if ((Intrinsics.areEqual(it8.getKind(), "observe") || it8.getFailed() || it8.getOutward()) ? false : true) {
                    destination$iv$iv5.add(element$iv$iv3);
                }
                $this$filter$iv3 = $this$filter$iv4;
            }
            final Iterable $this$groupingBy$iv = (List) destination$iv$iv5;
            Map done = GroupingKt.eachCount(new Grouping<RunEvent.Activity, String>() { // from class: com.mibot.core.agent.StopSummary$Companion$plain$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<RunEvent.Activity> sourceIterator() {
                    return $this$groupingBy$iv.iterator();
                }

                @Override // kotlin.collections.Grouping
                public String keyOf(RunEvent.Activity element) {
                    RunEvent.Activity it9 = element;
                    return (String) label.invoke(it9.getLabel());
                }
            });
            Collection destination$iv$iv6 = new ArrayList();
            for (Object element$iv$iv4 : acts) {
                RunEvent.Activity it9 = (RunEvent.Activity) element$iv$iv4;
                if (it9.getOutward() && !it9.getFailed()) {
                    destination$iv$iv6.add(element$iv$iv4);
                }
            }
            List outward = (List) destination$iv$iv6;
            List $this$count$iv = acts;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv2 : $this$count$iv) {
                    if (((RunEvent.Activity) element$iv2).getFailed() && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int failed = count$iv;
            List<? extends RunEvent> $this$filterIsInstance$iv = events;
            Collection destination$iv$iv7 = new ArrayList();
            for (Object element$iv$iv5 : $this$filterIsInstance$iv) {
                Iterable $this$filterIsInstance$iv2 = $this$filterIsInstance$iv;
                if (element$iv$iv5 instanceof RunEvent.Criteria) {
                    destination$iv$iv7.add(element$iv$iv5);
                }
                $this$filterIsInstance$iv = $this$filterIsInstance$iv2;
            }
            List $this$lastOrNull$iv = (List) destination$iv$iv7;
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            do {
                if (!iterator$iv.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = iterator$iv.previous();
                it2 = (RunEvent.Criteria) element$iv;
            } while (!((it2.getCriteria().isEmpty() && it2.getProgress() == null) ? false : true));
            RunEvent.Criteria checkpoint = (RunEvent.Criteria) element$iv;
            if (!listDistinct.isEmpty()) {
                lines.add("去过:" + list(listDistinct, 4));
            }
            if (!listDistinct2.isEmpty()) {
                lines.add("看过:" + list(listDistinct2, 4));
            }
            if (!done.isEmpty()) {
                lines.add("做过:" + CollectionsKt.joinToString$default(done.entrySet(), "、", null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StopSummary.Companion.plain$lambda$28((Map.Entry) obj);
                    }
                }, 30, null));
            }
            if (checkpoint != null) {
                if (!checkpoint.getCriteria().isEmpty()) {
                    lines.add("验收:" + CollectionsKt.joinToString$default(checkpoint.getCriteria(), "；", null, null, 0, null, null, 62, null));
                }
                RunEvent.Progress p = checkpoint.getProgress();
                if (p != null) {
                    lines.add("已确认进度:" + StopSummary.INSTANCE.progress(p));
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (!outward.isEmpty()) {
                List $this$mapNotNull$iv2 = outward;
                int $i$f$mapNotNull2 = 0;
                Collection destination$iv$iv8 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                    RunEvent.Activity a2 = (RunEvent.Activity) element$iv$iv$iv2;
                    String it10 = a2.getTarget();
                    String strPlaceOf = it10 != null ? StopSummary.INSTANCE.placeOf(it10, appLabel) : null;
                    if (strPlaceOf != null) {
                        destination$iv$iv8.add(strPlaceOf);
                    }
                    $this$mapNotNull$iv2 = $this$mapNotNull$iv2;
                    $i$f$mapNotNull2 = $i$f$mapNotNull2;
                }
                List where = CollectionsKt.distinct((List) destination$iv$iv8);
                List $this$map$iv2 = outward;
                Collection destination$iv$iv9 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    destination$iv$iv9.add(Integer.valueOf(((RunEvent.Activity) item$iv$iv2).getStep()));
                }
                Iterable $this$mapNotNull$iv3 = CollectionsKt.distinct((List) destination$iv$iv9);
                Collection destination$iv$iv10 = new ArrayList();
                for (Object element$iv$iv$iv3 : $this$mapNotNull$iv3) {
                    Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
                    String str = mapNotes.get(Integer.valueOf(((Number) element$iv$iv$iv3).intValue()));
                    if (str != null) {
                        destination$iv$iv10.add(str);
                    }
                    $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
                }
                List<String> listDistinct3 = CollectionsKt.distinct((List) destination$iv$iv10);
                lines.add("对外发出了 " + outward.size() + " 次" + (where.isEmpty() ? "" : "(" + CollectionsKt.joinToString$default(where, "、", null, null, 0, null, null, 62, null) + ")") + (listDistinct3.isEmpty() ? "" : ":" + list(listDistinct3, 5)));
            }
            if (failed > 0) {
                lines.add("有 " + failed + " 步没成功");
            }
            if (draft != null && (p0 = StringsKt.trim((CharSequence) draft).toString()) != null) {
                it = p0.length() > 0 ? p0 : null;
                if (it != null) {
                    lines.add("停下时正在写:" + StopSummary.INSTANCE.clip(it, 200));
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            String head = acts.isEmpty() ? "已经停下,还没开始操作。" : "已经停下,停止前做了这些:";
            String body = CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.StopSummary$Companion$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StopSummary.Companion.plain$lambda$37((String) obj);
                }
            }, 30, null);
            String tail = checkpoint != null && checkpoint.getComplete() ? "「" + clip(StringsKt.trim((CharSequence) goal).toString(), 40) + "」已确认达到验收条件,但任务没有正常收尾。" : "「" + clip(StringsKt.trim((CharSequence) goal).toString(), 40) + "」还没做完的部分没有接着做。";
            Iterable $this$filter$iv5 = CollectionsKt.listOf((Object[]) new String[]{head, body, tail});
            Collection destination$iv$iv11 = new ArrayList();
            for (Object element$iv$iv6 : $this$filter$iv5) {
                if (((String) element$iv$iv6).length() > 0) {
                    destination$iv$iv11.add(element$iv$iv6);
                }
            }
            return CollectionsKt.joinToString$default((List) destination$iv$iv11, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$28(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String what = (String) entry.getKey();
            int n = ((Number) entry.getValue()).intValue();
            return n > 1 ? what + StringUtils.SPACE + n + " 次" : what;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence plain$lambda$37(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "- " + it;
        }

        private final String where(String target, Function1<? super String, String> appLabel) {
            String strInvoke;
            if (StringsKt.isBlank(target)) {
                strInvoke = null;
            } else if (StringsKt.startsWith$default(target, StopSummary.SITE_PREFIX, false, 2, (Object) null)) {
                strInvoke = StringsKt.trim((CharSequence) StringsKt.removePrefix(target, (CharSequence) StopSummary.SITE_PREFIX)).toString();
            } else {
                strInvoke = ToolsKt.getPACKAGE_NAME_RE().matches(target) ? appLabel.invoke(target) : target;
            }
            String it = strInvoke;
            String str = it;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            return strInvoke;
        }

        private final String placeOf(String target, Function1<? super String, String> appLabel) {
            if (StringsKt.startsWith$default(target, StopSummary.SITE_PREFIX, false, 2, (Object) null) || ToolsKt.getPACKAGE_NAME_RE().matches(target)) {
                return where(target, appLabel);
            }
            return null;
        }

        private final String list(List<String> items, int max) {
            String str;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(items, max), "、", null, null, 0, null, null, 62, null);
            if (items.size() > max) {
                str = " 等 " + items.size() + " 处";
            } else {
                str = "";
            }
            return strJoinToString$default + str;
        }

        private final Map<Integer, String> notes(List<? extends RunEvent> events) {
            Map out = new LinkedHashMap();
            List<? extends RunEvent> $this$filterIsInstance$iv = events;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof RunEvent.ModelReply) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (RunEvent.ModelReply r : (List) destination$iv$iv) {
                if (r.getActed() && r.getTool() != null) {
                    String string = StringsKt.trim((CharSequence) r.getText()).toString();
                    if (string.length() == 0) {
                        string = null;
                    }
                    String said = string;
                    if (said == null) {
                        said = reason(r.getArgsJson());
                    }
                    if (said != null) {
                        String p0 = said;
                        String it = !StringsKt.isBlank(p0) ? said : null;
                        if (it != null) {
                            out.put(Integer.valueOf(r.getStep()), StopSummary.INSTANCE.clip(StringsKt.replace$default(it, '\n', ' ', false, 4, (Object) null), 120));
                        }
                    }
                }
            }
            return out;
        }

        private final String reason(String argsJson) {
            Object objM13175constructorimpl;
            String contentOrNull;
            if (argsJson == null) {
                return null;
            }
            Companion companion = StopSummary.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
                JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) HelperHandoff.KEY_REASON) : null;
                objM13175constructorimpl = Result.m13175constructorimpl(jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JsonPrimitive jsonPrimitive = (JsonPrimitive) objM13175constructorimpl;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                return null;
            }
            return StringsKt.trim((CharSequence) contentOrNull).toString();
        }

        private final String progress(RunEvent.Progress p) {
            String count;
            String str = null;
            if (p.getDone() != null && p.getTotal() != null) {
                count = p.getDone() + "/" + p.getTotal();
            } else if (p.getDone() != null) {
                count = p.getDone() + " 件";
            } else {
                count = null;
            }
            String[] strArr = new String[3];
            String p0 = p.getName();
            if (StringsKt.isBlank(p0)) {
                p0 = null;
            }
            strArr[0] = p0;
            strArr[1] = count;
            String p1 = p.getBoundary();
            if (p1 != null && !StringsKt.isBlank(p1)) {
                str = p1;
            }
            strArr[2] = str;
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
        }

        private final String untag(String s) {
            return StopSummary.TAG.replace(s, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String clip(String $this$clip, int max) {
            if ($this$clip.length() <= max) {
                return $this$clip;
            }
            return StringsKt.take($this$clip, max) + ToolTextTail.ELLIPSIS;
        }
    }
}
