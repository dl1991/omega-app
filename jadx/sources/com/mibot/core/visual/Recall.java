package com.mibot.core.visual;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shots.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/visual/Recall;", "", "id", "", "step", KnowledgeIndex.APP, "", "png", "", "elementsText", "<init>", "(IILjava/lang/String;[BLjava/lang/String;)V", "getId", "()I", "getStep", "getApp", "()Ljava/lang/String;", "getPng", "()[B", "getElementsText", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Recall {
    private final String app;
    private final String elementsText;
    private final int id;
    private final byte[] png;
    private final int step;

    public Recall(int id, int step, String app, byte[] png, String elementsText) {
        Intrinsics.checkNotNullParameter(elementsText, "elementsText");
        this.id = id;
        this.step = step;
        this.app = app;
        this.png = png;
        this.elementsText = elementsText;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getElementsText() {
        return this.elementsText;
    }

    public final int getId() {
        return this.id;
    }

    public final byte[] getPng() {
        return this.png;
    }

    public final int getStep() {
        return this.step;
    }
}
