package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageInfo.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/PageDialog;", "", "kind", "", "message", "defaultText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Ljava/lang/String;", "getMessage", "getDefaultText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageDialog {
    public static final String ALERT = "alert";
    public static final String BEFORE_UNLOAD = "beforeunload";
    public static final String CONFIRM = "confirm";
    public static final int MAX_MESSAGE = 500;
    public static final String PROMPT = "prompt";
    private final String defaultText;
    private final String kind;
    private final String message;

    public static /* synthetic */ PageDialog copy$default(PageDialog pageDialog, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageDialog.kind;
        }
        if ((i & 2) != 0) {
            str2 = pageDialog.message;
        }
        if ((i & 4) != 0) {
            str3 = pageDialog.defaultText;
        }
        return pageDialog.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDefaultText() {
        return this.defaultText;
    }

    public final PageDialog copy(String kind, String message, String defaultText) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        return new PageDialog(kind, message, defaultText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageDialog)) {
            return false;
        }
        PageDialog pageDialog = (PageDialog) other;
        return Intrinsics.areEqual(this.kind, pageDialog.kind) && Intrinsics.areEqual(this.message, pageDialog.message) && Intrinsics.areEqual(this.defaultText, pageDialog.defaultText);
    }

    public int hashCode() {
        return (((this.kind.hashCode() * 31) + this.message.hashCode()) * 31) + (this.defaultText == null ? 0 : this.defaultText.hashCode());
    }

    public String toString() {
        return "PageDialog(kind=" + this.kind + ", message=" + this.message + ", defaultText=" + this.defaultText + ")";
    }

    public PageDialog(String kind, String message, String defaultText) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        this.kind = kind;
        this.message = message;
        this.defaultText = defaultText;
    }

    public /* synthetic */ PageDialog(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public final String getDefaultText() {
        return this.defaultText;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getMessage() {
        return this.message;
    }
}
