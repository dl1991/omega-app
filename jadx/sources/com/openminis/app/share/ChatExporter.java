package com.openminis.app.share;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.mibot.cap.web.WebDownloads;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatExporter.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u000245B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001aJ.\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010 J@\u0010!\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00052\u0018\u0010%\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'\u0012\u0004\u0012\u00020\"0&H\u0082H¢\u0006\u0002\u0010)J \u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u0012H\u0002J \u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u001fH\u0002J\u0010\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0002J\u001c\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u00102\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u00066"}, d2 = {"Lcom/openminis/app/share/ChatExporter;", "", "<init>", "()V", "BATCH_SIZE", "", "LOG_CATEGORY", "", "_progress", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/share/ChatExporter$Progress;", "progress", "Lkotlinx/coroutines/flow/StateFlow;", "getProgress", "()Lkotlinx/coroutines/flow/StateFlow;", "exportToZip", "Lkotlin/Pair;", "Landroid/net/Uri;", "Lcom/openminis/app/share/ChatExporter$Summary;", "context", "Landroid/content/Context;", "session", "Lcom/openminis/app/data/db/ChatSessionEntity;", "repository", "Lcom/openminis/app/data/repository/ChatRepository;", "format", "(Landroid/content/Context;Lcom/openminis/app/data/db/ChatSessionEntity;Lcom/openminis/app/data/repository/ChatRepository;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamTranscript", "isJson", "", "out", "Ljava/io/File;", "(Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/db/ChatSessionEntity;ZLjava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forEachBatch", "", "sessionId", "total", "block", "Lkotlin/Function1;", "", "Lcom/openminis/app/data/db/MessageEntity;", "(Lcom/openminis/app/data/repository/ChatRepository;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeSessionMeta", "file", "summary", "zipFileEntry", "zos", "Ljava/util/zip/ZipOutputStream;", "name", "extractPlainText", "partsJson", "countAttachments", "Progress", "Summary", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatExporter {
    private static final int BATCH_SIZE = 50;
    private static final String LOG_CATEGORY = "ChatExporter";
    public static final ChatExporter INSTANCE = new ChatExporter();
    private static final MutableStateFlow<Progress> _progress = StateFlowKt.MutableStateFlow(Progress.Idle.INSTANCE);
    private static final StateFlow<Progress> progress = FlowKt.asStateFlow(_progress);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.share.ChatExporter$streamTranscript$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.ChatExporter", f = "ChatExporter.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {143, 311, 321}, m = "streamTranscript", n = {"repository", "session", "out", "isJson", "repository", WebDownloads.DONE, "first", "last", "images", "videos", "bytes", "writer", "firstEntry", "sessionId$iv", "$completion$iv", "isJson", "total", "offset$iv", "repository", WebDownloads.DONE, "first", "last", "images", "videos", "bytes", "writer", "sessionId$iv", "$completion$iv", "isJson", "total", "offset$iv"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "Z$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatExporter.this.streamTranscript(null, null, false, null, (Continuation) this);
        }
    }

    private ChatExporter() {
    }

    /* JADX INFO: compiled from: ChatExporter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/share/ChatExporter$Progress;", "", "Idle", "Running", "Done", "Failed", "Lcom/openminis/app/share/ChatExporter$Progress$Done;", "Lcom/openminis/app/share/ChatExporter$Progress$Failed;", "Lcom/openminis/app/share/ChatExporter$Progress$Idle;", "Lcom/openminis/app/share/ChatExporter$Progress$Running;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Progress {

        /* JADX INFO: compiled from: ChatExporter.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/share/ChatExporter$Progress$Idle;", "Lcom/openminis/app/share/ChatExporter$Progress;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Idle implements Progress {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1888014309;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* JADX INFO: compiled from: ChatExporter.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/share/ChatExporter$Progress$Running;", "Lcom/openminis/app/share/ChatExporter$Progress;", WebDownloads.DONE, "", "total", "<init>", "(II)V", "getDone", "()I", "getTotal", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Running implements Progress {
            public static final int $stable = 0;
            private final int done;
            private final int total;

            public static /* synthetic */ Running copy$default(Running running, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = running.done;
                }
                if ((i3 & 2) != 0) {
                    i2 = running.total;
                }
                return running.copy(i, i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getDone() {
                return this.done;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getTotal() {
                return this.total;
            }

            public final Running copy(int done, int total) {
                return new Running(done, total);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Running)) {
                    return false;
                }
                Running running = (Running) other;
                return this.done == running.done && this.total == running.total;
            }

            public int hashCode() {
                return (Integer.hashCode(this.done) * 31) + Integer.hashCode(this.total);
            }

            public String toString() {
                return "Running(done=" + this.done + ", total=" + this.total + ")";
            }

            public Running(int done, int total) {
                this.done = done;
                this.total = total;
            }

            public final int getDone() {
                return this.done;
            }

            public final int getTotal() {
                return this.total;
            }
        }

        /* JADX INFO: compiled from: ChatExporter.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/share/ChatExporter$Progress$Done;", "Lcom/openminis/app/share/ChatExporter$Progress;", "zipUri", "Landroid/net/Uri;", "summary", "Lcom/openminis/app/share/ChatExporter$Summary;", "<init>", "(Landroid/net/Uri;Lcom/openminis/app/share/ChatExporter$Summary;)V", "getZipUri", "()Landroid/net/Uri;", "getSummary", "()Lcom/openminis/app/share/ChatExporter$Summary;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements Progress {
            public static final int $stable = 8;
            private final Summary summary;
            private final Uri zipUri;

            public static /* synthetic */ Done copy$default(Done done, Uri uri, Summary summary, int i, Object obj) {
                if ((i & 1) != 0) {
                    uri = done.zipUri;
                }
                if ((i & 2) != 0) {
                    summary = done.summary;
                }
                return done.copy(uri, summary);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getZipUri() {
                return this.zipUri;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Summary getSummary() {
                return this.summary;
            }

            public final Done copy(Uri zipUri, Summary summary) {
                Intrinsics.checkNotNullParameter(zipUri, "zipUri");
                Intrinsics.checkNotNullParameter(summary, "summary");
                return new Done(zipUri, summary);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                Done done = (Done) other;
                return Intrinsics.areEqual(this.zipUri, done.zipUri) && Intrinsics.areEqual(this.summary, done.summary);
            }

            public int hashCode() {
                return (this.zipUri.hashCode() * 31) + this.summary.hashCode();
            }

            public String toString() {
                return "Done(zipUri=" + this.zipUri + ", summary=" + this.summary + ")";
            }

            public Done(Uri zipUri, Summary summary) {
                Intrinsics.checkNotNullParameter(zipUri, "zipUri");
                Intrinsics.checkNotNullParameter(summary, "summary");
                this.zipUri = zipUri;
                this.summary = summary;
            }

            public final Summary getSummary() {
                return this.summary;
            }

            public final Uri getZipUri() {
                return this.zipUri;
            }
        }

        /* JADX INFO: compiled from: ChatExporter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/share/ChatExporter$Progress$Failed;", "Lcom/openminis/app/share/ChatExporter$Progress;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Progress {
            public static final int $stable = 8;
            private final Throwable throwable;

            public static /* synthetic */ Failed copy$default(Failed failed, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = failed.throwable;
                }
                return failed.copy(th);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public final Failed copy(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Failed(throwable);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.throwable, ((Failed) other).throwable);
            }

            public int hashCode() {
                return this.throwable.hashCode();
            }

            public String toString() {
                return "Failed(throwable=" + this.throwable + ")";
            }

            public Failed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.throwable = throwable;
            }

            public final Throwable getThrowable() {
                return this.throwable;
            }
        }
    }

    /* JADX INFO: compiled from: ChatExporter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003JX\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/openminis/app/share/ChatExporter$Summary;", "", "format", "", "messageCount", "", "firstCreatedAt", "", "lastCreatedAt", "imageAttachments", "videoAttachments", "estimatedBytes", "<init>", "(Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;IIJ)V", "getFormat", "()Ljava/lang/String;", "getMessageCount", "()I", "getFirstCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastCreatedAt", "getImageAttachments", "getVideoAttachments", "getEstimatedBytes", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;IIJ)Lcom/openminis/app/share/ChatExporter$Summary;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 0;
        private final long estimatedBytes;
        private final Long firstCreatedAt;
        private final String format;
        private final int imageAttachments;
        private final Long lastCreatedAt;
        private final int messageCount;
        private final int videoAttachments;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMessageCount() {
            return this.messageCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getFirstCreatedAt() {
            return this.firstCreatedAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getLastCreatedAt() {
            return this.lastCreatedAt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getImageAttachments() {
            return this.imageAttachments;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getVideoAttachments() {
            return this.videoAttachments;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getEstimatedBytes() {
            return this.estimatedBytes;
        }

        public final Summary copy(String format, int messageCount, Long firstCreatedAt, Long lastCreatedAt, int imageAttachments, int videoAttachments, long estimatedBytes) {
            Intrinsics.checkNotNullParameter(format, "format");
            return new Summary(format, messageCount, firstCreatedAt, lastCreatedAt, imageAttachments, videoAttachments, estimatedBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.areEqual(this.format, summary.format) && this.messageCount == summary.messageCount && Intrinsics.areEqual(this.firstCreatedAt, summary.firstCreatedAt) && Intrinsics.areEqual(this.lastCreatedAt, summary.lastCreatedAt) && this.imageAttachments == summary.imageAttachments && this.videoAttachments == summary.videoAttachments && this.estimatedBytes == summary.estimatedBytes;
        }

        public int hashCode() {
            return (((((((((((this.format.hashCode() * 31) + Integer.hashCode(this.messageCount)) * 31) + (this.firstCreatedAt == null ? 0 : this.firstCreatedAt.hashCode())) * 31) + (this.lastCreatedAt != null ? this.lastCreatedAt.hashCode() : 0)) * 31) + Integer.hashCode(this.imageAttachments)) * 31) + Integer.hashCode(this.videoAttachments)) * 31) + Long.hashCode(this.estimatedBytes);
        }

        public String toString() {
            return "Summary(format=" + this.format + ", messageCount=" + this.messageCount + ", firstCreatedAt=" + this.firstCreatedAt + ", lastCreatedAt=" + this.lastCreatedAt + ", imageAttachments=" + this.imageAttachments + ", videoAttachments=" + this.videoAttachments + ", estimatedBytes=" + this.estimatedBytes + ")";
        }

        public Summary(String format, int messageCount, Long firstCreatedAt, Long lastCreatedAt, int imageAttachments, int videoAttachments, long estimatedBytes) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
            this.messageCount = messageCount;
            this.firstCreatedAt = firstCreatedAt;
            this.lastCreatedAt = lastCreatedAt;
            this.imageAttachments = imageAttachments;
            this.videoAttachments = videoAttachments;
            this.estimatedBytes = estimatedBytes;
        }

        public final String getFormat() {
            return this.format;
        }

        public final int getMessageCount() {
            return this.messageCount;
        }

        public final Long getFirstCreatedAt() {
            return this.firstCreatedAt;
        }

        public final Long getLastCreatedAt() {
            return this.lastCreatedAt;
        }

        public final int getImageAttachments() {
            return this.imageAttachments;
        }

        public final int getVideoAttachments() {
            return this.videoAttachments;
        }

        public final long getEstimatedBytes() {
            return this.estimatedBytes;
        }
    }

    public final StateFlow<Progress> getProgress() {
        return progress;
    }

    /* JADX INFO: renamed from: com.openminis.app.share.ChatExporter$exportToZip$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatExporter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "Lcom/openminis/app/share/ChatExporter$Summary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.ChatExporter$exportToZip$2", f = "ChatExporter.kt", i = {0, 0, 0, 0}, l = {103}, m = "invokeSuspend", n = {"$this$withContext", "ext", "workDir", "transcriptFile"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Uri, ? extends Summary>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $format;
        final /* synthetic */ ChatRepository $repository;
        final /* synthetic */ ChatSessionEntity $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Context context, ChatRepository chatRepository, ChatSessionEntity chatSessionEntity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$format = str;
            this.$context = context;
            this.$repository = chatRepository;
            this.$session = chatSessionEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$format, this.$context, this.$repository, this.$session, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Uri, Summary>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:37:0x0119  */
        /* JADX WARN: Code duplicated, block: B:38:0x011c  */
        /* JADX WARN: Code duplicated, block: B:40:0x0120  */
        /* JADX WARN: Code duplicated, block: B:41:0x0123  */
        /* JADX WARN: Code duplicated, block: B:46:0x015e A[Catch: all -> 0x023a, TryCatch #7 {all -> 0x023a, blocks: (B:44:0x0140, B:46:0x015e, B:47:0x0161, B:49:0x016e, B:51:0x0179, B:54:0x01a3, B:65:0x0236, B:66:0x0239, B:50:0x0171, B:52:0x0180, B:62:0x0233), top: B:96:0x0140, inners: #1, #5 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x016e A[Catch: all -> 0x023a, TryCatch #7 {all -> 0x023a, blocks: (B:44:0x0140, B:46:0x015e, B:47:0x0161, B:49:0x016e, B:51:0x0179, B:54:0x01a3, B:65:0x0236, B:66:0x0239, B:50:0x0171, B:52:0x0180, B:62:0x0233), top: B:96:0x0140, inners: #1, #5 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0171 A[Catch: all -> 0x023a, TryCatch #7 {all -> 0x023a, blocks: (B:44:0x0140, B:46:0x015e, B:47:0x0161, B:49:0x016e, B:51:0x0179, B:54:0x01a3, B:65:0x0236, B:66:0x0239, B:50:0x0171, B:52:0x0180, B:62:0x0233), top: B:96:0x0140, inners: #1, #5 }] */
        public final Object invokeSuspend(Object obj) {
            Object $result;
            String ext;
            File workDir;
            File transcriptFile;
            Object $result2;
            String title;
            String str;
            String strTake;
            boolean z;
            File zipFile;
            OutputStream fileOutputStream;
            BufferedOutputStream bufferedOutputStream;
            ZipOutputStream zipOutputStream;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    boolean isJson = Intrinsics.areEqual(this.$format, "json");
                    ext = isJson ? "json" : "txt";
                    File stagingRoot = new File(this.$context.getCacheDir(), "export-staging");
                    File workDir2 = new File(stagingRoot, UUID.randomUUID().toString());
                    if (!workDir2.mkdirs() && !workDir2.isDirectory()) {
                        throw new IllegalStateException("export-staging mkdir failed: " + workDir2.getAbsolutePath());
                    }
                    try {
                        transcriptFile = new File(workDir2, "messages." + ext);
                        ChatExporter chatExporter = ChatExporter.INSTANCE;
                        ChatRepository chatRepository = this.$repository;
                        ChatSessionEntity chatSessionEntity = this.$session;
                        boolean z2 = isJson;
                        this.L$0 = $this$withContext;
                        this.L$1 = ext;
                        this.L$2 = workDir2;
                        this.L$3 = transcriptFile;
                        this.label = 1;
                        Object objStreamTranscript = chatExporter.streamTranscript(chatRepository, chatSessionEntity, z2, transcriptFile, (Continuation) this);
                        if (objStreamTranscript == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objStreamTranscript;
                        workDir = workDir2;
                        try {
                            Summary summary = (Summary) $result2;
                            File metaFile = new File(workDir, "session.json");
                            ChatExporter.INSTANCE.writeSessionMeta(metaFile, this.$session, summary);
                            File $this$invokeSuspend_u24lambda_u240 = new File(this.$context.getCacheDir(), "shared");
                            $this$invokeSuspend_u24lambda_u240.mkdirs();
                            title = this.$session.getTitle();
                            str = "conversation";
                            if (title == null) {
                                title = "conversation";
                            }
                            strTake = StringsKt.take(new Regex("[^A-Za-z0-9_-]+").replace(title, "_"), 64);
                            if (strTake.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                str = strTake;
                            }
                            String safeTitle = str;
                            try {
                                zipFile = new File($this$invokeSuspend_u24lambda_u240, safeTitle + "-" + StringsKt.take(this.$session.getId(), 8) + ".zip");
                                if (zipFile.exists()) {
                                    zipFile.delete();
                                }
                                fileOutputStream = new FileOutputStream(zipFile);
                                if (fileOutputStream instanceof BufferedOutputStream) {
                                    bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                                } else {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                                }
                                zipOutputStream = new ZipOutputStream(bufferedOutputStream);
                                try {
                                    ZipOutputStream zos = zipOutputStream;
                                    ChatExporter.INSTANCE.zipFileEntry(zos, "messages." + ext, transcriptFile);
                                    ChatExporter.INSTANCE.zipFileEntry(zos, "session.json", metaFile);
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
                                    String authority = this.$context.getPackageName() + ".fileprovider";
                                    Uri uri = FileProvider.getUriForFile(this.$context, authority, zipFile);
                                    MutableStateFlow mutableStateFlow = ChatExporter._progress;
                                    Intrinsics.checkNotNull(uri);
                                    mutableStateFlow.setValue(new Progress.Done(uri, summary));
                                    AppLogger.INSTANCE.info(ChatExporter.LOG_CATEGORY, "exportToZip ok: " + zipFile.getAbsolutePath() + " (" + zipFile.length() + " bytes, " + summary.getMessageCount() + " msgs)");
                                    Pair pair = TuplesKt.to(uri, summary);
                                    try {
                                        Result.Companion companion = Result.Companion;
                                        Result.constructor-impl(Boxing.boxBoolean(FilesKt.deleteRecursively(workDir)));
                                        break;
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    return pair;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(zipOutputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                t = th4;
                                try {
                                    ChatExporter._progress.setValue(new Progress.Failed(t));
                                    AppLogger.INSTANCE.error(ChatExporter.LOG_CATEGORY, "exportToZip failed: " + t.getMessage());
                                    throw t;
                                } catch (Throwable t) {
                                    try {
                                        Result.Companion companion3 = Result.Companion;
                                        Result.constructor-impl(Boxing.boxBoolean(FilesKt.deleteRecursively(workDir)));
                                        throw t;
                                    } catch (Throwable th5) {
                                        Result.Companion companion4 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th5));
                                        throw t;
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            t = th6;
                        }
                    } catch (Throwable th7) {
                        t = th7;
                        workDir = workDir2;
                        ChatExporter._progress.setValue(new Progress.Failed(t));
                        AppLogger.INSTANCE.error(ChatExporter.LOG_CATEGORY, "exportToZip failed: " + t.getMessage());
                        throw t;
                    }
                    break;
                case 1:
                    $result2 = obj;
                    File transcriptFile2 = (File) this.L$3;
                    workDir = (File) this.L$2;
                    ext = (String) this.L$1;
                    try {
                        ResultKt.throwOnFailure($result2);
                        transcriptFile = transcriptFile2;
                        $result = $result2;
                        Summary summary2 = (Summary) $result2;
                        File metaFile2 = new File(workDir, "session.json");
                        ChatExporter.INSTANCE.writeSessionMeta(metaFile2, this.$session, summary2);
                        File $this$invokeSuspend_u24lambda_u241 = new File(this.$context.getCacheDir(), "shared");
                        $this$invokeSuspend_u24lambda_u241.mkdirs();
                        title = this.$session.getTitle();
                        str = "conversation";
                        if (title == null) {
                            title = "conversation";
                        }
                        strTake = StringsKt.take(new Regex("[^A-Za-z0-9_-]+").replace(title, "_"), 64);
                        if (strTake.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = strTake;
                        }
                        String safeTitle2 = str;
                        zipFile = new File($this$invokeSuspend_u24lambda_u241, safeTitle2 + "-" + StringsKt.take(this.$session.getId(), 8) + ".zip");
                        if (zipFile.exists()) {
                            zipFile.delete();
                        }
                        fileOutputStream = new FileOutputStream(zipFile);
                        if (fileOutputStream instanceof BufferedOutputStream) {
                            bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                        }
                        zipOutputStream = new ZipOutputStream(bufferedOutputStream);
                        ZipOutputStream zos2 = zipOutputStream;
                        ChatExporter.INSTANCE.zipFileEntry(zos2, "messages." + ext, transcriptFile);
                        ChatExporter.INSTANCE.zipFileEntry(zos2, "session.json", metaFile2);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
                        String authority2 = this.$context.getPackageName() + ".fileprovider";
                        Uri uri2 = FileProvider.getUriForFile(this.$context, authority2, zipFile);
                        MutableStateFlow mutableStateFlow2 = ChatExporter._progress;
                        Intrinsics.checkNotNull(uri2);
                        mutableStateFlow2.setValue(new Progress.Done(uri2, summary2));
                        AppLogger.INSTANCE.info(ChatExporter.LOG_CATEGORY, "exportToZip ok: " + zipFile.getAbsolutePath() + " (" + zipFile.length() + " bytes, " + summary2.getMessageCount() + " msgs)");
                        Pair pair2 = TuplesKt.to(uri2, summary2);
                        Result.Companion companion5 = Result.Companion;
                        Result.constructor-impl(Boxing.boxBoolean(FilesKt.deleteRecursively(workDir)));
                        return pair2;
                    } catch (Throwable th8) {
                        t = th8;
                        ChatExporter._progress.setValue(new Progress.Failed(t));
                        AppLogger.INSTANCE.error(ChatExporter.LOG_CATEGORY, "exportToZip failed: " + t.getMessage());
                        throw t;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object exportToZip(Context context, ChatSessionEntity session, ChatRepository repository, String format, Continuation<? super Pair<? extends Uri, Summary>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(format, context, repository, session, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:145:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0209 A[Catch: all -> 0x0351, TryCatch #6 {all -> 0x0351, blocks: (B:39:0x0201, B:41:0x0209, B:42:0x0211, B:44:0x0217, B:51:0x0234), top: B:155:0x0201 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0217 A[Catch: all -> 0x0351, TRY_LEAVE, TryCatch #6 {all -> 0x0351, blocks: (B:39:0x0201, B:41:0x0209, B:42:0x0211, B:44:0x0217, B:51:0x0234), top: B:155:0x0201 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x028e A[Catch: all -> 0x0326, TryCatch #0 {all -> 0x0326, blocks: (B:53:0x0243, B:55:0x028e, B:56:0x0298, B:57:0x02dc), top: B:143:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0305  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01e4 -> B:155:0x0201). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x03ef -> B:168:0x040d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object streamTranscript(com.openminis.app.data.repository.ChatRepository r33, com.openminis.app.data.db.ChatSessionEntity r34, boolean r35, java.io.File r36, kotlin.coroutines.Continuation<? super com.openminis.app.share.ChatExporter.Summary> r37) {
        /*
            Method dump skipped, instruction units count: 1516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.ChatExporter.streamTranscript(com.openminis.app.data.repository.ChatRepository, com.openminis.app.data.db.ChatSessionEntity, boolean, java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object forEachBatch(ChatRepository repository, String sessionId, int total, Function1<? super List<MessageEntity>, Unit> function1, Continuation<? super Unit> continuation) {
        if (total <= 0) {
            return Unit.INSTANCE;
        }
        int offset = 0;
        while (offset < total) {
            InlineMarker.mark(0);
            Object objLoadMessagePageRaw = repository.loadMessagePageRaw(sessionId, offset, 50, continuation);
            InlineMarker.mark(1);
            List batch = (List) objLoadMessagePageRaw;
            if (batch.isEmpty()) {
                break;
            }
            function1.invoke(batch);
            offset += batch.size();
            if (batch.size() < 50) {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeSessionMeta(File file, ChatSessionEntity session, Summary summary) throws JSONException {
        JSONObject meta = new JSONObject();
        meta.put("id", session.getId());
        String title = session.getTitle();
        if (title == null) {
            title = "";
        }
        meta.put("title", title);
        meta.put("model_id", session.getModelId());
        meta.put("created_at", session.getCreatedAt());
        meta.put("message_count", summary.getMessageCount());
        Long firstCreatedAt = summary.getFirstCreatedAt();
        if (firstCreatedAt != null) {
            long it = firstCreatedAt.longValue();
            meta.put("first_created_at", it);
        }
        Long lastCreatedAt = summary.getLastCreatedAt();
        if (lastCreatedAt != null) {
            long it2 = lastCreatedAt.longValue();
            meta.put("last_created_at", it2);
        }
        meta.put("image_attachments", summary.getImageAttachments());
        meta.put("video_attachments", summary.getVideoAttachments());
        meta.put("format", summary.getFormat());
        String string = meta.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText(file, string, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zipFileEntry(ZipOutputStream zos, String name, File file) throws IOException {
        zos.putNextEntry(new ZipEntry(name));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream it = fileInputStream;
            ByteStreamsKt.copyTo(it, zos, 16384);
            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            zos.closeEntry();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    private final String extractPlainText(String partsJson) {
        String str;
        try {
            JSONArray arr = new JSONArray(partsJson);
            StringBuilder sb = new StringBuilder();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj != null && Intrinsics.areEqual(obj.optString("type"), "text")) {
                    String value = obj.optString("value");
                    Intrinsics.checkNotNull(value);
                    int start = StringsKt.indexOf$default(value, "<user-attached-files>", 0, false, 6, (Object) null);
                    if (start >= 0) {
                        Intrinsics.checkNotNull(value);
                        int end = StringsKt.indexOf$default(value, "</user-attached-files>", start, false, 4, (Object) null);
                        if (end >= 0) {
                            Intrinsics.checkNotNull(value);
                            String strSubstring = value.substring(0, start);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            Intrinsics.checkNotNull(value);
                            String strSubstring2 = value.substring("</user-attached-files>".length() + end);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            str = strSubstring + strSubstring2;
                        } else {
                            Intrinsics.checkNotNull(value);
                            String strSubstring3 = value.substring(0, start);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            str = strSubstring3;
                        }
                        value = StringsKt.trim(str).toString();
                    }
                    Intrinsics.checkNotNull(value);
                    if (value.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(value);
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Throwable th) {
            return partsJson;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[Catch: all -> 0x005f, TryCatch #0 {all -> 0x005f, blocks: (B:2:0x0001, B:4:0x000f, B:26:0x004f, B:7:0x0016, B:9:0x001e, B:10:0x0022, B:12:0x0026, B:18:0x0038, B:15:0x002f, B:19:0x003b, B:25:0x004d, B:22:0x0044, B:27:0x0052), top: B:32:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004d A[Catch: all -> 0x005f, TryCatch #0 {all -> 0x005f, blocks: (B:2:0x0001, B:4:0x000f, B:26:0x004f, B:7:0x0016, B:9:0x001e, B:10:0x0022, B:12:0x0026, B:18:0x0038, B:15:0x002f, B:19:0x003b, B:25:0x004d, B:22:0x0044, B:27:0x0052), top: B:32:0x0001 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Pair<Integer, Integer> countAttachments(String partsJson) {
        String strOptString;
        try {
            JSONArray arr = new JSONArray(partsJson);
            int img = 0;
            int vid = 0;
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj != null && (strOptString = obj.optString("type")) != null) {
                    switch (strOptString.hashCode()) {
                        case -877823861:
                            if (strOptString.equals("image_url")) {
                                img++;
                            }
                            break;
                        case 100313435:
                            if (strOptString.equals("image")) {
                                img++;
                            }
                            break;
                        case 112202875:
                            if (strOptString.equals("video")) {
                                vid++;
                            }
                            break;
                        case 1333285803:
                            if (strOptString.equals("video_url")) {
                                vid++;
                            }
                            break;
                    }
                }
            }
            return TuplesKt.to(Integer.valueOf(img), Integer.valueOf(vid));
        } catch (Throwable th) {
            return TuplesKt.to(0, 0);
        }
    }
}
