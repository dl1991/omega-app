package com.mibot.core.trace;

import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequest;
import io.opentelemetry.proto.common.v1.AnyValue;
import io.opentelemetry.proto.common.v1.ArrayValue;
import io.opentelemetry.proto.common.v1.InstrumentationScope;
import io.opentelemetry.proto.common.v1.KeyValue;
import io.opentelemetry.proto.resource.v1.Resource;
import io.opentelemetry.proto.trace.v1.ResourceSpans;
import io.opentelemetry.proto.trace.v1.ScopeSpans;
import io.opentelemetry.proto.trace.v1.Span;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import okio.ByteString;

/* JADX INFO: compiled from: TraceFiles.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 >2\u00020\u0001:\u0002=>B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0015\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001dJ%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bH\u0000¢\u0006\u0002\b#J#\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0000¢\u0006\u0002\b)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010+2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u001d\u0010,\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020!H\u0000¢\u0006\u0002\b.J$\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010%\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u00020\u001f2\b\b\u0002\u00102\u001a\u00020\u001fJ\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\f\u00104\u001a\b\u0012\u0004\u0012\u0002050'J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\u0012\u00107\u001a\u0004\u0018\u00010\u000b2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0016\u00108\u001a\u00020!2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180'H\u0002J\u0016\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/mibot/core/trace/TraceArchive;", "", "dir", "Ljava/io/File;", "disk", "Lcom/mibot/core/trace/TraceDisk;", "<init>", "(Ljava/io/File;Lcom/mibot/core/trace/TraceDisk;)V", "getDir$core", "()Ljava/io/File;", "runId", "", "getRunId", "()Ljava/lang/String;", "root", "getRoot$core", "spanDir", "bodyDir", "blobs", "initialize", "", "initialize$core", "store", "message", "Lio/opentelemetry/proto/trace/v1/Span;", "store$core", "hasBlock", "", "key", "hasBlock$core", "putBlock", "", "bytes", "", "path", "putBlock$core", "writeBody", "id", "parts", "", "Lcom/mibot/core/trace/BodyPart;", "writeBody$core", "content", "Lkotlin/sequences/Sequence;", "writeReply", "data", "writeReply$core", "bodyPage", "Lcom/mibot/core/trace/TraceArchive$Page;", "offset", "limit", "spans", "rows", "Lcom/mibot/core/trace/TraceRow;", "exportSpans", "legacyReplyTruncation", "payload", "save", "output", "Ljava/io/OutputStream;", "includeBody", "Page", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceArchive {
    private final File blobs;
    private final File bodyDir;
    private final File dir;
    private final TraceDisk disk;
    private final File root;
    private final File spanDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex SPAN_ID = new Regex("[a-f0-9]{16}");
    private static final Regex BLOCK_ID = new Regex("[a-f0-9]{64}");

    public TraceArchive(File dir, TraceDisk disk) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(disk, "disk");
        this.dir = dir;
        this.disk = disk;
        this.root = new File(this.dir, "root.pb");
        this.spanDir = new File(this.dir, "spans");
        this.bodyDir = new File(this.dir, "requests");
        this.blobs = new File(this.dir, "blocks");
    }

    /* JADX INFO: renamed from: getDir$core, reason: from getter */
    public final File getDir() {
        return this.dir;
    }

    public final String getRunId() {
        String name = this.dir.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: getRoot$core, reason: from getter */
    public final File getRoot() {
        return this.root;
    }

    public final void initialize$core() throws IOException {
        if (!this.spanDir.mkdir() || !this.bodyDir.mkdir() || !this.blobs.mkdir()) {
            throw new IOException("trace directory");
        }
    }

    public final void store$core(Span message) {
        File file;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getParentSpanId().isEmpty()) {
            file = this.root;
        } else {
            file = new File(this.spanDir, INSTANCE.id(message) + ".pb");
        }
        TraceDisk traceDisk = this.disk;
        File file2 = this.dir;
        byte[] byteArray = message.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        traceDisk.write(file2, file, byteArray, "span");
    }

    public final boolean hasBlock$core(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new File(this.blobs, key).isFile();
    }

    public final int putBlock$core(String key, byte[] bytes, String path) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(path, "path");
        File dest = new File(this.blobs, key);
        if (dest.exists()) {
            return 0;
        }
        this.disk.write(this.dir, dest, bytes, path);
        return bytes.length;
    }

    public final int writeBody$core(String id, List<BodyPart> parts) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parts, "parts");
        StringFormat $this$encodeToString$iv = Json.INSTANCE;
        $this$encodeToString$iv.getSerializersModule();
        byte[] content = $this$encodeToString$iv.encodeToString(new ArrayListSerializer(BodyPart.INSTANCE.serializer()), parts).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(content, "getBytes(...)");
        this.disk.write(this.dir, new File(this.bodyDir, id + ".json"), content, "request_manifest");
        return content.length;
    }

    private final Sequence<String> content(String id) {
        if (!SPAN_ID.matches(id)) {
            return null;
        }
        File manifest = new File(this.bodyDir, id + ".json");
        if (manifest.isFile()) {
            return SequencesKt.sequence(new AnonymousClass1(manifest, this, id, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mibot.core.trace.TraceArchive$content$1, reason: invalid class name */
    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.trace.TraceArchive$content$1", f = "TraceFiles.kt", i = {0, 0, 1, 1, 2, 3, 4, 4}, l = {74, 77, 79, 80, 84, DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {"$this$sequence", "part", "$this$sequence", "part", "$this$sequence", "$this$sequence", "$this$sequence", "reply"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ File $manifest;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ TraceArchive this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, TraceArchive traceArchive, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$manifest = file;
            this.this$0 = traceArchive;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$manifest, this.this$0, this.$id, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:17:0x00d1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:21:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:23:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:25:0x0108 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x0109  */
        /* JADX WARN: Code duplicated, block: B:28:0x0110  */
        /* JADX WARN: Code duplicated, block: B:30:0x011c A[PHI: r1 r4 r5 r6
          0x011c: PHI (r1v11 java.util.Iterator) = (r1v12 java.util.Iterator), (r1v13 java.util.Iterator) binds: [B:27:0x010c, B:20:0x00da] A[DONT_GENERATE, DONT_INLINE]
          0x011c: PHI (r4v14 'part' com.mibot.core.trace.BodyPart) = (r4v18 'part' com.mibot.core.trace.BodyPart), (r4v19 'part' com.mibot.core.trace.BodyPart) binds: [B:27:0x010c, B:20:0x00da] A[DONT_GENERATE, DONT_INLINE]
          0x011c: PHI (r5v11 com.mibot.core.trace.TraceArchive$content$1) = (r5v12 com.mibot.core.trace.TraceArchive$content$1), (r5v13 com.mibot.core.trace.TraceArchive$content$1) binds: [B:27:0x010c, B:20:0x00da] A[DONT_GENERATE, DONT_INLINE]
          0x011c: PHI (r6v8 '$this$sequence' kotlin.sequences.SequenceScope) = (r6v10 '$this$sequence' kotlin.sequences.SequenceScope), (r6v11 '$this$sequence' kotlin.sequences.SequenceScope) binds: [B:27:0x010c, B:20:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x0122  */
        /* JADX WARN: Code duplicated, block: B:34:0x0136 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0137  */
        /* JADX WARN: Code duplicated, block: B:37:0x0139  */
        /* JADX WARN: Code duplicated, block: B:40:0x014e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x014f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x014f -> B:13:0x009d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 444
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.trace.TraceArchive.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void writeReply$core(String id, byte[] data) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.disk.write(this.dir, new File(this.bodyDir, id + ".reply"), data, "response");
    }

    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/trace/TraceArchive$Page;", "", "text", "", "hasMore", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getHasMore", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Page {
        private final boolean hasMore;
        private final String text;

        public static /* synthetic */ Page copy$default(Page page, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = page.text;
            }
            if ((i & 2) != 0) {
                z = page.hasMore;
            }
            return page.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasMore() {
            return this.hasMore;
        }

        public final Page copy(String text, boolean hasMore) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Page(text, hasMore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return Intrinsics.areEqual(this.text, page.text) && this.hasMore == page.hasMore;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.hasMore);
        }

        public String toString() {
            return "Page(text=" + this.text + ", hasMore=" + this.hasMore + ")";
        }

        public Page(String text, boolean hasMore) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.hasMore = hasMore;
        }

        public final boolean getHasMore() {
            return this.hasMore;
        }

        public final String getText() {
            return this.text;
        }
    }

    public static /* synthetic */ Page bodyPage$default(TraceArchive traceArchive, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 3000;
        }
        return traceArchive.bodyPage(str, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public final Page bodyPage(String id, int offset, int limit) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        if (offset < 0) {
            z = false;
        } else if (1 <= limit && limit < 65537) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Sequence<String> sequenceContent = content(id);
        if (sequenceContent == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        int skip = offset;
        for (String section : sequenceContent) {
            if (skip >= section.length()) {
                skip -= section.length();
            } else {
                int end = Math.min(section.length(), (skip + limit) - result.length());
                result.append((CharSequence) section, skip, end);
                if (end < section.length()) {
                    String string = result.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new Page(string, true);
                }
                skip = 0;
            }
        }
        String string2 = result.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Page(string2, false);
    }

    private final List<Span> spans() {
        File[] fileArrListFiles = this.spanDir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            if (Intrinsics.areEqual(FilesKt.getExtension(file), "pb")) {
                destination$iv$iv.add(file);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            File it = (File) item$iv$iv;
            Intrinsics.checkNotNull(it);
            destination$iv$iv2.add(Span.parseFrom(FilesKt.readBytes(it)));
        }
        Iterable children = (List) destination$iv$iv2;
        Iterable $this$sortedBy$iv = children;
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(Span.parseFrom(FilesKt.readBytes(this.root))), CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.trace.TraceArchive$spans$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Long lValueOf;
                Object element$iv;
                Object element$iv2;
                AnyValue value;
                KeyValue it2;
                AnyValue value2;
                KeyValue it3;
                Span span = (Span) t;
                Iterable attributesList = span.getAttributesList();
                Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
                Iterable $this$firstOrNull$iv = attributesList;
                Iterator<T> it4 = $this$firstOrNull$iv.iterator();
                do {
                    lValueOf = null;
                    if (!it4.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it4.next();
                    it3 = (KeyValue) element$iv;
                } while (!Intrinsics.areEqual(it3.getKey(), "mika.sequence"));
                KeyValue keyValue = (KeyValue) element$iv;
                Long lValueOf2 = (keyValue == null || (value2 = keyValue.getValue()) == null) ? null : Long.valueOf(value2.getIntValue());
                Span span2 = (Span) t2;
                Iterable attributesList2 = span2.getAttributesList();
                Intrinsics.checkNotNullExpressionValue(attributesList2, "getAttributesList(...)");
                Iterable $this$firstOrNull$iv2 = attributesList2;
                Iterator<T> it5 = $this$firstOrNull$iv2.iterator();
                do {
                    if (!it5.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it5.next();
                    it2 = (KeyValue) element$iv2;
                } while (!Intrinsics.areEqual(it2.getKey(), "mika.sequence"));
                KeyValue keyValue2 = (KeyValue) element$iv2;
                if (keyValue2 != null && (value = keyValue2.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getIntValue());
                }
                return ComparisonsKt.compareValues(lValueOf2, lValueOf);
            }
        }));
    }

    public final List<TraceRow> rows() {
        String stringValue;
        Iterable $this$map$iv = spans();
        int i = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Span span = (Span) item$iv$iv;
            Iterable attributesList = span.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
            Iterable $this$associate$iv = attributesList;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, i)), 16);
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associate$iv) {
                KeyValue it = (KeyValue) element$iv$iv;
                Iterable $this$map$iv2 = $this$map$iv;
                Pair pair = TuplesKt.to(it.getKey(), it.getValue());
                destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
                $this$map$iv = $this$map$iv2;
            }
            Iterable $this$map$iv3 = $this$map$iv;
            String strId = INSTANCE.id(span);
            String name = span.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            AnyValue anyValue = (AnyValue) destination$iv$iv2.get("mika.step.index");
            Long lValueOf = anyValue != null ? Long.valueOf(anyValue.getIntValue()) : null;
            AnyValue anyValue2 = (AnyValue) destination$iv$iv2.get("mika.attempt");
            Long lValueOf2 = anyValue2 != null ? Long.valueOf(anyValue2.getIntValue()) : null;
            AnyValue anyValue3 = (AnyValue) destination$iv$iv2.get("mika.status");
            if (anyValue3 == null || (stringValue = anyValue3.getStringValue()) == null) {
                stringValue = RcloneChunkedUpload.PARTIAL_SUFFIX;
            }
            String str = stringValue;
            AnyValue anyValue4 = (AnyValue) destination$iv$iv2.get("gen_ai.usage.input_tokens");
            Long lValueOf3 = anyValue4 != null ? Long.valueOf(anyValue4.getIntValue()) : null;
            AnyValue anyValue5 = (AnyValue) destination$iv$iv2.get("gen_ai.usage.cache_read.input_tokens");
            Long lValueOf4 = anyValue5 != null ? Long.valueOf(anyValue5.getIntValue()) : null;
            AnyValue anyValue6 = (AnyValue) destination$iv$iv2.get("gen_ai.usage.output_tokens");
            Long lValueOf5 = anyValue6 != null ? Long.valueOf(anyValue6.getIntValue()) : null;
            long millis = TimeUnit.NANOSECONDS.toMillis(span.getEndTimeUnixNano() - span.getStartTimeUnixNano());
            AnyValue anyValue7 = (AnyValue) destination$iv$iv2.get("mika.context.first_changed_block");
            String stringValue2 = anyValue7 != null ? anyValue7.getStringValue() : null;
            AnyValue anyValue8 = (AnyValue) destination$iv$iv2.get("mika.context.change");
            String stringValue3 = anyValue8 != null ? anyValue8.getStringValue() : null;
            AnyValue anyValue9 = (AnyValue) destination$iv$iv2.get("mika.request.captured");
            boolean z = anyValue9 != null && anyValue9.getBoolValue();
            AnyValue anyValue10 = (AnyValue) destination$iv$iv2.get("gen_ai.tool.call.id");
            destination$iv$iv.add(new TraceRow(strId, name, lValueOf, lValueOf2, str, lValueOf3, lValueOf4, lValueOf5, millis, stringValue2, stringValue3, z, anyValue10 != null ? anyValue10.getStringValue() : null));
            $this$map$iv = $this$map$iv3;
            i = 10;
        }
        return (List) destination$iv$iv;
    }

    private final List<Span> exportSpans() {
        int i;
        String str;
        int i2;
        boolean z;
        List listEmptyList;
        List<Span> listSpans = spans();
        Span root = (Span) CollectionsKt.first((List) listSpans);
        Iterable attributesList = root.getAttributesList();
        String str2 = "getAttributesList(...)";
        Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
        Iterable $this$none$iv = attributesList;
        boolean z2 = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    KeyValue it2 = (KeyValue) element$iv;
                    if (Intrinsics.areEqual(it2.getKey(), "mika.trace.format_version")) {
                        i = 0;
                        break;
                    }
                } else {
                    i = 1;
                    break;
                }
            }
        } else {
            i = 1;
        }
        int $i$f$none = i;
        if ($i$f$none == 0 && !Intrinsics.areEqual(INSTANCE.attribute(root, "mika.status"), RcloneChunkedUpload.PARTIAL_SUFFIX)) {
            return listSpans;
        }
        LinkedHashSet reasons = new LinkedHashSet();
        String p0 = INSTANCE.attribute(root, "mika.trace.stop_reason");
        if (p0 != null) {
            reasons.add(p0);
        }
        Iterable $this$map$iv = CollectionsKt.drop(listSpans, 1);
        int i3 = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object item$iv$iv : $this$map$iv) {
            Span span = (Span) item$iv$iv;
            Iterable attributesList2 = span.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList2, str2);
            Iterable $this$none$iv2 = attributesList2;
            if (!($this$none$iv2 instanceof Collection) || !((Collection) $this$none$iv2).isEmpty()) {
                Iterator it3 = $this$none$iv2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        KeyValue it4 = (KeyValue) element$iv2;
                        if (Intrinsics.areEqual(it4.getKey(), "mika.attempt")) {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
            }
            if (z2) {
                str2 = str2;
                destination$iv$iv2 = destination$iv$iv2;
                reasons = reasons;
                $this$map$iv = $this$map$iv;
                i2 = 10;
                z = true;
            } else {
                Span.Builder builder = span.toBuilder();
                File manifest = new File(this.bodyDir, INSTANCE.id(span) + ".json");
                if (!manifest.isFile()) {
                    str2 = str2;
                    span = span;
                    destination$iv$iv2 = destination$iv$iv2;
                    str = null;
                    reasons = reasons;
                    $this$map$iv = $this$map$iv;
                    i2 = 10;
                    z = true;
                } else {
                    try {
                        try {
                            try {
                                Json this_$iv = Json.INSTANCE;
                                String string$iv = FilesKt.readText$default(manifest, null, 1, null);
                                this_$iv.getSerializersModule();
                                listEmptyList = (List) this_$iv.decodeFromString(new ArrayListSerializer(BodyPart.INSTANCE.serializer()), string$iv);
                                str2 = str2;
                                span = span;
                                destination$iv$iv2 = destination$iv$iv2;
                                reasons = reasons;
                                $this$map$iv = $this$map$iv;
                                i2 = 10;
                                str = null;
                                z = true;
                            } catch (SerializationException e) {
                                i2 = 10;
                                str = null;
                                z = true;
                                exportSpans$lambda$9$truncated(reasons, builder, "request_manifest", "manifest_unreadable", span.getStartTimeUnixNano());
                                listEmptyList = CollectionsKt.emptyList();
                            }
                        } catch (IOException e2) {
                            z = true;
                            span = span;
                            destination$iv$iv2 = destination$iv$iv2;
                            str2 = str2;
                            i2 = 10;
                            str = null;
                            reasons = reasons;
                            $this$map$iv = $this$map$iv;
                            exportSpans$lambda$9$truncated(reasons, builder, "request_manifest", "manifest_unreadable", span.getStartTimeUnixNano());
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    } catch (SerializationException e3) {
                        str = null;
                        i2 = 10;
                        z = true;
                    }
                    List<BodyPart> parts = listEmptyList;
                    for (BodyPart part : parts) {
                        if (part.getTruncated()) {
                            String reason = part.getReason();
                            if (reason == null) {
                                reason = part.getBlob() == null ? "run_body_limit" : "block_limit";
                            }
                            String reason2 = reason;
                            exportSpans$lambda$9$truncated(reasons, builder, part.getPath(), reason2, span.getStartTimeUnixNano());
                        }
                    }
                }
                Span span2 = span;
                String strAttribute = INSTANCE.attribute(span2, "mika.trace.reply_truncation");
                if (strAttribute == null) {
                    strAttribute = $i$f$none != 0 ? legacyReplyTruncation(INSTANCE.id(span2)) : str;
                }
                String reply = strAttribute;
                if (reply != null) {
                    exportSpans$lambda$9$truncated(reasons, builder, "response", reply, span2.getEndTimeUnixNano());
                }
                span = builder.build();
            }
            destination$iv$iv2.add(span);
            i3 = i2;
            destination$iv$iv2 = destination$iv$iv2;
            str2 = str2;
            z2 = z;
            reasons = reasons;
            $this$map$iv = $this$map$iv;
        }
        String str3 = str2;
        int i4 = i3;
        LinkedHashSet reasons2 = reasons;
        List children = (List) destination$iv$iv2;
        if (Intrinsics.areEqual(INSTANCE.attribute(root, "mika.status"), RcloneChunkedUpload.PARTIAL_SUFFIX)) {
            if (root.getStartTimeUnixNano() == root.getEndTimeUnixNano()) {
                reasons2.add("not_finalized");
            }
            if ($i$f$none != 0 && Intrinsics.areEqual(INSTANCE.attribute(root, "mika.run.outcome"), RemoteStatus.CANCELLED)) {
                reasons2.add("run_cancelled");
            }
            if (reasons2.isEmpty()) {
                reasons2.add("unknown");
            }
        }
        if (reasons2.isEmpty()) {
            return listSpans;
        }
        ArrayValue.Builder builderNewBuilder = ArrayValue.newBuilder();
        LinkedHashSet $this$map$iv2 = reasons2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i4));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it5 = (String) item$iv$iv2;
            destination$iv$iv3.add(AnyValue.newBuilder().setStringValue(it5).build());
        }
        ArrayValue.Builder summary = builderNewBuilder.addAllValues((List) destination$iv$iv3);
        Span.Builder updated = root.toBuilder().addAttributes(KeyValue.newBuilder().setKey("mika.trace.partial_reasons").setValue(AnyValue.newBuilder().setArrayValue(summary)));
        if (!Intrinsics.areEqual(INSTANCE.attribute(root, "mika.status"), RcloneChunkedUpload.PARTIAL_SUFFIX)) {
            List<KeyValue> attributesList3 = root.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList3, str3);
            int index$iv = 0;
            Iterator<KeyValue> it6 = attributesList3.iterator();
            while (true) {
                if (it6.hasNext()) {
                    Object item$iv = it6.next();
                    KeyValue it7 = (KeyValue) item$iv;
                    if (Intrinsics.areEqual(it7.getKey(), "mika.status")) {
                        break;
                    }
                    index$iv++;
                } else {
                    index$iv = -1;
                    break;
                }
            }
            updated.setAttributes(index$iv, INSTANCE.textAttribute("mika.status", RcloneChunkedUpload.PARTIAL_SUFFIX));
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(updated.build()), (Iterable) children);
    }

    private static final void exportSpans$lambda$9$truncated(LinkedHashSet<String> linkedHashSet, Span.Builder builder, String path, String reason, long time) {
        linkedHashSet.add(reason);
        builder.addEvents(Span.Event.newBuilder().setName("mika.trace.truncated").setTimeUnixNano(time).addAttributes(INSTANCE.textAttribute("mika.block.path", path)).addAttributes(INSTANCE.textAttribute("mika.truncation.reason", reason)));
    }

    private final String legacyReplyTruncation(String id) {
        String str;
        File file = new File(this.bodyDir, id + ".reply");
        if (!file.isFile()) {
            return null;
        }
        byte[] suffix = "\n[truncated]".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(suffix, "getBytes(...)");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            RandomAccessFile input = randomAccessFile;
            int n = (int) Math.min(input.length(), suffix.length);
            input.seek(input.length() - ((long) n));
            byte[] tail = new byte[n];
            input.readFully(tail);
            if (Arrays.equals(tail, suffix)) {
                str = "block_limit";
            } else {
                str = (input.length() == ((long) n) && Intrinsics.areEqual(StringsKt.decodeToString(tail), "[truncated]")) ? "run_body_limit" : null;
            }
            CloseableKt.closeFinally(randomAccessFile, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(randomAccessFile, th);
                throw th2;
            }
        }
    }

    private final byte[] payload(List<Span> spans) {
        ScopeSpans.Builder scope = ScopeSpans.newBuilder().setScope(InstrumentationScope.newBuilder().setName("mika.harness")).addAllSpans(spans);
        Resource.Builder resource = Resource.newBuilder().addAttributes(KeyValue.newBuilder().setKey("service.name").setValue(AnyValue.newBuilder().setStringValue(OpenRouterAuth.KEY_LABEL)));
        byte[] byteArray = ExportTraceServiceRequest.newBuilder().addResourceSpans(ResourceSpans.newBuilder().setResource(resource).addScopeSpans(scope)).build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final void save(final OutputStream output, final boolean includeBody) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.disk.read(this.dir, new Function0() { // from class: com.mibot.core.trace.TraceArchive$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TraceArchive.save$lambda$15(this.f$0, includeBody, output);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit save$lambda$15(TraceArchive this$0, boolean $includeBody, OutputStream $output) throws IOException {
        List<Span> listExportSpans = this$0.exportSpans();
        byte[] data = this$0.payload(listExportSpans);
        if (!$includeBody) {
            $output.write(data);
            return Unit.INSTANCE;
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream($output);
        try {
            ZipOutputStream zip = zipOutputStream;
            zip.putNextEntry(new ZipEntry("trace.pb"));
            zip.write(data);
            zip.closeEntry();
            for (Span span : listExportSpans) {
                String id = INSTANCE.id(span);
                Sequence<String> sequenceContent = this$0.content(id);
                if (sequenceContent != null) {
                    zip.putNextEntry(new ZipEntry("requests/" + id + ".txt"));
                    for (String section : sequenceContent) {
                        byte[] bytes = section.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        zip.write(bytes);
                    }
                    zip.closeEntry();
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: TraceFiles.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\f\u0010\u0010\u001a\u00020\u000b*\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/trace/TraceArchive$Companion;", "", "<init>", "()V", "SPAN_ID", "Lkotlin/text/Regex;", "BLOCK_ID", "textAttribute", "Lio/opentelemetry/proto/common/v1/KeyValue;", "kotlin.jvm.PlatformType", "key", "", "value", "(Ljava/lang/String;Ljava/lang/String;)Lio/opentelemetry/proto/common/v1/KeyValue;", "attribute", "Lio/opentelemetry/proto/trace/v1/Span;", "id", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final KeyValue textAttribute(String key, String value) {
            return KeyValue.newBuilder().setKey(key).setValue(AnyValue.newBuilder().setStringValue(value)).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String attribute(Span $this$attribute, String key) {
            Object element$iv;
            AnyValue value;
            KeyValue it;
            Iterable attributesList = $this$attribute.getAttributesList();
            Intrinsics.checkNotNullExpressionValue(attributesList, "getAttributesList(...)");
            Iterable $this$firstOrNull$iv = attributesList;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (KeyValue) element$iv;
            } while (!Intrinsics.areEqual(it.getKey(), key));
            KeyValue keyValue = (KeyValue) element$iv;
            if (keyValue == null || (value = keyValue.getValue()) == null) {
                return null;
            }
            return value.getStringValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String id(Span $this$id) {
            ByteString.Companion companion = ByteString.INSTANCE;
            byte[] byteArray = $this$id.getSpanId().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return ByteString.Companion.of$default(companion, byteArray, 0, 0, 3, null).hex();
        }
    }
}
