package com.mibot.core.tool;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tools.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/tool/Outcome;", "", "Failure", "Takeover", "Input", "Confirm", "Lcom/mibot/core/tool/Outcome$Confirm;", "Lcom/mibot/core/tool/Outcome$Failure;", "Lcom/mibot/core/tool/Outcome$Input;", "Lcom/mibot/core/tool/Outcome$Takeover;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Outcome {

    /* JADX INFO: compiled from: Tools.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/tool/Outcome$Failure;", "Lcom/mibot/core/tool/Outcome;", "message", "", "subtype", "recoverable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "getSubtype", "getRecoverable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure implements Outcome {
        private final String message;
        private final boolean recoverable;
        private final String subtype;

        public static /* synthetic */ Failure copy$default(Failure failure, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failure.message;
            }
            if ((i & 2) != 0) {
                str2 = failure.subtype;
            }
            if ((i & 4) != 0) {
                z = failure.recoverable;
            }
            return failure.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public final Failure copy(String message, String subtype, boolean recoverable) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(subtype, "subtype");
            return new Failure(message, subtype, recoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.message, failure.message) && Intrinsics.areEqual(this.subtype, failure.subtype) && this.recoverable == failure.recoverable;
        }

        public int hashCode() {
            return (((this.message.hashCode() * 31) + this.subtype.hashCode()) * 31) + Boolean.hashCode(this.recoverable);
        }

        public String toString() {
            return "Failure(message=" + this.message + ", subtype=" + this.subtype + ", recoverable=" + this.recoverable + ")";
        }

        public Failure(String message, String subtype, boolean recoverable) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(subtype, "subtype");
            this.message = message;
            this.subtype = subtype;
            this.recoverable = recoverable;
        }

        public /* synthetic */ Failure(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "interaction_failed" : str2, (i & 4) != 0 ? false : z);
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public final String getSubtype() {
            return this.subtype;
        }
    }

    /* JADX INFO: compiled from: Tools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/tool/Outcome$Takeover;", "Lcom/mibot/core/tool/Outcome;", HelperHandoff.KEY_REASON, "", "message", "item", "amount", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "getItem", "getAmount", "getAddress", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Takeover implements Outcome {
        private final String address;
        private final String amount;
        private final String item;
        private final String message;
        private final String reason;

        public static /* synthetic */ Takeover copy$default(Takeover takeover, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = takeover.reason;
            }
            if ((i & 2) != 0) {
                str2 = takeover.message;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = takeover.item;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = takeover.amount;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = takeover.address;
            }
            return takeover.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        public final Takeover copy(String reason, String message, String item, String amount, String address) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Takeover(reason, message, item, amount, address);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Takeover)) {
                return false;
            }
            Takeover takeover = (Takeover) other;
            return Intrinsics.areEqual(this.reason, takeover.reason) && Intrinsics.areEqual(this.message, takeover.message) && Intrinsics.areEqual(this.item, takeover.item) && Intrinsics.areEqual(this.amount, takeover.amount) && Intrinsics.areEqual(this.address, takeover.address);
        }

        public int hashCode() {
            return (((((((this.reason.hashCode() * 31) + this.message.hashCode()) * 31) + (this.item == null ? 0 : this.item.hashCode())) * 31) + (this.amount == null ? 0 : this.amount.hashCode())) * 31) + (this.address != null ? this.address.hashCode() : 0);
        }

        public String toString() {
            return "Takeover(reason=" + this.reason + ", message=" + this.message + ", item=" + this.item + ", amount=" + this.amount + ", address=" + this.address + ")";
        }

        public Takeover(String reason, String message, String item, String amount, String address) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            this.reason = reason;
            this.message = message;
            this.item = item;
            this.amount = amount;
            this.address = address;
        }

        public /* synthetic */ Takeover(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getItem() {
            return this.item;
        }
    }

    /* JADX INFO: compiled from: Tools.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/tool/Outcome$Input;", "Lcom/mibot/core/tool/Outcome;", PageDialog.PROMPT, "", "options", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPrompt", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Input implements Outcome {
        private final List<String> options;
        private final String prompt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Input copy$default(Input input, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = input.prompt;
            }
            if ((i & 2) != 0) {
                list = input.options;
            }
            return input.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        public final List<String> component2() {
            return this.options;
        }

        public final Input copy(String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return new Input(prompt, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.prompt, input.prompt) && Intrinsics.areEqual(this.options, input.options);
        }

        public int hashCode() {
            return (this.prompt.hashCode() * 31) + (this.options == null ? 0 : this.options.hashCode());
        }

        public String toString() {
            return "Input(prompt=" + this.prompt + ", options=" + this.options + ")";
        }

        public Input(String prompt, List<String> list) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            this.prompt = prompt;
            this.options = list;
        }

        public /* synthetic */ Input(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : list);
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final String getPrompt() {
            return this.prompt;
        }
    }

    /* JADX INFO: compiled from: Tools.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/tool/Outcome$Confirm;", "Lcom/mibot/core/tool/Outcome;", "request", "Lcom/mibot/core/gate/ConfirmationRequest;", "foregroundApp", "", "<init>", "(Lcom/mibot/core/gate/ConfirmationRequest;Ljava/lang/String;)V", "getRequest", "()Lcom/mibot/core/gate/ConfirmationRequest;", "getForegroundApp", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Confirm implements Outcome {
        private final String foregroundApp;
        private final ConfirmationRequest request;

        public static /* synthetic */ Confirm copy$default(Confirm confirm, ConfirmationRequest confirmationRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                confirmationRequest = confirm.request;
            }
            if ((i & 2) != 0) {
                str = confirm.foregroundApp;
            }
            return confirm.copy(confirmationRequest, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfirmationRequest getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getForegroundApp() {
            return this.foregroundApp;
        }

        public final Confirm copy(ConfirmationRequest request, String foregroundApp) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new Confirm(request, foregroundApp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirm)) {
                return false;
            }
            Confirm confirm = (Confirm) other;
            return Intrinsics.areEqual(this.request, confirm.request) && Intrinsics.areEqual(this.foregroundApp, confirm.foregroundApp);
        }

        public int hashCode() {
            return (this.request.hashCode() * 31) + (this.foregroundApp == null ? 0 : this.foregroundApp.hashCode());
        }

        public String toString() {
            return "Confirm(request=" + this.request + ", foregroundApp=" + this.foregroundApp + ")";
        }

        public Confirm(ConfirmationRequest request, String foregroundApp) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.foregroundApp = foregroundApp;
        }

        public final String getForegroundApp() {
            return this.foregroundApp;
        }

        public final ConfirmationRequest getRequest() {
            return this.request;
        }
    }
}
