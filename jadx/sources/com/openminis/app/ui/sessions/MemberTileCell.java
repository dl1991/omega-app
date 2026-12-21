package com.openminis.app.ui.sessions;

import kotlin.Metadata;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/sessions/MemberTileCell;", "", "x", "", "y", "side", "<init>", "(FFF)V", "getX", "()F", "getY", "getSide", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemberTileCell {
    public static final int $stable = 0;
    private final float side;
    private final float x;
    private final float y;

    public static /* synthetic */ MemberTileCell copy$default(MemberTileCell memberTileCell, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = memberTileCell.x;
        }
        if ((i & 2) != 0) {
            f2 = memberTileCell.y;
        }
        if ((i & 4) != 0) {
            f3 = memberTileCell.side;
        }
        return memberTileCell.copy(f, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSide() {
        return this.side;
    }

    public final MemberTileCell copy(float x, float y, float side) {
        return new MemberTileCell(x, y, side);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberTileCell)) {
            return false;
        }
        MemberTileCell memberTileCell = (MemberTileCell) other;
        return Float.compare(this.x, memberTileCell.x) == 0 && Float.compare(this.y, memberTileCell.y) == 0 && Float.compare(this.side, memberTileCell.side) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.side);
    }

    public String toString() {
        return "MemberTileCell(x=" + this.x + ", y=" + this.y + ", side=" + this.side + ")";
    }

    public MemberTileCell(float x, float y, float side) {
        this.x = x;
        this.y = y;
        this.side = side;
    }

    public final float getSide() {
        return this.side;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }
}
