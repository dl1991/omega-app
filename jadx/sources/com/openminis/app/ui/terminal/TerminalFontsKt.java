package com.openminis.app.ui.terminal;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.core.content.res.ResourcesCompat;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalFonts.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\u0017\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\r\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"JetBrainsMonoFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "getJetBrainsMonoFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "cachedRegular", "Landroid/graphics/Typeface;", "cachedBold", "jetBrainsMonoTypeface", "context", "Landroid/content/Context;", "bold", "", "rememberJetBrainsMonoTypeface", "(ZLandroidx/compose/runtime/Composer;II)Landroid/graphics/Typeface;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalFontsKt {
    private static final FontFamily JetBrainsMonoFontFamily = FontFamilyKt.FontFamily(FontKt.m7474FontYpTlLL0$default(R.font.jetbrains_mono_regular, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7474FontYpTlLL0$default(R.font.jetbrains_mono_bold, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));
    private static Typeface cachedBold;
    private static Typeface cachedRegular;

    public static final FontFamily getJetBrainsMonoFontFamily() {
        return JetBrainsMonoFontFamily;
    }

    public static /* synthetic */ Typeface jetBrainsMonoTypeface$default(Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return jetBrainsMonoTypeface(context, z);
    }

    public static final Typeface jetBrainsMonoTypeface(Context context, boolean bold) {
        Intrinsics.checkNotNullParameter(context, "context");
        Typeface cached = bold ? cachedBold : cachedRegular;
        if (cached != null) {
            return cached;
        }
        int resId = bold ? R.font.jetbrains_mono_bold : R.font.jetbrains_mono_regular;
        Typeface tf = ResourcesCompat.getFont(context, resId);
        if (tf == null) {
            tf = Typeface.MONOSPACE;
        }
        if (bold) {
            cachedBold = tf;
        } else {
            cachedRegular = tf;
        }
        Intrinsics.checkNotNull(tf);
        return tf;
    }

    public static final Typeface rememberJetBrainsMonoTypeface(boolean bold, Composer $composer, int $changed, int i) {
        $composer.startReplaceGroup(-662600372);
        ComposerKt.sourceInformation($composer, "C(rememberJetBrainsMonoTypeface)49@2070L7,50@2089L55:TerminalFonts.kt#7zctgg");
        boolean z = true;
        if ((i & 1) != 0) {
            bold = false;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-662600372, $changed, -1, "com.openminis.app.ui.terminal.rememberJetBrainsMonoTypeface (TerminalFonts.kt:48)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(-998522580);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalFonts.kt#9igjgp");
        if (((($changed & 14) ^ 6) <= 4 || !$composer.changed(bold)) && ($changed & 6) != 4) {
            z = false;
        }
        boolean invalid$iv = z;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = jetBrainsMonoTypeface(context, bold);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Typeface typeface = (Typeface) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return typeface;
    }
}
