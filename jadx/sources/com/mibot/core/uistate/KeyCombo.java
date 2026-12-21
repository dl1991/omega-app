package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyCombos.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J#\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u000eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/uistate/KeyCombo;", "", "modifiers", "", "Lcom/mibot/core/uistate/KeyModifier;", "key", "Lcom/mibot/core/uistate/CdpKey;", "<init>", "(Ljava/util/List;Lcom/mibot/core/uistate/CdpKey;)V", "getModifiers", "()Ljava/util/List;", "getKey", "()Lcom/mibot/core/uistate/CdpKey;", "bits", "", "getBits", "()I", "androidMeta", "getAndroidMeta", "text", "", "getText", "()Ljava/lang/String;", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeyCombo {
    private final CdpKey key;
    private final List<KeyModifier> modifiers;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyCombo copy$default(KeyCombo keyCombo, List list, CdpKey cdpKey, int i, Object obj) {
        if ((i & 1) != 0) {
            list = keyCombo.modifiers;
        }
        if ((i & 2) != 0) {
            cdpKey = keyCombo.key;
        }
        return keyCombo.copy(list, cdpKey);
    }

    public final List<KeyModifier> component1() {
        return this.modifiers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CdpKey getKey() {
        return this.key;
    }

    public final KeyCombo copy(List<? extends KeyModifier> modifiers, CdpKey key) {
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        Intrinsics.checkNotNullParameter(key, "key");
        return new KeyCombo(modifiers, key);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyCombo)) {
            return false;
        }
        KeyCombo keyCombo = (KeyCombo) other;
        return Intrinsics.areEqual(this.modifiers, keyCombo.modifiers) && Intrinsics.areEqual(this.key, keyCombo.key);
    }

    public int hashCode() {
        return (this.modifiers.hashCode() * 31) + this.key.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KeyCombo(List<? extends KeyModifier> modifiers, CdpKey key) {
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        Intrinsics.checkNotNullParameter(key, "key");
        this.modifiers = modifiers;
        this.key = key;
    }

    public final CdpKey getKey() {
        return this.key;
    }

    public final List<KeyModifier> getModifiers() {
        return this.modifiers;
    }

    public final int getBits() {
        Iterable $this$fold$iv = this.modifiers;
        int accumulator$iv = 0;
        for (Object element$iv : $this$fold$iv) {
            KeyModifier m = (KeyModifier) element$iv;
            int acc = accumulator$iv;
            accumulator$iv = acc | m.getBit();
        }
        return accumulator$iv;
    }

    public final int getAndroidMeta() {
        Iterable $this$fold$iv = this.modifiers;
        int accumulator$iv = 0;
        for (Object element$iv : $this$fold$iv) {
            KeyModifier m = (KeyModifier) element$iv;
            int acc = accumulator$iv;
            accumulator$iv = acc | m.getAndroidMeta();
        }
        return accumulator$iv;
    }

    public final String getText() {
        boolean z;
        Iterable $this$any$iv = this.modifiers;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    KeyModifier it2 = (KeyModifier) element$iv;
                    if (it2 != KeyModifier.Shift) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!this.modifiers.contains(KeyModifier.Shift) || this.key.getText() == null || this.key.getText().length() != 1 || !Character.isLetter(this.key.getText().charAt(0))) {
            return this.key.getText();
        }
        String upperCase = this.key.getText().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public String toString() {
        Iterable $this$map$iv = this.modifiers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KeyModifier it = (KeyModifier) item$iv$iv;
            destination$iv$iv.add(it.name());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends String>) destination$iv$iv, this.key.getKey()), "+", null, null, 0, null, null, 62, null);
    }
}
