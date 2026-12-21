package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/chat/ChatTokenUsage;", "", "inputTokens", "", "outputTokens", "cacheCreationTokens", "cacheReadTokens", "latestContextTokens", "<init>", "(IIIII)V", "getInputTokens", "()I", "getOutputTokens", "getCacheCreationTokens", "getCacheReadTokens", "getLatestContextTokens", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatTokenUsage {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int cacheCreationTokens;
    private final int cacheReadTokens;
    private final int inputTokens;
    private final int latestContextTokens;
    private final int outputTokens;

    public static /* synthetic */ ChatTokenUsage copy$default(ChatTokenUsage chatTokenUsage, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = chatTokenUsage.inputTokens;
        }
        if ((i6 & 2) != 0) {
            i2 = chatTokenUsage.outputTokens;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = chatTokenUsage.cacheCreationTokens;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = chatTokenUsage.cacheReadTokens;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = chatTokenUsage.latestContextTokens;
        }
        return chatTokenUsage.copy(i, i7, i8, i9, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCacheCreationTokens() {
        return this.cacheCreationTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCacheReadTokens() {
        return this.cacheReadTokens;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLatestContextTokens() {
        return this.latestContextTokens;
    }

    public final ChatTokenUsage copy(int inputTokens, int outputTokens, int cacheCreationTokens, int cacheReadTokens, int latestContextTokens) {
        return new ChatTokenUsage(inputTokens, outputTokens, cacheCreationTokens, cacheReadTokens, latestContextTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatTokenUsage)) {
            return false;
        }
        ChatTokenUsage chatTokenUsage = (ChatTokenUsage) other;
        return this.inputTokens == chatTokenUsage.inputTokens && this.outputTokens == chatTokenUsage.outputTokens && this.cacheCreationTokens == chatTokenUsage.cacheCreationTokens && this.cacheReadTokens == chatTokenUsage.cacheReadTokens && this.latestContextTokens == chatTokenUsage.latestContextTokens;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.inputTokens) * 31) + Integer.hashCode(this.outputTokens)) * 31) + Integer.hashCode(this.cacheCreationTokens)) * 31) + Integer.hashCode(this.cacheReadTokens)) * 31) + Integer.hashCode(this.latestContextTokens);
    }

    public String toString() {
        return "ChatTokenUsage(inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cacheCreationTokens=" + this.cacheCreationTokens + ", cacheReadTokens=" + this.cacheReadTokens + ", latestContextTokens=" + this.latestContextTokens + ")";
    }

    public ChatTokenUsage(int inputTokens, int outputTokens, int cacheCreationTokens, int cacheReadTokens, int latestContextTokens) {
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cacheCreationTokens = cacheCreationTokens;
        this.cacheReadTokens = cacheReadTokens;
        this.latestContextTokens = latestContextTokens;
    }

    public final int getInputTokens() {
        return this.inputTokens;
    }

    public final int getOutputTokens() {
        return this.outputTokens;
    }

    public final int getCacheCreationTokens() {
        return this.cacheCreationTokens;
    }

    public final int getCacheReadTokens() {
        return this.cacheReadTokens;
    }

    public final int getLatestContextTokens() {
        return this.latestContextTokens;
    }

    /* JADX INFO: compiled from: ChatModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/ChatTokenUsage$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/ui/chat/ChatTokenUsage;", "json", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatTokenUsage parse(String json) {
            Object objM13175constructorimpl;
            String str = json;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JSONObject o = new JSONObject(json);
                ChatTokenUsage u = new ChatTokenUsage(o.optInt("inputTokens", 0), o.optInt("outputTokens", 0), o.optInt("cacheCreationTokens", 0), o.optInt("cacheReadTokens", 0), o.optInt("latestContextTokens", 0));
                if (u.getInputTokens() == 0 && u.getOutputTokens() == 0 && u.getCacheReadTokens() == 0 && u.getCacheCreationTokens() == 0 && u.getLatestContextTokens() == 0) {
                    u = null;
                }
                objM13175constructorimpl = Result.m13175constructorimpl(u);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (ChatTokenUsage) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
    }
}
