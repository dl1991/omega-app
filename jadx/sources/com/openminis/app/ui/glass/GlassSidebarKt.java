package com.openminis.app.ui.glass;

import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.EditNoteKt;
import androidx.compose.material.icons.outlined.SearchKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotType;
import dev.chrisbanes.haze.HazeChildKt;
import dev.chrisbanes.haze.HazeState;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GlassSidebar.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\u001aO\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001aK\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010\"\u001a\u00020\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010$\"\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"GlassSidebar", "", "items", "", "Lcom/openminis/app/ui/glass/RecentItem;", "haze", "Ldev/chrisbanes/haze/HazeState;", "onOpen", "Lkotlin/Function1;", "onNewChat", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Ldev/chrisbanes/haze/HazeState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SearchField", "value", "", "onChange", "fg", "Landroidx/compose/ui/graphics/Color;", "fgMuted", "dark", "", "SearchField-t6yy7ic", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;JJZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "RecentRow", "item", "onClick", "RecentRow-eopBjH0", "(Lcom/openminis/app/ui/glass/RecentItem;JJZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GroupBadge", "GroupBadge-Iv8Zu3U", "(JZLandroidx/compose/runtime/Composer;I)V", "AvatarColors", "StackedAvatars", "members", "(Ljava/util/List;ZLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "query"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GlassSidebarKt {
    private static final List<Color> AvatarColors = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4285365493L)), Color.box-impl(ColorKt.Color(4293954092L)), Color.box-impl(ColorKt.Color(4281316988L)), Color.box-impl(ColorKt.Color(4288379887L)), Color.box-impl(ColorKt.Color(4281381063L))});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSidebar$lambda$17(List list, HazeState hazeState, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GlassSidebar(list, hazeState, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupBadge_Iv8Zu3U$lambda$24(long j, boolean z, int i, Composer composer, int i2) {
        m80GroupBadgeIv8Zu3U(j, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentRow_eopBjH0$lambda$22(RecentItem recentItem, long j, long j2, boolean z, Function0 function0, int i, Composer composer, int i2) {
        m81RecentRoweopBjH0(recentItem, j, j2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchField_t6yy7ic$lambda$20(String str, Function1 function1, long j, long j2, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        m82SearchFieldt6yy7ic(str, function1, j, j2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StackedAvatars$lambda$28(List list, boolean z, int i, Composer composer, int i2) {
        StackedAvatars(list, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x040b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0417  */
    /* JADX WARN: Code duplicated, block: B:114:0x041d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0450  */
    /* JADX WARN: Code duplicated, block: B:120:0x0463  */
    /* JADX WARN: Code duplicated, block: B:121:0x0466  */
    /* JADX WARN: Code duplicated, block: B:125:0x0541  */
    /* JADX WARN: Code duplicated, block: B:128:0x054d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0553  */
    /* JADX WARN: Code duplicated, block: B:132:0x0584  */
    /* JADX WARN: Code duplicated, block: B:136:0x059a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x0607  */
    /* JADX WARN: Code duplicated, block: B:144:0x0613 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x0740  */
    /* JADX WARN: Code duplicated, block: B:150:0x074c  */
    /* JADX WARN: Code duplicated, block: B:151:0x074f  */
    /* JADX WARN: Code duplicated, block: B:153:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:157:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:160:0x080b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0837  */
    /* JADX WARN: Code duplicated, block: B:167:0x08c4  */
    public static final void GlassSidebar(final List<? extends RecentItem> list, final HazeState haze, final Function1<? super RecentItem, Unit> function1, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Vertical verticalArrangement$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        Arrangement.Vertical verticalArrangement$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv;
        Object it$iv;
        Modifier modifier3;
        boolean z;
        boolean z2;
        Composer $composer2;
        boolean invalid$iv2;
        Object value$iv;
        int i2;
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(haze, "haze");
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Intrinsics.checkNotNullParameter(function0, "onNewChat");
        Composer $composer3 = $composer.startRestartGroup(1724419593);
        ComposerKt.sourceInformation($composer3, "C(GlassSidebar)P(1!1,4,3)72@3083L7,76@3310L22,76@3293L39,77@3349L71,*82@3539L7,84@3667L12,85@3705L125,80@3473L2163:GlassSidebar.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(haze) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1724419593, $dirty2, -1, "com.openminis.app.ui.glass.GlassSidebar (GlassSidebar.kt:71)");
            }
            CompositionLocal this_$iv = GlassThemeKt.getLocalGlassStyle();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            GlassStyle style = (GlassStyle) objConsume;
            final boolean dark = style == GlassStyle.DUSK;
            GlassPalette glassPalette = GlassPalette.INSTANCE;
            long fg = dark ? glassPalette.m67getDuskOn0d7_KjU() : glassPalette.m73getWarmOn0d7_KjU();
            Modifier modifier5 = modifier4;
            final long fgMuted = Color.copy-wmQWz5c$default(fg, 0.72f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(-156323444);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            final long fg2 = fg;
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return GlassSidebarKt.GlassSidebar$lambda$1$lambda$0();
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            final MutableState query$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv2, $composer3, 48);
            String strGlassSidebar$lambda$2 = GlassSidebar$lambda$2(query$delegate);
            $composer3.startReplaceGroup(-156322147);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(strGlassSidebar$lambda$2) | $composer3.changed(list);
            Object value$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = RecentItems.INSTANCE.merge(list, CollectionsKt.emptyList(), GlassSidebar$lambda$2(query$delegate));
                $composer3.updateRememberedValue(value$iv3);
            }
            final List shown = (List) value$iv3;
            $composer3.endReplaceGroup();
            final long hairline = GlassStyles.INSTANCE.m86hairlinevNxB06k(style);
            CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float $this$dp$iv = Math.min(((Configuration) objConsume2).screenWidthDp * 0.84f, 340.0f);
            Modifier modifierHazeEffect$default = HazeChildKt.hazeEffect$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier5, Dp.constructor-impl($this$dp$iv)), 0.0f, 1, (Object) null), haze, GlassStyles.INSTANCE.sheet(style, $composer3, 48), (Function1) null, 4, (Object) null);
            $composer3.startReplaceGroup(-156310701);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(hairline);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return GlassSidebarKt.GlassSidebar$lambda$6$lambda$5(hairline, (DrawScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = DrawModifierKt.drawBehind(modifierHazeEffect$default, (Function1) it$iv3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1804679352, "C92@3960L10,93@4022L14,89@3848L1782:GlassSidebar.kt#ffyv6g");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_androidKt.getStatusBars(WindowInsets.Companion, $composer3, 6)), WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6)), Dp.constructor-impl(12), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    verticalArrangement$iv2 = verticalArrangement$iv;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    verticalArrangement$iv2 = verticalArrangement$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    int i7 = ((0 >> 6) & 112) | 6;
                    ColumnScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1207008487, "C96@4108L30,97@4151L394,104@4558L30,106@4623L37,105@4601L307,123@5459L161,120@5319L301:GlassSidebar.kt#ffyv6g");
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.Companion;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i9 = ((384 >> 6) & 112) | 6;
                    RowScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u249 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1142092518, "C98@4240L14,98@4221L74,99@4312L28,100@4389L142,100@4357L174:GlassSidebar.kt#ffyv6g");
                    String strGlassSidebar$lambda$3 = GlassSidebar$lambda$2(query$delegate);
                    $composer3.startReplaceGroup(-868125375);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                    invalid$iv = $composer3.changed(query$delegate);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj) {
                                return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7(query$delegate, (String) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                        it$iv = value$iv5;
                    }
                    $composer3.endReplaceGroup();
                    m82SearchFieldt6yy7ic(strGlassSidebar$lambda$3, (Function1) it$iv, fg2, fgMuted, dark, RowScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                    modifier3 = modifier5;
                    z = true;
                    IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1665820858, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$2$1$1$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C101@4462L39,101@4411L102:GlassSidebar.kt#ffyv6g");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1665820858, $changed2, -1, "com.openminis.app.ui.glass.GlassSidebar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlassSidebar.kt:101)");
                            }
                            IconKt.Icon-ww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.glass_new_chat, $composer4, 0), (Modifier) null, fg2, $composer4, 0, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer3, 54), $composer3, (($dirty2 >> 9) & 14) | 196608, 30);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer3, 6);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_recent, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 0.0f, Dp.constructor-impl(6), 6, (Object) null), fgMuted, MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 0, 131024);
                    $composer3.startReplaceGroup(-1623607339);
                    ComposerKt.sourceInformation($composer3, "114@4986L95,113@4960L332");
                    if (shown.isEmpty()) {
                        if (StringsKt.isBlank(GlassSidebar$lambda$2(query$delegate))) {
                            i2 = R.string.glass_empty_recent;
                        } else {
                            i2 = R.string.glass_no_results;
                        }
                        z2 = false;
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null), fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                    } else {
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierWeight$default = ColumnScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                    $composer3.startReplaceGroup(-1623590347);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                    $composer2 = $composer3;
                    boolean zChangedInstance = $composer2.changedInstance(shown) | $composer2.changed(fg2) | $composer2.changed(fgMuted) | $composer2.changed(dark);
                    if (($dirty2 & 896) != 256) {
                        z = z2;
                    }
                    invalid$iv2 = zChangedInstance | z;
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv2 || value$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                            public final Object invoke(Object obj) {
                                return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    r6.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierWeight$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, (Composer) r6, 24576, 494);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r98.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i11 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2416 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1207008487, "C96@4108L30,97@4151L394,104@4558L30,106@4623L37,105@4601L307,123@5459L161,120@5319L301:GlassSidebar.kt#ffyv6g");
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i13 = ((384 >> 6) & 112) | 6;
                RowScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1142092518, "C98@4240L14,98@4221L74,99@4312L28,100@4389L142,100@4357L174:GlassSidebar.kt#ffyv6g");
                String strGlassSidebar$lambda$4 = GlassSidebar$lambda$2(query$delegate);
                $composer3.startReplaceGroup(-868125375);
                ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                invalid$iv = $composer3.changed(query$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7(query$delegate, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv = value$iv6;
                $composer3.endReplaceGroup();
                m82SearchFieldt6yy7ic(strGlassSidebar$lambda$4, (Function1) it$iv, fg2, fgMuted, dark, RowScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                modifier3 = modifier5;
                z = true;
                IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1665820858, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$2$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C101@4462L39,101@4411L102:GlassSidebar.kt#ffyv6g");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1665820858, $changed2, -1, "com.openminis.app.ui.glass.GlassSidebar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlassSidebar.kt:101)");
                        }
                        IconKt.Icon-ww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.glass_new_chat, $composer4, 0), (Modifier) null, fg2, $composer4, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer3, 54), $composer3, (($dirty2 >> 9) & 14) | 196608, 30);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer3, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_recent, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 0.0f, Dp.constructor-impl(6), 6, (Object) null), fgMuted, MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 0, 131024);
                $composer3.startReplaceGroup(-1623607339);
                ComposerKt.sourceInformation($composer3, "114@4986L95,113@4960L332");
                if (shown.isEmpty()) {
                    if (StringsKt.isBlank(GlassSidebar$lambda$2(query$delegate))) {
                        i2 = R.string.glass_empty_recent;
                    } else {
                        i2 = R.string.glass_no_results;
                    }
                    z2 = false;
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null), fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                } else {
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                Modifier modifierWeight$default2 = ColumnScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                $composer3.startReplaceGroup(-1623590347);
                ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                $composer2 = $composer3;
                boolean zChangedInstance2 = $composer2.changedInstance(shown) | $composer2.changed(fg2) | $composer2.changed(fgMuted) | $composer2.changed(dark);
                if (($dirty2 & 896) != 256) {
                    z = z2;
                }
                invalid$iv2 = zChangedInstance2 | z;
                value$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                        public final Object invoke(Object obj) {
                            return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                        public final Object invoke(Object obj) {
                            return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                r6.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierWeight$default2, (LazyListState) null, (PaddingValues) null, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, (Composer) r6, 24576, 494);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r98.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i14 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1804679352, "C92@3960L10,93@4022L14,89@3848L1782:GlassSidebar.kt#ffyv6g");
            Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_androidKt.getStatusBars(WindowInsets.Companion, $composer3, 6)), WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6)), Dp.constructor-impl(12), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                verticalArrangement$iv2 = verticalArrangement$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i16 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i17 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2417 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1207008487, "C96@4108L30,97@4151L394,104@4558L30,106@4623L37,105@4601L307,123@5459L161,120@5319L301:GlassSidebar.kt#ffyv6g");
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i19 = ((384 >> 6) & 112) | 6;
                RowScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2411 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1142092518, "C98@4240L14,98@4221L74,99@4312L28,100@4389L142,100@4357L174:GlassSidebar.kt#ffyv6g");
                String strGlassSidebar$lambda$5 = GlassSidebar$lambda$2(query$delegate);
                $composer3.startReplaceGroup(-868125375);
                ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                invalid$iv = $composer3.changed(query$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7(query$delegate, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv = value$iv7;
                $composer3.endReplaceGroup();
                m82SearchFieldt6yy7ic(strGlassSidebar$lambda$5, (Function1) it$iv, fg2, fgMuted, dark, RowScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                modifier3 = modifier5;
                z = true;
                IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1665820858, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$2$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C101@4462L39,101@4411L102:GlassSidebar.kt#ffyv6g");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1665820858, $changed2, -1, "com.openminis.app.ui.glass.GlassSidebar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlassSidebar.kt:101)");
                        }
                        IconKt.Icon-ww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.glass_new_chat, $composer4, 0), (Modifier) null, fg2, $composer4, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer3, 54), $composer3, (($dirty2 >> 9) & 14) | 196608, 30);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer3, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_recent, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 0.0f, Dp.constructor-impl(6), 6, (Object) null), fgMuted, MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 0, 131024);
                $composer3.startReplaceGroup(-1623607339);
                ComposerKt.sourceInformation($composer3, "114@4986L95,113@4960L332");
                if (shown.isEmpty()) {
                    if (StringsKt.isBlank(GlassSidebar$lambda$2(query$delegate))) {
                        i2 = R.string.glass_empty_recent;
                    } else {
                        i2 = R.string.glass_no_results;
                    }
                    z2 = false;
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null), fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                } else {
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                Modifier modifierWeight$default3 = ColumnScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2417, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                $composer3.startReplaceGroup(-1623590347);
                ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
                $composer2 = $composer3;
                boolean zChangedInstance3 = $composer2.changedInstance(shown) | $composer2.changed(fg2) | $composer2.changed(fgMuted) | $composer2.changed(dark);
                if (($dirty2 & 896) != 256) {
                    z = z2;
                }
                invalid$iv2 = zChangedInstance3 | z;
                value$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                        public final Object invoke(Object obj) {
                            return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                        public final Object invoke(Object obj) {
                            return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                r6.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierWeight$default3, (LazyListState) null, (PaddingValues) null, false, vertical3, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, (Composer) r6, 24576, 494);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r98.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd((Composer) r98);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv3 = measurePolicy$iv2;
                verticalArrangement$iv2 = verticalArrangement$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i110 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i111 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2418 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1207008487, "C96@4108L30,97@4151L394,104@4558L30,106@4623L37,105@4601L307,123@5459L161,120@5319L301:GlassSidebar.kt#ffyv6g");
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv7 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i112 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i113 = ((384 >> 6) & 112) | 6;
            RowScope $this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2412 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1142092518, "C98@4240L14,98@4221L74,99@4312L28,100@4389L142,100@4357L174:GlassSidebar.kt#ffyv6g");
            String strGlassSidebar$lambda$6 = GlassSidebar$lambda$2(query$delegate);
            $composer3.startReplaceGroup(-868125375);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
            invalid$iv = $composer3.changed(query$delegate);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7(query$delegate, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv8);
            it$iv = value$iv8;
            $composer3.endReplaceGroup();
            m82SearchFieldt6yy7ic(strGlassSidebar$lambda$6, (Function1) it$iv, fg2, fgMuted, dark, RowScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2415_u24lambda_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            modifier3 = modifier5;
            z = true;
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1665820858, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$2$1$1$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C101@4462L39,101@4411L102:GlassSidebar.kt#ffyv6g");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1665820858, $changed2, -1, "com.openminis.app.ui.glass.GlassSidebar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlassSidebar.kt:101)");
                    }
                    IconKt.Icon-ww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.glass_new_chat, $composer4, 0), (Modifier) null, fg2, $composer4, 0, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, (($dirty2 >> 9) & 14) | 196608, 30);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), $composer3, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_recent, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 0.0f, Dp.constructor-impl(6), 6, (Object) null), fgMuted, MibotType.INSTANCE.getSection-XSAIIZE(), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199728, 0, 131024);
            $composer3.startReplaceGroup(-1623607339);
            ComposerKt.sourceInformation($composer3, "114@4986L95,113@4960L332");
            if (shown.isEmpty()) {
                if (StringsKt.isBlank(GlassSidebar$lambda$2(query$delegate))) {
                    i2 = R.string.glass_empty_recent;
                } else {
                    i2 = R.string.glass_no_results;
                }
                z2 = false;
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null), fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
            } else {
                z2 = false;
            }
            $composer3.endReplaceGroup();
            Modifier modifierWeight$default4 = ColumnScope.weight$default($this$GlassSidebar_u24lambda_u2416_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            $composer3.startReplaceGroup(-1623590347);
            ComposerKt.sourceInformation($composer3, "CC(remember):GlassSidebar.kt#9igjgp");
            $composer2 = $composer3;
            boolean zChangedInstance4 = $composer2.changedInstance(shown) | $composer2.changed(fg2) | $composer2.changed(fgMuted) | $composer2.changed(dark);
            if (($dirty2 & 896) != 256) {
                z = z2;
            }
            invalid$iv2 = zChangedInstance4 | z;
            value$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(shown, fg2, fgMuted, dark, function1, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            r6.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierWeight$default4, (LazyListState) null, (PaddingValues) null, false, vertical4, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, (Composer) r6, 24576, 494);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r98.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r98);
            ComposerKt.sourceInformationMarkerEnd((Composer) r98);
            ComposerKt.sourceInformationMarkerEnd((Composer) r98);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return GlassSidebarKt.GlassSidebar$lambda$17(list, haze, function1, function0, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState GlassSidebar$lambda$1$lambda$0() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final String GlassSidebar$lambda$2(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSidebar$lambda$6$lambda$5(long $hairline, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        long arg0$iv = $this$drawBehind.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float x$iv = Float.intBitsToFloat(bits$iv$iv$iv);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long v1$iv$iv2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long arg0$iv2 = $this$drawBehind.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 >> 32);
        float x$iv2 = Float.intBitsToFloat(bits$iv$iv$iv2);
        long arg0$iv3 = $this$drawBehind.getSize-NH-jbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
        float y$iv = Float.intBitsToFloat(bits$iv$iv$iv3);
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
        DrawScope.drawLine-NGM6Ib0$default($this$drawBehind, $hairline, v1$iv$iv2, Offset.constructor-impl((v1$iv$iv3 << 32) | (4294967295L & v2$iv$iv2)), 1.0f, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSidebar$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13(final List $shown, final long $fg, final long $fgMuted, final boolean $dark, final Function1 $onOpen, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return GlassSidebarKt.GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$lambda$10((RecentItem) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m85invoke((RecentItem) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m85invoke(RecentItem recentItem) {
                return null;
            }
        };
        $this$LazyColumn.items($shown.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke($shown.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke($shown.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int $changed2 = $dirty & 14;
                final RecentItem item = (RecentItem) $shown.get(it);
                $composer.startReplaceGroup(1920504959);
                ComposerKt.sourceInformation($composer, "C*125@5572L16,125@5537L51:GlassSidebar.kt#ffyv6g");
                long j = $fg;
                long j2 = $fgMuted;
                boolean z = $dark;
                $composer.startReplaceGroup(-769331135);
                ComposerKt.sourceInformation($composer, "CC(remember):GlassSidebar.kt#9igjgp");
                boolean invalid$iv = $composer.changed($onOpen) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(item)) || ($changed2 & 48) == 32);
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    final Function1 function1 = $onOpen;
                    value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$GlassSidebar$2$1$2$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m84invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m84invoke() {
                            function1.invoke(item);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                GlassSidebarKt.m81RecentRoweopBjH0(item, j, j2, z, (Function0) value$iv, $composer, ($changed2 >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object GlassSidebar$lambda$16$lambda$15$lambda$14$lambda$13$lambda$10(RecentItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Code duplicated, block: B:76:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x030a  */
    /* JADX WARN: Code duplicated, block: B:86:0x031d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0320  */
    /* JADX WARN: Code duplicated, block: B:91:0x037d  */
    /* JADX WARN: Code duplicated, block: B:92:0x037f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0382  */
    /* JADX WARN: Code duplicated, block: B:97:0x049c  */
    /* JADX INFO: renamed from: SearchField-t6yy7ic, reason: not valid java name */
    private static final void m82SearchFieldt6yy7ic(final String value, final Function1<? super String, Unit> function1, final long fg, final long fgMuted, final boolean dark, final Modifier modifier, Composer $composer, final int $changed) {
        long j;
        int i;
        Object obj;
        float f;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv3;
        boolean z;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1921421283);
        ComposerKt.sourceInformation($composer3, "C(SearchField)P(5,4,1:c#ui.graphics.Color,2:c#ui.graphics.Color)141@5814L1058:GlassSidebar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(fg) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(fgMuted) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(dark) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changed(modifier) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1921421283, $dirty2, -1, "com.openminis.app.ui.glass.SearchField (GlassSidebar.kt:140)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(21)));
            Color.Companion companion = Color.Companion;
            if (dark) {
                j = companion.getWhite-0d7_KjU();
                i = 14;
                obj = null;
                f = 0.1f;
            } else {
                j = companion.getBlack-0d7_KjU();
                i = 14;
                obj = null;
                f = 0.05f;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(modifierClip, Color.copy-wmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, i, obj), (Shape) null, 2, (Object) null), Dp.constructor-impl(14), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((384 >> 6) & 112) | 6;
                RowScope $this$SearchField_t6yy7ic_u24lambda_u2419 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -316768828, "C149@6126L144,150@6279L28,151@6316L550:GlassSidebar.kt#ffyv6g");
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, MibotIcon.INSTANCE.getDense-D9Ej5fM()), fgMuted, $composer3, ($dirty2 & 7168) | 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                Modifier modifier$iv2 = RowScope.weight$default($this$SearchField_t6yy7ic_u24lambda_u2419, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1136666260, "C153@6512L344:GlassSidebar.kt#ffyv6g");
                    $composer3.startReplaceGroup(1699234282);
                    ComposerKt.sourceInformation($composer3, "152@6381L42,152@6376L123");
                    if (value.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_search_hint, $composer3, 0), (Modifier) null, fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 896) | 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(fg, (DefaultConstructorMarker) null), (Function3) null, $composer3, ($dirty2 & 14) | 100663680 | ($dirty2 & 112), 0, 48856);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i7 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1136666260, "C153@6512L344:GlassSidebar.kt#ffyv6g");
                $composer3.startReplaceGroup(1699234282);
                ComposerKt.sourceInformation($composer3, "152@6381L42,152@6376L123");
                if (value.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_search_hint, $composer3, 0), (Modifier) null, fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 896) | 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(fg, (DefaultConstructorMarker) null), (Function3) null, $composer3, ($dirty2 & 14) | 100663680 | ($dirty2 & 112), 0, 48856);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((384 >> 6) & 112) | 6;
            RowScope $this$SearchField_t6yy7ic_u24lambda_u24110 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -316768828, "C149@6126L144,150@6279L28,151@6316L550:GlassSidebar.kt#ffyv6g");
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, MibotIcon.INSTANCE.getDense-D9Ej5fM()), fgMuted, $composer3, ($dirty2 & 7168) | 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$SearchField_t6yy7ic_u24lambda_u24110, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1136666260, "C153@6512L344:GlassSidebar.kt#ffyv6g");
                $composer3.startReplaceGroup(1699234282);
                ComposerKt.sourceInformation($composer3, "152@6381L42,152@6376L123");
                if (value.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_search_hint, $composer3, 0), (Modifier) null, fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 896) | 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(fg, (DefaultConstructorMarker) null), (Function3) null, $composer3, ($dirty2 & 14) | 100663680 | ($dirty2 & 112), 0, 48856);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i13 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1136666260, "C153@6512L344:GlassSidebar.kt#ffyv6g");
            $composer3.startReplaceGroup(1699234282);
            ComposerKt.sourceInformation($composer3, "152@6381L42,152@6376L123");
            if (value.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_search_hint, $composer3, 0), (Modifier) null, fgMuted, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 896) | 3072, 0, 131058);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, new TextStyle(fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, new SolidColor(fg, (DefaultConstructorMarker) null), (Function3) null, $composer3, ($dirty2 & 14) | 100663680 | ($dirty2 & 112), 0, 48856);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2, Object obj3) {
                    return GlassSidebarKt.SearchField_t6yy7ic$lambda$20(value, function1, fg, fgMuted, dark, modifier, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: RecentRow-eopBjH0, reason: not valid java name */
    public static final void m81RecentRoweopBjH0(final RecentItem item, final long fg, final long fgMuted, final boolean dark, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1390289311);
        ComposerKt.sourceInformation($composer2, "C(RecentRow)P(3,1:c#ui.graphics.Color,2:c#ui.graphics.Color)167@6997L879:GlassSidebar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(fg) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(fgMuted) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(dark) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1390289311, $dirty2, -1, "com.openminis.app.ui.glass.RecentRow (GlassSidebar.kt:166)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$RecentRow_eopBjH0_u24lambda_u2421 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 221860987, "C175@7294L292:GlassSidebar.kt#ffyv6g");
            String title = item.getTitle();
            $composer2.startReplaceGroup(-2071053123);
            ComposerKt.sourceInformation($composer2, "176@7326L39");
            if (title == null) {
                title = StringResources_androidKt.stringResource(R.string.glass_untitled, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            TextKt.Text--4IGK_g(title, RowScope.weight$default($this$RecentRow_eopBjH0_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null), fg, MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty2 << 3) & 896) | 3072, 3120, 120816);
            $composer2.startReplaceGroup(-2071043845);
            ComposerKt.sourceInformation($composer2, "184@7639L28,185@7680L25,187@7767L28,188@7812L34");
            if (item instanceof RecentItem.Group) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                m80GroupBadgeIv8Zu3U(fgMuted, dark, $composer2, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112));
                if (!((RecentItem.Group) item).getMembers().isEmpty()) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
                    StackedAvatars(((RecentItem.Group) item).getMembers(), dark, $composer2, ($dirty2 >> 6) & 112);
                }
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return GlassSidebarKt.RecentRow_eopBjH0$lambda$22(item, fg, fgMuted, dark, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: GroupBadge-Iv8Zu3U, reason: not valid java name */
    private static final void m80GroupBadgeIv8Zu3U(final long fgMuted, final boolean dark, Composer $composer, final int $changed) {
        long j;
        int i;
        Object obj;
        float f;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1369652079);
        ComposerKt.sourceInformation($composer3, "C(GroupBadge)P(1:c#ui.graphics.Color)197@8027L384:GlassSidebar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(fgMuted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(dark) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1369652079, $dirty2, -1, "com.openminis.app.ui.glass.GroupBadge (GlassSidebar.kt:196)");
            }
            Modifier modifierClip = ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)));
            Color.Companion companion = Color.Companion;
            if (dark) {
                j = companion.getWhite-0d7_KjU();
                i = 14;
                obj = null;
                f = 0.1f;
            } else {
                j = companion.getBlack-0d7_KjU();
                i = 14;
                obj = null;
                f = 0.06f;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(modifierClip, Color.copy-wmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, i, obj), (Shape) null, 2, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1097781724, "C203@8307L16,203@8271L134:GlassSidebar.kt#ffyv6g");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(LangKt.t("群聊", "Group", $composer3, 54), (Modifier) null, fgMuted, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 << 6) & 896) | 199680, 3072, 122834);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2, Object obj3) {
                    return GlassSidebarKt.GroupBadge_Iv8Zu3U$lambda$24(fgMuted, dark, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final void StackedAvatars(final List<String> list, final boolean dark, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1653304455);
        ComposerKt.sourceInformation($composer2, "C(StackedAvatars)P(1)217@8899L643:GlassSidebar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(dark) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1653304455, $dirty, -1, "com.openminis.app.ui.glass.StackedAvatars (GlassSidebar.kt:214)");
            }
            List shown = CollectionsKt.take(list, 3);
            long ring = dark ? ColorKt.Color(4279966492L) : Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = Modifier.Companion;
            int $this$dp$iv = ((shown.size() - 1) * 11) + 18;
            Modifier modifier$iv$iv = SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl($this$dp$iv)), Dp.constructor-impl(18));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            int i2 = 0;
            String str2 = "C72@3469L9:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1062700555, "C:GlassSidebar.kt#ffyv6g");
            $composer2.startReplaceGroup(1142659506);
            ComposerKt.sourceInformation($composer2, "*219@9022L504");
            List $this$forEachIndexed$iv = shown;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List shown2 = shown;
                String name = (String) item$iv;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                Modifier materialized$iv$iv2 = materialized$iv$iv;
                int $this$dp$iv2 = index$iv * 11;
                int i4 = i2;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl($this$dp$iv2), 0.0f, 2, (Object) null), Dp.constructor-impl(18)), RoundedCornerShapeKt.getCircleShape()), AvatarColors.get((name.hashCode() & Integer.MAX_VALUE) % AvatarColors.size()).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 1.5d), ring, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                long ring2 = ring;
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, str2);
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart($composer2, 722856599, "C228@9410L102:GlassSidebar.kt#ffyv6g");
                String upperCase = StringsKt.take(name, 1).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.Text--4IGK_g(upperCase, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                index$iv = index$iv2;
                shown = shown2;
                materialized$iv$iv = materialized$iv$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                i2 = i4;
                ring = ring2;
                str = str3;
                str2 = str4;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassSidebarKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassSidebarKt.StackedAvatars$lambda$28(list, dark, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
