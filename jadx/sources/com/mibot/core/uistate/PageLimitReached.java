package com.mibot.core.uistate;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DwellStop.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/uistate/PageLimitReached;", "Lcom/mibot/core/uistate/DwellStop;", KnowledgeIndex.SITE, "", "pages", "", "cap", "<init>", "(Ljava/lang/String;II)V", "getSite", "()Ljava/lang/String;", "getPages", "()I", "getCap", "code", "getCode", "detail", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageLimitReached extends DwellStop {
    private final int cap;
    private final int pages;
    private final String site;

    public final int getCap() {
        return this.cap;
    }

    public final int getPages() {
        return this.pages;
    }

    public final String getSite() {
        return this.site;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageLimitReached(String site, int pages, int cap) {
        super("Pages or screens opened in " + site + " in this task: " + pages + " (limit " + cap + ").", null);
        Intrinsics.checkNotNullParameter(site, "site");
        this.site = site;
        this.pages = pages;
        this.cap = cap;
    }

    @Override // com.mibot.core.uistate.DwellStop
    public String getCode() {
        return DwellStopKt.PAGE_LIMIT;
    }

    @Override // com.mibot.core.uistate.DwellStop
    public String getDetail() {
        return getMessage();
    }
}
