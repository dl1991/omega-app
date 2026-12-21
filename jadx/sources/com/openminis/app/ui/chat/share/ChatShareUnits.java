package com.openminis.app.ui.chat.share;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u001e\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareUnits;", "", "<init>", "()V", "group", "", "Lcom/openminis/app/ui/chat/share/ChatShareUnit;", "sources", "Lcom/openminis/app/ui/chat/share/ChatShareUnitSource;", "unitContaining", "messageId", "", "units", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareUnits {
    public static final int $stable = 0;
    public static final ChatShareUnits INSTANCE = new ChatShareUnits();

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatShareUnitSource.Role.values().length];
            try {
                iArr[ChatShareUnitSource.Role.ASSISTANT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareUnitSource.Role.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatShareUnitSource.Role.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ChatShareUnits() {
    }

    public final List<ChatShareUnit> group(List<ChatShareUnitSource> sources) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        List units = new ArrayList();
        List reply = new ArrayList();
        for (ChatShareUnitSource s : sources) {
            if (!s.isHidden()) {
                switch (WhenMappings.$EnumSwitchMapping$0[s.getRole().ordinal()]) {
                    case 1:
                        reply.add(s.getId());
                        break;
                    case 2:
                        group$closeReply(reply, units);
                        units.add(new ChatShareUnit(s.isCallback() ? ChatShareUnit.Kind.CALLBACK : ChatShareUnit.Kind.USER, CollectionsKt.listOf(s.getId())));
                        break;
                    case 3:
                        group$closeReply(reply, units);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        group$closeReply(reply, units);
        return units;
    }

    private static final void group$closeReply(List<String> list, List<ChatShareUnit> list2) {
        if (!list.isEmpty()) {
            list2.add(new ChatShareUnit(ChatShareUnit.Kind.REPLY, CollectionsKt.toList(list)));
        }
        list.clear();
    }

    public final ChatShareUnit unitContaining(String messageId, List<ChatShareUnit> units) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(units, "units");
        List<ChatShareUnit> $this$firstOrNull$iv = units;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ChatShareUnit it2 = (ChatShareUnit) element$iv;
            if (it2.getMessageIds().contains(messageId)) {
                return (ChatShareUnit) element$iv;
            }
        }
        element$iv = null;
        return (ChatShareUnit) element$iv;
    }
}
