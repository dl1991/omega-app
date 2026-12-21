package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SelectionDocumentOrder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/DocOrder;", "", "row", "", "sub", "<init>", "(II)V", "getRow", "()I", "getSub", "compareTo", "other", "component1", "component2", "copy", "equals", "", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DocOrder implements Comparable<DocOrder> {
    public static final int $stable = 0;
    private final int row;
    private final int sub;

    public static /* synthetic */ DocOrder copy$default(DocOrder docOrder, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = docOrder.row;
        }
        if ((i3 & 2) != 0) {
            i2 = docOrder.sub;
        }
        return docOrder.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRow() {
        return this.row;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSub() {
        return this.sub;
    }

    public final DocOrder copy(int row, int sub) {
        return new DocOrder(row, sub);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocOrder)) {
            return false;
        }
        DocOrder docOrder = (DocOrder) other;
        return this.row == docOrder.row && this.sub == docOrder.sub;
    }

    public int hashCode() {
        return (Integer.hashCode(this.row) * 31) + Integer.hashCode(this.sub);
    }

    public String toString() {
        return "DocOrder(row=" + this.row + ", sub=" + this.sub + ")";
    }

    public DocOrder(int row, int sub) {
        this.row = row;
        this.sub = sub;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getSub() {
        return this.sub;
    }

    @Override // java.lang.Comparable
    public int compareTo(DocOrder other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComparisonsKt.compareValuesBy(this, other, (Function1<? super DocOrder, ? extends Comparable<?>>[]) new Function1[]{new PropertyReference1Impl() { // from class: com.openminis.app.ui.chat.DocOrder.compareTo.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return Integer.valueOf(((DocOrder) receiver0).getRow());
            }
        }, new PropertyReference1Impl() { // from class: com.openminis.app.ui.chat.DocOrder.compareTo.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return Integer.valueOf(((DocOrder) receiver0).getSub());
            }
        }});
    }
}
