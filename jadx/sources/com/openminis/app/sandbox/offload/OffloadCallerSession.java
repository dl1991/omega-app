package com.openminis.app.sandbox.offload;

import com.openminis.app.sandbox.ExecutionCoordinator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OffloadCallerSession.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/sandbox/offload/OffloadCallerSession;", "", "<init>", "()V", "resolve", "Lcom/openminis/app/sandbox/offload/OffloadCallerSession$Caller;", "dispatchSid", "", "mountedFor", "Lkotlin/Function1;", "Caller", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadCallerSession {
    public static final int $stable = 0;
    public static final OffloadCallerSession INSTANCE = new OffloadCallerSession();

    private OffloadCallerSession() {
    }

    /* JADX INFO: compiled from: OffloadCallerSession.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/sandbox/offload/OffloadCallerSession$Caller;", "", "sid", "", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSid", "()Ljava/lang/String;", "getSource", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Caller {
        public static final int $stable = 0;
        private final String sid;
        private final String source;

        public static /* synthetic */ Caller copy$default(Caller caller, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = caller.sid;
            }
            if ((i & 2) != 0) {
                str2 = caller.source;
            }
            return caller.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSid() {
            return this.sid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final Caller copy(String sid, String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new Caller(sid, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Caller)) {
                return false;
            }
            Caller caller = (Caller) other;
            return Intrinsics.areEqual(this.sid, caller.sid) && Intrinsics.areEqual(this.source, caller.source);
        }

        public int hashCode() {
            return ((this.sid == null ? 0 : this.sid.hashCode()) * 31) + this.source.hashCode();
        }

        public String toString() {
            return "Caller(sid=" + this.sid + ", source=" + this.source + ")";
        }

        public Caller(String sid, String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.sid = sid;
            this.source = source;
        }

        public final String getSid() {
            return this.sid;
        }

        public final String getSource() {
            return this.source;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Caller resolve$default(OffloadCallerSession offloadCallerSession, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new AnonymousClass1(ExecutionCoordinator.INSTANCE);
        }
        return offloadCallerSession.resolve(str, function1);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.OffloadCallerSession$resolve$1, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadCallerSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, ExecutionCoordinator.class, "mountedSessionIdFor", "mountedSessionIdFor(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ExecutionCoordinator) this.receiver).mountedSessionIdFor(p0);
        }
    }

    public final Caller resolve(String dispatchSid, Function1<? super String, String> mountedFor) {
        Intrinsics.checkNotNullParameter(mountedFor, "mountedFor");
        String str = dispatchSid;
        if (str == null || str.length() == 0) {
            return new Caller(null, "none (no chat session)");
        }
        String mounted = mountedFor.invoke(dispatchSid);
        if (!Intrinsics.areEqual(mounted, dispatchSid)) {
            return new Caller(mounted, "mounted parent (dispatch=" + StringsKt.take(dispatchSid, 8) + ")");
        }
        return new Caller(dispatchSid, "env");
    }
}
