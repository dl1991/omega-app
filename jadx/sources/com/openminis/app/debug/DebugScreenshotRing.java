package com.openminis.app.debug;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugScreenshotRing.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0005J&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010$\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/debug/DebugScreenshotRing;", "", "<init>", "()V", "CAPACITY", "", "nextId", "Ljava/util/concurrent/atomic/AtomicInteger;", "entries", "Lkotlin/collections/ArrayDeque;", "Lcom/openminis/app/debug/DebugScreenshotRing$Entry;", "add", "", "entry", "list", "", "get", "id", "(Ljava/lang/Integer;)Lcom/openminis/app/debug/DebugScreenshotRing$Entry;", "clearAll", "capture", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "label", "", "scale", "", "(Landroid/app/Activity;Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureBitmap", "Landroid/graphics/Bitmap;", "(Landroid/app/Activity;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canvasCapture", "view", "Landroid/view/View;", ShellService.KEY_COPY_SUMMARY, "Lorg/json/JSONObject;", "listJson", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugScreenshotRing {
    private static final int CAPACITY = 16;
    public static final DebugScreenshotRing INSTANCE = new DebugScreenshotRing();
    private static final AtomicInteger nextId = new AtomicInteger(1);
    private static final ArrayDeque<Entry> entries = new ArrayDeque<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugScreenshotRing$capture$1, reason: invalid class name */
    /* JADX INFO: compiled from: DebugScreenshotRing.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugScreenshotRing", f = "DebugScreenshotRing.kt", i = {0, 0}, l = {58}, m = "capture", n = {"this", "label"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugScreenshotRing.this.capture(null, null, 0.0f, this);
        }
    }

    private DebugScreenshotRing() {
    }

    /* JADX INFO: compiled from: DebugScreenshotRing.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/debug/DebugScreenshotRing$Entry;", "", "id", "", "label", "", "timestamp", "", "pngBytes", "", "<init>", "(ILjava/lang/String;J[B)V", "getId", "()I", "getLabel", "()Ljava/lang/String;", "getTimestamp", "()J", "getPngBytes", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 8;
        private final int id;
        private final String label;
        private final byte[] pngBytes;
        private final long timestamp;

        public static /* synthetic */ Entry copy$default(Entry entry, int i, String str, long j, byte[] bArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = entry.id;
            }
            if ((i2 & 2) != 0) {
                str = entry.label;
            }
            String str2 = str;
            if ((i2 & 4) != 0) {
                j = entry.timestamp;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                bArr = entry.pngBytes;
            }
            return entry.copy(i, str2, j2, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getPngBytes() {
            return this.pngBytes;
        }

        public final Entry copy(int id, String label, long timestamp, byte[] pngBytes) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(pngBytes, "pngBytes");
            return new Entry(id, label, timestamp, pngBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.id == entry.id && Intrinsics.areEqual(this.label, entry.label) && this.timestamp == entry.timestamp && Intrinsics.areEqual(this.pngBytes, entry.pngBytes);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.id) * 31) + this.label.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + Arrays.hashCode(this.pngBytes);
        }

        public String toString() {
            return "Entry(id=" + this.id + ", label=" + this.label + ", timestamp=" + this.timestamp + ", pngBytes=" + Arrays.toString(this.pngBytes) + ")";
        }

        public Entry(int id, String label, long timestamp, byte[] pngBytes) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(pngBytes, "pngBytes");
            this.id = id;
            this.label = label;
            this.timestamp = timestamp;
            this.pngBytes = pngBytes;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final byte[] getPngBytes() {
            return this.pngBytes;
        }
    }

    private final synchronized void add(Entry entry) {
        entries.addLast(entry);
        while (entries.size() > 16) {
            entries.removeFirst();
        }
    }

    public final synchronized List<Entry> list() {
        return CollectionsKt.toList(entries);
    }

    public final synchronized Entry get(Integer id) {
        Entry next;
        Entry entryLastOrNull;
        Entry it;
        try {
            if (id == null) {
                entryLastOrNull = entries.lastOrNull();
            } else {
                Iterator<Entry> it2 = entries.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    it = next;
                } while (!(id != null && it.getId() == id.intValue()));
                entryLastOrNull = next;
            }
        } catch (Throwable th) {
            throw th;
        }
        return entryLastOrNull;
    }

    public final synchronized int clearAll() {
        int n;
        n = entries.size();
        entries.clear();
        return n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object capture(Activity activity, String label, float scale, Continuation<? super Entry> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
        DebugScreenshotRing debugScreenshotRing;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                DebugScreenshotRing$capture$bitmap$1 debugScreenshotRing$capture$bitmap$1 = new DebugScreenshotRing$capture$bitmap$1(activity, scale, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = label;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(main, debugScreenshotRing$capture$bitmap$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                debugScreenshotRing = this;
                break;
                break;
            case 1:
                String label2 = (String) anonymousClass1.L$1;
                DebugScreenshotRing debugScreenshotRing2 = (DebugScreenshotRing) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                debugScreenshotRing = debugScreenshotRing2;
                label = label2;
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) objWithContext;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
        bitmap.recycle();
        int andIncrement = nextId.getAndIncrement();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] byteArray = baos.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        Entry entry = new Entry(andIncrement, label, jCurrentTimeMillis, byteArray);
        debugScreenshotRing.add(entry);
        return entry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object captureBitmap(Activity activity, final float scale, Continuation<? super Bitmap> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        final View rootView = activity.getWindow().getDecorView().getRootView();
        int width = RangesKt.coerceAtLeast((int) (rootView.getWidth() * scale), 1);
        int height = RangesKt.coerceAtLeast((int) (rootView.getHeight() * scale), 1);
        final Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        PixelCopy.request(activity.getWindow(), bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.openminis.app.debug.DebugScreenshotRing$captureBitmap$2$1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int result) {
                if (result != 0) {
                    CancellableContinuation<Bitmap> cancellableContinuation = cont;
                    DebugScreenshotRing debugScreenshotRing = DebugScreenshotRing.INSTANCE;
                    View view = rootView;
                    Intrinsics.checkNotNull(view);
                    Bitmap bitmapCanvasCapture = debugScreenshotRing.canvasCapture(view, scale);
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(bitmapCanvasCapture));
                    return;
                }
                CancellableContinuation<Bitmap> cancellableContinuation2 = cont;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m13175constructorimpl(bitmap));
            }
        }, new Handler(Looper.getMainLooper()));
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap canvasCapture(View view, float scale) {
        int width = RangesKt.coerceAtLeast((int) (view.getWidth() * scale), 1);
        int height = RangesKt.coerceAtLeast((int) (view.getHeight() * scale), 1);
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap);
        if (!(scale == 1.0f)) {
            canvas.scale(scale, scale);
        }
        view.draw(canvas);
        return bitmap;
    }

    public final JSONObject summary(Entry entry) throws JSONException {
        Intrinsics.checkNotNullParameter(entry, "entry");
        JSONObject $this$summary_u24lambda_u242 = new JSONObject();
        $this$summary_u24lambda_u242.put("id", entry.getId());
        $this$summary_u24lambda_u242.put("label", entry.getLabel());
        $this$summary_u24lambda_u242.put("timestamp", entry.getTimestamp());
        $this$summary_u24lambda_u242.put("size", entry.getPngBytes().length);
        return $this$summary_u24lambda_u242;
    }

    public final JSONObject listJson() throws JSONException {
        JSONArray arr = new JSONArray();
        for (Entry e : list()) {
            arr.put(summary(e));
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("entries", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
