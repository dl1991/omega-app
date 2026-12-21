package com.mibot.core.cap.web;

import androidx.navigation.compose.DialogNavigator;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageDialogs.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/DialogAnswer;", "", "NoDialog", "Answered", "Lcom/mibot/core/cap/web/DialogAnswer$Answered;", "Lcom/mibot/core/cap/web/DialogAnswer$NoDialog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DialogAnswer {

    /* JADX INFO: compiled from: PageDialogs.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/web/DialogAnswer$NoDialog;", "Lcom/mibot/core/cap/web/DialogAnswer;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoDialog implements DialogAnswer {
        public static final NoDialog INSTANCE = new NoDialog();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoDialog)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1170419748;
        }

        public String toString() {
            return "NoDialog";
        }

        private NoDialog() {
        }
    }

    /* JADX INFO: compiled from: PageDialogs.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/DialogAnswer$Answered;", "Lcom/mibot/core/cap/web/DialogAnswer;", DialogNavigator.NAME, "Lcom/mibot/core/uistate/PageDialog;", HelperHandoff.KEY_ACCEPTED, "", "textIgnored", "<init>", "(Lcom/mibot/core/uistate/PageDialog;ZZ)V", "getDialog", "()Lcom/mibot/core/uistate/PageDialog;", "getAccepted", "()Z", "getTextIgnored", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Answered implements DialogAnswer {
        private final boolean accepted;
        private final PageDialog dialog;
        private final boolean textIgnored;

        public static /* synthetic */ Answered copy$default(Answered answered, PageDialog pageDialog, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                pageDialog = answered.dialog;
            }
            if ((i & 2) != 0) {
                z = answered.accepted;
            }
            if ((i & 4) != 0) {
                z2 = answered.textIgnored;
            }
            return answered.copy(pageDialog, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PageDialog getDialog() {
            return this.dialog;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTextIgnored() {
            return this.textIgnored;
        }

        public final Answered copy(PageDialog dialog, boolean accepted, boolean textIgnored) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            return new Answered(dialog, accepted, textIgnored);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answered)) {
                return false;
            }
            Answered answered = (Answered) other;
            return Intrinsics.areEqual(this.dialog, answered.dialog) && this.accepted == answered.accepted && this.textIgnored == answered.textIgnored;
        }

        public int hashCode() {
            return (((this.dialog.hashCode() * 31) + Boolean.hashCode(this.accepted)) * 31) + Boolean.hashCode(this.textIgnored);
        }

        public String toString() {
            return "Answered(dialog=" + this.dialog + ", accepted=" + this.accepted + ", textIgnored=" + this.textIgnored + ")";
        }

        public Answered(PageDialog dialog, boolean accepted, boolean textIgnored) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.dialog = dialog;
            this.accepted = accepted;
            this.textIgnored = textIgnored;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        public final PageDialog getDialog() {
            return this.dialog;
        }

        public final boolean getTextIgnored() {
            return this.textIgnored;
        }
    }
}
