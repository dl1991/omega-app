package com.openminis.app.speech;

import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.sandbox.offload.Recognizers;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecognizerFallback.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u0004\u0018\u00010\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/RecognizerFallback;", "", "<init>", "()V", "shouldSwitch", "", "code", "", "plan", "", "Lcom/openminis/app/speech/RecognizerFallback$Kind;", "preferOnDevice", "sdkInt", "onDeviceAvailable", "(ZILjava/lang/Boolean;)Ljava/util/List;", HelperHandoff.KEY_NEXT, "index", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecognizerFallback {
    public static final int $stable = 0;
    public static final RecognizerFallback INSTANCE = new RecognizerFallback();

    /* JADX INFO: compiled from: RecognizerFallback.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/speech/RecognizerFallback$Kind;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "REGULAR", "ON_DEVICE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        REGULAR(Recognizers.REGULAR),
        ON_DEVICE(Recognizers.ON_DEVICE);

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Kind(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private RecognizerFallback() {
    }

    public final boolean shouldSwitch(int code) {
        return code == 5 || code == 11 || RecognizerErrorCodes.INSTANCE.isLanguageError(code);
    }

    public final List<Kind> plan(boolean preferOnDevice, int sdkInt, Boolean onDeviceAvailable) {
        boolean onDeviceUsable = sdkInt >= 31 && Intrinsics.areEqual((Object) onDeviceAvailable, (Object) true);
        if (preferOnDevice && onDeviceUsable) {
            return CollectionsKt.listOf((Object[]) new Kind[]{Kind.ON_DEVICE, Kind.REGULAR});
        }
        return onDeviceUsable ? CollectionsKt.listOf((Object[]) new Kind[]{Kind.REGULAR, Kind.ON_DEVICE}) : CollectionsKt.listOf(Kind.REGULAR);
    }

    public final Kind next(List<? extends Kind> plan, int index, int code) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        if (shouldSwitch(code)) {
            return (Kind) CollectionsKt.getOrNull(plan, index + 1);
        }
        return null;
    }
}
