package com.openminis.app.ui.settings;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedFoldersScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b!\u0010\u0019JL\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u00020\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/settings/SharedFolderEntry;", "", "id", "", "nameRes", "", "linuxPath", "writable", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZLandroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getNameRes", "()I", "getLinuxPath", "getWritable", "()Z", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getIconColor-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component4", "component5", "component6", "component6-0d7_KjU", "copy", "copy-kKL39v8", "(Ljava/lang/String;ILjava/lang/String;ZLandroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/openminis/app/ui/settings/SharedFolderEntry;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SharedFolderEntry {
    public static final int $stable = 0;
    private final ImageVector icon;
    private final long iconColor;
    private final String id;
    private final String linuxPath;
    private final int nameRes;
    private final boolean writable;

    public /* synthetic */ SharedFolderEntry(String str, int i, String str2, boolean z, ImageVector imageVector, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, z, imageVector, j);
    }

    /* JADX INFO: renamed from: copy-kKL39v8$default, reason: not valid java name */
    public static /* synthetic */ SharedFolderEntry m12381copykKL39v8$default(SharedFolderEntry sharedFolderEntry, String str, int i, String str2, boolean z, ImageVector imageVector, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sharedFolderEntry.id;
        }
        if ((i2 & 2) != 0) {
            i = sharedFolderEntry.nameRes;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = sharedFolderEntry.linuxPath;
        }
        String str3 = str2;
        if ((i2 & 8) != 0) {
            z = sharedFolderEntry.writable;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            imageVector = sharedFolderEntry.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i2 & 32) != 0) {
            j = sharedFolderEntry.iconColor;
        }
        return sharedFolderEntry.m12383copykKL39v8(str, i3, str3, z2, imageVector2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNameRes() {
        return this.nameRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinuxPath() {
        return this.linuxPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWritable() {
        return this.writable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: copy-kKL39v8, reason: not valid java name */
    public final SharedFolderEntry m12383copykKL39v8(String id, int nameRes, String linuxPath, boolean writable, ImageVector icon, long iconColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new SharedFolderEntry(id, nameRes, linuxPath, writable, icon, iconColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedFolderEntry)) {
            return false;
        }
        SharedFolderEntry sharedFolderEntry = (SharedFolderEntry) other;
        return Intrinsics.areEqual(this.id, sharedFolderEntry.id) && this.nameRes == sharedFolderEntry.nameRes && Intrinsics.areEqual(this.linuxPath, sharedFolderEntry.linuxPath) && this.writable == sharedFolderEntry.writable && Intrinsics.areEqual(this.icon, sharedFolderEntry.icon) && Color.m5204equalsimpl0(this.iconColor, sharedFolderEntry.iconColor);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + Integer.hashCode(this.nameRes)) * 31) + this.linuxPath.hashCode()) * 31) + Boolean.hashCode(this.writable)) * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.iconColor);
    }

    public String toString() {
        return "SharedFolderEntry(id=" + this.id + ", nameRes=" + this.nameRes + ", linuxPath=" + this.linuxPath + ", writable=" + this.writable + ", icon=" + this.icon + ", iconColor=" + Color.m5211toStringimpl(this.iconColor) + ")";
    }

    private SharedFolderEntry(String id, int nameRes, String linuxPath, boolean writable, ImageVector icon, long iconColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.id = id;
        this.nameRes = nameRes;
        this.linuxPath = linuxPath;
        this.writable = writable;
        this.icon = icon;
        this.iconColor = iconColor;
    }

    public final String getId() {
        return this.id;
    }

    public final int getNameRes() {
        return this.nameRes;
    }

    public final String getLinuxPath() {
        return this.linuxPath;
    }

    public final boolean getWritable() {
        return this.writable;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m12384getIconColor0d7_KjU() {
        return this.iconColor;
    }
}
