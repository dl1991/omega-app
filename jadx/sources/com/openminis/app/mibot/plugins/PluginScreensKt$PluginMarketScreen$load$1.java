package com.openminis.app.mibot.plugins;

import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt", f = "PluginScreens.kt", i = {0, 0, 0, 0, 0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI}, l = {173, 179}, m = "PluginMarketScreen$load", n = {"loading$delegate", "error$delegate", "items", "ctx", "total$delegate", "page$delegate", "next", "loading$delegate", "error$delegate"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1"})
final class PluginScreensKt$PluginMarketScreen$load$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    PluginScreensKt$PluginMarketScreen$load$1(Continuation<? super PluginScreensKt$PluginMarketScreen$load$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PluginScreensKt.PluginMarketScreen$load(null, null, null, null, null, null, null, null, 0, (Continuation) this);
    }
}
