package com.openminis.app.mibot.groups;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJX\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102$\b\u0002\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupTurnRunner;", "", "backend", "Lcom/openminis/app/mibot/groups/GroupBackend;", "replyReserve", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lcom/openminis/app/mibot/groups/GroupBackend;ILkotlin/jvm/functions/Function0;)V", "run", "Lcom/openminis/app/mibot/groups/TurnResult;", "group", "Lcom/openminis/app/mibot/groups/GroupChat;", "members", "", "Lcom/openminis/app/mibot/groups/GroupBot;", "transcript", "Lcom/openminis/app/mibot/groups/GroupMessage;", "onReply", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/openminis/app/mibot/groups/GroupChat;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupTurnRunner {
    public static final int RANK_CONTEXT = 8;
    public static final int RANK_RESERVE = 300;
    public static final int REPLY_RESERVE = 800;
    public static final int SYSTEM_OVERHEAD = 200;
    private final GroupBackend backend;
    private final Function0<Long> now;
    private final int replyReserve;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupTurnRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GroupOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.groups.GroupTurnRunner", f = "GroupOrchestrator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {163, 186, 198}, m = "run", n = {"this", "members", "onReply", "byId", "history", "replies", "queue", "planned", "lastBot", "maxRounds", "budget", "used", "this", "members", "onReply", "byId", "history", "replies", "queue", "planned", HelperHandoff.KEY_REASON, GroupMessage.ROLE_BOT, "maxRounds", "budget", "used", "usedRanking", PageDialog.PROMPT, "this", "members", "onReply", "byId", "history", "replies", "queue", "planned", "lastSpeaker", HelperHandoff.KEY_REASON, GroupMessage.ROLE_BOT, NotificationCompat.CATEGORY_MESSAGE, "maxRounds", "budget", "used", "usedRanking"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3"})
    static final class C16031 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C16031(Continuation<? super C16031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupTurnRunner.this.run(null, null, null, null, this);
        }
    }

    public GroupTurnRunner(GroupBackend backend, int replyReserve, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(now, "now");
        this.backend = backend;
        this.replyReserve = replyReserve;
        this.now = now;
    }

    public /* synthetic */ GroupTurnRunner(GroupBackend groupBackend, int i, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(groupBackend, (i2 & 2) != 0 ? 800 : i, (i2 & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupTurnRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: GroupOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object run$default(GroupTurnRunner groupTurnRunner, GroupChat groupChat, List list, List list2, Function2 function2, Continuation continuation, int i, Object obj) {
        Function2 anonymousClass2;
        if ((i & 8) == 0) {
            anonymousClass2 = function2;
        } else {
            anonymousClass2 = new AnonymousClass2(null);
        }
        return groupTurnRunner.run(groupChat, list, list2, anonymousClass2, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:165|249|166|167|(1:169)(1:170)|(1:173)|(3:245|175|176)(3:181|182|183)|235|184|185|204|(1:206)(8:207|208|(3:210|(4:213|(1:256)(3:253|217|257)|254|211)|251)(1:218)|219|263|126|(2:129|(1:131)(1:132))(1:128)|(1:258)(2:135|(2:138|(2:140|261)(1:262))(2:259|137)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:152|231|153|154|229|155|156|241|157|158|239|159|160|161|162|(1:164)(12:165|249|166|167|(1:169)(1:170)|(1:173)|(3:245|175|176)(3:181|182|183)|235|184|185|204|(1:206)(8:207|208|(3:210|(4:213|(1:256)(3:253|217|257)|254|211)|251)(1:218)|219|263|126|(2:129|(1:131)(1:132))(1:128)|(1:258)(2:135|(2:138|(2:140|261)(1:262))(2:259|137))))) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:245|175|176) */
    /* JADX WARN: Code duplicated, block: B:113:0x0345  */
    /* JADX WARN: Code duplicated, block: B:119:0x035d  */
    /* JADX WARN: Code duplicated, block: B:120:0x035f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0362  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:131:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:132:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:140:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x040f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0411  */
    /* JADX WARN: Code duplicated, block: B:169:0x0482  */
    /* JADX WARN: Code duplicated, block: B:170:0x0485  */
    /* JADX WARN: Code duplicated, block: B:173:0x048a  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a2 A[Catch: Exception -> 0x0506, CancellationException -> 0x0511, TRY_ENTER, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x0511, Exception -> 0x0506, blocks: (B:166:0x046b, B:181:0x04a2), top: B:249:0x046b }] */
    /* JADX WARN: Code duplicated, block: B:202:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:206:0x0623 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:207:0x0624  */
    /* JADX WARN: Code duplicated, block: B:210:0x0643  */
    /* JADX WARN: Code duplicated, block: B:213:0x065b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0675  */
    /* JADX WARN: Code duplicated, block: B:245:0x048d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x066b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0655 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x03cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x06a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x02de  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ec  */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0494, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0495, code lost:
    
        r4 = r2;
        r2 = r0;
        r0 = r1;
        r1 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x049c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04fd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x04fe, code lost:
    
        r4 = r2;
        r2 = r0;
        r0 = r1;
        r1 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0506, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0507, code lost:
    
        r4 = r2;
        r2 = r0;
        r0 = r1;
        r1 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0511, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x051a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x051b, code lost:
    
        r4 = r37;
        r16 = r1;
        r19 = r11;
        r11 = r17;
        r5 = r16;
        r1 = r36;
        r32 = r2;
        r2 = r0;
        r0 = r18;
        r18 = r6;
        r6 = r10;
        r10 = r17;
        r17 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0539, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x053a, code lost:
    
        r4 = r37;
        r16 = r1;
        r19 = r11;
        r11 = r17;
        r5 = r16;
        r1 = r36;
        r32 = r2;
        r2 = r0;
        r0 = r18;
        r18 = r6;
        r6 = r10;
        r10 = r17;
        r17 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0555, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0556, code lost:
    
        r18 = r4;
        r4 = r37;
        r16 = r1;
        r19 = r11;
        r11 = r17;
        r5 = r16;
        r1 = r36;
        r32 = r2;
        r2 = r0;
        r0 = r18;
        r18 = r6;
        r6 = r10;
        r10 = r17;
        r17 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0573, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0574, code lost:
    
        r12 = r18;
        r18 = r4;
        r4 = r37;
        r16 = r1;
        r19 = r11;
        r11 = r17;
        r5 = r16;
        r1 = r36;
        r32 = r2;
        r2 = r0;
        r0 = r18;
        r18 = r6;
        r6 = r10;
        r10 = r17;
        r17 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:207:0x0624 -> B:208:0x063d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object run(GroupChat group, List<GroupBot> list, List<GroupMessage> list2, Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super TurnResult> continuation) {
        C16031 c16031;
        GroupTurnRunner groupTurnRunner;
        List<GroupBot> list3;
        Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function3;
        int maxRounds;
        Map byId;
        List<GroupMessage> mutableList;
        int used;
        Object obj;
        ArrayDeque queue;
        int i;
        Object $result;
        ArrayDeque planned;
        int budget;
        List replies;
        Object obj2;
        String lastBot;
        List<String> listRoundRobin;
        GroupTurnRunner groupTurnRunner2;
        int used2;
        ArrayDeque queue2;
        List<GroupBot> list4;
        Object objRank;
        RankResult r;
        String lastSpeaker;
        Continuation<? super TurnResult> continuation2;
        Object $result2;
        ArrayDeque queue3;
        List<GroupBot> list5;
        int i2;
        List<GroupMessage> list6;
        ArrayDeque planned2;
        int budget2;
        int used3;
        GroupTurnRunner groupTurnRunner3;
        Map byId2;
        StopReason reason;
        int used4;
        Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function4;
        List replies2;
        int i3;
        Iterable botIds;
        int prompt;
        int prompt2;
        GroupBot bot;
        StopReason reason2;
        List<GroupMessage> list7;
        Map byId3;
        Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function5;
        List<GroupBot> list8;
        Object $result3;
        GroupTurnRunner groupTurnRunner4;
        GroupMessage msg;
        Object $result4;
        int maxRounds2;
        GroupBot bot2;
        List<GroupBot> list9;
        Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function6;
        Object obj3;
        int maxRounds3;
        Map byId4;
        C16031 c16032;
        GroupTurnRunner groupTurnRunner5;
        List<GroupMessage> list10;
        int budget3;
        StopReason reason3;
        Object obj4;
        String lastSpeaker2;
        List<GroupMessage> list11;
        GroupBot bot3;
        int maxRounds4;
        ArrayDeque queue4;
        List replies3;
        StopReason reason4;
        ArrayDeque planned3;
        Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function7;
        List<GroupBot> list12;
        GroupMessage msg2;
        Object obj5;
        String lastSpeaker3;
        GroupTurnRunner groupTurnRunner6;
        int i4;
        Map byId5;
        Integer numBoxInt;
        int it;
        String str;
        boolean z;
        String next;
        Object obj6;
        GroupBot bot4;
        Continuation<? super TurnResult> continuation3 = continuation;
        if (continuation3 instanceof C16031) {
            c16031 = (C16031) continuation3;
            if ((c16031.label & Integer.MIN_VALUE) != 0) {
                c16031.label -= Integer.MIN_VALUE;
            } else {
                c16031 = new C16031(continuation3);
            }
        } else {
            c16031 = new C16031(continuation3);
        }
        C16031 c16033 = c16031;
        Object $result5 = c16033.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16033.label) {
            case 0:
                ResultKt.throwOnFailure($result5);
                groupTurnRunner = this;
                list3 = list;
                function3 = function2;
                maxRounds = RangesKt.coerceIn(group.getMaxRounds(), 1, 8);
                int budget4 = RangesKt.coerceAtLeast(group.getTokenBudget(), 1);
                List<GroupBot> $this$associateBy$iv = list3;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    destination$iv$iv.put(((GroupBot) element$iv$iv).getId(), element$iv$iv);
                }
                byId = destination$iv$iv;
                mutableList = CollectionsKt.toMutableList((Collection) list2);
                List replies4 = new ArrayList();
                used = 0;
                ListIterator<GroupMessage> listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object element$iv = listIterator.previous();
                        ListIterator<GroupMessage> listIterator2 = listIterator;
                        if (Intrinsics.areEqual(((GroupMessage) element$iv).getRole(), "user")) {
                            obj = element$iv;
                        } else {
                            listIterator = listIterator2;
                        }
                    } else {
                        obj = null;
                    }
                }
                GroupMessage groupMessage = (GroupMessage) obj;
                String userText = groupMessage != null ? groupMessage.getText() : null;
                if (userText == null) {
                    userText = "";
                }
                queue = new ArrayDeque(SpeakerSelection.INSTANCE.mentions(userText, list3));
                boolean explicit = !queue.isEmpty();
                i = 0;
                ArrayDeque planned4 = new ArrayDeque();
                if (explicit) {
                    $result = $result5;
                    planned = planned4;
                    budget = budget4;
                    replies = replies4;
                } else {
                    int $i$f$lastOrNull = list2.size();
                    ListIterator<GroupMessage> listIterator3 = list2.listIterator($i$f$lastOrNull);
                    while (true) {
                        if (listIterator3.hasPrevious()) {
                            Object element$iv2 = listIterator3.previous();
                            GroupMessage it2 = (GroupMessage) element$iv2;
                            ListIterator<GroupMessage> listIterator4 = listIterator3;
                            if (Intrinsics.areEqual(it2.getRole(), GroupMessage.ROLE_BOT) && !it2.getError()) {
                                obj2 = element$iv2;
                            } else {
                                listIterator3 = listIterator4;
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    GroupMessage groupMessage2 = (GroupMessage) obj2;
                    lastBot = groupMessage2 != null ? groupMessage2.getBotId() : null;
                    $result = $result5;
                    int pickCost = TokenEstimate.INSTANCE.of(CollectionsKt.takeLast(list2, 8)) + 300;
                    coroutine_suspended = coroutine_suspended;
                    if (list3.size() <= 1 || pickCost > budget4) {
                        coroutine_suspended = coroutine_suspended;
                        listRoundRobin = null;
                        planned = planned4;
                        budget = budget4;
                        replies = replies4;
                    } else {
                        JobKt.ensureActive(c16033.get$context());
                        try {
                            try {
                                GroupBackend groupBackend = groupTurnRunner.backend;
                                c16033.L$0 = groupTurnRunner;
                                c16033.L$1 = list3;
                                c16033.L$2 = function3;
                                c16033.L$3 = byId;
                                c16033.L$4 = mutableList;
                                c16033.L$5 = replies4;
                                c16033.L$6 = queue;
                                try {
                                    c16033.L$7 = planned4;
                                    c16033.L$8 = lastBot;
                                    c16033.I$0 = maxRounds;
                                    c16033.I$1 = budget4;
                                    c16033.I$2 = 0;
                                    try {
                                        c16033.label = 1;
                                        objRank = groupBackend.rank(list3, list2, maxRounds, c16033);
                                        coroutine_suspended = coroutine_suspended;
                                        if (objRank == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        groupTurnRunner2 = groupTurnRunner;
                                        used2 = 0;
                                        queue2 = queue;
                                        list4 = list3;
                                        budget = budget4;
                                        replies = replies4;
                                        planned = planned4;
                                        try {
                                            r = (RankResult) objRank;
                                        } catch (Exception e) {
                                            r = null;
                                        }
                                        if (r != null) {
                                            used2 += RangesKt.coerceAtLeast(r.getTokensUsed(), 0);
                                        }
                                        if (r != null || (botIds = r.getBotIds()) == null) {
                                            listRoundRobin = null;
                                        } else {
                                            Iterable $this$filterTo$iv$iv = botIds;
                                            Collection destination$iv$iv2 = new ArrayList();
                                            for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                                                if (byId.containsKey((String) element$iv$iv2)) {
                                                    destination$iv$iv2.add(element$iv$iv2);
                                                }
                                            }
                                            listRoundRobin = CollectionsKt.distinct((List) destination$iv$iv2);
                                            if (listRoundRobin == null) {
                                                listRoundRobin = null;
                                            } else if (!(!listRoundRobin.isEmpty())) {
                                                listRoundRobin = null;
                                            }
                                        }
                                        list3 = list4;
                                        queue = queue2;
                                        used = used2;
                                        groupTurnRunner = groupTurnRunner2;
                                    } catch (Exception e2) {
                                        groupTurnRunner2 = groupTurnRunner;
                                        used2 = 0;
                                        queue2 = queue;
                                        list4 = list3;
                                        budget = budget4;
                                        replies = replies4;
                                        planned = planned4;
                                        r = null;
                                        if (r != null) {
                                            used2 += RangesKt.coerceAtLeast(r.getTokensUsed(), 0);
                                        }
                                        if (r != null) {
                                            listRoundRobin = null;
                                        } else {
                                            listRoundRobin = null;
                                        }
                                        list3 = list4;
                                        queue = queue2;
                                        used = used2;
                                        groupTurnRunner = groupTurnRunner2;
                                        if (listRoundRobin != null) {
                                            i3 = 1;
                                        } else {
                                            i3 = 0;
                                        }
                                        if (listRoundRobin == null) {
                                            listRoundRobin = SpeakerSelection.INSTANCE.roundRobin(list3, lastBot, maxRounds);
                                        }
                                        planned.addAll(CollectionsKt.take(listRoundRobin, maxRounds));
                                        i = i3;
                                        lastSpeaker = null;
                                        continuation2 = continuation;
                                        $result2 = $result;
                                        Map map = byId;
                                        queue3 = queue;
                                        list5 = list3;
                                        i2 = i;
                                        list6 = mutableList;
                                        planned2 = planned;
                                        budget2 = maxRounds;
                                        used3 = budget;
                                        groupTurnRunner3 = groupTurnRunner;
                                        byId2 = map;
                                        List list13 = replies;
                                        reason = StopReason.DONE;
                                        used4 = used;
                                        function4 = function3;
                                        replies2 = list13;
                                        while (true) {
                                            if (queue3.isEmpty()) {
                                                str = (String) queue3.removeFirst();
                                            } else if (planned2.isEmpty()) {
                                                str = null;
                                            } else {
                                                str = (String) planned2.removeFirst();
                                            }
                                            if (str == null) {
                                                next = str;
                                                obj6 = coroutine_suspended;
                                                if (replies2.size() >= budget2) {
                                                    if (Intrinsics.areEqual(next, lastSpeaker)) {
                                                    }
                                                    coroutine_suspended = obj6;
                                                    budget2 = budget2;
                                                    groupTurnRunner3 = groupTurnRunner3;
                                                    list5 = list5;
                                                } else {
                                                    reason = StopReason.MAX_ROUNDS;
                                                }
                                            }
                                            if (i2 != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            return new TurnResult(replies2, reason, used4, z);
                                        }
                                    }
                                    break;
                                } catch (Exception e3) {
                                }
                            } catch (Exception e4) {
                                coroutine_suspended = coroutine_suspended;
                                groupTurnRunner2 = groupTurnRunner;
                                used2 = 0;
                                queue2 = queue;
                                list4 = list3;
                                budget = budget4;
                                replies = replies4;
                                planned = planned4;
                            }
                        } catch (CancellationException e5) {
                            throw e5;
                        }
                    }
                    if (listRoundRobin != null) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (listRoundRobin == null) {
                        listRoundRobin = SpeakerSelection.INSTANCE.roundRobin(list3, lastBot, maxRounds);
                    }
                    planned.addAll(CollectionsKt.take(listRoundRobin, maxRounds));
                    i = i3;
                }
                lastSpeaker = null;
                continuation2 = continuation;
                $result2 = $result;
                Map map2 = byId;
                queue3 = queue;
                list5 = list3;
                i2 = i;
                list6 = mutableList;
                planned2 = planned;
                budget2 = maxRounds;
                used3 = budget;
                groupTurnRunner3 = groupTurnRunner;
                byId2 = map2;
                List list14 = replies;
                reason = StopReason.DONE;
                used4 = used;
                function4 = function3;
                replies2 = list14;
                while (true) {
                    if (queue3.isEmpty()) {
                        str = (String) queue3.removeFirst();
                    } else if (planned2.isEmpty()) {
                        str = (String) planned2.removeFirst();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        next = str;
                        obj6 = coroutine_suspended;
                        if (replies2.size() >= budget2) {
                            if (Intrinsics.areEqual(next, lastSpeaker) && (bot4 = (GroupBot) byId2.get(next)) != null) {
                                int maxRounds5 = budget2;
                                StopReason reason5 = reason;
                                int prompt3 = TokenEstimate.INSTANCE.of(list6) + TokenEstimate.INSTANCE.of(bot4.getDescription()) + 200;
                                if (used4 + prompt3 + groupTurnRunner3.replyReserve > used3) {
                                    reason = StopReason.BUDGET;
                                } else {
                                    try {
                                        JobKt.ensureActive(c16033.get$context());
                                        GroupBackend groupBackend2 = groupTurnRunner3.backend;
                                        c16033.L$0 = groupTurnRunner3;
                                        c16033.L$1 = list5;
                                        c16033.L$2 = function4;
                                        c16033.L$3 = byId2;
                                        c16033.L$4 = list6;
                                        c16033.L$5 = replies2;
                                        c16033.L$6 = queue3;
                                        c16033.L$7 = planned2;
                                        reason2 = reason5;
                                        c16033.L$8 = reason2;
                                        c16033.L$9 = bot4;
                                        GroupTurnRunner groupTurnRunner7 = groupTurnRunner3;
                                        c16033.L$10 = null;
                                        c16033.L$11 = null;
                                        c16033.I$0 = maxRounds5;
                                        c16033.I$1 = used3;
                                        c16033.I$2 = used4;
                                        c16033.I$3 = i2;
                                        c16033.I$4 = prompt3;
                                        maxRounds5 = maxRounds5;
                                        c16033.label = 2;
                                        $result5 = groupBackend2.reply(bot4, list5, list6, c16033);
                                        List<GroupBot> list15 = list5;
                                        if ($result5 == obj6) {
                                            return obj6;
                                        }
                                        list8 = list15;
                                        function5 = function4;
                                        bot = bot4;
                                        coroutine_suspended = obj6;
                                        groupTurnRunner4 = groupTurnRunner7;
                                        byId3 = byId2;
                                        prompt = prompt3;
                                        prompt2 = maxRounds5;
                                        list7 = list6;
                                        $result3 = $result2;
                                        BotReply r2 = (BotReply) $result5;
                                        numBoxInt = Boxing.boxInt(r2.getTokensUsed());
                                        if (numBoxInt.intValue() > 0) {
                                            it = 1;
                                        } else {
                                            it = 0;
                                        }
                                        if (it == 0) {
                                            numBoxInt = null;
                                        }
                                        used4 += numBoxInt != null ? numBoxInt.intValue() : prompt + TokenEstimate.INSTANCE.of(r2.getText());
                                        $result4 = $result3;
                                        msg = new GroupMessage((String) null, GroupMessage.ROLE_BOT, bot.getId(), bot.getName(), StringsKt.trim((CharSequence) r2.getText()).toString(), groupTurnRunner4.now.invoke().longValue(), false, 65, (DefaultConstructorMarker) null);
                                        bot2 = bot;
                                        list9 = list8;
                                        list10 = list7;
                                        function6 = function5;
                                        maxRounds3 = used4;
                                        c16032 = c16033;
                                        groupTurnRunner5 = groupTurnRunner4;
                                        maxRounds2 = prompt2;
                                        obj3 = coroutine_suspended;
                                        byId4 = byId3;
                                        StopReason stopReason = reason2;
                                        budget3 = used3;
                                        reason3 = stopReason;
                                        list10.add(msg);
                                        replies2.add(msg);
                                        obj4 = obj3;
                                        lastSpeaker2 = bot2.getId();
                                        c16032.L$0 = groupTurnRunner5;
                                        c16032.L$1 = list9;
                                        c16032.L$2 = function6;
                                        c16032.L$3 = byId4;
                                        c16032.L$4 = list10;
                                        c16032.L$5 = replies2;
                                        c16032.L$6 = queue3;
                                        c16032.L$7 = planned2;
                                        c16032.L$8 = lastSpeaker2;
                                        c16032.L$9 = reason3;
                                        list11 = list10;
                                        GroupBot bot5 = bot2;
                                        c16032.L$10 = bot5;
                                        c16032.L$11 = msg;
                                        c16032.I$0 = maxRounds2;
                                        c16032.I$1 = budget3;
                                        c16032.I$2 = maxRounds3;
                                        c16032.I$3 = i2;
                                        bot3 = bot5;
                                        c16032.label = 3;
                                        maxRounds4 = maxRounds2;
                                        if (function6.invoke(msg, c16032) == obj4) {
                                            return obj4;
                                        }
                                        queue4 = queue3;
                                        replies3 = replies2;
                                        reason4 = reason3;
                                        used3 = budget3;
                                        planned3 = planned2;
                                        function7 = function6;
                                        list12 = list9;
                                        msg2 = msg;
                                        $result5 = $result4;
                                        obj5 = obj4;
                                        continuation3 = continuation2;
                                        lastSpeaker3 = lastSpeaker2;
                                        budget2 = maxRounds4;
                                        Map map3 = byId4;
                                        groupTurnRunner6 = groupTurnRunner5;
                                        c16033 = c16032;
                                        i4 = i2;
                                        byId5 = map3;
                                        if (!msg2.getError()) {
                                            for (String id : SpeakerSelection.INSTANCE.mentions(msg2.getText(), list12)) {
                                                if (Intrinsics.areEqual(id, bot3.getId()) && !queue4.contains(id)) {
                                                    queue4.addLast(id);
                                                }
                                            }
                                        }
                                        c16033 = c16033;
                                        list5 = list12;
                                        planned2 = planned3;
                                        replies2 = replies3;
                                        list6 = list11;
                                        ArrayDeque arrayDeque = queue4;
                                        lastSpeaker = lastSpeaker3;
                                        continuation2 = continuation3;
                                        $result2 = $result5;
                                        groupTurnRunner3 = groupTurnRunner6;
                                        coroutine_suspended = obj5;
                                        byId2 = byId5;
                                        i2 = i4;
                                        used4 = maxRounds3;
                                        function4 = function7;
                                        reason = reason4;
                                        queue3 = arrayDeque;
                                        if (queue3.isEmpty()) {
                                            str = (String) queue3.removeFirst();
                                        } else if (planned2.isEmpty()) {
                                            str = (String) planned2.removeFirst();
                                        } else {
                                            str = null;
                                        }
                                        if (str == null) {
                                            next = str;
                                            obj6 = coroutine_suspended;
                                            if (replies2.size() >= budget2) {
                                                reason = StopReason.MAX_ROUNDS;
                                            } else if (Intrinsics.areEqual(next, lastSpeaker)) {
                                            }
                                        }
                                    } catch (CancellationException e6) {
                                        throw e6;
                                    }
                                }
                            }
                            coroutine_suspended = obj6;
                            budget2 = budget2;
                            groupTurnRunner3 = groupTurnRunner3;
                            list5 = list5;
                        } else {
                            reason = StopReason.MAX_ROUNDS;
                        }
                    }
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new TurnResult(replies2, reason, used4, z);
                }
            case 1:
                used2 = c16033.I$2;
                budget = c16033.I$1;
                int maxRounds6 = c16033.I$0;
                String lastBot2 = (String) c16033.L$8;
                planned = (ArrayDeque) c16033.L$7;
                queue2 = (ArrayDeque) c16033.L$6;
                replies = (List) c16033.L$5;
                mutableList = (List) c16033.L$4;
                byId = (Map) c16033.L$3;
                function3 = (Function2) c16033.L$2;
                List<GroupBot> list16 = (List) c16033.L$1;
                groupTurnRunner2 = (GroupTurnRunner) c16033.L$0;
                try {
                    ResultKt.throwOnFailure($result5);
                    objRank = $result5;
                    lastBot = lastBot2;
                    list4 = list16;
                    $result = objRank;
                    maxRounds = maxRounds6;
                    coroutine_suspended = coroutine_suspended;
                    r = (RankResult) objRank;
                    while (true) {
                        if (queue3.isEmpty()) {
                            str = (String) queue3.removeFirst();
                        } else if (planned2.isEmpty()) {
                            str = (String) planned2.removeFirst();
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            next = str;
                            obj6 = coroutine_suspended;
                            if (replies2.size() >= budget2) {
                                if (Intrinsics.areEqual(next, lastSpeaker)) {
                                }
                                coroutine_suspended = obj6;
                                budget2 = budget2;
                                groupTurnRunner3 = groupTurnRunner3;
                                list5 = list5;
                            } else {
                                reason = StopReason.MAX_ROUNDS;
                            }
                        }
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new TurnResult(replies2, reason, used4, z);
                    }
                } catch (CancellationException e7) {
                    throw e7;
                } catch (Exception e8) {
                    lastBot = lastBot2;
                    list4 = list16;
                    $result = $result5;
                    maxRounds = maxRounds6;
                    coroutine_suspended = coroutine_suspended;
                    r = null;
                    if (r != null) {
                        used2 += RangesKt.coerceAtLeast(r.getTokensUsed(), 0);
                    }
                    if (r != null) {
                        listRoundRobin = null;
                    } else {
                        listRoundRobin = null;
                    }
                    list3 = list4;
                    queue = queue2;
                    used = used2;
                    groupTurnRunner = groupTurnRunner2;
                    if (listRoundRobin != null) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (listRoundRobin == null) {
                        listRoundRobin = SpeakerSelection.INSTANCE.roundRobin(list3, lastBot, maxRounds);
                    }
                    planned.addAll(CollectionsKt.take(listRoundRobin, maxRounds));
                    i = i3;
                    lastSpeaker = null;
                    continuation2 = continuation;
                    $result2 = $result;
                    Map map4 = byId;
                    queue3 = queue;
                    list5 = list3;
                    i2 = i;
                    list6 = mutableList;
                    planned2 = planned;
                    budget2 = maxRounds;
                    used3 = budget;
                    groupTurnRunner3 = groupTurnRunner;
                    byId2 = map4;
                    List list17 = replies;
                    reason = StopReason.DONE;
                    used4 = used;
                    function4 = function3;
                    replies2 = list17;
                    while (true) {
                        if (queue3.isEmpty()) {
                            str = (String) queue3.removeFirst();
                        } else if (planned2.isEmpty()) {
                            str = (String) planned2.removeFirst();
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            next = str;
                            obj6 = coroutine_suspended;
                            if (replies2.size() >= budget2) {
                                if (Intrinsics.areEqual(next, lastSpeaker)) {
                                }
                                coroutine_suspended = obj6;
                                budget2 = budget2;
                                groupTurnRunner3 = groupTurnRunner3;
                                list5 = list5;
                            } else {
                                reason = StopReason.MAX_ROUNDS;
                            }
                        }
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new TurnResult(replies2, reason, used4, z);
                    }
                }
                if (r != null) {
                    used2 += RangesKt.coerceAtLeast(r.getTokensUsed(), 0);
                }
                if (r != null) {
                    listRoundRobin = null;
                } else {
                    listRoundRobin = null;
                }
                list3 = list4;
                queue = queue2;
                used = used2;
                groupTurnRunner = groupTurnRunner2;
                if (listRoundRobin != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (listRoundRobin == null) {
                    listRoundRobin = SpeakerSelection.INSTANCE.roundRobin(list3, lastBot, maxRounds);
                }
                planned.addAll(CollectionsKt.take(listRoundRobin, maxRounds));
                i = i3;
                lastSpeaker = null;
                continuation2 = continuation;
                $result2 = $result;
                Map map5 = byId;
                queue3 = queue;
                list5 = list3;
                i2 = i;
                list6 = mutableList;
                planned2 = planned;
                budget2 = maxRounds;
                used3 = budget;
                groupTurnRunner3 = groupTurnRunner;
                byId2 = map5;
                List list18 = replies;
                reason = StopReason.DONE;
                used4 = used;
                function4 = function3;
                replies2 = list18;
            case 2:
                prompt = c16033.I$4;
                i2 = c16033.I$3;
                used4 = c16033.I$2;
                used3 = c16033.I$1;
                prompt2 = c16033.I$0;
                bot = (GroupBot) c16033.L$9;
                reason2 = (StopReason) c16033.L$8;
                planned2 = (ArrayDeque) c16033.L$7;
                queue3 = (ArrayDeque) c16033.L$6;
                replies2 = (List) c16033.L$5;
                list7 = (List) c16033.L$4;
                byId3 = (Map) c16033.L$3;
                function5 = (Function2) c16033.L$2;
                List<GroupBot> list19 = (List) c16033.L$1;
                GroupTurnRunner groupTurnRunner8 = (GroupTurnRunner) c16033.L$0;
                try {
                    ResultKt.throwOnFailure($result5);
                    continuation2 = continuation3;
                    $result3 = $result5;
                    list8 = list19;
                    groupTurnRunner4 = groupTurnRunner8;
                } catch (CancellationException e9) {
                    throw e9;
                } catch (Exception e10) {
                    Exception e11 = e10;
                    list8 = list19;
                    GroupTurnRunner groupTurnRunner9 = groupTurnRunner8;
                    int used5 = used4 + prompt;
                    String id2 = bot.getId();
                    String name = bot.getName();
                    String message = e11.getMessage();
                    if (message == null) {
                        message = e11.getClass().getSimpleName();
                    }
                    String str2 = message;
                    Intrinsics.checkNotNull(str2);
                    msg = new GroupMessage((String) null, GroupMessage.ROLE_BOT, id2, name, str2, groupTurnRunner9.now.invoke().longValue(), true, 1, (DefaultConstructorMarker) null);
                    continuation2 = continuation3;
                    $result4 = $result5;
                    maxRounds2 = prompt2;
                    bot2 = bot;
                    list9 = list8;
                    function6 = function5;
                    obj3 = coroutine_suspended;
                    maxRounds3 = used5;
                    byId4 = byId3;
                    c16032 = c16033;
                    groupTurnRunner5 = groupTurnRunner9;
                    list10 = list7;
                    StopReason stopReason2 = reason2;
                    budget3 = used3;
                    reason3 = stopReason2;
                    list10.add(msg);
                    replies2.add(msg);
                    obj4 = obj3;
                    lastSpeaker2 = bot2.getId();
                    c16032.L$0 = groupTurnRunner5;
                    c16032.L$1 = list9;
                    c16032.L$2 = function6;
                    c16032.L$3 = byId4;
                    c16032.L$4 = list10;
                    c16032.L$5 = replies2;
                    c16032.L$6 = queue3;
                    c16032.L$7 = planned2;
                    c16032.L$8 = lastSpeaker2;
                    c16032.L$9 = reason3;
                    list11 = list10;
                    GroupBot bot6 = bot2;
                    c16032.L$10 = bot6;
                    c16032.L$11 = msg;
                    c16032.I$0 = maxRounds2;
                    c16032.I$1 = budget3;
                    c16032.I$2 = maxRounds3;
                    c16032.I$3 = i2;
                    bot3 = bot6;
                    c16032.label = 3;
                    maxRounds4 = maxRounds2;
                    if (function6.invoke(msg, c16032) == obj4) {
                        return obj4;
                    }
                    queue4 = queue3;
                    replies3 = replies2;
                    reason4 = reason3;
                    used3 = budget3;
                    planned3 = planned2;
                    function7 = function6;
                    list12 = list9;
                    msg2 = msg;
                    $result5 = $result4;
                    obj5 = obj4;
                    continuation3 = continuation2;
                    lastSpeaker3 = lastSpeaker2;
                    budget2 = maxRounds4;
                    Map map6 = byId4;
                    groupTurnRunner6 = groupTurnRunner5;
                    c16033 = c16032;
                    i4 = i2;
                    byId5 = map6;
                    if (!msg2.getError()) {
                        while (r1.hasNext()) {
                            if (Intrinsics.areEqual(id, bot3.getId())) {
                            }
                        }
                    }
                    c16033 = c16033;
                    list5 = list12;
                    planned2 = planned3;
                    replies2 = replies3;
                    list6 = list11;
                    ArrayDeque arrayDeque2 = queue4;
                    lastSpeaker = lastSpeaker3;
                    continuation2 = continuation3;
                    $result2 = $result5;
                    groupTurnRunner3 = groupTurnRunner6;
                    coroutine_suspended = obj5;
                    byId2 = byId5;
                    i2 = i4;
                    used4 = maxRounds3;
                    function4 = function7;
                    reason = reason4;
                    queue3 = arrayDeque2;
                    while (true) {
                        if (queue3.isEmpty()) {
                            str = (String) queue3.removeFirst();
                        } else if (planned2.isEmpty()) {
                            str = (String) planned2.removeFirst();
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            next = str;
                            obj6 = coroutine_suspended;
                            if (replies2.size() >= budget2) {
                                if (Intrinsics.areEqual(next, lastSpeaker)) {
                                }
                                coroutine_suspended = obj6;
                                budget2 = budget2;
                                groupTurnRunner3 = groupTurnRunner3;
                                list5 = list5;
                            } else {
                                reason = StopReason.MAX_ROUNDS;
                            }
                        }
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return new TurnResult(replies2, reason, used4, z);
                    }
                }
                BotReply r3 = (BotReply) $result5;
                numBoxInt = Boxing.boxInt(r3.getTokensUsed());
                if (numBoxInt.intValue() > 0) {
                    it = 1;
                } else {
                    it = 0;
                }
                if (it == 0) {
                    numBoxInt = null;
                }
                used4 += numBoxInt != null ? numBoxInt.intValue() : prompt + TokenEstimate.INSTANCE.of(r3.getText());
                $result4 = $result3;
                msg = new GroupMessage((String) null, GroupMessage.ROLE_BOT, bot.getId(), bot.getName(), StringsKt.trim((CharSequence) r3.getText()).toString(), groupTurnRunner4.now.invoke().longValue(), false, 65, (DefaultConstructorMarker) null);
                bot2 = bot;
                list9 = list8;
                list10 = list7;
                function6 = function5;
                maxRounds3 = used4;
                c16032 = c16033;
                groupTurnRunner5 = groupTurnRunner4;
                maxRounds2 = prompt2;
                obj3 = coroutine_suspended;
                byId4 = byId3;
                StopReason stopReason3 = reason2;
                budget3 = used3;
                reason3 = stopReason3;
                list10.add(msg);
                replies2.add(msg);
                obj4 = obj3;
                lastSpeaker2 = bot2.getId();
                c16032.L$0 = groupTurnRunner5;
                c16032.L$1 = list9;
                c16032.L$2 = function6;
                c16032.L$3 = byId4;
                c16032.L$4 = list10;
                c16032.L$5 = replies2;
                c16032.L$6 = queue3;
                c16032.L$7 = planned2;
                c16032.L$8 = lastSpeaker2;
                c16032.L$9 = reason3;
                list11 = list10;
                GroupBot bot7 = bot2;
                c16032.L$10 = bot7;
                c16032.L$11 = msg;
                c16032.I$0 = maxRounds2;
                c16032.I$1 = budget3;
                c16032.I$2 = maxRounds3;
                c16032.I$3 = i2;
                bot3 = bot7;
                c16032.label = 3;
                maxRounds4 = maxRounds2;
                if (function6.invoke(msg, c16032) == obj4) {
                    return obj4;
                }
                queue4 = queue3;
                replies3 = replies2;
                reason4 = reason3;
                used3 = budget3;
                planned3 = planned2;
                function7 = function6;
                list12 = list9;
                msg2 = msg;
                $result5 = $result4;
                obj5 = obj4;
                continuation3 = continuation2;
                lastSpeaker3 = lastSpeaker2;
                budget2 = maxRounds4;
                Map map7 = byId4;
                groupTurnRunner6 = groupTurnRunner5;
                c16033 = c16032;
                i4 = i2;
                byId5 = map7;
                if (!msg2.getError()) {
                    while (r1.hasNext()) {
                        if (Intrinsics.areEqual(id, bot3.getId())) {
                        }
                    }
                }
                c16033 = c16033;
                list5 = list12;
                planned2 = planned3;
                replies2 = replies3;
                list6 = list11;
                ArrayDeque arrayDeque3 = queue4;
                lastSpeaker = lastSpeaker3;
                continuation2 = continuation3;
                $result2 = $result5;
                groupTurnRunner3 = groupTurnRunner6;
                coroutine_suspended = obj5;
                byId2 = byId5;
                i2 = i4;
                used4 = maxRounds3;
                function4 = function7;
                reason = reason4;
                queue3 = arrayDeque3;
                while (true) {
                    if (queue3.isEmpty()) {
                        str = (String) queue3.removeFirst();
                    } else if (planned2.isEmpty()) {
                        str = (String) planned2.removeFirst();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        next = str;
                        obj6 = coroutine_suspended;
                        if (replies2.size() >= budget2) {
                            if (Intrinsics.areEqual(next, lastSpeaker)) {
                            }
                            coroutine_suspended = obj6;
                            budget2 = budget2;
                            groupTurnRunner3 = groupTurnRunner3;
                            list5 = list5;
                        } else {
                            reason = StopReason.MAX_ROUNDS;
                        }
                    }
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new TurnResult(replies2, reason, used4, z);
                }
            case 3:
                int i5 = c16033.I$3;
                int used6 = c16033.I$2;
                int budget5 = c16033.I$1;
                int maxRounds7 = c16033.I$0;
                GroupMessage msg3 = (GroupMessage) c16033.L$11;
                GroupBot bot8 = (GroupBot) c16033.L$10;
                reason4 = (StopReason) c16033.L$9;
                String lastSpeaker4 = (String) c16033.L$8;
                ArrayDeque planned5 = (ArrayDeque) c16033.L$7;
                ArrayDeque queue5 = (ArrayDeque) c16033.L$6;
                List replies5 = (List) c16033.L$5;
                List<GroupMessage> list20 = (List) c16033.L$4;
                Map byId6 = (Map) c16033.L$3;
                Function2<? super GroupMessage, ? super Continuation<? super Unit>, ? extends Object> function8 = (Function2) c16033.L$2;
                List<GroupBot> list21 = (List) c16033.L$1;
                GroupTurnRunner groupTurnRunner10 = (GroupTurnRunner) c16033.L$0;
                ResultKt.throwOnFailure($result5);
                replies3 = replies5;
                bot3 = bot8;
                list12 = list21;
                list11 = list20;
                byId5 = byId6;
                msg2 = msg3;
                function7 = function8;
                i4 = i5;
                lastSpeaker3 = lastSpeaker4;
                planned3 = planned5;
                groupTurnRunner6 = groupTurnRunner10;
                queue4 = queue5;
                obj5 = coroutine_suspended;
                maxRounds3 = used6;
                used3 = budget5;
                budget2 = maxRounds7;
                if (!msg2.getError()) {
                    while (r1.hasNext()) {
                        if (Intrinsics.areEqual(id, bot3.getId())) {
                        }
                    }
                }
                c16033 = c16033;
                list5 = list12;
                planned2 = planned3;
                replies2 = replies3;
                list6 = list11;
                ArrayDeque arrayDeque4 = queue4;
                lastSpeaker = lastSpeaker3;
                continuation2 = continuation3;
                $result2 = $result5;
                groupTurnRunner3 = groupTurnRunner6;
                coroutine_suspended = obj5;
                byId2 = byId5;
                i2 = i4;
                used4 = maxRounds3;
                function4 = function7;
                reason = reason4;
                queue3 = arrayDeque4;
                while (true) {
                    if (queue3.isEmpty()) {
                        str = (String) queue3.removeFirst();
                    } else if (planned2.isEmpty()) {
                        str = (String) planned2.removeFirst();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        next = str;
                        obj6 = coroutine_suspended;
                        if (replies2.size() >= budget2) {
                            if (Intrinsics.areEqual(next, lastSpeaker)) {
                            }
                            coroutine_suspended = obj6;
                            budget2 = budget2;
                            groupTurnRunner3 = groupTurnRunner3;
                            list5 = list5;
                        } else {
                            reason = StopReason.MAX_ROUNDS;
                        }
                    }
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new TurnResult(replies2, reason, used4, z);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupTurnRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupOrchestrator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/openminis/app/mibot/groups/GroupMessage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.groups.GroupTurnRunner$run$2", f = "GroupOrchestrator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<GroupMessage, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GroupMessage groupMessage, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(groupMessage, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
