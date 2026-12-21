package com.openminis.app.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSearch.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006²\u0006\n\u0010\u0007\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"rememberDebouncedQuery", "", "raw", "delayMs", "", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)Ljava/lang/String;", "app_githubDebug", "debounced"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSearchKt {
    public static final String rememberDebouncedQuery(String raw, long delayMs, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        $composer.startReplaceGroup(-1632188971);
        ComposerKt.sourceInformation($composer, "C(rememberDebouncedQuery)P(1)182@7382L39,183@7453L90,183@7426L117:ModelSearch.kt#dpus3e");
        long delayMs2 = (i & 2) != 0 ? 120L : delayMs;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1632188971, $changed, -1, "com.openminis.app.ui.components.rememberDebouncedQuery (ModelSearch.kt:180)");
        }
        String normalized = ModelSearch.INSTANCE.normalize(raw);
        $composer.startReplaceGroup(-1593459883);
        ComposerKt.sourceInformation($composer, "CC(remember):ModelSearch.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(normalized, null, 2, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        MutableState debounced$delegate = (MutableState) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1593457560);
        ComposerKt.sourceInformation($composer, "CC(remember):ModelSearch.kt#9igjgp");
        boolean invalid$iv = $composer.changed(normalized) | (((($changed & 112) ^ 48) > 32 && $composer.changed(delayMs2)) || ($changed & 48) == 32);
        Object value$iv2 = $composer.rememberedValue();
        if (invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new ModelSearchKt$rememberDebouncedQuery$1$1(normalized, delayMs2, debounced$delegate, null);
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(normalized, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer, 0);
        String strRememberDebouncedQuery$lambda$1 = normalized.length() == 0 ? "" : rememberDebouncedQuery$lambda$1(debounced$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strRememberDebouncedQuery$lambda$1;
    }

    private static final String rememberDebouncedQuery$lambda$1(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }
}
