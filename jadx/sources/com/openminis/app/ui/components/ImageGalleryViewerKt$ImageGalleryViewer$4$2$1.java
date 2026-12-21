package com.openminis.app.ui.components;

import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ImageGalleryViewerKt$ImageGalleryViewer$4$2$1 implements Function4<PagerScope, Integer, Composer, Integer, Unit> {
    final /* synthetic */ List<ImageGalleryItem> $items;
    final /* synthetic */ MutableState<Boolean> $showChrome$delegate;

    ImageGalleryViewerKt$ImageGalleryViewer$4$2$1(List<ImageGalleryItem> list, MutableState<Boolean> mutableState) {
        this.$items = list;
        this.$showChrome$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(PagerScope pagerScope, Integer num, Composer composer, Integer num2) {
        invoke(pagerScope, num.intValue(), composer, num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(PagerScope HorizontalPager, int page, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation($composer, "C203@8945L28,201@8858L134:ImageGalleryViewer.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1614866767, $changed, -1, "com.openminis.app.ui.components.ImageGalleryViewer.<anonymous>.<anonymous>.<anonymous> (ImageGalleryViewer.kt:201)");
        }
        ImageGalleryItem imageGalleryItem = this.$items.get(page);
        $composer.startReplaceGroup(1867363638);
        ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$showChrome$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ImageGalleryViewerKt$ImageGalleryViewer$4$2$1.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        ImageGalleryViewerKt.GalleryPage(imageGalleryItem, (Function0) it$iv, $composer, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showChrome$delegate) {
        ImageGalleryViewerKt.AnonymousClass4.invoke$lambda$9($showChrome$delegate, !ImageGalleryViewerKt.AnonymousClass4.invoke$lambda$8($showChrome$delegate));
        return Unit.INSTANCE;
    }
}
