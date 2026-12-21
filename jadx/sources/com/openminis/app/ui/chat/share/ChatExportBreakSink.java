package com.openminis.app.ui.chat.share;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nRE\u0010\u000b\u001a6\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\u0005j\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f`\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportBreakSink;", "", "<init>", "()V", "itemBottoms", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getItemBottoms", "()Ljava/util/HashMap;", "solidSpans", "Lkotlin/Pair;", "getSolidSpans", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatExportBreakSink {
    public static final int $stable = 8;
    private final HashMap<Integer, Float> itemBottoms = new HashMap<>();
    private final HashMap<Integer, Pair<Float, Float>> solidSpans = new HashMap<>();

    public final HashMap<Integer, Float> getItemBottoms() {
        return this.itemBottoms;
    }

    public final HashMap<Integer, Pair<Float, Float>> getSolidSpans() {
        return this.solidSpans;
    }
}
