package com.mibot.core.userscreen;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/userscreen/CapturedScreen;", "", "jpeg", "", "screen", "Lcom/mibot/core/userscreen/UserScreen;", "sourcePackages", "", "", "<init>", "([BLcom/mibot/core/userscreen/UserScreen;Ljava/util/Set;)V", "getJpeg", "()[B", "getScreen", "()Lcom/mibot/core/userscreen/UserScreen;", "getSourcePackages", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapturedScreen {
    private final byte[] jpeg;
    private final UserScreen screen;
    private final Set<String> sourcePackages;

    public CapturedScreen(byte[] jpeg, UserScreen screen, Set<String> sourcePackages) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(sourcePackages, "sourcePackages");
        this.jpeg = jpeg;
        this.screen = screen;
        this.sourcePackages = sourcePackages;
    }

    public /* synthetic */ CapturedScreen(byte[] bArr, UserScreen userScreen, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, userScreen, (i & 4) != 0 ? SetsKt.setOfNotNull(userScreen.getPackageName()) : set);
    }

    public final byte[] getJpeg() {
        return this.jpeg;
    }

    public final UserScreen getScreen() {
        return this.screen;
    }

    public final Set<String> getSourcePackages() {
        return this.sourcePackages;
    }
}
