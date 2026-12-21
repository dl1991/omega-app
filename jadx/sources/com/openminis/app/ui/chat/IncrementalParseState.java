package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/IncrementalParseState;", "", "<init>", "()V", "prefixLength", "", "getPrefixLength", "()I", "setPrefixLength", "(I)V", "prefixBlocks", "", "Lcom/openminis/app/ui/chat/MdBlock;", "getPrefixBlocks", "()Ljava/util/List;", "setPrefixBlocks", "(Ljava/util/List;)V", "prefixHash", "getPrefixHash", "setPrefixHash", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class IncrementalParseState {
    private List<? extends MdBlock> prefixBlocks = CollectionsKt.emptyList();
    private int prefixHash;
    private int prefixLength;

    public final int getPrefixLength() {
        return this.prefixLength;
    }

    public final void setPrefixLength(int i) {
        this.prefixLength = i;
    }

    public final List<MdBlock> getPrefixBlocks() {
        return this.prefixBlocks;
    }

    public final void setPrefixBlocks(List<? extends MdBlock> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prefixBlocks = list;
    }

    public final int getPrefixHash() {
        return this.prefixHash;
    }

    public final void setPrefixHash(int i) {
        this.prefixHash = i;
    }
}
