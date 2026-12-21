package com.mibot.core.gate;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.IrrevAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmationGate.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/gate/ConfirmationRequest;", "", "action", "Lcom/mibot/core/risk/IrrevAction;", "target", "", "content", "amount", KnowledgeIndex.APP, "<init>", "(Lcom/mibot/core/risk/IrrevAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Lcom/mibot/core/risk/IrrevAction;", "getTarget", "()Ljava/lang/String;", "getContent", "getAmount", "getApp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConfirmationRequest {
    private final IrrevAction action;
    private final String amount;
    private final String app;
    private final String content;
    private final String target;

    public static /* synthetic */ ConfirmationRequest copy$default(ConfirmationRequest confirmationRequest, IrrevAction irrevAction, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            irrevAction = confirmationRequest.action;
        }
        if ((i & 2) != 0) {
            str = confirmationRequest.target;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = confirmationRequest.content;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = confirmationRequest.amount;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = confirmationRequest.app;
        }
        return confirmationRequest.copy(irrevAction, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IrrevAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    public final ConfirmationRequest copy(IrrevAction action, String target, String content, String amount, String app) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(app, "app");
        return new ConfirmationRequest(action, target, content, amount, app);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmationRequest)) {
            return false;
        }
        ConfirmationRequest confirmationRequest = (ConfirmationRequest) other;
        return this.action == confirmationRequest.action && Intrinsics.areEqual(this.target, confirmationRequest.target) && Intrinsics.areEqual(this.content, confirmationRequest.content) && Intrinsics.areEqual(this.amount, confirmationRequest.amount) && Intrinsics.areEqual(this.app, confirmationRequest.app);
    }

    public int hashCode() {
        return (((((((this.action.hashCode() * 31) + this.target.hashCode()) * 31) + this.content.hashCode()) * 31) + (this.amount == null ? 0 : this.amount.hashCode())) * 31) + this.app.hashCode();
    }

    public String toString() {
        return "ConfirmationRequest(action=" + this.action + ", target=" + this.target + ", content=" + this.content + ", amount=" + this.amount + ", app=" + this.app + ")";
    }

    public ConfirmationRequest(IrrevAction action, String target, String content, String amount, String app) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(app, "app");
        this.action = action;
        this.target = target;
        this.content = content;
        this.amount = amount;
        this.app = app;
    }

    public final IrrevAction getAction() {
        return this.action;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTarget() {
        return this.target;
    }
}
