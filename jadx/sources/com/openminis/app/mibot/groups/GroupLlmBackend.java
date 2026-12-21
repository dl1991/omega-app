package com.openminis.app.mibot.groups;

import android.content.Context;
import com.google.mlkit.common.MlKitException;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMUsage;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import com.openminis.app.sandbox.HandlerStub;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J2\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0002J\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupLlmBackend;", "Lcom/openminis/app/mibot/groups/GroupBackend;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "conversationId", "", "defs", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "userLabel", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "rank", "Lcom/openminis/app/mibot/groups/RankResult;", "members", "", "Lcom/openminis/app/mibot/groups/GroupBot;", "transcript", "Lcom/openminis/app/mibot/groups/GroupMessage;", "limit", "", "(Ljava/util/List;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reply", "Lcom/openminis/app/mibot/groups/BotReply;", GroupMessage.ROLE_BOT, "(Lcom/openminis/app/mibot/groups/GroupBot;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entriesFor", "Lcom/openminis/app/data/model/ModelEntry;", "groupId", "provider", "Lcom/openminis/app/provider/LLMProvider;", "entry", "(Lcom/openminis/app/data/model/ModelEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupLlmBackend implements GroupBackend {
    public static final long RANK_TIMEOUT_MS = 20000;
    public static final long REPLY_TIMEOUT_MS = 120000;
    private final Context context;
    private final String conversationId;
    private final Map<String, SubAgentDefinition> defs;
    private final ProviderRepository repo;
    private final String userLabel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupLlmBackend$provider$1, reason: invalid class name */
    /* JADX INFO: compiled from: GroupChats.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.groups.GroupLlmBackend", f = "GroupChats.kt", i = {0, 0, 0}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "provider", n = {"this", "entry", "instance"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupLlmBackend.this.provider(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupLlmBackend$rank$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GroupChats.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.groups.GroupLlmBackend", f = "GroupChats.kt", i = {0, 0, 0, 0, 1}, l = {44, 45}, m = "rank", n = {"this", "members", "transcript", "limit", "members"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0"})
    static final class C16011 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16011(Continuation<? super C16011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupLlmBackend.this.rank(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.groups.GroupLlmBackend$reply$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GroupChats.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.groups.GroupLlmBackend", f = "GroupChats.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {HandlerStub.EXIT_UNAVAILABLE, 71}, m = "reply", n = {"this", "messages", "system", "level", "last", "this", "messages", "system", "level"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class C16021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16021(Continuation<? super C16021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupLlmBackend.this.reply(null, null, null, this);
        }
    }

    public GroupLlmBackend(Context context, ProviderRepository repo, String conversationId, Map<String, SubAgentDefinition> defs, String userLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(defs, "defs");
        Intrinsics.checkNotNullParameter(userLabel, "userLabel");
        this.context = context;
        this.repo = repo;
        this.conversationId = conversationId;
        this.defs = defs;
        this.userLabel = userLabel;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.mibot.groups.GroupBackend
    public Object rank(List<GroupBot> list, List<GroupMessage> list2, int i, Continuation<? super RankResult> continuation) {
        C16011 c16011;
        GroupLlmBackend groupLlmBackend;
        List<GroupMessage> list3;
        List<GroupBot> list4;
        int limit;
        Object objProvider;
        LLMProvider provider;
        Object objWithTimeout;
        List<GroupBot> list5;
        LLMResponse resp;
        List<String> ranking;
        LLMUsage it;
        int inputTokens;
        if (continuation instanceof C16011) {
            c16011 = (C16011) continuation;
            if ((c16011.label & Integer.MIN_VALUE) != 0) {
                c16011.label -= Integer.MIN_VALUE;
            } else {
                c16011 = new C16011(continuation);
            }
        } else {
            c16011 = new C16011(continuation);
        }
        Object $result = c16011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                groupLlmBackend = this;
                list3 = list2;
                list4 = list;
                limit = i;
                ModelEntry entry = (ModelEntry) CollectionsKt.firstOrNull((List) groupLlmBackend.entriesFor(null));
                if (entry == null) {
                    return null;
                }
                c16011.L$0 = groupLlmBackend;
                c16011.L$1 = list4;
                c16011.L$2 = list3;
                c16011.I$0 = limit;
                c16011.label = 1;
                objProvider = groupLlmBackend.provider(entry, c16011);
                if (objProvider == coroutine_suspended) {
                    return coroutine_suspended;
                }
                provider = (LLMProvider) objProvider;
                if (provider == null) {
                    return null;
                }
                GroupLlmBackend$rank$resp$1 groupLlmBackend$rank$resp$1 = new GroupLlmBackend$rank$resp$1(provider, list4, list3, groupLlmBackend, limit, null);
                c16011.L$0 = list4;
                c16011.L$1 = null;
                c16011.L$2 = null;
                c16011.label = 2;
                objWithTimeout = TimeoutKt.withTimeout(20000L, groupLlmBackend$rank$resp$1, c16011);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list4;
                resp = (LLMResponse) objWithTimeout;
                ranking = SpeakerSelection.INSTANCE.parseRanking(resp.getText(), list5);
                if (ranking == null) {
                    return null;
                }
                it = resp.getUsage();
                if (it != null) {
                    inputTokens = it.getInputTokens() + it.getOutputTokens();
                } else {
                    inputTokens = 0;
                }
                return new RankResult(ranking, inputTokens);
            case 1:
                int limit2 = c16011.I$0;
                list3 = (List) c16011.L$2;
                List<GroupBot> list6 = (List) c16011.L$1;
                groupLlmBackend = (GroupLlmBackend) c16011.L$0;
                ResultKt.throwOnFailure($result);
                objProvider = $result;
                limit = limit2;
                list4 = list6;
                provider = (LLMProvider) objProvider;
                if (provider == null) {
                    return null;
                }
                GroupLlmBackend$rank$resp$1 groupLlmBackend$rank$resp$2 = new GroupLlmBackend$rank$resp$1(provider, list4, list3, groupLlmBackend, limit, null);
                c16011.L$0 = list4;
                c16011.L$1 = null;
                c16011.L$2 = null;
                c16011.label = 2;
                objWithTimeout = TimeoutKt.withTimeout(20000L, groupLlmBackend$rank$resp$2, c16011);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list4;
                resp = (LLMResponse) objWithTimeout;
                ranking = SpeakerSelection.INSTANCE.parseRanking(resp.getText(), list5);
                if (ranking == null) {
                    return null;
                }
                it = resp.getUsage();
                if (it != null) {
                    inputTokens = it.getInputTokens() + it.getOutputTokens();
                } else {
                    inputTokens = 0;
                }
                return new RankResult(ranking, inputTokens);
            case 2:
                list5 = (List) c16011.L$0;
                ResultKt.throwOnFailure($result);
                objWithTimeout = $result;
                resp = (LLMResponse) objWithTimeout;
                ranking = SpeakerSelection.INSTANCE.parseRanking(resp.getText(), list5);
                if (ranking == null) {
                    return null;
                }
                it = resp.getUsage();
                if (it != null) {
                    inputTokens = it.getInputTokens() + it.getOutputTokens();
                } else {
                    inputTokens = 0;
                }
                return new RankResult(ranking, inputTokens);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:50:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0171  */
    /* JADX WARN: Code duplicated, block: B:54:0x017e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dc A[Catch: Exception -> 0x0207, CancellationException -> 0x0211, TryCatch #7 {CancellationException -> 0x0211, Exception -> 0x0207, blocks: (B:62:0x01bc, B:67:0x01dc, B:69:0x01e2, B:70:0x01ed, B:72:0x01f3, B:73:0x0206), top: B:102:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e2 A[Catch: Exception -> 0x0207, CancellationException -> 0x0211, TryCatch #7 {CancellationException -> 0x0211, Exception -> 0x0207, blocks: (B:62:0x01bc, B:67:0x01dc, B:69:0x01e2, B:70:0x01ed, B:72:0x01f3, B:73:0x0206), top: B:102:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f3 A[Catch: Exception -> 0x0207, CancellationException -> 0x0211, TryCatch #7 {CancellationException -> 0x0211, Exception -> 0x0207, blocks: (B:62:0x01bc, B:67:0x01dc, B:69:0x01e2, B:70:0x01ed, B:72:0x01f3, B:73:0x0206), top: B:102:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x017e -> B:46:0x014f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01b2 -> B:102:0x01bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.openminis.app.mibot.groups.GroupBackend
    public java.lang.Object reply(com.openminis.app.mibot.groups.GroupBot r33, final java.util.List<com.openminis.app.mibot.groups.GroupBot> r34, java.util.List<com.openminis.app.mibot.groups.GroupMessage> r35, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.groups.BotReply> r36) {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.groups.GroupLlmBackend.reply(com.openminis.app.mibot.groups.GroupBot, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reply$lambda$3(List $members, GroupMessage m) {
        Object element$iv;
        GroupBot it;
        Intrinsics.checkNotNullParameter(m, "m");
        String id = m.getBotId();
        if (id != null) {
            List $this$firstOrNull$iv = $members;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (GroupBot) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            GroupBot groupBot = (GroupBot) element$iv;
            String name = groupBot != null ? groupBot.getName() : null;
            if (name != null) {
                return name;
            }
        }
        String botName = m.getBotName();
        return botName == null ? "Bot" : botName;
    }

    private final List<ModelEntry> entriesFor(String groupId) {
        ModelGroup g;
        if (groupId == null || (g = this.repo.group(groupId)) == null) {
            String p0 = this.repo.getDefaultSubGroupId();
            g = p0 != null ? this.repo.group(p0) : null;
            if (g == null) {
                String p1 = this.repo.getDefaultPrimaryGroupId();
                g = p1 != null ? this.repo.group(p1) : null;
            }
        }
        List<ModelEntry> listAvailableMemberEntries = g != null ? this.repo.availableMemberEntries(g) : null;
        return listAvailableMemberEntries == null ? CollectionsKt.emptyList() : listAvailableMemberEntries;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object provider(ModelEntry modelEntry, Continuation<? super LLMProvider> continuation) {
        AnonymousClass1 anonymousClass1;
        GroupLlmBackend groupLlmBackend;
        ModelEntry entry;
        Object objRequestCredential;
        ProviderInstance instance;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                groupLlmBackend = this;
                entry = modelEntry;
                ProviderInstance instance2 = groupLlmBackend.repo.instance(entry.getProviderInstanceId());
                if (instance2 == null) {
                    return null;
                }
                ProviderRepository providerRepository = groupLlmBackend.repo;
                anonymousClass2.L$0 = groupLlmBackend;
                anonymousClass2.L$1 = entry;
                anonymousClass2.L$2 = instance2;
                anonymousClass2.label = 1;
                objRequestCredential = providerRepository.requestCredential(instance2, anonymousClass2);
                if (objRequestCredential == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instance = instance2;
                break;
            case 1:
                instance = (ProviderInstance) anonymousClass2.L$2;
                entry = (ModelEntry) anonymousClass2.L$1;
                groupLlmBackend = (GroupLlmBackend) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                objRequestCredential = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String key = (String) objRequestCredential;
        if (key == null) {
            return null;
        }
        try {
            return ProviderFactory.INSTANCE.create(instance, key, entry.getModel(), groupLlmBackend.context, groupLlmBackend.conversationId, entry.getOverrides());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }
}
