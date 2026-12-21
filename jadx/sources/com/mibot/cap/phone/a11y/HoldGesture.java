package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/a11y/HoldGesture;", "", "slopPx", "", "<init>", "(F)V", "value", "Lcom/mibot/cap/phone/a11y/HoldGesture$Kind;", "kind", "getKind", "()Lcom/mibot/cap/phone/a11y/HoldGesture$Kind;", "down", "move", "dist", "timeout", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HoldGesture {
    public static final int $stable = 8;
    private Kind kind = Kind.Tap;
    private final float slopPx;

    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/a11y/HoldGesture$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "Tap", "Drag", "Hold", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        Tap,
        Drag,
        Hold;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public HoldGesture(float slopPx) {
        this.slopPx = slopPx;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final Kind down() {
        this.kind = Kind.Tap;
        return this.kind;
    }

    public final Kind move(float dist) {
        if (this.kind == Kind.Tap && dist > this.slopPx) {
            this.kind = Kind.Drag;
        }
        return this.kind;
    }

    public final Kind timeout() {
        if (this.kind == Kind.Tap) {
            this.kind = Kind.Hold;
        }
        return this.kind;
    }
}
