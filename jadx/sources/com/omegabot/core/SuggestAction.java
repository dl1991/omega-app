package com.omegabot.core;

import com.mibot.core.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/omegabot/core/SuggestAction;", "", "label", "", PageDialog.PROMPT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getPrompt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestAction {
    public static final int $stable = 0;
    private final String label;
    private final String prompt;

    public static /* synthetic */ SuggestAction copy$default(SuggestAction suggestAction, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = suggestAction.label;
        }
        if ((i & 2) != 0) {
            str2 = suggestAction.prompt;
        }
        return suggestAction.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    public final SuggestAction copy(String label, String prompt) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return new SuggestAction(label, prompt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestAction)) {
            return false;
        }
        SuggestAction suggestAction = (SuggestAction) other;
        return Intrinsics.areEqual(this.label, suggestAction.label) && Intrinsics.areEqual(this.prompt, suggestAction.prompt);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.prompt.hashCode();
    }

    public String toString() {
        return "SuggestAction(label=" + this.label + ", prompt=" + this.prompt + ")";
    }

    public SuggestAction(String label, String prompt) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.label = label;
        this.prompt = prompt;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPrompt() {
        return this.prompt;
    }
}
