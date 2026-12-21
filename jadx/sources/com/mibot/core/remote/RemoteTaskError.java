package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "Lcom/mibot/core/remote/RemoteTaskError$Code;", "message", "", "<init>", "(Lcom/mibot/core/remote/RemoteTaskError$Code;Ljava/lang/String;)V", "getCode", "()Lcom/mibot/core/remote/RemoteTaskError$Code;", AttributeLayout.ATTRIBUTE_CODE, "General", "NoSuchTask", "NoSuchRecord", "BadConversation", "NeedsPhone", "QuestionClosed", "Lcom/mibot/core/remote/RemoteTaskError$BadConversation;", "Lcom/mibot/core/remote/RemoteTaskError$General;", "Lcom/mibot/core/remote/RemoteTaskError$NeedsPhone;", "Lcom/mibot/core/remote/RemoteTaskError$NoSuchRecord;", "Lcom/mibot/core/remote/RemoteTaskError$NoSuchTask;", "Lcom/mibot/core/remote/RemoteTaskError$QuestionClosed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RemoteTaskError extends Exception {
    private final Code code;

    public /* synthetic */ RemoteTaskError(Code code, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(code, str);
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$Code;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID_ARGUMENT", "NOT_FOUND", "GONE", "CONFLICT", "UNAVAILABLE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Code {
        INVALID_ARGUMENT,
        NOT_FOUND,
        GONE,
        CONFLICT,
        UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }
    }

    private RemoteTaskError(Code code, String message) {
        super(message);
        this.code = code;
    }

    public final Code getCode() {
        return this.code;
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$General;", "Lcom/mibot/core/remote/RemoteTaskError;", "code", "Lcom/mibot/core/remote/RemoteTaskError$Code;", "message", "", "<init>", "(Lcom/mibot/core/remote/RemoteTaskError$Code;Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class General extends RemoteTaskError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public General(Code code, String message) {
            super(code, message, null);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$NoSuchTask;", "Lcom/mibot/core/remote/RemoteTaskError;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoSuchTask extends RemoteTaskError {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoSuchTask(String id) {
            super(Code.NOT_FOUND, "No remote task with id " + id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$NoSuchRecord;", "Lcom/mibot/core/remote/RemoteTaskError;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoSuchRecord extends RemoteTaskError {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoSuchRecord(String id) {
            super(Code.NOT_FOUND, "No remote task or run record with id " + id, null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$BadConversation;", "Lcom/mibot/core/remote/RemoteTaskError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BadConversation extends RemoteTaskError {
        public BadConversation() {
            super(Code.INVALID_ARGUMENT, "conversation must be one returned by an earlier remote task (looks like mcp-<uuid>)", null);
        }
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$NeedsPhone;", "Lcom/mibot/core/remote/RemoteTaskError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NeedsPhone extends RemoteTaskError {
        public NeedsPhone() {
            super(Code.CONFLICT, RemoteStatus.ON_PHONE_NOTE, null);
        }
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskError$QuestionClosed;", "Lcom/mibot/core/remote/RemoteTaskError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class QuestionClosed extends RemoteTaskError {
        public QuestionClosed() {
            super(Code.CONFLICT, "The question is no longer open; check the task's status.", null);
        }
    }
}
