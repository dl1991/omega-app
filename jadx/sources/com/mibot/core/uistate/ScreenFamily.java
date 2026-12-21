package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006 "}, d2 = {"Lcom/mibot/core/uistate/ScreenFamily;", "", "id", "", "snapshotPrefix", "placeKey", "keys", "", "", "keysHint", "routable", "", "sandboxCallable", "ownPrompts", "emptyHint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;ZZLjava/util/Set;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSnapshotPrefix", "getPlaceKey", "getKeys", "()Ljava/util/Set;", "getKeysHint", "getRoutable", "()Z", "getSandboxCallable", "getOwnPrompts", "getEmptyHint", "tool", "base", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenFamily {
    public static final String APP_PLACE = "currentApp";
    public static final String SITE_PLACE = "currentSite";
    private final String emptyHint;
    private final String id;
    private final Set<Integer> keys;
    private final String keysHint;
    private final Set<String> ownPrompts;
    private final String placeKey;
    private final boolean routable;
    private final boolean sandboxCallable;
    private final String snapshotPrefix;

    public ScreenFamily(String id, String snapshotPrefix, String placeKey, Set<Integer> set, String keysHint, boolean routable, boolean sandboxCallable, Set<String> ownPrompts, String emptyHint) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(snapshotPrefix, "snapshotPrefix");
        Intrinsics.checkNotNullParameter(placeKey, "placeKey");
        Intrinsics.checkNotNullParameter(ownPrompts, "ownPrompts");
        Intrinsics.checkNotNullParameter(emptyHint, "emptyHint");
        this.id = id;
        this.snapshotPrefix = snapshotPrefix;
        this.placeKey = placeKey;
        this.keys = set;
        this.keysHint = keysHint;
        this.routable = routable;
        this.sandboxCallable = sandboxCallable;
        this.ownPrompts = ownPrompts;
        this.emptyHint = emptyHint;
    }

    public /* synthetic */ ScreenFamily(String str, String str2, String str3, Set set, String str4, boolean z, boolean z2, Set set2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? APP_PLACE : str3, (i & 8) != 0 ? null : set, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? SetsKt.emptySet() : set2, (i & 256) != 0 ? "empty_screen" : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSnapshotPrefix() {
        return this.snapshotPrefix;
    }

    public final String getPlaceKey() {
        return this.placeKey;
    }

    public final Set<Integer> getKeys() {
        return this.keys;
    }

    public final String getKeysHint() {
        return this.keysHint;
    }

    public final boolean getRoutable() {
        return this.routable;
    }

    public final boolean getSandboxCallable() {
        return this.sandboxCallable;
    }

    public final Set<String> getOwnPrompts() {
        return this.ownPrompts;
    }

    public final String getEmptyHint() {
        return this.emptyHint;
    }

    public final String tool(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return this.id + "_" + base;
    }
}
