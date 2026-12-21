package com.openminis.app.ui.sandbox;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MirrorCategory $category;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $useCustomEnabled;
    final /* synthetic */ MirrorSpeedTestViewModel $vm;

    MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$1(MirrorSpeedTestViewModel mirrorSpeedTestViewModel, MirrorCategory mirrorCategory, Context context, boolean z) {
        this.$vm = mirrorSpeedTestViewModel;
        this.$category = mirrorCategory;
        this.$context = context;
        this.$useCustomEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C661@25811L110,659@25681L315:MirrorSettingsScreen.kt#ov3rmr");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1160527010, $changed, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:659)");
            }
            boolean zAreEqual = Intrinsics.areEqual((Object) this.$vm.getUseCustomMirror().get(this.$category), (Object) true);
            $composer.startReplaceGroup(1761177456);
            ComposerKt.sourceInformation($composer, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$context) | $composer.changed(this.$category);
            final MirrorSpeedTestViewModel mirrorSpeedTestViewModel = this.$vm;
            final Context context = this.$context;
            final MirrorCategory mirrorCategory = this.$category;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$1.invoke$lambda$1$lambda$0(mirrorSpeedTestViewModel, context, mirrorCategory, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsSwitch(zAreEqual, (Function1) it$iv, null, this.$useCustomEnabled, null, $composer, 0, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MirrorSpeedTestViewModel $vm, Context $context, MirrorCategory $category, boolean checked) {
        $vm.setUseCustom($context, $category, checked);
        return Unit.INSTANCE;
    }
}
