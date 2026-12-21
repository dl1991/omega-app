package com.openminis.app.ui.markdown;

import android.graphics.Bitmap;
import android.util.Log;
import android.util.LruCache;
import com.openminis.app.tools.FileToolIO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KaTeXView.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/markdown/KaTeXRendererCache;", "", "<init>", "()V", "cacheBudgetBytes", "", "cache", "Landroid/util/LruCache;", "", "Lcom/openminis/app/ui/markdown/KaTeXRendererCache$CacheEntry;", "getCache", "()Landroid/util/LruCache;", "evictAll", "", "cacheKey", "latex", "displayMode", "", "isDark", "CacheEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KaTeXRendererCache {
    public static final int $stable;
    public static final KaTeXRendererCache INSTANCE = new KaTeXRendererCache();
    private static final LruCache<String, CacheEntry> cache;
    private static final int cacheBudgetBytes;

    private KaTeXRendererCache() {
    }

    /* JADX INFO: compiled from: KaTeXView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/markdown/KaTeXRendererCache$CacheEntry;", "", "bitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "cssWidth", "cssHeight", "<init>", "(Landroid/graphics/Bitmap;IIII)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getWidth", "()I", "getHeight", "getCssWidth", "getCssHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CacheEntry {
        public static final int $stable = 8;
        private final Bitmap bitmap;
        private final int cssHeight;
        private final int cssWidth;
        private final int height;
        private final int width;

        public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                bitmap = cacheEntry.bitmap;
            }
            if ((i5 & 2) != 0) {
                i = cacheEntry.width;
            }
            int i6 = i;
            if ((i5 & 4) != 0) {
                i2 = cacheEntry.height;
            }
            int i7 = i2;
            if ((i5 & 8) != 0) {
                i3 = cacheEntry.cssWidth;
            }
            int i8 = i3;
            if ((i5 & 16) != 0) {
                i4 = cacheEntry.cssHeight;
            }
            return cacheEntry.copy(bitmap, i6, i7, i8, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCssWidth() {
            return this.cssWidth;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getCssHeight() {
            return this.cssHeight;
        }

        public final CacheEntry copy(Bitmap bitmap, int width, int height, int cssWidth, int cssHeight) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new CacheEntry(bitmap, width, height, cssWidth, cssHeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) other;
            return Intrinsics.areEqual(this.bitmap, cacheEntry.bitmap) && this.width == cacheEntry.width && this.height == cacheEntry.height && this.cssWidth == cacheEntry.cssWidth && this.cssHeight == cacheEntry.cssHeight;
        }

        public int hashCode() {
            return (((((((this.bitmap.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.cssWidth)) * 31) + Integer.hashCode(this.cssHeight);
        }

        public String toString() {
            return "CacheEntry(bitmap=" + this.bitmap + ", width=" + this.width + ", height=" + this.height + ", cssWidth=" + this.cssWidth + ", cssHeight=" + this.cssHeight + ")";
        }

        public CacheEntry(Bitmap bitmap, int width, int height, int cssWidth, int cssHeight) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.width = width;
            this.height = height;
            this.cssWidth = cssWidth;
            this.cssHeight = cssHeight;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getCssWidth() {
            return this.cssWidth;
        }

        public final int getCssHeight() {
            return this.cssHeight;
        }
    }

    static {
        KaTeXRendererCache kaTeXRendererCache = INSTANCE;
        long maxHeap = Runtime.getRuntime().maxMemory();
        cacheBudgetBytes = (int) RangesKt.coerceIn(maxHeap / ((long) 8), FileToolIO.MAX_EDIT_BYTES, 33554432L);
        final int i = cacheBudgetBytes;
        cache = new LruCache<String, CacheEntry>(i) { // from class: com.openminis.app.ui.markdown.KaTeXRendererCache$cache$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String key, KaTeXRendererCache.CacheEntry value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return RangesKt.coerceAtLeast(value.getBitmap().getAllocationByteCount(), 1);
            }
        };
        $stable = 8;
    }

    public final LruCache<String, CacheEntry> getCache() {
        return cache;
    }

    public final void evictAll() {
        int before = cache.size();
        cache.evictAll();
        Log.i("KaTeXRendererCache", "evictAll: released ~" + (before / 1024) + "KB of cached formula bitmaps");
    }

    public final String cacheKey(String latex, boolean displayMode, boolean isDark) {
        Intrinsics.checkNotNullParameter(latex, "latex");
        return (displayMode ? "D:" : "I:") + (isDark ? "k:" : "l:") + latex;
    }
}
