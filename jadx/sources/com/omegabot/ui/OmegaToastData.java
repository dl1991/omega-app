package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001&BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/omegabot/ui/OmegaToastData;", "", "message", "", "actionLabel", "onAction", "Lkotlin/Function0;", "", "onTimeout", "tone", "Lcom/omegabot/ui/OmegaToastData$Tone;", "id", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/omegabot/ui/OmegaToastData$Tone;J)V", "getMessage", "()Ljava/lang/String;", "getActionLabel", "getOnAction", "()Lkotlin/jvm/functions/Function0;", "getOnTimeout", "getTone", "()Lcom/omegabot/ui/OmegaToastData$Tone;", "getId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Tone", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaToastData {
    public static final int $stable = 0;
    private final String actionLabel;
    private final long id;
    private final String message;
    private final Function0<Unit> onAction;
    private final Function0<Unit> onTimeout;
    private final Tone tone;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmegaToastData copy$default(OmegaToastData omegaToastData, String str, String str2, Function0 function0, Function0 function1, Tone tone, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omegaToastData.message;
        }
        if ((i & 2) != 0) {
            str2 = omegaToastData.actionLabel;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            function0 = omegaToastData.onAction;
        }
        Function0 function2 = function0;
        if ((i & 8) != 0) {
            function1 = omegaToastData.onTimeout;
        }
        Function0 function3 = function1;
        if ((i & 16) != 0) {
            tone = omegaToastData.tone;
        }
        Tone tone2 = tone;
        if ((i & 32) != 0) {
            j = omegaToastData.id;
        }
        return omegaToastData.copy(str, str3, function2, function3, tone2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final Function0<Unit> component3() {
        return this.onAction;
    }

    public final Function0<Unit> component4() {
        return this.onTimeout;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Tone getTone() {
        return this.tone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final OmegaToastData copy(String message, String actionLabel, Function0<Unit> onAction, Function0<Unit> onTimeout, Tone tone, long id) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tone, "tone");
        return new OmegaToastData(message, actionLabel, onAction, onTimeout, tone, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaToastData)) {
            return false;
        }
        OmegaToastData omegaToastData = (OmegaToastData) other;
        return Intrinsics.areEqual(this.message, omegaToastData.message) && Intrinsics.areEqual(this.actionLabel, omegaToastData.actionLabel) && Intrinsics.areEqual(this.onAction, omegaToastData.onAction) && Intrinsics.areEqual(this.onTimeout, omegaToastData.onTimeout) && this.tone == omegaToastData.tone && this.id == omegaToastData.id;
    }

    public int hashCode() {
        return (((((((((this.message.hashCode() * 31) + (this.actionLabel == null ? 0 : this.actionLabel.hashCode())) * 31) + (this.onAction == null ? 0 : this.onAction.hashCode())) * 31) + (this.onTimeout != null ? this.onTimeout.hashCode() : 0)) * 31) + this.tone.hashCode()) * 31) + Long.hashCode(this.id);
    }

    public String toString() {
        return "OmegaToastData(message=" + this.message + ", actionLabel=" + this.actionLabel + ", onAction=" + this.onAction + ", onTimeout=" + this.onTimeout + ", tone=" + this.tone + ", id=" + this.id + ")";
    }

    public OmegaToastData(String message, String actionLabel, Function0<Unit> function0, Function0<Unit> function1, Tone tone, long id) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tone, "tone");
        this.message = message;
        this.actionLabel = actionLabel;
        this.onAction = function0;
        this.onTimeout = function1;
        this.tone = tone;
        this.id = id;
    }

    public /* synthetic */ OmegaToastData(String str, String str2, Function0 function0, Function0 function1, Tone tone, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : function0, (i & 8) == 0 ? function1 : null, (i & 16) != 0 ? Tone.NEUTRAL : tone, (i & 32) != 0 ? System.nanoTime() : j);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final Function0<Unit> getOnAction() {
        return this.onAction;
    }

    public final Function0<Unit> getOnTimeout() {
        return this.onTimeout;
    }

    public final Tone getTone() {
        return this.tone;
    }

    public final long getId() {
        return this.id;
    }

    /* JADX INFO: compiled from: OmegaNav.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaToastData$Tone;", "", "<init>", "(Ljava/lang/String;I)V", "NEUTRAL", "OK", "WARN", "BAD", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tone {
        NEUTRAL,
        OK,
        WARN,
        BAD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Tone> getEntries() {
            return $ENTRIES;
        }
    }
}
