package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "", "Selected", "NotASelect", "Disabled", "NoSuchOption", "OptionDisabled", "NotApplied", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$Disabled;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$NoSuchOption;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$NotASelect;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$NotApplied;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$OptionDisabled;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome$Selected;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SelectOutcome {

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$Selected;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "index", "", "text", "", "changed", "", "byScript", "<init>", "(ILjava/lang/String;ZZ)V", "getIndex", "()I", "getText", "()Ljava/lang/String;", "getChanged", "()Z", "getByScript", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Selected implements SelectOutcome {
        private final boolean byScript;
        private final boolean changed;
        private final int index;
        private final String text;

        public static /* synthetic */ Selected copy$default(Selected selected, int i, String str, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = selected.index;
            }
            if ((i2 & 2) != 0) {
                str = selected.text;
            }
            if ((i2 & 4) != 0) {
                z = selected.changed;
            }
            if ((i2 & 8) != 0) {
                z2 = selected.byScript;
            }
            return selected.copy(i, str, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getChanged() {
            return this.changed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getByScript() {
            return this.byScript;
        }

        public final Selected copy(int index, String text, boolean changed, boolean byScript) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Selected(index, text, changed, byScript);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Selected)) {
                return false;
            }
            Selected selected = (Selected) other;
            return this.index == selected.index && Intrinsics.areEqual(this.text, selected.text) && this.changed == selected.changed && this.byScript == selected.byScript;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.index) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.changed)) * 31) + Boolean.hashCode(this.byScript);
        }

        public String toString() {
            return "Selected(index=" + this.index + ", text=" + this.text + ", changed=" + this.changed + ", byScript=" + this.byScript + ")";
        }

        public Selected(int index, String text, boolean changed, boolean byScript) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.index = index;
            this.text = text;
            this.changed = changed;
            this.byScript = byScript;
        }

        public final boolean getByScript() {
            return this.byScript;
        }

        public final boolean getChanged() {
            return this.changed;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$NotASelect;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotASelect implements SelectOutcome {
        public static final NotASelect INSTANCE = new NotASelect();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotASelect)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1374067638;
        }

        public String toString() {
            return "NotASelect";
        }

        private NotASelect() {
        }
    }

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$Disabled;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Disabled implements SelectOutcome {
        public static final Disabled INSTANCE = new Disabled();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disabled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 775912136;
        }

        public String toString() {
            return "Disabled";
        }

        private Disabled() {
        }
    }

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$NoSuchOption;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "available", "", "", "<init>", "(Ljava/util/List;)V", "getAvailable", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoSuchOption implements SelectOutcome {
        private final List<String> available;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NoSuchOption copy$default(NoSuchOption noSuchOption, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = noSuchOption.available;
            }
            return noSuchOption.copy(list);
        }

        public final List<String> component1() {
            return this.available;
        }

        public final NoSuchOption copy(List<String> available) {
            Intrinsics.checkNotNullParameter(available, "available");
            return new NoSuchOption(available);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoSuchOption) && Intrinsics.areEqual(this.available, ((NoSuchOption) other).available);
        }

        public int hashCode() {
            return this.available.hashCode();
        }

        public String toString() {
            return "NoSuchOption(available=" + this.available + ")";
        }

        public NoSuchOption(List<String> available) {
            Intrinsics.checkNotNullParameter(available, "available");
            this.available = available;
        }

        public final List<String> getAvailable() {
            return this.available;
        }
    }

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$OptionDisabled;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OptionDisabled implements SelectOutcome {
        private final String text;

        public static /* synthetic */ OptionDisabled copy$default(OptionDisabled optionDisabled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = optionDisabled.text;
            }
            return optionDisabled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final OptionDisabled copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new OptionDisabled(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptionDisabled) && Intrinsics.areEqual(this.text, ((OptionDisabled) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "OptionDisabled(text=" + this.text + ")";
        }

        public OptionDisabled(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectOutcome$NotApplied;", "Lcom/mibot/core/cap/web/cdp/SelectOutcome;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotApplied implements SelectOutcome {
        private final String text;

        public static /* synthetic */ NotApplied copy$default(NotApplied notApplied, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notApplied.text;
            }
            return notApplied.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final NotApplied copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new NotApplied(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotApplied) && Intrinsics.areEqual(this.text, ((NotApplied) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "NotApplied(text=" + this.text + ")";
        }

        public NotApplied(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }
}
