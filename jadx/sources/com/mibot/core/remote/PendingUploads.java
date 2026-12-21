package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.workspace.SandboxPaths;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskFiles.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0002*+B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\fH\u0016J;\u0010\u001a\u001a\u0002H\u001b\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d\u0012\u0004\u0012\u0002H\u001b0\u001fH\u0016¢\u0006\u0002\u0010!J \u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0002JC\u0010\u001a\u001a\u0002H\u001b\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d\u0012\u0004\u0012\u0002H\u001b0\u001fH\u0002¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mibot/core/remote/PendingUploads;", "Lcom/mibot/core/remote/RemoteUploads;", "directory", "Ljava/io/File;", "reserveFree", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "<init>", "(Ljava/io/File;JLkotlin/jvm/functions/Function0;)V", "entries", "", "", "Lcom/mibot/core/remote/PendingUploads$Entry;", "scope", "owner", "create", HintConstants.AUTOFILL_HINT_NAME, "size", "append", "id", "offset", "bytes", "", "discard", "", "consume", ExifInterface.GPS_DIRECTION_TRUE, "ids", "", "use", "Lkotlin/Function1;", "Lcom/mibot/core/remote/Upload;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "lookup", "expire", "remove", "invalid", "", "text", "conflict", "Entry", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PendingUploads implements RemoteUploads {
    public static final int CHUNK_BYTES = 131072;
    public static final long EXPIRY_MS = 1800000;
    private static final String LOCAL = "local";
    public static final long MAX_BYTES = 209715200;
    public static final int MAX_FILES = 9;
    private static final int MAX_PENDING = 32;
    private final File directory;
    private final Map<String, Entry> entries;
    private final Function0<Long> now;
    private final long reserveFree;

    public PendingUploads(File directory, long reserveFree, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(now, "now");
        this.directory = directory;
        this.reserveFree = reserveFree;
        this.now = now;
        this.entries = new LinkedHashMap();
        this.directory.mkdirs();
        File[] fileArrListFiles = this.directory.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                file.delete();
            }
        }
    }

    public /* synthetic */ PendingUploads(File file, long j, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.PendingUploads$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: RemoteTaskFiles.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/remote/PendingUploads$Entry;", "", "owner", "", "upload", "Lcom/mibot/core/remote/Upload;", "touched", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/remote/Upload;J)V", "getOwner", "()Ljava/lang/String;", "getUpload", "()Lcom/mibot/core/remote/Upload;", "getTouched", "()J", "setTouched", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Entry {
        private final String owner;
        private long touched;
        private final Upload upload;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, Upload upload, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.owner;
            }
            if ((i & 2) != 0) {
                upload = entry.upload;
            }
            if ((i & 4) != 0) {
                j = entry.touched;
            }
            return entry.copy(str, upload, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOwner() {
            return this.owner;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Upload getUpload() {
            return this.upload;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTouched() {
            return this.touched;
        }

        public final Entry copy(String owner, Upload upload, long touched) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(upload, "upload");
            return new Entry(owner, upload, touched);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.owner, entry.owner) && Intrinsics.areEqual(this.upload, entry.upload) && this.touched == entry.touched;
        }

        public int hashCode() {
            return (((this.owner.hashCode() * 31) + this.upload.hashCode()) * 31) + Long.hashCode(this.touched);
        }

        public String toString() {
            return "Entry(owner=" + this.owner + ", upload=" + this.upload + ", touched=" + this.touched + ")";
        }

        public Entry(String owner, Upload upload, long touched) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(upload, "upload");
            this.owner = owner;
            this.upload = upload;
            this.touched = touched;
        }

        public final String getOwner() {
            return this.owner;
        }

        public final long getTouched() {
            return this.touched;
        }

        public final Upload getUpload() {
            return this.upload;
        }

        public final void setTouched(long j) {
            this.touched = j;
        }
    }

    @Override // com.mibot.core.remote.RemoteUploads
    public RemoteUploads scope(final String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new RemoteUploads() { // from class: com.mibot.core.remote.PendingUploads.scope.1
            @Override // com.mibot.core.remote.RemoteUploads
            public RemoteUploads scope(String owner2) {
                return RemoteUploads.DefaultImpls.scope(this, owner2);
            }

            @Override // com.mibot.core.remote.RemoteUploads
            public String create(String name, long size) {
                Intrinsics.checkNotNullParameter(name, "name");
                return PendingUploads.this.create(owner, name, size);
            }

            @Override // com.mibot.core.remote.RemoteUploads
            public long append(String id, long offset, byte[] bytes) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                return PendingUploads.this.append(owner, id, offset, bytes);
            }

            @Override // com.mibot.core.remote.RemoteUploads
            public void discard(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                PendingUploads.this.discard(owner, id);
            }

            @Override // com.mibot.core.remote.RemoteUploads
            public <T> T consume(List<String> ids, Function1<? super List<Upload>, ? extends T> use) {
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(use, "use");
                return (T) PendingUploads.this.consume(owner, ids, use);
            }
        };
    }

    @Override // com.mibot.core.remote.RemoteUploads
    public String create(String name, long size) {
        Intrinsics.checkNotNullParameter(name, "name");
        return create("local", name, size);
    }

    @Override // com.mibot.core.remote.RemoteUploads
    public long append(String id, long offset, byte[] bytes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return append("local", id, offset, bytes);
    }

    @Override // com.mibot.core.remote.RemoteUploads
    public void discard(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        discard("local", id);
    }

    @Override // com.mibot.core.remote.RemoteUploads
    public <T> T consume(List<String> ids, Function1<? super List<Upload>, ? extends T> use) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(use, "use");
        return (T) consume("local", ids, use);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized String create(String owner, String name, long size) {
        String id;
        if (SandboxPaths.INSTANCE.plainName(name) && name.length() <= 255) {
            boolean z = false;
            if (0 <= size && size < 209715201) {
                z = true;
            }
            if (z) {
                expire();
                Iterable $this$filter$iv = this.entries.values();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Entry it = (Entry) element$iv$iv;
                    if (Intrinsics.areEqual(it.getOwner(), owner)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List<Entry> owned = (List) destination$iv$iv;
                if (owned.size() < 32) {
                    long size2 = 0;
                    for (Entry it2 : owned) {
                        size2 += it2.getUpload().getSize();
                    }
                    if (size2 + size <= 209715200) {
                        long size3 = 0;
                        for (Entry it3 : this.entries.values()) {
                            size3 += it3.getUpload().getSize();
                        }
                        if (size3 + size <= 209715200) {
                            if (this.directory.getUsableSpace() - size < this.reserveFree) {
                                conflict("Not enough free space for this attachment");
                                throw new KotlinNothingValueException();
                            }
                            id = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
                            File path = new File(this.directory, id);
                            if (!path.createNewFile()) {
                                conflict("Could not create upload");
                                throw new KotlinNothingValueException();
                            }
                            this.entries.put(id, new Entry(owner, new Upload(name, size, path), this.now.invoke().longValue()));
                        }
                    }
                }
                conflict("Pending attachments exceed the transfer limit");
                throw new KotlinNothingValueException();
            }
        }
        invalid("Invalid attachment name or size");
        throw new KotlinNothingValueException();
        return id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized long append(String owner, String id, long offset, byte[] bytes) {
        Entry entry = lookup(owner, id);
        Upload upload = entry.getUpload();
        if ((bytes.length == 0) || bytes.length > 131072) {
            invalid("Invalid attachment chunk size");
            throw new KotlinNothingValueException();
        }
        if (offset != upload.getPath().length() || offset < 0 || bytes.length > upload.getSize() - offset) {
            conflict("Attachment offset or size changed");
            throw new KotlinNothingValueException();
        }
        if (this.directory.getUsableSpace() - ((long) bytes.length) < this.reserveFree) {
            conflict("Not enough free space for this attachment");
            throw new KotlinNothingValueException();
        }
        FilesKt.appendBytes(upload.getPath(), bytes);
        entry.setTouched(this.now.invoke().longValue());
        return ((long) bytes.length) + offset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void discard(String owner, String id) {
        Entry entry = this.entries.get(id);
        if (entry == null) {
            return;
        }
        if (Intrinsics.areEqual(entry.getOwner(), owner)) {
            remove(id);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T consume(String owner, List<String> ids, Function1<? super List<Upload>, ? extends T> use) throws Throwable {
        int size = ids.size();
        boolean z = false;
        if (!(1 <= size && size < 10) || CollectionsKt.distinct(ids).size() != ids.size()) {
            invalid("Invalid attachment selection");
            throw new KotlinNothingValueException();
        }
        synchronized (this) {
            try {
                List<String> list = ids;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(lookup(owner, (String) it.next()).getUpload());
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                ArrayList arrayList2 = arrayList;
                Iterator<T> it2 = arrayList2.iterator();
                long size2 = 0;
                while (it2.hasNext()) {
                    size2 += ((Upload) it2.next()).getSize();
                }
                try {
                    if (size2 > 209715200) {
                        conflict("Attachments exceed the transfer limit");
                        throw new KotlinNothingValueException();
                    }
                    ArrayList<Upload> arrayList3 = arrayList2;
                    if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                        for (Upload upload : arrayList3) {
                            if ((upload.getPath().isFile() && upload.getPath().length() == upload.getSize()) ? false : true) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        conflict("Attachment upload is incomplete");
                        throw new KotlinNothingValueException();
                    }
                    Map<String, Entry> map = this.entries;
                    Iterator<T> it3 = ids.iterator();
                    while (it3.hasNext()) {
                        map.remove((String) it3.next());
                    }
                    try {
                        return use.invoke(arrayList2);
                    } finally {
                        Iterator<T> it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            ((Upload) it4.next()).getPath().delete();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private final Entry lookup(String owner, String id) throws RemoteTaskError.General {
        Entry entry = this.entries.get(id);
        if (entry == null || entry.getTouched() < this.now.invoke().longValue() - 1800000 || !entry.getUpload().getPath().isFile()) {
            if (entry != null) {
                remove(id);
            }
            throw new RemoteTaskError.General(RemoteTaskError.Code.NOT_FOUND, "Upload not found or expired");
        }
        if (!Intrinsics.areEqual(entry.getOwner(), owner)) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.NOT_FOUND, "Upload not found or expired");
        }
        return entry;
    }

    private final void expire() {
        long expired = this.now.invoke().longValue() - 1800000;
        Map<String, Entry> map = this.entries;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, Entry> entry : map.entrySet()) {
            Entry it = entry.getValue();
            if (it.getTouched() < expired) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        Iterable $this$forEach$iv = CollectionsKt.toList($this$filterValues$iv.keySet());
        for (Object element$iv : $this$forEach$iv) {
            String p0 = (String) element$iv;
            remove(p0);
        }
    }

    private final void remove(String id) {
        Upload upload;
        File path;
        Entry entryRemove = this.entries.remove(id);
        if (entryRemove == null || (upload = entryRemove.getUpload()) == null || (path = upload.getPath()) == null) {
            return;
        }
        path.delete();
    }

    private final Void invalid(String text) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.INVALID_ARGUMENT, text);
    }

    private final Void conflict(String text) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.CONFLICT, text);
    }
}
