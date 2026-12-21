package com.openminis.app.mibot.providers;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresetUi.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class PresetUiKt$PresetSections$2$1 extends FunctionReferenceImpl implements Function1<ProviderPreset, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function1<ProviderPreset, Unit> $onSelect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PresetUiKt$PresetSections$2$1(Function1<? super ProviderPreset, Unit> function1, Context context) {
        super(1, Intrinsics.Kotlin.class, "pick", "PresetSections$pick(Lkotlin/jvm/functions/Function1;Landroid/content/Context;Lcom/openminis/app/mibot/providers/ProviderPreset;)V", 0);
        this.$onSelect = function1;
        this.$ctx = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProviderPreset providerPreset) {
        invoke2(providerPreset);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ProviderPreset p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PresetUiKt.PresetSections$pick(this.$onSelect, this.$ctx, p0);
    }
}
