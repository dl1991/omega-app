package com.mibot.core.agent;

import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeforeAccept.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/agent/BeforeAccept;", "", HttpHeaders.ACCEPT, "Continue", "Lcom/mibot/core/agent/BeforeAccept$Accept;", "Lcom/mibot/core/agent/BeforeAccept$Continue;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BeforeAccept {

    /* JADX INFO: compiled from: BeforeAccept.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/agent/BeforeAccept$Accept;", "Lcom/mibot/core/agent/BeforeAccept;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Accept implements BeforeAccept {
        public static final Accept INSTANCE = new Accept();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accept)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 877726055;
        }

        public String toString() {
            return HttpHeaders.ACCEPT;
        }

        private Accept() {
        }
    }

    /* JADX INFO: compiled from: BeforeAccept.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/agent/BeforeAccept$Continue;", "Lcom/mibot/core/agent/BeforeAccept;", AppsAfterTask.KEY_NOTE, "", "<init>", "(Ljava/lang/String;)V", "getNote", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Continue implements BeforeAccept {
        private final String note;

        public static /* synthetic */ Continue copy$default(Continue r0, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = r0.note;
            }
            return r0.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final Continue copy(String note) {
            Intrinsics.checkNotNullParameter(note, "note");
            return new Continue(note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Continue) && Intrinsics.areEqual(this.note, ((Continue) other).note);
        }

        public int hashCode() {
            return this.note.hashCode();
        }

        public String toString() {
            return "Continue(note=" + this.note + ")";
        }

        public Continue(String note) {
            Intrinsics.checkNotNullParameter(note, "note");
            this.note = note;
        }

        public final String getNote() {
            return this.note;
        }
    }
}
