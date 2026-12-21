package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.mibot.design.MibotControlsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PluginScreensKt$PluginDetailScreen$2$6$3$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ String $fullName;
    final /* synthetic */ InstalledPlugin $inst;
    final /* synthetic */ String $k;

    PluginScreensKt$PluginDetailScreen$2$6$3$1(InstalledPlugin installedPlugin, String str, Context context, String str2) {
        this.$inst = installedPlugin;
        this.$k = str;
        this.$ctx = context;
        this.$fullName = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C825@46384L145,825@46321L209:PluginScreens.kt#hwx2u1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(819672948, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:825)");
        }
        boolean zAreEqual = Intrinsics.areEqual((Object) this.$inst.getPerms().get(this.$k), (Object) true);
        $composer.startReplaceGroup(-2137977660);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$ctx) | $composer.changed(this.$fullName) | $composer.changed(this.$k);
        final Context context = this.$ctx;
        final String str = this.$fullName;
        final String str2 = this.$k;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PluginScreensKt$PluginDetailScreen$2$6$3$1.invoke$lambda$2$lambda$1(context, str, str2, ((Boolean) obj).booleanValue());
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MibotControlsKt.MibotSwitch(zAreEqual, (Function1) it$iv, false, $composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Context $ctx, String $fullName, final String $k, final boolean on) {
        PluginStore.INSTANCE.update($ctx, $fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$6$3$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PluginScreensKt$PluginDetailScreen$2$6$3$1.invoke$lambda$2$lambda$1$lambda$0($k, on, (InstalledPlugin) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin invoke$lambda$2$lambda$1$lambda$0(String $k, boolean $on, InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : null, (7039 & 256) != 0 ? it.perms : MapsKt.plus(it.getPerms(), TuplesKt.to($k, Boolean.valueOf($on))), (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : null, (7039 & 2048) != 0 ? it.host : null, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }
}
