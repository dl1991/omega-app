package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$1$1", f = "PluginScreens.kt", i = {0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_FULL, 3, 4, 4, 5, 6, 6}, l = {609, 618, 619, 621, 622, 632, 638, 647}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "lastErr", "p", "p", "p", "p", "pkg", "p", "p", "md"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$0", "L$1"})
final class PluginScreensKt$PluginDetailScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<List<String>> $extraReasons$delegate;
    final /* synthetic */ String $fullName;
    final /* synthetic */ MutableState<String> $loadErr$delegate;
    final /* synthetic */ MutableState<MarketPlugin> $plugin$delegate;
    final /* synthetic */ MutableState<String> $readme$delegate;
    final /* synthetic */ MutableState<String> $readmeState$delegate;
    final /* synthetic */ MutableState<String> $readmeZh$delegate;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginDetailScreen$1$1(String str, Context context, MutableState<MarketPlugin> mutableState, MutableState<String> mutableState2, MutableState<List<String>> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, Continuation<? super PluginScreensKt$PluginDetailScreen$1$1> continuation) {
        super(2, continuation);
        this.$fullName = str;
        this.$ctx = context;
        this.$plugin$delegate = mutableState;
        this.$loadErr$delegate = mutableState2;
        this.$extraReasons$delegate = mutableState3;
        this.$readme$delegate = mutableState4;
        this.$readmeState$delegate = mutableState5;
        this.$readmeZh$delegate = mutableState6;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> pluginScreensKt$PluginDetailScreen$1$1 = new PluginScreensKt$PluginDetailScreen$1$1(this.$fullName, this.$ctx, this.$plugin$delegate, this.$loadErr$delegate, this.$extraReasons$delegate, this.$readme$delegate, this.$readmeState$delegate, this.$readmeZh$delegate, continuation);
        pluginScreensKt$PluginDetailScreen$1$1.L$0 = obj;
        return pluginScreensKt$PluginDetailScreen$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:28:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0120  */
    /* JADX WARN: Code duplicated, block: B:41:0x015a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0172  */
    /* JADX WARN: Code duplicated, block: B:51:0x0196  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x0416 -> B:145:0x041b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0120 -> B:167:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0146 -> B:39:0x0150). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
