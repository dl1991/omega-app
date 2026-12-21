package com.openminis.app.mibot.groups;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.feed.Feed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.groups.GroupChats$send$job$1", f = "GroupChats.kt", i = {0}, l = {173}, m = "invokeSuspend", n = {"file"}, s = {"L$0"})
final class GroupChats$send$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ String $groupId;
    final /* synthetic */ GroupChatStore $st;
    Object L$0;
    int label;

    /* JADX INFO: compiled from: GroupChats.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StopReason.values().length];
            try {
                iArr[StopReason.BUDGET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[StopReason.MAX_ROUNDS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[StopReason.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupChats$send$job$1(GroupChatStore groupChatStore, String str, Context context, Continuation<? super GroupChats$send$job$1> continuation) {
        super(2, continuation);
        this.$st = groupChatStore;
        this.$groupId = str;
        this.$app = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupChats$send$job$1(this.$st, this.$groupId, this.$app, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0343 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:7:0x001b, B:99:0x032d, B:100:0x0334, B:102:0x0343, B:103:0x034b, B:113:0x0387, B:114:0x0390, B:118:0x03b6), top: B:125:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:132:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01e3 A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9 A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0232 A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x023f A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0287 A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0295  */
    /* JADX WARN: Code duplicated, block: B:76:0x0297  */
    /* JADX WARN: Code duplicated, block: B:82:0x02be A[Catch: all -> 0x0325, Exception -> 0x032a, CancellationException -> 0x0384, TryCatch #4 {CancellationException -> 0x0384, Exception -> 0x032a, all -> 0x0325, blocks: (B:59:0x01d2, B:60:0x01e0, B:61:0x01e3, B:91:0x030a, B:92:0x030d, B:67:0x023f, B:68:0x0246, B:70:0x025f, B:71:0x0281, B:73:0x0287, B:78:0x029a, B:79:0x029e, B:80:0x02b8, B:82:0x02be, B:85:0x02cf, B:86:0x02db, B:63:0x01e9, B:64:0x0232, B:16:0x0036, B:18:0x0040, B:23:0x0068, B:25:0x006e, B:28:0x0074, B:30:0x007a, B:31:0x009c, B:33:0x00a2, B:34:0x00b2, B:35:0x00ce, B:37:0x00d4, B:39:0x00eb, B:41:0x00f3, B:42:0x010e, B:44:0x0114, B:45:0x0128, B:47:0x0135, B:48:0x013e, B:50:0x015f, B:55:0x0187, B:93:0x030e, B:94:0x0324), top: B:128:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02cd  */
    public final Object invokeSuspend(Object $result) {
        CancellationException e;
        Object prevValue$iv;
        Set it;
        Object $result2;
        Exception e2;
        CancellationException e3;
        GroupChatFile file;
        ProviderRepository repo;
        String str;
        boolean z;
        Object prevValue$iv2;
        Object nextValue$iv;
        Object prevValue$iv3;
        Set it2;
        Object prevValue$iv4;
        Set it3;
        MutableStateFlow $this$update$iv;
        String str2;
        Object prevValue$iv5;
        String message;
        Object nextValue$iv2;
        MutableStateFlow $this$update$iv2;
        String str3;
        Object prevValue$iv6;
        Set it4;
        MutableStateFlow $this$update$iv3;
        String str4;
        Context context;
        Object prevValue$iv7;
        Object nextValue$iv3;
        TurnResult result;
        String strTc;
        String note;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        MutableStateFlow $this$update$iv4;
        String str5;
        Object prevValue$iv8;
        Set it5;
        String botName;
        GroupMessage it6;
        boolean z2;
        MutableStateFlow $this$update$iv5;
        String str6;
        Object prevValue$iv9;
        Object nextValue$iv4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    try {
                        file = this.$st.load(this.$groupId);
                        if (file == null) {
                            Unit unit = Unit.INSTANCE;
                            GroupChats.jobs.remove(this.$groupId);
                            MutableStateFlow $this$update$iv6 = GroupChats._running;
                            String str7 = this.$groupId;
                            do {
                                prevValue$iv4 = $this$update$iv6.getValue();
                                it3 = (Set) prevValue$iv4;
                            } while (!$this$update$iv6.compareAndSet(prevValue$iv4, SetsKt.minus(it3, str7)));
                            return unit;
                        }
                        MinisApp minisApp = this.$app;
                        MinisApp minisApp2 = minisApp instanceof MinisApp ? minisApp : null;
                        if (minisApp2 == null || (repo = minisApp2.getProviderRepositoryOrNull()) == null) {
                            Context context2 = this.$app;
                            Intrinsics.checkNotNull(context2);
                            throw new IllegalStateException(LangKt.tc(context2, "应用尚未就绪", "App is not ready yet").toString());
                        }
                        Iterable $this$associateBy$iv = repo.getSubAgents();
                        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
                        for (Object element$iv$iv : $this$associateBy$iv) {
                            SubAgentDefinition it7 = (SubAgentDefinition) element$iv$iv;
                            destination$iv$iv3.put(it7.getId(), element$iv$iv);
                        }
                        Iterable<String> $this$forEach$iv$iv$iv = file.getGroup().getMemberBotIds();
                        Collection destination$iv$iv4 = new ArrayList();
                        for (String it8 : $this$forEach$iv$iv$iv) {
                            SubAgentDefinition subAgentDefinition = (SubAgentDefinition) destination$iv$iv3.get(it8);
                            if (subAgentDefinition != null) {
                                destination$iv$iv4.add(subAgentDefinition);
                            }
                        }
                        Iterable $this$map$iv = (List) destination$iv$iv4;
                        Context context3 = this.$app;
                        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            SubAgentDefinition it9 = (SubAgentDefinition) item$iv$iv;
                            destination$iv$iv5.add(GroupChats.INSTANCE.asGroupBot(context3, it9));
                        }
                        List members = (List) destination$iv$iv5;
                        if (members.isEmpty()) {
                            MutableStateFlow $this$update$iv7 = GroupChats._notes;
                            String str8 = this.$groupId;
                            Context context4 = this.$app;
                            do {
                                prevValue$iv2 = $this$update$iv7.getValue();
                                Map it10 = (Map) prevValue$iv2;
                                nextValue$iv = MapsKt.plus(it10, TuplesKt.to(str8, LangKt.tc(context4, "群里的 Bot 都已被删除", "All bots in this group were deleted")));
                            } while (!$this$update$iv7.compareAndSet(prevValue$iv2, nextValue$iv));
                            Unit unit2 = Unit.INSTANCE;
                            GroupChats.jobs.remove(this.$groupId);
                            MutableStateFlow $this$update$iv8 = GroupChats._running;
                            String str9 = this.$groupId;
                            do {
                                prevValue$iv3 = $this$update$iv8.getValue();
                                it2 = (Set) prevValue$iv3;
                            } while (!$this$update$iv8.compareAndSet(prevValue$iv3, SetsKt.minus(it2, str9)));
                            return unit2;
                        }
                        GroupLlmBackend backend = new GroupLlmBackend(this.$app, repo, this.$groupId, destination$iv$iv3, LangKt.tc(this.$app, "用户", "User"));
                        str = null;
                        this.L$0 = file;
                        z = true;
                        this.label = 1;
                        Object objRun = new GroupTurnRunner(backend, 0, null, 6, null).run(file.getGroup(), members, file.getMessages(), new GroupChats$send$job$1$result$1(this.$st, this.$groupId, null), (Continuation) this);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objRun;
                        result = (TurnResult) $result2;
                        switch (WhenMappings.$EnumSwitchMapping$0[result.getReason().ordinal()]) {
                            case 1:
                                strTc = LangKt.tc(this.$app, "已达本轮 token 预算，已停止", "Turn token budget reached — stopped");
                                break;
                            case 2:
                                strTc = LangKt.tc(this.$app, "已达本轮发言上限（" + file.getGroup().getMaxRounds() + " 条）", "Reply limit for this turn reached (" + file.getGroup().getMaxRounds() + ")");
                                break;
                            case 3:
                                strTc = str;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        note = strTc;
                        if (note != null) {
                            $this$update$iv5 = GroupChats._notes;
                            str6 = this.$groupId;
                            do {
                                prevValue$iv9 = $this$update$iv5.getValue();
                                Map it11 = (Map) prevValue$iv9;
                                nextValue$iv4 = MapsKt.plus(it11, TuplesKt.to(str6, note));
                            } while (!$this$update$iv5.compareAndSet(prevValue$iv9, nextValue$iv4));
                        }
                        Feed feed = Feed.INSTANCE;
                        Context context5 = this.$app;
                        String str10 = this.$groupId;
                        String title = file.getGroup().getTitle();
                        Iterable $this$filterTo$iv$iv = result.getReplies();
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                            it6 = (GroupMessage) element$iv$iv2;
                            if (it6.getError()) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv2 = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            GroupMessage it12 = (GroupMessage) item$iv$iv2;
                            botName = it12.getBotName();
                            if (botName == null) {
                                botName = "Bot";
                            }
                            destination$iv$iv2.add(TuplesKt.to(botName, it12.getText()));
                        }
                        feed.groupTurn-BWLJW6A(context5, str10, title, (List) destination$iv$iv2);
                        GroupChats.jobs.remove(this.$groupId);
                        $this$update$iv4 = GroupChats._running;
                        str5 = this.$groupId;
                        do {
                            prevValue$iv8 = $this$update$iv4.getValue();
                            it5 = (Set) prevValue$iv8;
                        } while (!$this$update$iv4.compareAndSet(prevValue$iv8, SetsKt.minus(it5, str5)));
                        return Unit.INSTANCE;
                    } catch (CancellationException e4) {
                        e3 = e4;
                        $this$update$iv3 = GroupChats._notes;
                        str4 = this.$groupId;
                        context = this.$app;
                        do {
                            prevValue$iv7 = $this$update$iv3.getValue();
                            Map it13 = (Map) prevValue$iv7;
                            Intrinsics.checkNotNull(context);
                            nextValue$iv3 = MapsKt.plus(it13, TuplesKt.to(str4, LangKt.tc(context, "已停止", "Stopped")));
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv7, nextValue$iv3));
                        throw e3;
                    } catch (Exception e5) {
                        $result2 = $result;
                        e2 = e5;
                        $this$update$iv = GroupChats._notes;
                        str2 = this.$groupId;
                        do {
                            prevValue$iv5 = $this$update$iv.getValue();
                            Map map = (Map) prevValue$iv5;
                            message = e2.getMessage();
                            if (message == null) {
                                message = e2.getClass().getSimpleName();
                            }
                            nextValue$iv2 = MapsKt.plus(map, TuplesKt.to(str2, message));
                        } while (!$this$update$iv.compareAndSet(prevValue$iv5, nextValue$iv2));
                        GroupChats.jobs.remove(this.$groupId);
                        $this$update$iv2 = GroupChats._running;
                        str3 = this.$groupId;
                        do {
                            prevValue$iv6 = $this$update$iv2.getValue();
                            it4 = (Set) prevValue$iv6;
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv6, SetsKt.minus(it4, str3)));
                    } catch (Throwable th) {
                        e = th;
                        GroupChats.jobs.remove(this.$groupId);
                        MutableStateFlow $this$update$iv9 = GroupChats._running;
                        String str11 = this.$groupId;
                        do {
                            prevValue$iv = $this$update$iv9.getValue();
                            it = (Set) prevValue$iv;
                        } while (!$this$update$iv9.compareAndSet(prevValue$iv, SetsKt.minus(it, str11)));
                        throw e;
                    }
                    break;
                case 1:
                    $result2 = $result;
                    GroupChatFile file2 = (GroupChatFile) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result2);
                        file = file2;
                        z = true;
                        str = null;
                        result = (TurnResult) $result2;
                        switch (WhenMappings.$EnumSwitchMapping$0[result.getReason().ordinal()]) {
                            case 1:
                                strTc = LangKt.tc(this.$app, "已达本轮 token 预算，已停止", "Turn token budget reached — stopped");
                                break;
                            case 2:
                                strTc = LangKt.tc(this.$app, "已达本轮发言上限（" + file.getGroup().getMaxRounds() + " 条）", "Reply limit for this turn reached (" + file.getGroup().getMaxRounds() + ")");
                                break;
                            case 3:
                                strTc = str;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        note = strTc;
                        if (note != null) {
                            $this$update$iv5 = GroupChats._notes;
                            str6 = this.$groupId;
                            do {
                                prevValue$iv9 = $this$update$iv5.getValue();
                                Map it14 = (Map) prevValue$iv9;
                                nextValue$iv4 = MapsKt.plus(it14, TuplesKt.to(str6, note));
                            } while (!$this$update$iv5.compareAndSet(prevValue$iv9, nextValue$iv4));
                        }
                        Feed feed2 = Feed.INSTANCE;
                        Context context6 = this.$app;
                        String str12 = this.$groupId;
                        String title2 = file.getGroup().getTitle();
                        Iterable $this$filterTo$iv$iv2 = result.getReplies();
                        destination$iv$iv = new ArrayList();
                        while (r12.hasNext()) {
                            it6 = (GroupMessage) element$iv$iv2;
                            if (it6.getError()) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv3 = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        while (r11.hasNext()) {
                            GroupMessage it15 = (GroupMessage) item$iv$iv2;
                            botName = it15.getBotName();
                            if (botName == null) {
                                botName = "Bot";
                            }
                            destination$iv$iv2.add(TuplesKt.to(botName, it15.getText()));
                        }
                        feed2.groupTurn-BWLJW6A(context6, str12, title2, (List) destination$iv$iv2);
                        GroupChats.jobs.remove(this.$groupId);
                        $this$update$iv4 = GroupChats._running;
                        str5 = this.$groupId;
                        do {
                            prevValue$iv8 = $this$update$iv4.getValue();
                            it5 = (Set) prevValue$iv8;
                        } while (!$this$update$iv4.compareAndSet(prevValue$iv8, SetsKt.minus(it5, str5)));
                    } catch (CancellationException e6) {
                        e3 = e6;
                        $this$update$iv3 = GroupChats._notes;
                        str4 = this.$groupId;
                        context = this.$app;
                        do {
                            prevValue$iv7 = $this$update$iv3.getValue();
                            Map it16 = (Map) prevValue$iv7;
                            Intrinsics.checkNotNull(context);
                            nextValue$iv3 = MapsKt.plus(it16, TuplesKt.to(str4, LangKt.tc(context, "已停止", "Stopped")));
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv7, nextValue$iv3));
                        throw e3;
                    } catch (Exception e7) {
                        e2 = e7;
                        $this$update$iv = GroupChats._notes;
                        str2 = this.$groupId;
                        do {
                            prevValue$iv5 = $this$update$iv.getValue();
                            Map map2 = (Map) prevValue$iv5;
                            message = e2.getMessage();
                            if (message == null) {
                                message = e2.getClass().getSimpleName();
                            }
                            nextValue$iv2 = MapsKt.plus(map2, TuplesKt.to(str2, message));
                        } while (!$this$update$iv.compareAndSet(prevValue$iv5, nextValue$iv2));
                        GroupChats.jobs.remove(this.$groupId);
                        $this$update$iv2 = GroupChats._running;
                        str3 = this.$groupId;
                        do {
                            prevValue$iv6 = $this$update$iv2.getValue();
                            it4 = (Set) prevValue$iv6;
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv6, SetsKt.minus(it4, str3)));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            e = th2;
        }
    }
}
