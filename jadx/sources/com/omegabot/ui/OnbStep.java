package com.omegabot.ui;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J!\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R)\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006\""}, d2 = {"Lcom/omegabot/ui/OnbStep;", "", ChatSearchUnits.TITLE, "", ChatSearchUnits.BODY, "done", "", "actions", "", "Lkotlin/Pair;", "Lkotlin/Function0;", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "getDone", "()Z", "getActions", "()Ljava/util/List;", "getError", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class OnbStep {
    private final List<Pair<String, Function0<Unit>>> actions;
    private final String body;
    private final boolean done;
    private final String error;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnbStep copy$default(OnbStep onbStep, String str, String str2, boolean z, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onbStep.title;
        }
        if ((i & 2) != 0) {
            str2 = onbStep.body;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            z = onbStep.done;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            list = onbStep.actions;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            str3 = onbStep.error;
        }
        return onbStep.copy(str, str4, z2, list2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDone() {
        return this.done;
    }

    public final List<Pair<String, Function0<Unit>>> component4() {
        return this.actions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final OnbStep copy(String title, String body, boolean done, List<? extends Pair<String, ? extends Function0<Unit>>> actions, String error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new OnbStep(title, body, done, actions, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnbStep)) {
            return false;
        }
        OnbStep onbStep = (OnbStep) other;
        return Intrinsics.areEqual(this.title, onbStep.title) && Intrinsics.areEqual(this.body, onbStep.body) && this.done == onbStep.done && Intrinsics.areEqual(this.actions, onbStep.actions) && Intrinsics.areEqual(this.error, onbStep.error);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + Boolean.hashCode(this.done)) * 31) + this.actions.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public String toString() {
        return "OnbStep(title=" + this.title + ", body=" + this.body + ", done=" + this.done + ", actions=" + this.actions + ", error=" + this.error + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnbStep(String title, String body, boolean done, List<? extends Pair<String, ? extends Function0<Unit>>> actions, String error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.title = title;
        this.body = body;
        this.done = done;
        this.actions = actions;
        this.error = error;
    }

    public /* synthetic */ OnbStep(String str, String str2, boolean z, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, list, (i & 16) != 0 ? null : str3);
    }

    public final List<Pair<String, Function0<Unit>>> getActions() {
        return this.actions;
    }

    public final String getBody() {
        return this.body;
    }

    public final boolean getDone() {
        return this.done;
    }

    public final String getError() {
        return this.error;
    }

    public final String getTitle() {
        return this.title;
    }
}
