package com.openminis.app.ui.chat.share;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
final class ChatSharePreviewScreenKt$ChatSharePreviewContent$4$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Rendered $current;
    final /* synthetic */ RenderKey $key;

    ChatSharePreviewScreenKt$ChatSharePreviewContent$4$1(Rendered rendered, Context context, RenderKey renderKey) {
        this.$current = rendered;
        this.$context = context;
        this.$key = renderKey;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C231@10928L37,232@11012L11,235@11163L57,229@10831L497:ChatSharePreviewScreen.kt#nvadn7");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-358313618, $changed, -1, "com.openminis.app.ui.chat.share.ChatSharePreviewContent.<anonymous>.<anonymous> (ChatSharePreviewScreen.kt:228)");
            }
            if (this.$current != null) {
                ImageVector share = ShareKt.getShare(Icons.Outlined.INSTANCE);
                String strStringResource = StringResources_androidKt.stringResource(R.string.common_share, $composer, 0);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape());
                $composer.startReplaceGroup(249823118);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$current) | $composer.changed(this.$key);
                final Context context = this.$context;
                final Rendered rendered = this.$current;
                final RenderKey renderKey = this.$key;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$4$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ChatSharePreviewScreenKt$ChatSharePreviewContent$4$1.invoke$lambda$1$lambda$0(context, rendered, renderKey);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                IconKt.Icon-ww6aTOc(share, strStringResource, SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifierClip, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(10)), Dp.constructor-impl(22)), j, $composer, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $context, Rendered $current, RenderKey $key) {
        ChatSharePreviewScreenKt.shareExport($context, $current.getResult().getFile(), $key.getFormat());
        return Unit.INSTANCE;
    }
}
