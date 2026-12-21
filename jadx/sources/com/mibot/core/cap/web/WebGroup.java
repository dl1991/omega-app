package com.mibot.core.cap.web;

import com.mibot.core.tool.AgentTool;
import com.mibot.core.uistate.tools.ScreenTool;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: WebTool.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/cap/web/WebGroup;", "", "<init>", "()V", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "getTools", "()Ljava/util/List;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class WebGroup {
    public static final WebGroup INSTANCE = new WebGroup();
    private static final List<AgentTool> tools = CollectionsKt.plus(ScreenTool.Companion.of(WebToolKt.getWEB_FAMILY()), CollectionsKt.listOf(new WebTool[]{Navigate.INSTANCE, ReadPage.INSTANCE, EvaluateJs.INSTANCE, RunSiteCommand.INSTANCE, Tabs.INSTANCE, Downloads.INSTANCE, Upload.INSTANCE, SiteMode.INSTANCE, WebScriptTool.INSTANCE, Interact.INSTANCE, Capture.INSTANCE, WebWaitFor.INSTANCE, KeepOpen.INSTANCE}));

    private WebGroup() {
    }

    public final List<AgentTool> getTools() {
        return tools;
    }
}
