package com.openminis.app.share;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShareCoordinator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J(\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH\u0002J\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0005J\u0018\u0010#\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u001c\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/share/ShareCoordinator;", "", "<init>", "()V", "TAG", "", "BUFFER_TTL_MS", "", "LAUNCH_MAX_AGE_MS", "buffer", "Lcom/openminis/app/share/ShareCoordinator$Buffered;", "_bufferVersion", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "bufferVersion", "Lkotlinx/coroutines/flow/StateFlow;", "getBufferVersion", "()Lkotlinx/coroutines/flow/StateFlow;", "processPendingShare", "", "context", "Landroid/content/Context;", "logBufferState", "phase", "share", "Lcom/openminis/app/share/PendingShare;", "nowMs", "bufferedAtMs", "DIAG_VALUE_PREVIEW", "liveBufferFileNames", "", "hasUnaddressedShare", "", "addressTo", "sessionId", "consumeBuffer", "notifyExpired", "Buffered", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareCoordinator {
    private static final long BUFFER_TTL_MS = 300000;
    private static final int DIAG_VALUE_PREVIEW = 100;
    private static final long LAUNCH_MAX_AGE_MS = 300000;
    private static final String TAG = "ShareCoordinator";
    private static volatile Buffered buffer;
    public static final ShareCoordinator INSTANCE = new ShareCoordinator();
    private static final MutableStateFlow<Integer> _bufferVersion = StateFlowKt.MutableStateFlow(0);
    private static final StateFlow<Integer> bufferVersion = FlowKt.asStateFlow(_bufferVersion);
    public static final int $stable = 8;

    private ShareCoordinator() {
    }

    /* JADX INFO: compiled from: ShareCoordinator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/share/ShareCoordinator$Buffered;", "", "share", "Lcom/openminis/app/share/PendingShare;", "bufferedAtMs", "", "targetSessionId", "", "<init>", "(Lcom/openminis/app/share/PendingShare;JLjava/lang/String;)V", "getShare", "()Lcom/openminis/app/share/PendingShare;", "getBufferedAtMs", "()J", "getTargetSessionId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Buffered {
        private final long bufferedAtMs;
        private final PendingShare share;
        private final String targetSessionId;

        public static /* synthetic */ Buffered copy$default(Buffered buffered, PendingShare pendingShare, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                pendingShare = buffered.share;
            }
            if ((i & 2) != 0) {
                j = buffered.bufferedAtMs;
            }
            if ((i & 4) != 0) {
                str = buffered.targetSessionId;
            }
            return buffered.copy(pendingShare, j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingShare getShare() {
            return this.share;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBufferedAtMs() {
            return this.bufferedAtMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTargetSessionId() {
            return this.targetSessionId;
        }

        public final Buffered copy(PendingShare share, long bufferedAtMs, String targetSessionId) {
            Intrinsics.checkNotNullParameter(share, "share");
            return new Buffered(share, bufferedAtMs, targetSessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Buffered)) {
                return false;
            }
            Buffered buffered = (Buffered) other;
            return Intrinsics.areEqual(this.share, buffered.share) && this.bufferedAtMs == buffered.bufferedAtMs && Intrinsics.areEqual(this.targetSessionId, buffered.targetSessionId);
        }

        public int hashCode() {
            return (((this.share.hashCode() * 31) + Long.hashCode(this.bufferedAtMs)) * 31) + (this.targetSessionId == null ? 0 : this.targetSessionId.hashCode());
        }

        public String toString() {
            return "Buffered(share=" + this.share + ", bufferedAtMs=" + this.bufferedAtMs + ", targetSessionId=" + this.targetSessionId + ")";
        }

        public Buffered(PendingShare share, long bufferedAtMs, String targetSessionId) {
            Intrinsics.checkNotNullParameter(share, "share");
            this.share = share;
            this.bufferedAtMs = bufferedAtMs;
            this.targetSessionId = targetSessionId;
        }

        public /* synthetic */ Buffered(PendingShare pendingShare, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(pendingShare, j, (i & 4) != 0 ? null : str);
        }

        public final PendingShare getShare() {
            return this.share;
        }

        public final long getBufferedAtMs() {
            return this.bufferedAtMs;
        }

        public final String getTargetSessionId() {
            return this.targetSessionId;
        }
    }

    public final StateFlow<Integer> getBufferVersion() {
        return bufferVersion;
    }

    public final synchronized void processPendingShare(Context context) {
        PendingShare mergedShare;
        Intrinsics.checkNotNullParameter(context, "context");
        PendingShare pendingShareLoadPendingShare = SharedShareStore.INSTANCE.loadPendingShare(context);
        if (pendingShareLoadPendingShare == null) {
            ShareCoordinator shareCoordinator = this;
            AppLogger.INSTANCE.info(TAG, "[Share] processPendingShare: no pending share");
            return;
        }
        long ageMs = System.currentTimeMillis() - pendingShareLoadPendingShare.getTimestampMs();
        if (ageMs > 300000) {
            AppLogger.INSTANCE.info(TAG, "[Share] processPendingShare: stale (age=" + ageMs + "ms), discarding");
            SharedShareStore.INSTANCE.clearPendingShare(context);
            SharedShareStore.INSTANCE.cleanSharedFiles(context, liveBufferFileNames());
            return;
        }
        SharedShareStore.INSTANCE.clearPendingShare(context);
        long now = System.currentTimeMillis();
        Buffered existing = buffer;
        if (existing != null && now - existing.getBufferedAtMs() <= 300000) {
            LinkedHashMap seen = new LinkedHashMap();
            for (PendingShare.Item item : CollectionsKt.plus((Collection) existing.getShare().getItems(), (Iterable) pendingShareLoadPendingShare.getItems())) {
                seen.put(TuplesKt.to(item.getKind(), item.getValue()), item);
            }
            AppLogger.INSTANCE.info(TAG, "[Share] processPendingShare: merging " + existing.getShare().getItems().size() + " + " + pendingShareLoadPendingShare.getItems().size() + " -> " + seen.size() + " item(s)");
            Collection collectionValues = seen.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            mergedShare = new PendingShare(CollectionsKt.toList(collectionValues), pendingShareLoadPendingShare.getTimestampMs());
        } else {
            AppLogger.INSTANCE.info(TAG, "[Share] processPendingShare: buffering " + pendingShareLoadPendingShare.getItems().size() + " item(s)");
            mergedShare = pendingShareLoadPendingShare;
        }
        buffer = new Buffered(mergedShare, now, null, 4, null);
        _bufferVersion.setValue(Integer.valueOf(_bufferVersion.getValue().intValue() + 1));
        logBufferState("buffered", mergedShare, now, now);
    }

    private final void logBufferState(String phase, PendingShare share, long nowMs, long bufferedAtMs) {
        Iterable $this$mapIndexed$iv = share.getItems();
        int $i$f$mapIndexed = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
        int $i$f$mapIndexedTo = 0;
        int index$iv$iv = 0;
        Iterator it = $this$mapIndexedTo$iv$iv.iterator();
        while (it.hasNext()) {
            Object item$iv$iv = it.next();
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PendingShare.Item item = (PendingShare.Item) item$iv$iv;
            String v = item.getValue();
            Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
            String preview = StringsKt.replace$default(StringsKt.take(v, 100), StringUtils.LF, "\\n", false, 4, (Object) null);
            int $i$f$mapIndexed2 = $i$f$mapIndexed;
            String strName = item.getKind().name();
            Iterable $this$mapIndexedTo$iv$iv2 = $this$mapIndexedTo$iv$iv;
            int length = v.length();
            int $i$f$mapIndexedTo2 = $i$f$mapIndexedTo;
            int $i$f$mapIndexedTo3 = v.length();
            Iterator it2 = it;
            destination$iv$iv.add("#" + index$iv$iv + "(" + strName + " len=" + length + " \"" + preview + "\"" + ($i$f$mapIndexedTo3 > 100 ? "…\")" : "\")"));
            index$iv$iv = index$iv$iv2;
            $this$mapIndexed$iv = $this$mapIndexed$iv2;
            $this$mapIndexedTo$iv$iv = $this$mapIndexedTo$iv$iv2;
            $i$f$mapIndexed = $i$f$mapIndexed2;
            $i$f$mapIndexedTo = $i$f$mapIndexedTo2;
            it = it2;
        }
        List items = (List) destination$iv$iv;
        AppLogger.INSTANCE.info(TAG, "[XSessionDiag] share/" + phase + ": items=" + share.getItems().size() + " shareTimestampMs=" + share.getTimestampMs() + " bufferedAtMs=" + bufferedAtMs + " now=" + nowMs + " ageMs=" + (nowMs - bufferedAtMs) + " ttlRemainingMs=" + (300000 - (nowMs - bufferedAtMs)) + " -> " + CollectionsKt.joinToString$default(items, " | ", null, null, 0, null, null, 62, null));
    }

    private final Set<String> liveBufferFileNames() {
        PendingShare share;
        Iterable items;
        Buffered buffered = buffer;
        if (buffered != null && (share = buffered.getShare()) != null && (items = share.getItems()) != null) {
            Iterable $this$filter$iv = items;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                PendingShare.Item it = (PendingShare.Item) element$iv$iv;
                if (it.getKind() == PendingShare.Item.Kind.ATTACHMENT) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                PendingShare.Item it2 = (PendingShare.Item) item$iv$iv;
                destination$iv$iv2.add(it2.getValue());
            }
            Set<String> set = CollectionsKt.toSet((List) destination$iv$iv2);
            if (set != null) {
                return set;
            }
        }
        return SetsKt.emptySet();
    }

    public final boolean hasUnaddressedShare() {
        Buffered it = buffer;
        if (it != null) {
            return it.getTargetSessionId() == null;
        }
        return false;
    }

    public final synchronized boolean addressTo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Buffered buf = buffer;
        if (buf == null) {
            return false;
        }
        if (buf.getTargetSessionId() != null) {
            return false;
        }
        buffer = Buffered.copy$default(buf, null, 0L, sessionId, 3, null);
        AppLogger.INSTANCE.info(TAG, "[Share] addressed " + buf.getShare().getItems().size() + " item(s) to session=" + StringsKt.take(sessionId, 16));
        _bufferVersion.setValue(Integer.valueOf(_bufferVersion.getValue().intValue() + 1));
        return true;
    }

    public final synchronized PendingShare consumeBuffer(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Buffered buf = buffer;
        if (buf == null) {
            return null;
        }
        if (!Intrinsics.areEqual(buf.getTargetSessionId(), sessionId)) {
            return null;
        }
        buffer = null;
        long nowMs = System.currentTimeMillis();
        long ageMs = nowMs - buf.getBufferedAtMs();
        if (ageMs > 300000) {
            AppLogger.INSTANCE.info(TAG, "[Share] consumeBuffer: expired (age=" + ageMs + "ms)");
            AppLogger appLogger = AppLogger.INSTANCE;
            String strTake = StringsKt.take(sessionId, 8);
            if (strTake == null) {
                strTake = "unknown";
            }
            appLogger.info(TAG, "[XSessionDiag] share/consume-expired: consumer=" + strTake + " items=" + buf.getShare().getItems().size() + " ageMs=" + ageMs + " ttlMs=300000");
            SharedShareStore.cleanSharedFiles$default(SharedShareStore.INSTANCE, context, null, 2, null);
            notifyExpired(context);
            return null;
        }
        AppLogger.INSTANCE.info(TAG, "[Share] consumeBuffer: " + buf.getShare().getItems().size() + " item(s)");
        logBufferState("consume", buf.getShare(), nowMs, buf.getBufferedAtMs());
        AppLogger appLogger2 = AppLogger.INSTANCE;
        String strTake2 = StringsKt.take(sessionId, 8);
        if (strTake2 == null) {
            strTake2 = "unknown";
        }
        appLogger2.info(TAG, "[XSessionDiag] share/consumed-by: consumer=" + strTake2 + " items=" + buf.getShare().getItems().size() + " ageMs=" + ageMs);
        return buf.getShare();
    }

    private final void notifyExpired(final Context context) {
        try {
            Result.Companion companion = Result.INSTANCE;
            final ShareCoordinator $this$notifyExpired_u24lambda_u247 = this;
            Result.m13175constructorimpl(Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.share.ShareCoordinator$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ShareCoordinator.notifyExpired$lambda$7$lambda$6(this.f$0, context);
                }
            })));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyExpired$lambda$7$lambda$6(ShareCoordinator $this_runCatching, Context $context) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Toast.makeText($context.getApplicationContext(), $context.getString(R.string.share_expired_toast), 1).show();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
