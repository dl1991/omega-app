package com.openminis.app.data.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: OrphanChildSweeper.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/session/OrphanChildSweeper;", "", "<init>", "()V", "TAG", "", "GRACE_MS", "", "sweep", "Lcom/openminis/app/data/session/OrphanChildSweeper$Report;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ChatRepository;", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ChatRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Report", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrphanChildSweeper {
    public static final int $stable = 0;
    private static final long GRACE_MS = 86400000;
    public static final OrphanChildSweeper INSTANCE = new OrphanChildSweeper();
    private static final String TAG = "OrphanSweep";

    /* JADX INFO: renamed from: com.openminis.app.data.session.OrphanChildSweeper$sweep$1, reason: invalid class name */
    /* JADX INFO: compiled from: OrphanChildSweeper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.session.OrphanChildSweeper", f = "OrphanChildSweeper.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {48, 49, 63, 80, 98}, m = "sweep", n = {"this", "context", "repo", "cutoff", "this", "context", "repo", "totalChildren", "this", "context", "repo", "candidates", "id", "deleted", "spared", "bytes", "this", "context", "repo", "candidates", "id", "row", "parentId", "deleted", "spared", "bytes", "this", "context", "repo", "candidates", "id", "deleted", "spared", "bytes"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrphanChildSweeper.this.sweep(null, null, this);
        }
    }

    private OrphanChildSweeper() {
    }

    /* JADX INFO: compiled from: OrphanChildSweeper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/session/OrphanChildSweeper$Report;", "", "examined", "", "deleted", "spared", "bytesFreed", "", "<init>", "(IIIJ)V", "getExamined", "()I", "getDeleted", "getSpared", "getBytesFreed", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 0;
        private final long bytesFreed;
        private final int deleted;
        private final int examined;
        private final int spared;

        public static /* synthetic */ Report copy$default(Report report, int i, int i2, int i3, long j, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = report.examined;
            }
            if ((i4 & 2) != 0) {
                i2 = report.deleted;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = report.spared;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                j = report.bytesFreed;
            }
            return report.copy(i, i5, i6, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getExamined() {
            return this.examined;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDeleted() {
            return this.deleted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSpared() {
            return this.spared;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getBytesFreed() {
            return this.bytesFreed;
        }

        public final Report copy(int examined, int deleted, int spared, long bytesFreed) {
            return new Report(examined, deleted, spared, bytesFreed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return this.examined == report.examined && this.deleted == report.deleted && this.spared == report.spared && this.bytesFreed == report.bytesFreed;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.examined) * 31) + Integer.hashCode(this.deleted)) * 31) + Integer.hashCode(this.spared)) * 31) + Long.hashCode(this.bytesFreed);
        }

        public String toString() {
            return "Report(examined=" + this.examined + ", deleted=" + this.deleted + ", spared=" + this.spared + ", bytesFreed=" + this.bytesFreed + ")";
        }

        public Report(int examined, int deleted, int spared, long bytesFreed) {
            this.examined = examined;
            this.deleted = deleted;
            this.spared = spared;
            this.bytesFreed = bytesFreed;
        }

        public final long getBytesFreed() {
            return this.bytesFreed;
        }

        public final int getDeleted() {
            return this.deleted;
        }

        public final int getExamined() {
            return this.examined;
        }

        public final int getSpared() {
            return this.spared;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:101:0x0318  */
    /* JADX WARN: Code duplicated, block: B:107:0x0347 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0348  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:123:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:124:0x0421  */
    /* JADX WARN: Code duplicated, block: B:126:0x0449  */
    /* JADX WARN: Code duplicated, block: B:127:0x0450  */
    /* JADX WARN: Code duplicated, block: B:129:0x0453  */
    /* JADX WARN: Code duplicated, block: B:142:0x04cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:161:0x059f  */
    /* JADX WARN: Code duplicated, block: B:162:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:165:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:167:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:168:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:170:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x022d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x022e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:88:0x0292  */
    /* JADX WARN: Code duplicated, block: B:91:0x029a  */
    /* JADX WARN: Code duplicated, block: B:92:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x02e3 -> B:68:0x01f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x03d8 -> B:68:0x01f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x04d0 -> B:204:0x04e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0584 -> B:159:0x0599). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x029a -> B:68:0x01f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sweep(android.content.Context r25, com.openminis.app.data.repository.ChatRepository r26, kotlin.coroutines.Continuation<? super com.openminis.app.data.session.OrphanChildSweeper.Report> r27) {
        /*
            Method dump skipped, instruction units count: 1676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.session.OrphanChildSweeper.sweep(android.content.Context, com.openminis.app.data.repository.ChatRepository, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
