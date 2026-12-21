package com.openminis.app.mibot.groups;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ2\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/groups/GroupBackend;", "", "rank", "Lcom/openminis/app/mibot/groups/RankResult;", "members", "", "Lcom/openminis/app/mibot/groups/GroupBot;", "transcript", "Lcom/openminis/app/mibot/groups/GroupMessage;", "limit", "", "(Ljava/util/List;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reply", "Lcom/openminis/app/mibot/groups/BotReply;", GroupMessage.ROLE_BOT, "(Lcom/openminis/app/mibot/groups/GroupBot;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GroupBackend {
    Object rank(List<GroupBot> list, List<GroupMessage> list2, int i, Continuation<? super RankResult> continuation);

    Object reply(GroupBot groupBot, List<GroupBot> list, List<GroupMessage> list2, Continuation<? super BotReply> continuation);
}
