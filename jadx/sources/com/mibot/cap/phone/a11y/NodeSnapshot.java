package com.mibot.cap.phone.a11y;

import com.mibot.core.uistate.ElementLocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeIds.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "", "id", "", "entries", "", "Lcom/mibot/cap/phone/a11y/NodeEntry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "locators", "Lcom/mibot/core/uistate/ElementLocator;", "getLocators", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NodeSnapshot {
    public static final int $stable = 8;
    private final List<NodeEntry> entries;
    private final String id;

    public NodeSnapshot(String id, List<NodeEntry> entries) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.id = id;
        this.entries = entries;
    }

    public final List<NodeEntry> getEntries() {
        return this.entries;
    }

    public final String getId() {
        return this.id;
    }

    public final List<ElementLocator> getLocators() {
        Iterable $this$map$iv = this.entries;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NodeEntry it = (NodeEntry) item$iv$iv;
            destination$iv$iv.add(it.getLocator());
        }
        return (List) destination$iv$iv;
    }
}
