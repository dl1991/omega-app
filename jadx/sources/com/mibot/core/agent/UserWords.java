package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolDispatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserWords.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/agent/UserWords;", "", "<init>", "()V", "typed", "", "text", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "said", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserWords {
    public static final UserWords INSTANCE = new UserWords();

    private UserWords() {
    }

    public final String typed(String text, ToolDispatcher tools) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return AttachmentLines.INSTANCE.words(QuoteMessage.INSTANCE.words(tools.userWords(text)));
    }

    public final String said(String text, ToolDispatcher tools) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tools, "tools");
        QuoteMessage.Quote it = QuoteMessage.INSTANCE.parse(tools.userWords(text)).getQuote();
        String text2 = null;
        if (it != null) {
            if (!(it.getFrom() == QuoteMessage.From.You)) {
                it = null;
            }
            if (it != null) {
                text2 = it.getText();
            }
        }
        String own = text2;
        Iterable $this$filter$iv = CollectionsKt.listOfNotNull((Object[]) new String[]{own, typed(text, tools)});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}
