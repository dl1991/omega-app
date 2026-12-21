package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposerHintCarousel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"pages", "", "Lcom/openminis/app/ui/chat/UsageHintPage;", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ComposerHintCarouselKt {
    public static final List<UsageHintPage> pages(ContextUsageHint $this$pages) {
        Intrinsics.checkNotNullParameter($this$pages, "<this>");
        String quotaText = $this$pages.getQuotaText();
        return quotaText == null || quotaText.length() == 0 ? CollectionsKt.listOf(UsageHintPage.CONTEXT) : CollectionsKt.listOf((Object[]) new UsageHintPage[]{UsageHintPage.CONTEXT, UsageHintPage.QUOTA});
    }
}
