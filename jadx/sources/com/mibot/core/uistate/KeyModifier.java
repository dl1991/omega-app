package com.mibot.core.uistate;

import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: KeyCombos.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/uistate/KeyModifier;", "", "bit", "", "key", "Lcom/mibot/core/uistate/CdpKey;", "androidMeta", "<init>", "(Ljava/lang/String;IILcom/mibot/core/uistate/CdpKey;I)V", "getBit", "()I", "getKey", "()Lcom/mibot/core/uistate/CdpKey;", "getAndroidMeta", "Alt", "Control", "Meta", "Shift", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum KeyModifier {
    Alt(1, new CdpKey("Alt", "AltLeft", 18, null, 57), 18),
    Control(2, new CdpKey("Control", "ControlLeft", 17, null, 113), 12288),
    Meta(4, new CdpKey("Meta", "MetaLeft", 91, null, 117), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE),
    Shift(8, new CdpKey("Shift", "ShiftLeft", 16, null, 59), 65);

    private final int androidMeta;
    private final int bit;
    private final CdpKey key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    KeyModifier(int bit, CdpKey key, int androidMeta) {
        this.bit = bit;
        this.key = key;
        this.androidMeta = androidMeta;
    }

    public final int getAndroidMeta() {
        return this.androidMeta;
    }

    public final int getBit() {
        return this.bit;
    }

    public final CdpKey getKey() {
        return this.key;
    }

    public static EnumEntries<KeyModifier> getEntries() {
        return $ENTRIES;
    }
}
