package com.mibot.core.trace;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: TraceDisk.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005J'\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/trace/TraceDisk;", "", "directory", "Ljava/io/File;", "limit", "", "<init>", "(Ljava/io/File;J)V", "active", "", "readers", "", "", "free", AbstractCircuitBreaker.PROPERTY_NAME, "", "dir", AppAfterTask.CLOSE, "", "setLimit", "bytes", "read", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "write", "file", "data", "", "", "rootReserve", "reclaim", "needed", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceDisk {
    private static final long ROOT_RESERVE = 1024;
    private final Set<File> active;
    private final File directory;
    private long free;
    private long limit;
    private final Map<File, Integer> readers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex RUN_ID = new Regex("[a-zA-Z0-9_-]{1,80}");

    public TraceDisk(File directory, long limit) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.directory = directory;
        this.limit = limit;
        this.active = new LinkedHashSet();
        this.readers = new LinkedHashMap();
    }

    public final synchronized boolean open(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.exists()) {
            return false;
        }
        if (this.free < 1024) {
            reclaim(1024L);
        }
        if (this.free < 1024) {
            return false;
        }
        this.directory.mkdirs();
        if (!dir.mkdir()) {
            return false;
        }
        this.active.add(dir);
        this.free -= 1024;
        return true;
    }

    public final synchronized void close(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (this.active.remove(dir)) {
            this.free += rootReserve(dir);
            if (!new File(dir, "root.pb").isFile()) {
                FilesKt.deleteRecursively(dir);
            }
        }
        if (this.free < 0) {
            reclaim(0L);
        }
    }

    public final synchronized void setLimit(long bytes) {
        try {
            if (!(bytes > 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.limit = bytes;
            reclaim(0L);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final <T> T read(File dir, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this) {
            if (!dir.isDirectory()) {
                throw new IOException("Trace no longer available");
            }
            Map<File, Integer> map = this.readers;
            Integer num = this.readers.get(dir);
            map.put(dir, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            Unit unit = Unit.INSTANCE;
        }
        try {
            T tInvoke = block.invoke();
            synchronized (this) {
                int remaining = ((Number) MapsKt.getValue(this.readers, dir)).intValue() - 1;
                if (remaining == 0) {
                    this.readers.remove(dir);
                } else {
                    this.readers.put(dir, Integer.valueOf(remaining));
                }
                if (this.free < 0) {
                    reclaim(0L);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            return tInvoke;
        } catch (Throwable th) {
            synchronized (this) {
                int remaining2 = ((Number) MapsKt.getValue(this.readers, dir)).intValue() - 1;
                if (remaining2 == 0) {
                    this.readers.remove(dir);
                } else {
                    this.readers.put(dir, Integer.valueOf(remaining2));
                }
                if (this.free < 0) {
                    reclaim(0L);
                }
                Unit unit3 = Unit.INSTANCE;
                throw th;
            }
        }
    }

    public final synchronized void write(File dir, File file, byte[] data, String block) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(block, "block");
        long floor = Intrinsics.areEqual(file, new File(dir, "root.pb")) ? 1024L : 0L;
        long delta = Math.max(floor, data.length) - Math.max(floor, file.length());
        if (delta > 0 && delta > this.free) {
            reclaim(delta);
            if (delta > this.free) {
                throw new TraceDiskFull(block);
            }
        }
        File tmp = new File(file.getParentFile(), file.getName() + ".tmp");
        try {
            FilesKt.writeBytes(tmp, data);
            Files.move(tmp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            this.free -= delta;
            tmp.delete();
        } catch (Throwable th) {
            tmp.delete();
            throw th;
        }
    }

    private final long rootReserve(File dir) {
        return RangesKt.coerceAtLeast(1024 - new File(dir, "root.pb").length(), 0L);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    private final void reclaim(long needed) {
        long jRootReserve;
        boolean z;
        File[] fileArrListFiles = this.directory.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                Regex regex = RUN_ID;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (regex.matches(name)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(file);
            }
        }
        Iterable runs = (List) destination$iv$iv;
        Iterable $this$associateWith$iv = runs;
        Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        Iterator it = $this$associateWith$iv.iterator();
        while (true) {
            jRootReserve = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            Map map = result$iv;
            File dir = (File) element$iv$iv;
            Intrinsics.checkNotNull(dir);
            Iterator it2 = SequencesKt.filter(FilesKt.walkTopDown(dir), new Function1() { // from class: com.mibot.core.trace.TraceDisk$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(TraceDisk.reclaim$lambda$5$lambda$3((File) obj));
                }
            }).iterator();
            while (it2.hasNext()) {
                jRootReserve += ((File) it2.next()).length();
            }
            map.put(element$iv$iv, Long.valueOf(jRootReserve));
        }
        Map sizes = result$iv;
        long jSumOfLong = this.limit - CollectionsKt.sumOfLong(sizes.values());
        for (File p0 : this.active) {
            jRootReserve += rootReserve(p0);
        }
        this.free = jSumOfLong - jRootReserve;
        if (this.free >= needed) {
            return;
        }
        Iterable $this$filter$iv = runs;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            File it3 = (File) element$iv$iv2;
            if ((this.active.contains(it3) || this.readers.containsKey(it3)) ? false : true) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        for (File dir2 : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.trace.TraceDisk$reclaim$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it4 = (File) t;
                File it5 = (File) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it4.lastModified()), Long.valueOf(it5.lastModified()));
            }
        })) {
            Intrinsics.checkNotNull(dir2);
            if (FilesKt.deleteRecursively(dir2)) {
                this.free += ((Number) MapsKt.getValue(sizes, dir2)).longValue();
            }
            if (this.free >= needed) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reclaim$lambda$5$lambda$3(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    /* JADX INFO: compiled from: TraceDisk.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/core/trace/TraceDisk$Companion;", "", "<init>", "()V", "RUN_ID", "Lkotlin/text/Regex;", "getRUN_ID", "()Lkotlin/text/Regex;", "ROOT_RESERVE", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getRUN_ID() {
            return TraceDisk.RUN_ID;
        }
    }
}
