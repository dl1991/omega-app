package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/run/Delivery;", "", "id", "", "getId", "()Ljava/lang/String;", "threadId", "getThreadId", "Ask", "Result", "Progress", "Notice", "Lcom/mibot/core/run/Delivery$Ask;", "Lcom/mibot/core/run/Delivery$Notice;", "Lcom/mibot/core/run/Delivery$Progress;", "Lcom/mibot/core/run/Delivery$Result;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Delivery {
    String getId();

    String getThreadId();

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/mibot/core/run/Delivery$Ask;", "Lcom/mibot/core/run/Delivery;", "id", "", "threadId", "askId", "kind", "Lcom/mibot/core/run/Delivery$Ask$Kind;", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/run/Delivery$Ask$Kind;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getAskId", "getKind", "()Lcom/mibot/core/run/Delivery$Ask$Kind;", "getText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Kind", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ask implements Delivery {
        private final String askId;
        private final String id;
        private final Kind kind;
        private final String text;
        private final String threadId;

        public static /* synthetic */ Ask copy$default(Ask ask, String str, String str2, String str3, Kind kind, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ask.id;
            }
            if ((i & 2) != 0) {
                str2 = ask.threadId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = ask.askId;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                kind = ask.kind;
            }
            Kind kind2 = kind;
            if ((i & 16) != 0) {
                str4 = ask.text;
            }
            return ask.copy(str, str5, str6, kind2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThreadId() {
            return this.threadId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAskId() {
            return this.askId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Ask copy(String id, String threadId, String askId, Kind kind, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(askId, "askId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Ask(id, threadId, askId, kind, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ask)) {
                return false;
            }
            Ask ask = (Ask) other;
            return Intrinsics.areEqual(this.id, ask.id) && Intrinsics.areEqual(this.threadId, ask.threadId) && Intrinsics.areEqual(this.askId, ask.askId) && this.kind == ask.kind && Intrinsics.areEqual(this.text, ask.text);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.askId.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Ask(id=" + this.id + ", threadId=" + this.threadId + ", askId=" + this.askId + ", kind=" + this.kind + ", text=" + this.text + ")";
        }

        public Ask(String id, String threadId, String askId, Kind kind, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(askId, "askId");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = id;
            this.threadId = threadId;
            this.askId = askId;
            this.kind = kind;
            this.text = text;
        }

        public final String getAskId() {
            return this.askId;
        }

        @Override // com.mibot.core.run.Delivery
        public String getId() {
            return this.id;
        }

        @Override // com.mibot.core.run.Delivery
        public String getThreadId() {
            return this.threadId;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }

        /* JADX INFO: compiled from: Channel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/run/Delivery$Ask$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "Input", "Confirm", "Takeover", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum Kind {
            Input,
            Confirm,
            Takeover;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            public static EnumEntries<Kind> getEntries() {
                return $ENTRIES;
            }
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/run/Delivery$Result;", "Lcom/mibot/core/run/Delivery;", "id", "", "threadId", "text", "restored", "", ChatSearchUnits.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getText", "getRestored", "()Z", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result implements Delivery {
        private final String id;
        private final boolean restored;
        private final String text;
        private final String threadId;
        private final String title;

        public static /* synthetic */ Result copy$default(Result result, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.id;
            }
            if ((i & 2) != 0) {
                str2 = result.threadId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = result.text;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                z = result.restored;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                str4 = result.title;
            }
            return result.copy(str, str5, str6, z2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThreadId() {
            return this.threadId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getRestored() {
            return this.restored;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Result copy(String id, String threadId, String text, boolean restored, String title) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Result(id, threadId, text, restored, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.id, result.id) && Intrinsics.areEqual(this.threadId, result.threadId) && Intrinsics.areEqual(this.text, result.text) && this.restored == result.restored && Intrinsics.areEqual(this.title, result.title);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.restored)) * 31) + this.title.hashCode();
        }

        public String toString() {
            return "Result(id=" + this.id + ", threadId=" + this.threadId + ", text=" + this.text + ", restored=" + this.restored + ", title=" + this.title + ")";
        }

        public Result(String id, String threadId, String text, boolean restored, String title) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.threadId = threadId;
            this.text = text;
            this.restored = restored;
            this.title = title;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Result(String str, String str2, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            String str5;
            if ((i & 8) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            if ((i & 16) == 0) {
                str5 = str4;
            } else {
                str5 = "Omega 任务结果";
            }
            this(str, str2, str3, z2, str5);
        }

        @Override // com.mibot.core.run.Delivery
        public String getId() {
            return this.id;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.mibot.core.run.Delivery
        public String getThreadId() {
            return this.threadId;
        }

        public final boolean getRestored() {
            return this.restored;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/run/Delivery$Progress;", "Lcom/mibot/core/run/Delivery;", "id", "", "threadId", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress implements Delivery {
        private final String id;
        private final String text;
        private final String threadId;

        public static /* synthetic */ Progress copy$default(Progress progress, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = progress.id;
            }
            if ((i & 2) != 0) {
                str2 = progress.threadId;
            }
            if ((i & 4) != 0) {
                str3 = progress.text;
            }
            return progress.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThreadId() {
            return this.threadId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Progress copy(String id, String threadId, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Progress(id, threadId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return Intrinsics.areEqual(this.id, progress.id) && Intrinsics.areEqual(this.threadId, progress.threadId) && Intrinsics.areEqual(this.text, progress.text);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Progress(id=" + this.id + ", threadId=" + this.threadId + ", text=" + this.text + ")";
        }

        public Progress(String id, String threadId, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = id;
            this.threadId = threadId;
            this.text = text;
        }

        @Override // com.mibot.core.run.Delivery
        public String getId() {
            return this.id;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.mibot.core.run.Delivery
        public String getThreadId() {
            return this.threadId;
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/run/Delivery$Notice;", "Lcom/mibot/core/run/Delivery;", "id", "", "threadId", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Notice implements Delivery {
        private final String id;
        private final String text;
        private final String threadId;

        public static /* synthetic */ Notice copy$default(Notice notice, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notice.id;
            }
            if ((i & 2) != 0) {
                str2 = notice.threadId;
            }
            if ((i & 4) != 0) {
                str3 = notice.text;
            }
            return notice.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThreadId() {
            return this.threadId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Notice copy(String id, String threadId, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Notice(id, threadId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Notice)) {
                return false;
            }
            Notice notice = (Notice) other;
            return Intrinsics.areEqual(this.id, notice.id) && Intrinsics.areEqual(this.threadId, notice.threadId) && Intrinsics.areEqual(this.text, notice.text);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Notice(id=" + this.id + ", threadId=" + this.threadId + ", text=" + this.text + ")";
        }

        public Notice(String id, String threadId, String text) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.id = id;
            this.threadId = threadId;
            this.text = text;
        }

        @Override // com.mibot.core.run.Delivery
        public String getId() {
            return this.id;
        }

        public final String getText() {
            return this.text;
        }

        @Override // com.mibot.core.run.Delivery
        public String getThreadId() {
            return this.threadId;
        }
    }
}
