package com.openminis.app.sandbox.offload;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "", "<init>", "()V", "Success", "Failed", "NoModel", "Lcom/openminis/app/sandbox/offload/ProviderOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/ProviderOutcome$NoModel;", "Lcom/openminis/app/sandbox/offload/ProviderOutcome$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ProviderOutcome {
    public static final int $stable = 0;

    public /* synthetic */ ProviderOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/ProviderOutcome$Success;", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "text", "", "model", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;)V", "getText", "()Ljava/lang/String;", "getModel", "()Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success extends ProviderOutcome {
        public static final int $stable = 0;
        private final SpeechEngines.VoiceModel model;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String text, SpeechEngines.VoiceModel model) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(model, "model");
            this.text = text;
            this.model = model;
        }

        public final SpeechEngines.VoiceModel getModel() {
            return this.model;
        }

        public final String getText() {
            return this.text;
        }
    }

    private ProviderOutcome() {
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/sandbox/offload/ProviderOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "errors", "", "Lkotlin/Pair;", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "", "<init>", "(Ljava/util/List;)V", "getErrors", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends ProviderOutcome {
        public static final int $stable = 8;
        private final List<Pair<SpeechEngines.VoiceModel, String>> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(List<Pair<SpeechEngines.VoiceModel, String>> errors) {
            super(null);
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
        }

        public final List<Pair<SpeechEngines.VoiceModel, String>> getErrors() {
            return this.errors;
        }
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/offload/ProviderOutcome$NoModel;", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoModel extends ProviderOutcome {
        public static final int $stable = 0;
        public static final NoModel INSTANCE = new NoModel();

        private NoModel() {
            super(null);
        }
    }
}
