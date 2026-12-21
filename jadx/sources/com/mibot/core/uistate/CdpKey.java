package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyCombos.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/uistate/CdpKey;", "", "key", "", "code", "keyCode", "", "text", "androidKeyCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getCode", "getKeyCode", "()I", "getText", "getAndroidKeyCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CdpKey {
    private final int androidKeyCode;
    private final String code;
    private final String key;
    private final int keyCode;
    private final String text;

    public static /* synthetic */ CdpKey copy$default(CdpKey cdpKey, String str, String str2, int i, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cdpKey.key;
        }
        if ((i3 & 2) != 0) {
            str2 = cdpKey.code;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            i = cdpKey.keyCode;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str3 = cdpKey.text;
        }
        String str5 = str3;
        if ((i3 & 16) != 0) {
            i2 = cdpKey.androidKeyCode;
        }
        return cdpKey.copy(str, str4, i4, str5, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getKeyCode() {
        return this.keyCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAndroidKeyCode() {
        return this.androidKeyCode;
    }

    public final CdpKey copy(String key, String code, int keyCode, String text, int androidKeyCode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        return new CdpKey(key, code, keyCode, text, androidKeyCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdpKey)) {
            return false;
        }
        CdpKey cdpKey = (CdpKey) other;
        return Intrinsics.areEqual(this.key, cdpKey.key) && Intrinsics.areEqual(this.code, cdpKey.code) && this.keyCode == cdpKey.keyCode && Intrinsics.areEqual(this.text, cdpKey.text) && this.androidKeyCode == cdpKey.androidKeyCode;
    }

    public int hashCode() {
        return (((((((this.key.hashCode() * 31) + this.code.hashCode()) * 31) + Integer.hashCode(this.keyCode)) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + Integer.hashCode(this.androidKeyCode);
    }

    public String toString() {
        return "CdpKey(key=" + this.key + ", code=" + this.code + ", keyCode=" + this.keyCode + ", text=" + this.text + ", androidKeyCode=" + this.androidKeyCode + ")";
    }

    public CdpKey(String key, String code, int keyCode, String text, int androidKeyCode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        this.key = key;
        this.code = code;
        this.keyCode = keyCode;
        this.text = text;
        this.androidKeyCode = androidKeyCode;
    }

    public final int getAndroidKeyCode() {
        return this.androidKeyCode;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getKeyCode() {
        return this.keyCode;
    }

    public final String getText() {
        return this.text;
    }
}
