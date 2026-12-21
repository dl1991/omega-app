package com.openminis.app.mibot.design;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.mibot.settings.AesGcmKeyCipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotIcons.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Glyph", "", "glyph", "Lcom/openminis/app/mibot/design/LineGlyph;", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "tint", "Landroidx/compose/ui/graphics/Color;", "duotone", "", "contentDescription", "", "Glyph-1WOgKVk", "(Lcom/openminis/app/mibot/design/LineGlyph;Landroidx/compose/ui/Modifier;FJZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MibotIconsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Glyph_1WOgKVk$lambda$1(LineGlyph lineGlyph, Modifier modifier, float f, long j, boolean z, String str, int i, int i2, Composer composer, int i3) {
        m121Glyph1WOgKVk(lineGlyph, modifier, f, j, z, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Glyph-1WOgKVk, reason: not valid java name */
    public static final void m121Glyph1WOgKVk(final LineGlyph glyph, Modifier modifier, float size, long tint, boolean duotone, String contentDescription, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        long tint2;
        boolean duotone2;
        String contentDescription2;
        float size2;
        Function0 factory$iv$iv$iv;
        float size3;
        Modifier modifier3;
        boolean duotone3;
        String contentDescription3;
        long tint3;
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Composer $composer2 = $composer.startRestartGroup(521323877);
        ComposerKt.sourceInformation($composer2, "C(Glyph)P(2,3,4:c#ui.unit.Dp,5:c#ui.graphics.Color,1)61@2382L268:MibotIcons.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(glyph) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            f = size;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                tint2 = tint;
                int i4 = $composer2.changed(tint2) ? 2048 : 1024;
                $dirty |= i4;
            } else {
                tint2 = tint;
            }
            $dirty |= i4;
        } else {
            tint2 = tint;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            duotone2 = duotone;
        } else if (($changed & 24576) == 0) {
            duotone2 = duotone;
            $dirty |= $composer2.changed(duotone2) ? 16384 : 8192;
        } else {
            duotone2 = duotone;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= 196608;
            contentDescription2 = contentDescription;
        } else if ((196608 & $changed) == 0) {
            contentDescription2 = contentDescription;
            $dirty |= $composer2.changed(contentDescription2) ? 131072 : 65536;
        } else {
            contentDescription2 = contentDescription;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            size3 = f;
            duotone3 = duotone2;
            contentDescription3 = contentDescription2;
            tint3 = tint2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "57@2295L7");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
                size2 = i3 != 0 ? MibotIcon.INSTANCE.m118getStandardD9Ej5fM() : f;
                if ((i & 8) != 0) {
                    CompositionLocal this_$iv = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $dirty &= -7169;
                    tint2 = ((Color) objConsume).unbox-impl();
                }
                if (i5 != 0) {
                    duotone2 = false;
                }
                if (i6 != 0) {
                    modifier2 = modifier4;
                    contentDescription2 = null;
                } else {
                    modifier2 = modifier4;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                }
                size2 = f;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(521323877, $dirty, -1, "com.openminis.app.mibot.design.Glyph (MibotIcons.kt:60)");
            }
            Modifier modifier$iv = SizeKt.size-3ABfNKs(modifier2, size2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            float size4 = size2;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier5 = modifier2;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i8 = ((0 >> 6) & 112) | 6;
            BoxScope $this$Glyph_1WOgKVk_u24lambda_u240 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 2128761132, "C63@2535L109:MibotIcons.kt#42qne1");
            $composer2.startReplaceGroup(1315595585);
            ComposerKt.sourceInformation($composer2, "62@2430L96");
            if (duotone2) {
                IconKt.Icon-ww6aTOc(glyph.getFill(), (String) null, $this$Glyph_1WOgKVk_u24lambda_u240.matchParentSize(Modifier.Companion), Color.copy-wmQWz5c$default(tint2, Color.getAlpha-impl(tint2) * 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 48, 0);
            }
            $composer2.endReplaceGroup();
            IconKt.Icon-ww6aTOc(duotone2 ? glyph.getBold() : glyph.getOutline(), contentDescription2, $this$Glyph_1WOgKVk_u24lambda_u240.matchParentSize(Modifier.Companion), tint2, $composer2, (($dirty >> 12) & 112) | ($dirty & 7168), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size3 = size4;
            modifier3 = modifier5;
            duotone3 = duotone2;
            contentDescription3 = contentDescription2;
            tint3 = tint2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            final float f2 = size3;
            final long j = tint3;
            final boolean z = duotone3;
            final String str = contentDescription3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotIconsKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return MibotIconsKt.Glyph_1WOgKVk$lambda$1(glyph, modifier6, f2, j, z, str, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
