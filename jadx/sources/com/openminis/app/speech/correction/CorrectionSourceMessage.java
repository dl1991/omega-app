package com.openminis.app.speech.correction;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionSourceMessage;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;", "text", "", "<init>", "(Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;Ljava/lang/String;)V", "getRole", "()Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Role", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CorrectionSourceMessage {
    public static final int $stable = 0;
    private final Role role;
    private final String text;

    public static /* synthetic */ CorrectionSourceMessage copy$default(CorrectionSourceMessage correctionSourceMessage, Role role, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            role = correctionSourceMessage.role;
        }
        if ((i & 2) != 0) {
            str = correctionSourceMessage.text;
        }
        return correctionSourceMessage.copy(role, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final CorrectionSourceMessage copy(Role role, String text) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        return new CorrectionSourceMessage(role, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrectionSourceMessage)) {
            return false;
        }
        CorrectionSourceMessage correctionSourceMessage = (CorrectionSourceMessage) other;
        return this.role == correctionSourceMessage.role && Intrinsics.areEqual(this.text, correctionSourceMessage.text);
    }

    public int hashCode() {
        return (this.role.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "CorrectionSourceMessage(role=" + this.role + ", text=" + this.text + ")";
    }

    public CorrectionSourceMessage(Role role, String text) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        this.role = role;
        this.text = text;
    }

    public final Role getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }

    /* JADX INFO: compiled from: CorrectionContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "USER", "ASSISTANT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Role {
        USER("用户"),
        ASSISTANT("AI");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Role(String label) {
            this.label = label;
        }

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }
}
