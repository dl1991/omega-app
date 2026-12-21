package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: ComposerHintCarousel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/ComposerPlaceholderPool;", "", "<init>", "()V", "size", "", Pack200.Packer.LATEST, "Lcom/openminis/app/ui/chat/ContextUsageHint;", "usagePage", "Lcom/openminis/app/ui/chat/UsageHintPage;", "index", "textIndex", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposerPlaceholderPool {
    public static final int $stable = 0;
    public static final ComposerPlaceholderPool INSTANCE = new ComposerPlaceholderPool();

    private ComposerPlaceholderPool() {
    }

    public final int size(ContextUsageHint latest) {
        List<UsageHintPage> listPages;
        return 6 + ((latest == null || (listPages = ComposerHintCarouselKt.pages(latest)) == null) ? 0 : listPages.size());
    }

    public final UsageHintPage usagePage(int index, ContextUsageHint latest) {
        List<UsageHintPage> listPages;
        if (index < 6 || latest == null || (listPages = ComposerHintCarouselKt.pages(latest)) == null) {
            return null;
        }
        return (UsageHintPage) CollectionsKt.getOrNull(listPages, index - 6);
    }

    public final int textIndex(int index) {
        if (index >= 0 && index < 6) {
            return index;
        }
        return 0;
    }
}
