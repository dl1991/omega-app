package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PressKeys.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0002\u0010\u0011R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/uistate/PressKeys;", "", "<init>", "()V", "BY_NAME", "", "", "", "getBY_NAME", "()Ljava/util/Map;", "CODES", "", "isAllowed", "", "keyCode", "resolve", "key", "(Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PressKeys {
    public static final PressKeys INSTANCE = new PressKeys();
    private static final Map<String, Integer> BY_NAME = MapsKt.linkedMapOf(TuplesKt.to("KEYCODE_DPAD_UP", 19), TuplesKt.to("KEYCODE_DPAD_DOWN", 20), TuplesKt.to("KEYCODE_DPAD_LEFT", 21), TuplesKt.to("KEYCODE_DPAD_RIGHT", 22), TuplesKt.to("KEYCODE_DPAD_CENTER", 23), TuplesKt.to("KEYCODE_ENTER", 66), TuplesKt.to("KEYCODE_NUMPAD_ENTER", 160), TuplesKt.to("KEYCODE_DEL", 67), TuplesKt.to("KEYCODE_FORWARD_DEL", 112), TuplesKt.to("KEYCODE_TAB", 61), TuplesKt.to("KEYCODE_SPACE", 62), TuplesKt.to("KEYCODE_ESCAPE", 111), TuplesKt.to("KEYCODE_PAGE_UP", 92), TuplesKt.to("KEYCODE_PAGE_DOWN", 93), TuplesKt.to("KEYCODE_MOVE_HOME", 122), TuplesKt.to("KEYCODE_MOVE_END", 123), TuplesKt.to("KEYCODE_BACK", 4), TuplesKt.to("KEYCODE_MENU", 82));
    private static final Set<Integer> CODES = CollectionsKt.toSet(BY_NAME.values());

    private PressKeys() {
    }

    public final Map<String, Integer> getBY_NAME() {
        return BY_NAME;
    }

    public final boolean isAllowed(int keyCode) {
        return CODES.contains(Integer.valueOf(keyCode));
    }

    public final Integer resolve(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String k = StringsKt.trim((CharSequence) key).toString();
        Integer intOrNull = StringsKt.toIntOrNull(k);
        if (intOrNull == null && (intOrNull = BY_NAME.get(k)) == null) {
            return null;
        }
        int code = intOrNull.intValue();
        Integer numValueOf = Integer.valueOf(code);
        int p0 = numValueOf.intValue();
        if (isAllowed(p0)) {
            return numValueOf;
        }
        return null;
    }
}
