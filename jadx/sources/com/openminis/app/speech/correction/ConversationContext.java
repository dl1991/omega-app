package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/speech/correction/ConversationContext;", "", "rareTermsDigest", "", "recentExcerpts", "", "screen", "Lcom/openminis/app/speech/correction/ScreenContext;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/speech/correction/ScreenContext;)V", "getRareTermsDigest", "()Ljava/lang/String;", "getRecentExcerpts", "()Ljava/util/List;", "getScreen", "()Lcom/openminis/app/speech/correction/ScreenContext;", "isEmpty", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConversationContext {
    private final String rareTermsDigest;
    private final List<String> recentExcerpts;
    private final ScreenContext screen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ConversationContext EMPTY = new ConversationContext(null, null, null, 7, null);

    public ConversationContext() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConversationContext copy$default(ConversationContext conversationContext, String str, List list, ScreenContext screenContext, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationContext.rareTermsDigest;
        }
        if ((i & 2) != 0) {
            list = conversationContext.recentExcerpts;
        }
        if ((i & 4) != 0) {
            screenContext = conversationContext.screen;
        }
        return conversationContext.copy(str, list, screenContext);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRareTermsDigest() {
        return this.rareTermsDigest;
    }

    public final List<String> component2() {
        return this.recentExcerpts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScreenContext getScreen() {
        return this.screen;
    }

    public final ConversationContext copy(String rareTermsDigest, List<String> recentExcerpts, ScreenContext screen) {
        Intrinsics.checkNotNullParameter(recentExcerpts, "recentExcerpts");
        return new ConversationContext(rareTermsDigest, recentExcerpts, screen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationContext)) {
            return false;
        }
        ConversationContext conversationContext = (ConversationContext) other;
        return Intrinsics.areEqual(this.rareTermsDigest, conversationContext.rareTermsDigest) && Intrinsics.areEqual(this.recentExcerpts, conversationContext.recentExcerpts) && Intrinsics.areEqual(this.screen, conversationContext.screen);
    }

    public int hashCode() {
        return ((((this.rareTermsDigest == null ? 0 : this.rareTermsDigest.hashCode()) * 31) + this.recentExcerpts.hashCode()) * 31) + (this.screen != null ? this.screen.hashCode() : 0);
    }

    public String toString() {
        return "ConversationContext(rareTermsDigest=" + this.rareTermsDigest + ", recentExcerpts=" + this.recentExcerpts + ", screen=" + this.screen + ")";
    }

    public ConversationContext(String rareTermsDigest, List<String> recentExcerpts, ScreenContext screen) {
        Intrinsics.checkNotNullParameter(recentExcerpts, "recentExcerpts");
        this.rareTermsDigest = rareTermsDigest;
        this.recentExcerpts = recentExcerpts;
        this.screen = screen;
    }

    public /* synthetic */ ConversationContext(String str, List list, ScreenContext screenContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : screenContext);
    }

    public final String getRareTermsDigest() {
        return this.rareTermsDigest;
    }

    public final List<String> getRecentExcerpts() {
        return this.recentExcerpts;
    }

    public final ScreenContext getScreen() {
        return this.screen;
    }

    public final boolean isEmpty() {
        String str = this.rareTermsDigest;
        return (str == null || str.length() == 0) && this.recentExcerpts.isEmpty() && this.screen == null;
    }

    /* JADX INFO: compiled from: CorrectionContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/speech/correction/ConversationContext$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/openminis/app/speech/correction/ConversationContext;", "getEMPTY", "()Lcom/openminis/app/speech/correction/ConversationContext;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ConversationContext getEMPTY() {
            return ConversationContext.EMPTY;
        }
    }
}
