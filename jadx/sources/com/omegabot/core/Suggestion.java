package com.omegabot.core;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006("}, d2 = {"Lcom/omegabot/core/Suggestion;", "", "id", "", "text", "actions", "", "Lcom/omegabot/core/SuggestAction;", "planGoal", "payment", "", MainScreenWatch.KEY_AT, "", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZJLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getText", "getActions", "()Ljava/util/List;", "getPlanGoal", "getPayment", "()Z", "getAt", "()J", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Suggestion {
    public static final int $stable = 8;
    private final List<SuggestAction> actions;
    private final long at;
    private final String id;
    private final boolean payment;
    private final String planGoal;
    private final String status;
    private final String text;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<SuggestAction> component3() {
        return this.actions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanGoal() {
        return this.planGoal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPayment() {
        return this.payment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final Suggestion copy(String id, String text, List<SuggestAction> actions, String planGoal, boolean payment, long at, String status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Suggestion(id, text, actions, planGoal, payment, at, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) other;
        return Intrinsics.areEqual(this.id, suggestion.id) && Intrinsics.areEqual(this.text, suggestion.text) && Intrinsics.areEqual(this.actions, suggestion.actions) && Intrinsics.areEqual(this.planGoal, suggestion.planGoal) && this.payment == suggestion.payment && this.at == suggestion.at && Intrinsics.areEqual(this.status, suggestion.status);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.actions.hashCode()) * 31) + (this.planGoal == null ? 0 : this.planGoal.hashCode())) * 31) + Boolean.hashCode(this.payment)) * 31) + Long.hashCode(this.at)) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "Suggestion(id=" + this.id + ", text=" + this.text + ", actions=" + this.actions + ", planGoal=" + this.planGoal + ", payment=" + this.payment + ", at=" + this.at + ", status=" + this.status + ")";
    }

    public Suggestion(String id, String text, List<SuggestAction> actions, String planGoal, boolean payment, long at, String status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.text = text;
        this.actions = actions;
        this.planGoal = planGoal;
        this.payment = payment;
        this.at = at;
        this.status = status;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Suggestion(String str, String str2, List list, String str3, boolean z, long j, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String strTake;
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            strTake = StringsKt.take(string, 10);
        } else {
            strTake = str;
        }
        this(strTake, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? System.currentTimeMillis() : j, (i & 64) != 0 ? "new" : str4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final List<SuggestAction> getActions() {
        return this.actions;
    }

    public final String getPlanGoal() {
        return this.planGoal;
    }

    public final boolean getPayment() {
        return this.payment;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getStatus() {
        return this.status;
    }
}
