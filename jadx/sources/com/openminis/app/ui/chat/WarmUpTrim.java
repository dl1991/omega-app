package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.data.model.LLMMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/WarmUpTrim;", "", AppsAfterTask.KEY_KEPT, "", "Lcom/openminis/app/data/model/LLMMessage;", "decided", "", "<init>", "(Ljava/util/List;Z)V", "getKept", "()Ljava/util/List;", "getDecided", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WarmUpTrim {
    public static final int $stable = 8;
    private final boolean decided;
    private final List<LLMMessage> kept;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WarmUpTrim copy$default(WarmUpTrim warmUpTrim, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = warmUpTrim.kept;
        }
        if ((i & 2) != 0) {
            z = warmUpTrim.decided;
        }
        return warmUpTrim.copy(list, z);
    }

    public final List<LLMMessage> component1() {
        return this.kept;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDecided() {
        return this.decided;
    }

    public final WarmUpTrim copy(List<LLMMessage> kept, boolean decided) {
        Intrinsics.checkNotNullParameter(kept, "kept");
        return new WarmUpTrim(kept, decided);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarmUpTrim)) {
            return false;
        }
        WarmUpTrim warmUpTrim = (WarmUpTrim) other;
        return Intrinsics.areEqual(this.kept, warmUpTrim.kept) && this.decided == warmUpTrim.decided;
    }

    public int hashCode() {
        return (this.kept.hashCode() * 31) + Boolean.hashCode(this.decided);
    }

    public String toString() {
        return "WarmUpTrim(kept=" + this.kept + ", decided=" + this.decided + ")";
    }

    public WarmUpTrim(List<LLMMessage> kept, boolean decided) {
        Intrinsics.checkNotNullParameter(kept, "kept");
        this.kept = kept;
        this.decided = decided;
    }

    public final boolean getDecided() {
        return this.decided;
    }

    public final List<LLMMessage> getKept() {
        return this.kept;
    }
}
