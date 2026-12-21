package com.openminis.app.ui.chat;

import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/TextSelection;", "", RootControl.KEY_START, "Lcom/openminis/app/ui/chat/TextPosition;", "end", "<init>", "(Lcom/openminis/app/ui/chat/TextPosition;Lcom/openminis/app/ui/chat/TextPosition;)V", "getStart", "()Lcom/openminis/app/ui/chat/TextPosition;", "getEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextSelection {
    public static final int $stable = 0;
    private final TextPosition end;
    private final TextPosition start;

    public static /* synthetic */ TextSelection copy$default(TextSelection textSelection, TextPosition textPosition, TextPosition textPosition2, int i, Object obj) {
        if ((i & 1) != 0) {
            textPosition = textSelection.start;
        }
        if ((i & 2) != 0) {
            textPosition2 = textSelection.end;
        }
        return textSelection.copy(textPosition, textPosition2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextPosition getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextPosition getEnd() {
        return this.end;
    }

    public final TextSelection copy(TextPosition start, TextPosition end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return new TextSelection(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSelection)) {
            return false;
        }
        TextSelection textSelection = (TextSelection) other;
        return Intrinsics.areEqual(this.start, textSelection.start) && Intrinsics.areEqual(this.end, textSelection.end);
    }

    public int hashCode() {
        return (this.start.hashCode() * 31) + this.end.hashCode();
    }

    public String toString() {
        return "TextSelection(start=" + this.start + ", end=" + this.end + ")";
    }

    public TextSelection(TextPosition start, TextPosition end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.start = start;
        this.end = end;
    }

    public final TextPosition getStart() {
        return this.start;
    }

    public final TextPosition getEnd() {
        return this.end;
    }
}
