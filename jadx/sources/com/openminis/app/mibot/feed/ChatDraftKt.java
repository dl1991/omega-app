package com.openminis.app.mibot.feed;

import android.content.Context;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.openminis.app.share.PendingShare;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.share.SharedShareStore;
import com.openminis.app.ui.navigation.ChatSplitScaffoldKt;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatDraft.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"openChatWithDraft", "", "nav", "Landroidx/navigation/NavController;", "text", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatDraftKt {
    public static final void openChatWithDraft(NavController nav, String text) {
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(text, "text");
        String body = StringsKt.trim(text).toString();
        if (body.length() == 0) {
            return;
        }
        Context ctx = nav.getContext().getApplicationContext();
        SharedShareStore sharedShareStore = SharedShareStore.INSTANCE;
        Intrinsics.checkNotNull(ctx);
        sharedShareStore.savePendingShare(ctx, new PendingShare(CollectionsKt.listOf(new PendingShare.Item(PendingShare.Item.Kind.INLINE_TEXT, body)), System.currentTimeMillis()));
        ShareCoordinator.INSTANCE.processPendingShare(ctx);
        String draft = ChatSplitScaffoldKt.newDraftSessionId();
        if (ShareCoordinator.INSTANCE.addressTo(draft)) {
            nav.navigate(Routes.INSTANCE.chat(draft), new Function1() { // from class: com.openminis.app.mibot.feed.ChatDraftKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ChatDraftKt.openChatWithDraft$lambda$1((NavOptionsBuilder) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openChatWithDraft$lambda$1(NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo("sessions", new Function1() { // from class: com.openminis.app.mibot.feed.ChatDraftKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ChatDraftKt.openChatWithDraft$lambda$1$lambda$0((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openChatWithDraft$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }
}
