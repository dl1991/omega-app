package com.openminis.app.speech;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: VoiceAsrRetry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/speech/RetryPromptQueue;", ExifInterface.GPS_DIRECTION_TRUE, "", "items", "", "<init>", "(Ljava/util/List;)V", "()V", "getItems", "()Ljava/util/List;", "current", "getCurrent", "()Ljava/lang/Object;", "size", "", "getSize", "()I", "isEmpty", "", "enqueue", "item", "(Ljava/lang/Object;)Lcom/openminis/app/speech/RetryPromptQueue;", "takeForRetry", "Lkotlin/Pair;", "discard", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetryPromptQueue<T> {
    public static final int $stable = 8;
    private final List<T> items;

    /* JADX WARN: Multi-variable type inference failed */
    private RetryPromptQueue(List<? extends T> list) {
        this.items = list;
    }

    public final List<T> getItems() {
        return this.items;
    }

    public RetryPromptQueue() {
        this(CollectionsKt.emptyList());
    }

    public final T getCurrent() {
        return (T) CollectionsKt.firstOrNull((List) this.items);
    }

    public final int getSize() {
        return this.items.size();
    }

    public final boolean isEmpty() {
        return this.items.isEmpty();
    }

    public final RetryPromptQueue<T> enqueue(T item) {
        return new RetryPromptQueue<>(CollectionsKt.plus((Collection) this.items, (Object) item));
    }

    public final Pair<T, RetryPromptQueue<T>> takeForRetry() {
        return this.items.isEmpty() ? TuplesKt.to(null, this) : TuplesKt.to(CollectionsKt.first((List) this.items), new RetryPromptQueue(CollectionsKt.drop(this.items, 1)));
    }

    public final RetryPromptQueue<T> discard() {
        return this.items.isEmpty() ? this : new RetryPromptQueue<>(CollectionsKt.drop(this.items, 1));
    }
}
