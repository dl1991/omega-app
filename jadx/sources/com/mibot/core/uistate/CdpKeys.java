package com.mibot.core.uistate;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: KeyCombos.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/uistate/CdpKeys;", "", "<init>", "()V", "NAMED", "", "", "Lcom/mibot/core/uistate/CdpKey;", "ALIASES", "MODIFIERS", "Lcom/mibot/core/uistate/KeyModifier;", "BY_LOWER", "ANDROID_NUMPAD_ENTER", "", "named", HintConstants.AUTOFILL_HINT_NAME, "forAndroid", "keyCode", "parseCombo", "Lcom/mibot/core/uistate/KeyCombo;", "spec", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpKeys {
    private static final int ANDROID_NUMPAD_ENTER = 160;
    private static final Map<String, CdpKey> BY_LOWER;
    public static final CdpKeys INSTANCE = new CdpKeys();
    private static final Map<String, CdpKey> NAMED = MapsKt.linkedMapOf(TuplesKt.to("Enter", new CdpKey("Enter", "Enter", 13, StringUtils.CR, 66)), TuplesKt.to("Tab", new CdpKey("Tab", "Tab", 9, null, 61)), TuplesKt.to("Backspace", new CdpKey("Backspace", "Backspace", 8, null, 67)), TuplesKt.to("Delete", new CdpKey("Delete", "Delete", 46, null, 112)), TuplesKt.to("Escape", new CdpKey("Escape", "Escape", 27, null, 111)), TuplesKt.to("Space", new CdpKey(StringUtils.SPACE, "Space", 32, StringUtils.SPACE, 62)), TuplesKt.to("ArrowUp", new CdpKey("ArrowUp", "ArrowUp", 38, null, 19)), TuplesKt.to("ArrowDown", new CdpKey("ArrowDown", "ArrowDown", 40, null, 20)), TuplesKt.to("ArrowLeft", new CdpKey("ArrowLeft", "ArrowLeft", 37, null, 21)), TuplesKt.to("ArrowRight", new CdpKey("ArrowRight", "ArrowRight", 39, null, 22)), TuplesKt.to("Home", new CdpKey("Home", "Home", 36, null, 122)), TuplesKt.to("End", new CdpKey("End", "End", 35, null, 123)), TuplesKt.to("PageUp", new CdpKey("PageUp", "PageUp", 33, null, 92)), TuplesKt.to("PageDown", new CdpKey("PageDown", "PageDown", 34, null, 93)));
    private static final Map<String, String> ALIASES = MapsKt.mapOf(TuplesKt.to("return", "Enter"), TuplesKt.to("esc", "Escape"), TuplesKt.to("del", "Delete"), TuplesKt.to("up", "ArrowUp"), TuplesKt.to("down", "ArrowDown"), TuplesKt.to("left", "ArrowLeft"), TuplesKt.to("right", "ArrowRight"), TuplesKt.to(StringUtils.SPACE, "Space"));
    private static final Map<String, KeyModifier> MODIFIERS = MapsKt.mapOf(TuplesKt.to("control", KeyModifier.Control), TuplesKt.to("ctrl", KeyModifier.Control), TuplesKt.to("shift", KeyModifier.Shift), TuplesKt.to("alt", KeyModifier.Alt), TuplesKt.to("option", KeyModifier.Alt), TuplesKt.to("meta", KeyModifier.Meta), TuplesKt.to("cmd", KeyModifier.Meta), TuplesKt.to(DshToolRegistry.COMMAND_TOOL, KeyModifier.Meta));

    private CdpKeys() {
    }

    static {
        Map<String, CdpKey> map = NAMED;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterable $this$associateByTo$iv$iv$iv = map.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it = (Map.Entry) element$iv$iv$iv;
            String lowerCase = ((String) it.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(lowerCase, it$iv$iv.getValue());
        }
        BY_LOWER = destination$iv$iv;
    }

    public final CdpKey named(String name) {
        String n;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, StringUtils.SPACE)) {
            n = name;
        } else {
            n = StringsKt.trim((CharSequence) name).toString();
            if (!(n.length() > 0)) {
                n = null;
            }
            if (n == null) {
                return null;
            }
        }
        if (n.length() == 1) {
            char c = n.charAt(0);
            if (!('a' <= c && c < '{')) {
                if (!('A' <= c && c < '[')) {
                    if ('0' <= c && c < ':') {
                        return new CdpKey(n, "Digit" + n, c, n, (c - '0') + 7);
                    }
                }
            }
            char up = Character.toUpperCase(c);
            String strValueOf = String.valueOf(c);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = "Key" + up;
            String strValueOf2 = String.valueOf(c);
            Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
            String lowerCase2 = strValueOf2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return new CdpKey(lowerCase, str, up, lowerCase2, (up - 'A') + 29);
        }
        Map<String, CdpKey> map = BY_LOWER;
        Map<String, String> map2 = ALIASES;
        String lowerCase3 = n.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String str2 = map2.get(lowerCase3);
        if (str2 == null) {
            str2 = n;
        }
        String lowerCase4 = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        return map.get(lowerCase4);
    }

    public final CdpKey forAndroid(int keyCode) {
        Object element$iv;
        if (keyCode == 160) {
            return CdpKey.copy$default((CdpKey) MapsKt.getValue(NAMED, "Enter"), null, "NumpadEnter", 0, null, 160, 13, null);
        }
        Iterable $this$firstOrNull$iv = NAMED.values();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            CdpKey it2 = (CdpKey) element$iv;
            if (it2.getAndroidKeyCode() == keyCode) {
                return (CdpKey) element$iv;
            }
        }
        element$iv = null;
        return (CdpKey) element$iv;
    }

    public final KeyCombo parseCombo(String spec) {
        CdpKey key;
        Intrinsics.checkNotNullParameter(spec, "spec");
        boolean z = false;
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) spec).toString(), new char[]{'+'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) p0).toString());
        }
        List parts = (List) destination$iv$iv;
        if (!parts.isEmpty()) {
            List $this$any$iv = parts;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    String it = (String) element$iv;
                    if (it.length() == 0) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                Iterable $this$map$iv2 = CollectionsKt.dropLast(parts, 1);
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    String it2 = (String) item$iv$iv2;
                    Map<String, KeyModifier> map = MODIFIERS;
                    String lowerCase = it2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    KeyModifier keyModifier = map.get(lowerCase);
                    if (keyModifier == null) {
                        return null;
                    }
                    destination$iv$iv2.add(keyModifier);
                }
                List mods = (List) destination$iv$iv2;
                if (CollectionsKt.toSet(mods).size() == mods.size() && (key = named((String) CollectionsKt.last(parts))) != null) {
                    return new KeyCombo(mods, key);
                }
                return null;
            }
        }
        return null;
    }
}
