package com.mibot.core.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenSession.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/uistate/TreeRead;", "", "tree", "Lcom/mibot/core/uistate/TreeCheck;", OptionalModuleUtils.OCR, "", "Lcom/mibot/core/uistate/VisibleTextLine;", "ocrStatus", "", "<init>", "(Lcom/mibot/core/uistate/TreeCheck;Ljava/util/List;Ljava/lang/String;)V", "getTree", "()Lcom/mibot/core/uistate/TreeCheck;", "getOcr", "()Ljava/util/List;", "getOcrStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TreeRead {
    private final List<VisibleTextLine> ocr;
    private final String ocrStatus;
    private final TreeCheck tree;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TreeRead copy$default(TreeRead treeRead, TreeCheck treeCheck, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            treeCheck = treeRead.tree;
        }
        if ((i & 2) != 0) {
            list = treeRead.ocr;
        }
        if ((i & 4) != 0) {
            str = treeRead.ocrStatus;
        }
        return treeRead.copy(treeCheck, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TreeCheck getTree() {
        return this.tree;
    }

    public final List<VisibleTextLine> component2() {
        return this.ocr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOcrStatus() {
        return this.ocrStatus;
    }

    public final TreeRead copy(TreeCheck tree, List<VisibleTextLine> ocr, String ocrStatus) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        return new TreeRead(tree, ocr, ocrStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TreeRead)) {
            return false;
        }
        TreeRead treeRead = (TreeRead) other;
        return Intrinsics.areEqual(this.tree, treeRead.tree) && Intrinsics.areEqual(this.ocr, treeRead.ocr) && Intrinsics.areEqual(this.ocrStatus, treeRead.ocrStatus);
    }

    public int hashCode() {
        return (((this.tree.hashCode() * 31) + (this.ocr == null ? 0 : this.ocr.hashCode())) * 31) + (this.ocrStatus != null ? this.ocrStatus.hashCode() : 0);
    }

    public String toString() {
        return "TreeRead(tree=" + this.tree + ", ocr=" + this.ocr + ", ocrStatus=" + this.ocrStatus + ")";
    }

    public TreeRead(TreeCheck tree, List<VisibleTextLine> list, String ocrStatus) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        this.tree = tree;
        this.ocr = list;
        this.ocrStatus = ocrStatus;
    }

    public final List<VisibleTextLine> getOcr() {
        return this.ocr;
    }

    public final String getOcrStatus() {
        return this.ocrStatus;
    }

    public final TreeCheck getTree() {
        return this.tree;
    }
}
