package com.omegabot.ui;

import androidx.autofill.HintConstants;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.ui.navigation.Routes;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIcons.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/omegabot/ui/OmegaTileStyle;", "", "<init>", "()V", "green", "Landroidx/compose/ui/graphics/Color;", "getGreen-0d7_KjU", "()J", "J", "amber", "getAmber-0d7_KjU", "teal", "getTeal-0d7_KjU", "blue", "getBlue-0d7_KjU", "orange", "getOrange-0d7_KjU", "slate", "getSlate-0d7_KjU", "violet", "getViolet-0d7_KjU", "pink", "getPink-0d7_KjU", "plain", "", "", "getPlain", "()Ljava/util/Set;", "nav", "getNav", "map", "", "colorFor", HintConstants.AUTOFILL_HINT_NAME, "colorFor-vNxB06k", "(Ljava/lang/String;)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaTileStyle {
    public static final OmegaTileStyle INSTANCE = new OmegaTileStyle();
    private static final long green = ColorKt.Color(4281648985L);
    private static final long amber = ColorKt.Color(4294942474L);
    private static final long teal = ColorKt.Color(4281381063L);
    private static final long blue = ColorKt.Color(4278879487L);
    private static final long orange = ColorKt.Color(4294929205L);
    private static final long slate = ColorKt.Color(4286351254L);
    private static final long violet = ColorKt.Color(4287331583L);
    private static final long pink = ColorKt.Color(4294922123L);
    private static final Set<String> plain = SetsKt.setOf((Object[]) new String[]{"chev_down", "chev_right", "chev_left", "x", "check", "more", "arrow_up", "plus", "stop", "pause", "mic"});
    private static final Set<String> nav = SetsKt.setOf((Object[]) new String[]{"chat", "tasks", "devices", "me"});
    private static final Map<String, Color> map = MapsKt.mapOf(TuplesKt.to("chat", Color.m5193boximpl(blue)), TuplesKt.to("tasks", Color.m5193boximpl(green)), TuplesKt.to("devices", Color.m5193boximpl(teal)), TuplesKt.to("me", Color.m5193boximpl(orange)), TuplesKt.to("menu", Color.m5193boximpl(slate)), TuplesKt.to("new_chat", Color.m5193boximpl(blue)), TuplesKt.to("search", Color.m5193boximpl(slate)), TuplesKt.to(Routes.SETTINGS, Color.m5193boximpl(slate)), TuplesKt.to("palette", Color.m5193boximpl(orange)), TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, Color.m5193boximpl(violet)), TuplesKt.to("box", Color.m5193boximpl(amber)), TuplesKt.to("server", Color.m5193boximpl(teal)), TuplesKt.to("pulse", Color.m5193boximpl(pink)), TuplesKt.to("sparkles", Color.m5193boximpl(amber)), TuplesKt.to("brain", Color.m5193boximpl(pink)), TuplesKt.to("puzzle", Color.m5193boximpl(green)), TuplesKt.to("plug", Color.m5193boximpl(teal)), TuplesKt.to("file", Color.m5193boximpl(slate)), TuplesKt.to("trash", Color.m5193boximpl(ColorKt.Color(4294919482L))), TuplesKt.to(Verifier.IMAGE, Color.m5193boximpl(blue)), TuplesKt.to("globe", Color.m5193boximpl(blue)), TuplesKt.to("zap", Color.m5193boximpl(amber)), TuplesKt.to("bell", Color.m5193boximpl(pink)), TuplesKt.to("shield", Color.m5193boximpl(green)), TuplesKt.to("clock", Color.m5193boximpl(blue)), TuplesKt.to("eye", Color.m5193boximpl(teal)), TuplesKt.to("pen", Color.m5193boximpl(orange)), TuplesKt.to("download", Color.m5193boximpl(blue)), TuplesKt.to("cpu", Color.m5193boximpl(violet)), TuplesKt.to("folder", Color.m5193boximpl(amber)), TuplesKt.to("history", Color.m5193boximpl(slate)), TuplesKt.to("pin", Color.m5193boximpl(orange)), TuplesKt.to("key", Color.m5193boximpl(amber)), TuplesKt.to("terminal", Color.m5193boximpl(slate)), TuplesKt.to("code", Color.m5193boximpl(slate)), TuplesKt.to(BuildConfig.FLAVOR, Color.m5193boximpl(slate)), TuplesKt.to("database", Color.m5193boximpl(teal)), TuplesKt.to("calendar", Color.m5193boximpl(orange)), TuplesKt.to(ModuleCapability.MAIL, Color.m5193boximpl(blue)), TuplesKt.to("languages", Color.m5193boximpl(violet)), TuplesKt.to("wand", Color.m5193boximpl(violet)), TuplesKt.to("layers", Color.m5193boximpl(teal)), TuplesKt.to("smartphone", Color.m5193boximpl(teal)), TuplesKt.to("refresh", Color.m5193boximpl(green)), TuplesKt.to("info", Color.m5193boximpl(blue)), TuplesKt.to(PageDialog.ALERT, Color.m5193boximpl(amber)), TuplesKt.to("star", Color.m5193boximpl(amber)), TuplesKt.to("bookmark", Color.m5193boximpl(orange)), TuplesKt.to("paperclip", Color.m5193boximpl(slate)));
    public static final int $stable = 8;

    private OmegaTileStyle() {
    }

    /* JADX INFO: renamed from: getAmber-0d7_KjU, reason: not valid java name */
    public final long m9401getAmber0d7_KjU() {
        return amber;
    }

    /* JADX INFO: renamed from: getGreen-0d7_KjU, reason: not valid java name */
    public final long m9403getGreen0d7_KjU() {
        return green;
    }

    /* JADX INFO: renamed from: getTeal-0d7_KjU, reason: not valid java name */
    public final long m9407getTeal0d7_KjU() {
        return teal;
    }

    /* JADX INFO: renamed from: getBlue-0d7_KjU, reason: not valid java name */
    public final long m9402getBlue0d7_KjU() {
        return blue;
    }

    /* JADX INFO: renamed from: getOrange-0d7_KjU, reason: not valid java name */
    public final long m9404getOrange0d7_KjU() {
        return orange;
    }

    /* JADX INFO: renamed from: getSlate-0d7_KjU, reason: not valid java name */
    public final long m9406getSlate0d7_KjU() {
        return slate;
    }

    /* JADX INFO: renamed from: getPink-0d7_KjU, reason: not valid java name */
    public final long m9405getPink0d7_KjU() {
        return pink;
    }

    /* JADX INFO: renamed from: getViolet-0d7_KjU, reason: not valid java name */
    public final long m9408getViolet0d7_KjU() {
        return violet;
    }

    public final Set<String> getPlain() {
        return plain;
    }

    public final Set<String> getNav() {
        return nav;
    }

    /* JADX INFO: renamed from: colorFor-vNxB06k, reason: not valid java name */
    public final long m9400colorForvNxB06k(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Color color = map.get(name);
        return color != null ? color.m5213unboximpl() : slate;
    }
}
