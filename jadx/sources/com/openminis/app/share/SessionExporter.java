package com.openminis.app.share;

import android.content.Context;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.navigation.Routes;
import java.io.IOException;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.java.util.jar.Pack200;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionExporter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004:;<=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJn\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u001428\b\u0002\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b0\u0016H\u0086@¢\u0006\u0002\u0010\u001cJB\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0082@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010'JR\u0010(\u001a\u00020)2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010\u001a\u001a\u00020\u00052\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u0016H\u0086@¢\u0006\u0002\u0010,JR\u0010-\u001a\u00020)2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010\u001a\u001a\u00020\u00052\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u0016H\u0086@¢\u0006\u0002\u0010,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u000b2\u0006\u00100\u001a\u00020\bH\u0002J\u0016\u00101\u001a\u00020&2\f\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u000bH\u0002J\u0014\u00103\u001a\u00020)*\u00020)2\u0006\u00104\u001a\u000205H\u0002J\u0014\u00106\u001a\u00020)*\u00020)2\u0006\u00107\u001a\u00020\bH\u0002J\u0010\u00108\u001a\u00020\b2\u0006\u00109\u001a\u000205H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/openminis/app/share/SessionExporter;", "", "<init>", "()V", "BATCH_SIZE", "", "TOOL_OUTPUT_MAX", "LOG_CATEGORY", "", "baseName", Routes.SESSION_LIST, "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "exportToZip", "Lcom/openminis/app/share/SessionExporter$Result;", "context", "Landroid/content/Context;", "repository", "Lcom/openminis/app/data/repository/ChatRepository;", "format", "Lcom/openminis/app/share/SessionExporter$Format;", "onProgress", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "done", "total", "", "(Landroid/content/Context;Ljava/util/List;Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/share/SessionExporter$Format;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forEachRowFromFirstUser", "sessionId", "loader", "Lcom/openminis/app/share/SessionExporter$PageLoader;", "block", "Lcom/openminis/app/data/db/MessageEntity;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lcom/openminis/app/share/SessionExporter$PageLoader;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasUserMessage", "", "(Ljava/lang/String;Lcom/openminis/app/share/SessionExporter$PageLoader;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeJson", "Lcom/openminis/app/share/SessionExporter$Summary;", "out", "Ljava/io/Writer;", "(Ljava/util/List;Lcom/openminis/app/share/SessionExporter$PageLoader;Ljava/io/Writer;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writePlainText", "parseParts", "Lorg/json/JSONObject;", "partsJson", "isToolResultOnly", "parts", "countMessage", MainScreenWatch.KEY_AT, "", "countMedia", "mime", "iso", "ms", "Format", "Summary", "Result", "PageLoader", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionExporter {
    public static final int $stable = 0;
    public static final int BATCH_SIZE = 50;
    public static final SessionExporter INSTANCE = new SessionExporter();
    private static final String LOG_CATEGORY = "SessionExporter";
    private static final int TOOL_OUTPUT_MAX = 2000;

    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/share/SessionExporter$PageLoader;", "", "load", "", "Lcom/openminis/app/data/db/MessageEntity;", "sessionId", "", "offset", "", "limit", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PageLoader {
        Object load(String str, int i, int i2, Continuation<? super List<MessageEntity>> continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$forEachRowFromFirstUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter", f = "SessionExporter.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {173, 178}, m = "forEachRowFromFirstUser", n = {"sessionId", "loader", "block", "offset", "started", "sessionId", "loader", "block", "page", "offset", "started"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionExporter.this.forEachRowFromFirstUser(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$hasUserMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter", f = "SessionExporter.kt", i = {0, 0, 0}, l = {189}, m = "hasUserMessage", n = {"sessionId", "loader", "offset"}, s = {"L$0", "L$1", "I$0"})
    static final class C17211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17211(Continuation<? super C17211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionExporter.this.hasUserMessage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$writeJson$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter", f = "SessionExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {208, 224}, m = "writeJson", n = {"this", "loader", "out", "onProgress", ShellService.KEY_COPY_SUMMARY, "done", "session", "total", "firstSession", "this", "loader", "out", "onProgress", ShellService.KEY_COPY_SUMMARY, "done", "total", "firstSession"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    static final class C17221 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        C17221(Continuation<? super C17221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionExporter.this.writeJson(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$writePlainText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter", f = "SessionExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {302}, m = "writePlainText", n = {"loader", "out", "onProgress", "dateFmt", "timeFmt", ShellService.KEY_COPY_SUMMARY, "done", "total", "index$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
    static final class C17241 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        C17241(Continuation<? super C17241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionExporter.this.writePlainText(null, null, null, 0, null, this);
        }
    }

    private SessionExporter() {
    }

    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/share/SessionExporter$Format;", "", "ext", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getExt", "()Ljava/lang/String;", "JSON", "PLAIN_TEXT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Format {
        JSON("json"),
        PLAIN_TEXT("txt");

        private final String ext;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Format(String ext) {
            this.ext = ext;
        }

        public static EnumEntries<Format> getEntries() {
            return $ENTRIES;
        }

        public final String getExt() {
            return this.ext;
        }
    }

    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\r¨\u0006%"}, d2 = {"Lcom/openminis/app/share/SessionExporter$Summary;", "", "totalMessages", "", "images", "videos", "otherAttachments", "earliest", "", Pack200.Packer.LATEST, "<init>", "(IIIILjava/lang/Long;Ljava/lang/Long;)V", "getTotalMessages", "()I", "getImages", "getVideos", "getOtherAttachments", "getEarliest", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLatest", "attachmentCount", "getAttachmentCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIILjava/lang/Long;Ljava/lang/Long;)Lcom/openminis/app/share/SessionExporter$Summary;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 0;
        private final Long earliest;
        private final int images;
        private final Long latest;
        private final int otherAttachments;
        private final int totalMessages;
        private final int videos;

        public Summary() {
            this(0, 0, 0, 0, null, null, 63, null);
        }

        public static /* synthetic */ Summary copy$default(Summary summary, int i, int i2, int i3, int i4, Long l, Long l2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = summary.totalMessages;
            }
            if ((i5 & 2) != 0) {
                i2 = summary.images;
            }
            int i6 = i2;
            if ((i5 & 4) != 0) {
                i3 = summary.videos;
            }
            int i7 = i3;
            if ((i5 & 8) != 0) {
                i4 = summary.otherAttachments;
            }
            int i8 = i4;
            if ((i5 & 16) != 0) {
                l = summary.earliest;
            }
            Long l3 = l;
            if ((i5 & 32) != 0) {
                l2 = summary.latest;
            }
            return summary.copy(i, i6, i7, i8, l3, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTotalMessages() {
            return this.totalMessages;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getImages() {
            return this.images;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getVideos() {
            return this.videos;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getOtherAttachments() {
            return this.otherAttachments;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getEarliest() {
            return this.earliest;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getLatest() {
            return this.latest;
        }

        public final Summary copy(int totalMessages, int images, int videos, int otherAttachments, Long earliest, Long latest) {
            return new Summary(totalMessages, images, videos, otherAttachments, earliest, latest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return this.totalMessages == summary.totalMessages && this.images == summary.images && this.videos == summary.videos && this.otherAttachments == summary.otherAttachments && Intrinsics.areEqual(this.earliest, summary.earliest) && Intrinsics.areEqual(this.latest, summary.latest);
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.totalMessages) * 31) + Integer.hashCode(this.images)) * 31) + Integer.hashCode(this.videos)) * 31) + Integer.hashCode(this.otherAttachments)) * 31) + (this.earliest == null ? 0 : this.earliest.hashCode())) * 31) + (this.latest != null ? this.latest.hashCode() : 0);
        }

        public String toString() {
            return "Summary(totalMessages=" + this.totalMessages + ", images=" + this.images + ", videos=" + this.videos + ", otherAttachments=" + this.otherAttachments + ", earliest=" + this.earliest + ", latest=" + this.latest + ")";
        }

        public Summary(int totalMessages, int images, int videos, int otherAttachments, Long earliest, Long latest) {
            this.totalMessages = totalMessages;
            this.images = images;
            this.videos = videos;
            this.otherAttachments = otherAttachments;
            this.earliest = earliest;
            this.latest = latest;
        }

        public /* synthetic */ Summary(int i, int i2, int i3, int i4, Long l, Long l2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) == 0 ? i4 : 0, (i5 & 16) != 0 ? null : l, (i5 & 32) != 0 ? null : l2);
        }

        public final int getTotalMessages() {
            return this.totalMessages;
        }

        public final int getImages() {
            return this.images;
        }

        public final int getVideos() {
            return this.videos;
        }

        public final int getOtherAttachments() {
            return this.otherAttachments;
        }

        public final Long getEarliest() {
            return this.earliest;
        }

        public final Long getLatest() {
            return this.latest;
        }

        public final int getAttachmentCount() {
            return this.images + this.videos + this.otherAttachments;
        }
    }

    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/openminis/app/share/SessionExporter$Result;", "", "uri", "Landroid/net/Uri;", ShellService.KEY_COPY_SUMMARY, "Lcom/openminis/app/share/SessionExporter$Summary;", "format", "Lcom/openminis/app/share/SessionExporter$Format;", "sessionCount", "", "fileSizeBytes", "", "fileName", "", "<init>", "(Landroid/net/Uri;Lcom/openminis/app/share/SessionExporter$Summary;Lcom/openminis/app/share/SessionExporter$Format;IJLjava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getSummary", "()Lcom/openminis/app/share/SessionExporter$Summary;", "getFormat", "()Lcom/openminis/app/share/SessionExporter$Format;", "getSessionCount", "()I", "getFileSizeBytes", "()J", "getFileName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final String fileName;
        private final long fileSizeBytes;
        private final Format format;
        private final int sessionCount;
        private final Summary summary;
        private final Uri uri;

        public static /* synthetic */ Result copy$default(Result result, Uri uri, Summary summary, Format format, int i, long j, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uri = result.uri;
            }
            if ((i2 & 2) != 0) {
                summary = result.summary;
            }
            Summary summary2 = summary;
            if ((i2 & 4) != 0) {
                format = result.format;
            }
            Format format2 = format;
            if ((i2 & 8) != 0) {
                i = result.sessionCount;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                j = result.fileSizeBytes;
            }
            long j2 = j;
            if ((i2 & 32) != 0) {
                str = result.fileName;
            }
            return result.copy(uri, summary2, format2, i3, j2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Format getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSessionCount() {
            return this.sessionCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getFileSizeBytes() {
            return this.fileSizeBytes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        public final Result copy(Uri uri, Summary summary, Format format, int sessionCount, long fileSizeBytes, String fileName) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new Result(uri, summary, format, sessionCount, fileSizeBytes, fileName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.uri, result.uri) && Intrinsics.areEqual(this.summary, result.summary) && this.format == result.format && this.sessionCount == result.sessionCount && this.fileSizeBytes == result.fileSizeBytes && Intrinsics.areEqual(this.fileName, result.fileName);
        }

        public int hashCode() {
            return (((((((((this.uri.hashCode() * 31) + this.summary.hashCode()) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.sessionCount)) * 31) + Long.hashCode(this.fileSizeBytes)) * 31) + this.fileName.hashCode();
        }

        public String toString() {
            return "Result(uri=" + this.uri + ", summary=" + this.summary + ", format=" + this.format + ", sessionCount=" + this.sessionCount + ", fileSizeBytes=" + this.fileSizeBytes + ", fileName=" + this.fileName + ")";
        }

        public Result(Uri uri, Summary summary, Format format, int sessionCount, long fileSizeBytes, String fileName) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.uri = uri;
            this.summary = summary;
            this.format = format;
            this.sessionCount = sessionCount;
            this.fileSizeBytes = fileSizeBytes;
            this.fileName = fileName;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final Summary getSummary() {
            return this.summary;
        }

        public final Format getFormat() {
            return this.format;
        }

        public final int getSessionCount() {
            return this.sessionCount;
        }

        public final long getFileSizeBytes() {
            return this.fileSizeBytes;
        }

        public final String getFileName() {
            return this.fileName;
        }
    }

    public final String baseName(List<ChatSessionEntity> sessions) {
        String strTake;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        ChatSessionEntity single = (ChatSessionEntity) CollectionsKt.singleOrNull((List) sessions);
        if (single != null) {
            String title = single.getTitle();
            String title2 = (title == null || (strTake = StringsKt.take(title, 60)) == null || (strReplace$default = StringsKt.replace$default(strTake, "/", "-", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, ":", "-", false, 4, (Object) null);
            String str = title2;
            if (!(str == null || StringsKt.isBlank(str))) {
                return title2;
            }
        }
        return "minis-sessions-" + sessions.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object exportToZip$default(SessionExporter sessionExporter, Context context, List list, ChatRepository chatRepository, Format format, Function2 function2, Continuation continuation, int i, Object obj) {
        Function2 function3;
        if ((i & 16) == 0) {
            function3 = function2;
        } else {
            function3 = new Function2() { // from class: com.openminis.app.share.SessionExporter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SessionExporter.exportToZip$lambda$0(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        return sessionExporter.exportToZip(context, list, chatRepository, format, function3, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$exportToZip$3, reason: invalid class name */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/share/SessionExporter$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter$exportToZip$3", f = "SessionExporter.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {122, 126, 127}, m = "invokeSuspend", n = {"$this$withContext", "workRoot", "base", "payloadName", "payload", "loader", "$this$withContext", "workRoot", "base", "payloadName", "payload", "$this$withContext", "workRoot", "base", "payloadName", "payload"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Format $format;
        final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
        final /* synthetic */ ChatRepository $repository;
        final /* synthetic */ List<ChatSessionEntity> $sessions;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$exportToZip$3$WhenMappings */
        /* JADX INFO: compiled from: SessionExporter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Format.values().length];
                try {
                    iArr[Format.JSON.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Format.PLAIN_TEXT.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(List<ChatSessionEntity> list, Context context, Format format, Function2<? super Integer, ? super Integer, Unit> function2, ChatRepository chatRepository, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$sessions = list;
            this.$context = context;
            this.$format = format;
            this.$onProgress = function2;
            this.$repository = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$sessions, this.$context, this.$format, this.$onProgress, this.$repository, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x017d -> B:210:0x0186). Please report as a decompilation issue!!! */
        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 1232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.SessionExporter.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit exportToZip$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    public final Object exportToZip(Context context, List<ChatSessionEntity> list, ChatRepository repository, Format format, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(list, context, format, function2, repository, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:35:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00b0 -> B:22:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object forEachRowFromFirstUser(java.lang.String r18, com.openminis.app.share.SessionExporter.PageLoader r19, kotlin.jvm.functions.Function2<? super com.openminis.app.data.db.MessageEntity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.SessionExporter.forEachRowFromFirstUser(java.lang.String, com.openminis.app.share.SessionExporter$PageLoader, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[LOOP:0: B:24:0x0088->B:29:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0066 -> B:18:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object hasUserMessage(java.lang.String r19, com.openminis.app.share.SessionExporter.PageLoader r20, kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.SessionExporter.hasUserMessage(java.lang.String, com.openminis.app.share.SessionExporter$PageLoader, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object writeJson$default(SessionExporter sessionExporter, List list, PageLoader pageLoader, Writer writer, int i, Function2 function2, Continuation continuation, int i2, Object obj) {
        int i3;
        Function2 function3;
        if ((i2 & 8) == 0) {
            i3 = i;
        } else {
            i3 = 0;
        }
        if ((i2 & 16) == 0) {
            function3 = function2;
        } else {
            function3 = new Function2() { // from class: com.openminis.app.share.SessionExporter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SessionExporter.writeJson$lambda$2(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        return sessionExporter.writeJson(list, pageLoader, writer, i3, function3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:19:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0114  */
    /* JADX WARN: Code duplicated, block: B:23:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0130  */
    /* JADX WARN: Code duplicated, block: B:27:0x017a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0186  */
    /* JADX WARN: Code duplicated, block: B:33:0x0213 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0214  */
    /* JADX WARN: Code duplicated, block: B:36:0x023c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, com.openminis.app.share.SessionExporter$Summary] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0214 -> B:35:0x0220). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x023c -> B:15:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object writeJson(java.util.List<com.openminis.app.data.db.ChatSessionEntity> r27, com.openminis.app.share.SessionExporter.PageLoader r28, java.io.Writer r29, int r30, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super com.openminis.app.share.SessionExporter.Summary> r32) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.SessionExporter.writeJson(java.util.List, com.openminis.app.share.SessionExporter$PageLoader, java.io.Writer, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeJson$lambda$2(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.share.SessionExporter$writeJson$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionExporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "row", "Lcom/openminis/app/data/db/MessageEntity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.share.SessionExporter$writeJson$3", f = "SessionExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17233 extends SuspendLambda implements Function2<MessageEntity, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $done;
        final /* synthetic */ Ref.BooleanRef $firstMsg;
        final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
        final /* synthetic */ Writer $out;
        final /* synthetic */ Ref.IntRef $sinceProgress;
        final /* synthetic */ Ref.ObjectRef<Summary> $summary;
        final /* synthetic */ int $total;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17233(Ref.IntRef intRef, Ref.ObjectRef<Summary> objectRef, Ref.BooleanRef booleanRef, Writer writer, Ref.IntRef intRef2, Function2<? super Integer, ? super Integer, Unit> function2, int i, Continuation<? super C17233> continuation) {
            super(2, continuation);
            this.$done = intRef;
            this.$summary = objectRef;
            this.$firstMsg = booleanRef;
            this.$out = writer;
            this.$sinceProgress = intRef2;
            this.$onProgress = function2;
            this.$total = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17233 c17233 = new C17233(this.$done, this.$summary, this.$firstMsg, this.$out, this.$sinceProgress, this.$onProgress, this.$total, continuation);
            c17233.L$0 = obj;
            return c17233;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MessageEntity messageEntity, Continuation<? super Unit> continuation) {
            return ((C17233) create(messageEntity, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Type inference failed for: r4v13, types: [T, com.openminis.app.share.SessionExporter$Summary] */
        /* JADX WARN: Type inference failed for: r7v7, types: [T, com.openminis.app.share.SessionExporter$Summary] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, IOException {
            String it;
            Object objM13175constructorimpl;
            String it2;
            String it3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MessageEntity row = (MessageEntity) this.L$0;
                    this.$done.element++;
                    List parts = SessionExporter.INSTANCE.parseParts(row.getPartsJson());
                    if (SessionExporter.INSTANCE.isToolResultOnly(parts)) {
                        return Unit.INSTANCE;
                    }
                    JSONArray clean = new JSONArray();
                    Iterator it4 = parts.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            if (clean.length() == 0) {
                                return Unit.INSTANCE;
                            }
                            JSONObject $this$invokeSuspend_u24lambda_u2411 = new JSONObject();
                            $this$invokeSuspend_u24lambda_u2411.put(InterfacesKt.DESCRIBED_ROLE, row.getRole());
                            $this$invokeSuspend_u24lambda_u2411.put("parts", clean);
                            $this$invokeSuspend_u24lambda_u2411.put("createdAt", SessionExporter.INSTANCE.iso(row.getCreatedAt()));
                            String raw = row.getTokenUsage();
                            if (raw != null) {
                                try {
                                    kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                                    objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new JSONObject(raw));
                                } catch (Throwable th) {
                                    kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                                    objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = null;
                                }
                                JSONObject it5 = (JSONObject) objM13175constructorimpl;
                                if (it5 != null) {
                                    $this$invokeSuspend_u24lambda_u2411.put("tokenUsage", it5);
                                }
                                break;
                            }
                            String it6 = row.getReasoningContent();
                            if (it6 != null) {
                                it = it6.length() > 0 ? it6 : null;
                                if (it != null) {
                                    $this$invokeSuspend_u24lambda_u2411.put("reasoning", it);
                                }
                            }
                            if (!this.$firstMsg.element) {
                                this.$out.write(",\n");
                            }
                            this.$firstMsg.element = false;
                            this.$out.write($this$invokeSuspend_u24lambda_u2411.toString(2));
                            this.$summary.element = SessionExporter.INSTANCE.countMessage(this.$summary.element, row.getCreatedAt());
                            this.$sinceProgress.element++;
                            if (this.$sinceProgress.element >= 50) {
                                this.$sinceProgress.element = 0;
                                this.$out.flush();
                                this.$onProgress.invoke(Boxing.boxInt(this.$done.element), Boxing.boxInt(Math.max(this.$total, this.$done.element)));
                            }
                            return Unit.INSTANCE;
                        }
                        JSONObject p = (JSONObject) it4.next();
                        JSONObject v = p.optJSONObject("value");
                        String strOptString = p.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                        if (strOptString != null) {
                            switch (strOptString.hashCode()) {
                                case -1140106033:
                                    if (strOptString.equals("toolUse")) {
                                        JSONObject jSONObjectPut = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, ScriptedToolTurn.STOP_REASON);
                                        String strOptString2 = v != null ? v.optString(HintConstants.AUTOFILL_HINT_NAME) : null;
                                        JSONObject $this$invokeSuspend_u24lambda_u244 = jSONObjectPut.put(HintConstants.AUTOFILL_HINT_NAME, strOptString2 != null ? strOptString2 : "");
                                        if (v != null && (it3 = v.optString("description")) != null) {
                                            if (!(it3.length() > 0)) {
                                                it3 = null;
                                            }
                                            if (it3 != null) {
                                                $this$invokeSuspend_u24lambda_u244.put("description", it3);
                                            }
                                        }
                                        if (v != null && (it2 = v.optString("input")) != null) {
                                            it = it2.length() > 0 ? it2 : null;
                                            if (it != null) {
                                                $this$invokeSuspend_u24lambda_u244.put("input", it);
                                            }
                                        }
                                        clean.put($this$invokeSuspend_u24lambda_u244);
                                    }
                                    break;
                                case -900786673:
                                    if (strOptString.equals("mediaRef")) {
                                        clean.put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, SessionStorage.MEDIA_DIR).put(AppsAfterTask.KEY_NOTE, "image/file attachment"));
                                        Ref.ObjectRef<Summary> objectRef = this.$summary;
                                        SessionExporter sessionExporter = SessionExporter.INSTANCE;
                                        Summary summary = this.$summary.element;
                                        it = v != null ? v.optString("mimeType") : null;
                                        objectRef.element = sessionExporter.countMedia(summary, it != null ? it : "");
                                    }
                                    break;
                                case -395736107:
                                    if (strOptString.equals("toolResult")) {
                                        JSONObject jSONObjectPut2 = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "tool_result");
                                        String strOptString3 = v != null ? v.optString("toolUseId") : null;
                                        if (strOptString3 == null) {
                                            strOptString3 = "";
                                        }
                                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("tool", strOptString3).put("success", v != null ? v.optBoolean("success", true) : true);
                                        it = v != null ? v.optString("output") : null;
                                        String output = it != null ? it : "";
                                        if (output.length() > 0) {
                                            if (output.length() > 2000) {
                                                output = StringsKt.take(output, 2000) + "\n…[truncated]";
                                            }
                                            jSONObjectPut3.put("output", output);
                                        }
                                        clean.put(jSONObjectPut3);
                                    }
                                    break;
                                case 3556653:
                                    if (strOptString.equals("text")) {
                                        clean.put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("text", p.optString("value")));
                                    }
                                    break;
                            }
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object writePlainText$default(SessionExporter sessionExporter, List list, PageLoader pageLoader, Writer writer, int i, Function2 function2, Continuation continuation, int i2, Object obj) {
        int i3;
        Function2 function3;
        if ((i2 & 8) == 0) {
            i3 = i;
        } else {
            i3 = 0;
        }
        if ((i2 & 16) == 0) {
            function3 = function2;
        } else {
            function3 = new Function2() { // from class: com.openminis.app.share.SessionExporter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SessionExporter.writePlainText$lambda$6(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        return sessionExporter.writePlainText(list, pageLoader, writer, i3, function3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:18:0x00db  */
    /* JADX WARN: Code duplicated, block: B:21:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:22:0x0111  */
    /* JADX WARN: Code duplicated, block: B:25:0x011b  */
    /* JADX WARN: Code duplicated, block: B:28:0x01dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, com.openminis.app.share.SessionExporter$Summary] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01de -> B:30:0x01e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object writePlainText(java.util.List<com.openminis.app.data.db.ChatSessionEntity> r27, com.openminis.app.share.SessionExporter.PageLoader r28, java.io.Writer r29, int r30, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super com.openminis.app.share.SessionExporter.Summary> r32) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.share.SessionExporter.writePlainText(java.util.List, com.openminis.app.share.SessionExporter$PageLoader, java.io.Writer, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writePlainText$lambda$6(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<JSONObject> parseParts(String partsJson) {
        try {
            JSONArray arr = new JSONArray(partsJson);
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject jSONObjectOptJSONObject = arr.optJSONObject(element$iv$iv$iv);
                if (jSONObjectOptJSONObject != null) {
                    destination$iv$iv.add(jSONObjectOptJSONObject);
                }
            }
            return (List) destination$iv$iv;
        } catch (Exception e) {
            return CollectionsKt.listOf(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", partsJson));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isToolResultOnly(List<? extends JSONObject> parts) {
        boolean z;
        if (parts.isEmpty()) {
            return false;
        }
        List<? extends JSONObject> $this$all$iv = parts;
        if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                JSONObject it = (JSONObject) element$iv;
                if (!Intrinsics.areEqual(it.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolResult")) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Summary countMessage(Summary $this$countMessage, long at) {
        return Summary.copy$default($this$countMessage, $this$countMessage.getTotalMessages() + 1, 0, 0, 0, Long.valueOf(($this$countMessage.getEarliest() == null || at < $this$countMessage.getEarliest().longValue()) ? at : $this$countMessage.getEarliest().longValue()), Long.valueOf(($this$countMessage.getLatest() == null || at > $this$countMessage.getLatest().longValue()) ? at : $this$countMessage.getLatest().longValue()), 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Summary countMedia(Summary $this$countMedia, String mime) {
        if (StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null)) {
            return Summary.copy$default($this$countMedia, 0, $this$countMedia.getImages() + 1, 0, 0, null, null, 61, null);
        }
        return StringsKt.startsWith$default(mime, "video/", false, 2, (Object) null) ? Summary.copy$default($this$countMedia, 0, 0, $this$countMedia.getVideos() + 1, 0, null, null, 59, null) : Summary.copy$default($this$countMedia, 0, 0, 0, $this$countMedia.getOtherAttachments() + 1, null, null, 55, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String iso(long ms) {
        SimpleDateFormat $this$iso_u24lambda_u2410 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$iso_u24lambda_u2410.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = $this$iso_u24lambda_u2410.format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
