package com.openminis.app.ui.chat.search;

import android.content.res.Resources;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatSearchPiece;
import com.openminis.app.ui.chat.HelperUiKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchBar.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/search/ResourceChatSearchTextSource;", "Lcom/openminis/app/ui/chat/search/ChatSearchUnits$TextSource;", "res", "Landroid/content/res/Resources;", "<init>", "(Landroid/content/res/Resources;)V", "toolCapsule", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ResourceChatSearchTextSource implements ChatSearchUnits.TextSource {
    public static final int $stable = 8;
    private final Resources res;

    public ResourceChatSearchTextSource(Resources res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.res = res;
    }

    @Override // com.openminis.app.ui.chat.search.ChatSearchUnits.TextSource
    public List<ChatSearchPiece> markdownPieces(String raw) {
        return ChatSearchUnits.TextSource.DefaultImpls.markdownPieces(this, raw);
    }

    @Override // com.openminis.app.ui.chat.search.ChatSearchUnits.TextSource
    public String toolCapsule(AssistantBlock block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(block.getToolName(), "user_ask")) {
            return null;
        }
        if (HelperRunner.INSTANCE.isSubAgentToolName(block.getToolName())) {
            return HelperUiKt.helperControlSummaryText(block, new Function2() { // from class: com.openminis.app.ui.chat.search.ResourceChatSearchTextSource$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ResourceChatSearchTextSource.toolCapsule$lambda$0(this.f$0, ((Integer) obj).intValue(), (Integer) obj2);
                }
            });
        }
        String toolTitle = block.getToolTitle();
        if (toolTitle.length() == 0) {
            toolTitle = block.getToolName();
        }
        return toolTitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toolCapsule$lambda$0(ResourceChatSearchTextSource this$0, int id, Integer count) {
        Resources resources = this$0.res;
        String string = count == null ? resources.getString(id) : resources.getString(id, count);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
