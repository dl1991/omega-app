package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTaskFiles.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0004H&J;\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\u0004\u0012\u0002H\u00110\u0015H&¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/remote/RemoteUploads;", "", "scope", "owner", "", "create", HintConstants.AUTOFILL_HINT_NAME, "size", "", "append", "id", "offset", "bytes", "", "discard", "", "consume", ExifInterface.GPS_DIRECTION_TRUE, "ids", "", "use", "Lkotlin/Function1;", "Lcom/mibot/core/remote/Upload;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteUploads {
    long append(String id, long offset, byte[] bytes);

    <T> T consume(List<String> ids, Function1<? super List<Upload>, ? extends T> use);

    String create(String name, long size);

    void discard(String id);

    RemoteUploads scope(String owner);

    /* JADX INFO: compiled from: RemoteTaskFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RemoteUploads scope(RemoteUploads $this, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return $this;
        }
    }
}
