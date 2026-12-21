package com.openminis.app.mibot.design;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.settings.AesGcmKeyCipher;
import com.omegabot.ui.OmegaScreensKt;
import com.omegabot.ui.OmegaType;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import com.openminis.app.ui.theme.ThemeKt;
import dev.chrisbanes.haze.HazeState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u001ay\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0017\u001aQ\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001e\u001a3\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010#\u001a=\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\f2\b\b\u0002\u0010+\u001a\u00020\u000eH\u0007¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101\u001av\u00102\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010'\u001a\u00020(2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u00103\u001a\u00020\f2\u0015\b\u0002\u00104\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\t2\b\b\u0002\u00105\u001a\u00020\fH\u0007¢\u0006\u0004\b6\u00107\u001a%\u00108\u001a\u00020\u00012\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\b\b\u0002\u0010<\u001a\u00020=H\u0007¢\u0006\u0002\u0010>\u001a\u001d\u0010?\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00032\u0006\u0010@\u001a\u00020AH\u0007¢\u0006\u0002\u0010B\u001aK\u0010C\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010D\u001a\u00020\f2\b\b\u0002\u0010E\u001a\u00020\f2\b\b\u0002\u0010F\u001a\u00020\fH\u0007¢\u0006\u0002\u0010G\u001a\u0015\u0010H\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010I\u001a\u0019\u0010J\u001a\u00020\u00012\b\b\u0002\u0010K\u001a\u00020\u000eH\u0007¢\u0006\u0004\bL\u0010M\u001a7\u0010N\u001a\u00020\u00012\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030:2\u0006\u0010P\u001a\u00020\u00032\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010R\u001a\u0011\u0010S\u001a\u00020\u001a*\u00020\u001aH\u0003¢\u0006\u0002\u0010T¨\u0006U"}, d2 = {"MibotScaffold", "", "title", "", "onBack", "Lkotlin/Function0;", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "scroll", "", "bottomPadding", "Landroidx/compose/ui/unit/Dp;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "MibotScaffold-WH-ejsw", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MibotTopBar", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MibotPageTitle", "subtitle", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "MibotCard", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MibotSectionHeader", "text", "actionLabel", "onAction", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "IconChip", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "size", "filled", "iconSize", "IconChip-7njIho0", "(Landroidx/compose/ui/graphics/vector/ImageVector;JFZFLandroidx/compose/runtime/Composer;II)V", "lighten", "c", "lighten-8_81llA", "(J)J", "MibotRow", "showDivider", "trailing", "chevron", "MibotRow-8r3B23s", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/Composer;II)V", "MibotGrid", "items", "", "Lcom/openminis/app/mibot/design/MibotGridItem;", "columns", "", "(Ljava/util/List;ILandroidx/compose/runtime/Composer;II)V", "StatusChip", "kind", "Lcom/openminis/app/mibot/design/ChipKind;", "(Ljava/lang/String;Lcom/openminis/app/mibot/design/ChipKind;Landroidx/compose/runtime/Composer;I)V", "MibotButton", "enabled", "tonal", "compact", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLandroidx/compose/runtime/Composer;II)V", "MibotFootnote", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "MibotSpacer", "h", "MibotSpacer-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)V", "MibotFilterChips", "options", "selected", "onSelect", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "horizontalScrollCompat", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MibotUiKt {

    /* JADX INFO: compiled from: MibotUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChipKind.values().length];
            try {
                iArr[ChipKind.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChipKind.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChipKind.ERR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChipKind.ACCENT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ChipKind.NEUTRAL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconChip_7njIho0$lambda$8(ImageVector imageVector, long j, float f, boolean z, float f2, int i, int i2, Composer composer, int i3) {
        m179IconChip7njIho0(imageVector, j, f, z, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotButton$lambda$16(String str, Function0 function0, Modifier modifier, boolean z, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        MibotButton(str, function0, modifier, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotCard$lambda$4(Modifier modifier, Function0 function0, PaddingValues paddingValues, Function3 function3, int i, int i2, Composer composer, int i3) {
        MibotCard(modifier, function0, paddingValues, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotFilterChips$lambda$23(List list, String str, Function1 function1, int i, Composer composer, int i2) {
        MibotFilterChips(list, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotFootnote$lambda$17(String str, int i, Composer composer, int i2) {
        MibotFootnote(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotGrid$lambda$13(List list, int i, int i2, int i3, Composer composer, int i4) {
        MibotGrid(list, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotPageTitle$lambda$3(String str, String str2, int i, int i2, Composer composer, int i3) {
        MibotPageTitle(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotRow_8r3B23s$lambda$12(String str, String str2, ImageVector imageVector, long j, Function0 function0, boolean z, Function2 function2, boolean z2, int i, int i2, Composer composer, int i3) {
        m180MibotRow8r3B23s(str, str2, imageVector, j, function0, z, function2, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotScaffold_WH_ejsw$lambda$0(String str, Function0 function0, Function3 function3, boolean z, float f, Function3 function4, int i, int i2, Composer composer, int i3) {
        m181MibotScaffoldWHejsw(str, function0, function3, z, f, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotSectionHeader$lambda$6(String str, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        MibotSectionHeader(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotSpacer_kHDZbjc$lambda$18(float f, int i, int i2, Composer composer, int i3) {
        m182MibotSpacerkHDZbjc(f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotTopBar$lambda$1(String str, Function0 function0, Function3 function3, int i, int i2, Composer composer, int i3) {
        MibotTopBar(str, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit StatusChip$lambda$14(String str, ChipKind chipKind, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        StatusChip(str, chipKind, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MibotScaffold-WH-ejsw, reason: not valid java name */
    public static final void m181MibotScaffoldWHejsw(final String title, final Function0<Unit> function0, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, boolean scroll, float bottomPadding, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4, Composer $composer, final int $changed, final int i) {
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function5;
        boolean z;
        final float bottomPadding2;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function6;
        boolean scroll2;
        float bottomPadding3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(function4, "content");
        Composer $composer2 = $composer.startRestartGroup(1091322334);
        ComposerKt.sourceInformation($composer2, "C(MibotScaffold)P(5,3!1,4,1:c#ui.unit.Dp)224@8817L11,225@8860L39,227@8954L373,222@8726L601:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function5 = function3;
        } else if (($changed & 384) == 0) {
            function5 = function3;
            $dirty |= $composer2.changedInstance(function5) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            function5 = function3;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            z = scroll;
        } else if (($changed & 3072) == 0) {
            z = scroll;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = scroll;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            bottomPadding2 = bottomPadding;
        } else if (($changed & 24576) == 0) {
            bottomPadding2 = bottomPadding;
            $dirty |= $composer2.changed(bottomPadding2) ? 16384 : 8192;
        } else {
            bottomPadding2 = bottomPadding;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function6 = function5;
            scroll2 = z;
            bottomPadding3 = bottomPadding2;
        } else {
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3M61getLambda1$app_githubDebug = i2 != 0 ? ComposableSingletons$MibotUiKt.INSTANCE.m61getLambda1$app_githubDebug() : function5;
            final boolean scroll3 = i3 != 0 ? true : z;
            if (i4 != 0) {
                bottomPadding2 = Dp.constructor-impl(24);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1091322334, $dirty, -1, "com.openminis.app.mibot.design.MibotScaffold (MibotUi.kt:221)");
            }
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1806274722, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.design.MibotUiKt$MibotScaffold$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C225@8862L35:MibotUi.kt#42qne1");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806274722, $changed2, -1, "com.openminis.app.mibot.design.MibotScaffold.<anonymous> (MibotUi.kt:225)");
                    }
                    MibotUiKt.MibotTopBar(title, function0, function3M61getLambda1$app_githubDebug, $composer3, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getTransparent-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnBackground-0d7_KjU(), WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 14, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1296197907, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.design.MibotUiKt$MibotScaffold$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues padding, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    ComposerKt.sourceInformation($composer3, "C233@9215L14,228@8975L346:MibotUi.kt#42qne1");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer3.changed(padding) ? 4 : 2;
                    }
                    if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1296197907, $dirty2, -1, "com.openminis.app.mibot.design.MibotScaffold.<anonymous> (MibotUi.kt:228)");
                        }
                        Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                        $composer3.startReplaceGroup(531585073);
                        ComposerKt.sourceInformation($composer3, "232@9127L21");
                        Modifier modifierVerticalScroll$default = scroll3 ? ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null) : Modifier.Companion;
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(modifierPadding.then(modifierVerticalScroll$default), WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6)), 0.0f, 0.0f, 0.0f, bottomPadding2, 7, (Object) null);
                        Function3<ColumnScope, Composer, Integer, Unit> function7 = function4;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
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
                        int i5 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        function7.invoke(ColumnScopeInstance.INSTANCE, $composer3, Integer.valueOf(((0 >> 6) & 112) | 6));
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 806879280, 61);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function3M61getLambda1$app_githubDebug;
            scroll2 = scroll3;
            bottomPadding3 = bottomPadding2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function7 = function6;
            final boolean z2 = scroll2;
            final float f = bottomPadding3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotScaffold_WH_ejsw$lambda$0(title, function0, function7, z2, f, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotTopBar(final String title, final Function0<Unit> function0, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer2 = $composer.startRestartGroup(631908030);
        ComposerKt.sourceInformation($composer2, "C(MibotTopBar)P(2,1)246@9626L59:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 256 : AesGcmKeyCipher.TAG_BITS;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                function3 = ComposableSingletons$MibotUiKt.INSTANCE.m62getLambda2$app_githubDebug();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(631908030, $dirty2, -1, "com.openminis.app.mibot.design.MibotTopBar (MibotUi.kt:245)");
            }
            OmegaScreensKt.OmegaBar(title, function0, (Modifier) null, function3, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 << 3) & 7168), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotTopBar$lambda$1(title, function0, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotPageTitle(final String title, String subtitle, Composer $composer, final int $changed, final int i) {
        final String subtitle2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(367725572);
        ComposerKt.sourceInformation($composer3, "C(MibotPageTitle)P(1)254@9895L10,252@9824L624:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            subtitle2 = subtitle;
        } else if (($changed & 48) == 0) {
            subtitle2 = subtitle;
            $dirty |= $composer3.changed(subtitle2) ? 32 : 16;
        } else {
            subtitle2 = subtitle;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            String subtitle3 = i2 != 0 ? null : subtitle2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(367725572, $dirty2, -1, "com.openminis.app.mibot.design.MibotPageTitle (MibotUi.kt:251)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.Companion, WindowInsets_androidKt.getStatusBars(WindowInsets.Companion, $composer3, 6)), MibotSpace.INSTANCE.m132getXLD9Ej5fM(), MibotSpace.INSTANCE.m126getLD9Ej5fM(), MibotSpace.INSTANCE.m132getXLD9Ej5fM(), MibotSpace.INSTANCE.m129getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -957141126, "C258@10175L11,258@10101L99:MibotUi.kt#42qne1");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getHero(), $composer3, $dirty2 & 14, 0, 65530);
            $composer3.startReplaceGroup(1354601149);
            ComposerKt.sourceInformation($composer3, "260@10245L38,261@10403L11,261@10296L136");
            if (subtitle3 != null) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m133getXSD9Ej5fM()), $composer3, 6);
                TextKt.Text--4IGK_g(subtitle3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m171getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 6, 130034);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            subtitle2 = subtitle3;
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotPageTitle$lambda$3(title, subtitle2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotCard(Modifier modifier, Function0<Unit> function0, PaddingValues padding, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        PaddingValues padding2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(898831481);
        ComposerKt.sourceInformation($composer2, "C(MibotCard)P(1,2,3)278@10835L48,274@10708L331:MibotUi.kt#42qne1");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            padding2 = padding;
        } else if (($changed & 384) == 0) {
            padding2 = padding;
            $dirty |= $composer2.changed(padding2) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            padding2 = padding;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 2048 : 1024;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            Function0<Unit> function2 = i3 != 0 ? null : function1;
            PaddingValues padding3 = i4 != 0 ? PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(0)) : padding2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898831481, $dirty, -1, "com.openminis.app.mibot.design.MibotCard (MibotUi.kt:273)");
            }
            Modifier modifier5 = FrostKt.frosted-vM50KUM(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), MibotTokens.INSTANCE.m149getScreenPaddingD9Ej5fM(), 0.0f, 2, (Object) null), MibotTokens.INSTANCE.getCardShape(), (FrostLevel) null, false, Dp.constructor-impl(1), (HazeState) null, 0L, $composer2, 24624, 54);
            Modifier modifier6 = Modifier.Companion;
            Modifier modifier$iv = PaddingKt.padding(modifier5.then(function2 != null ? ClickableKt.clickable-oSLSa3U$default(modifier6, false, (String) null, (Role) null, (MutableInteractionSource) null, function2, 15, (Object) null) : modifier6), padding3);
            int $changed$iv = $dirty & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            modifier3 = modifier4;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Function0<Unit> function4 = function2;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            PaddingValues padding4 = padding3;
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
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function4;
            padding2 = padding4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            final Function0<Unit> function5 = function1;
            final PaddingValues paddingValues = padding2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotCard$lambda$4(modifier7, function5, paddingValues, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotSectionHeader(final String text, String actionLabel, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<Unit> function1;
        Function0<Unit> function2;
        Composer $composer2;
        String actionLabel2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(1523621337);
        ComposerKt.sourceInformation($composer3, "C(MibotSectionHeader)P(2)288@11237L755:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            str = actionLabel;
        } else if (($changed & 48) == 0) {
            str = actionLabel;
            $dirty |= $composer3.changed(str) ? 32 : 16;
        } else {
            str = actionLabel;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function2 = function1;
            $composer2 = $composer3;
            actionLabel2 = str;
        } else {
            String actionLabel3 = i2 != 0 ? null : str;
            function2 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1523621337, $dirty2, -1, "com.openminis.app.mibot.design.MibotSectionHeader (MibotUi.kt:287)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float arg0$iv = MibotSpace.INSTANCE.m130getScreenD9Ej5fM();
            float other$iv = MibotSpace.INSTANCE.m127getMD9Ej5fM();
            float arg0$iv2 = Dp.constructor-impl(arg0$iv + other$iv);
            float arg0$iv3 = MibotSpace.INSTANCE.m130getScreenD9Ej5fM();
            float other$iv2 = MibotSpace.INSTANCE.m129getSD9Ej5fM();
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(modifierFillMaxWidth$default, arg0$iv2, MibotSpace.INSTANCE.m126getLD9Ej5fM(), Dp.constructor-impl(arg0$iv3 + other$iv2), Dp.constructor-impl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((384 >> 6) & 112) | 6;
            RowScope $this$MibotSectionHeader_u24lambda_u245 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1780002012, "C297@11657L11,292@11472L224:MibotUi.kt#42qne1");
            String actionLabel4 = actionLabel3;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, RowScope.weight$default($this$MibotSectionHeader_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m172getSectionXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 0, 131024);
            $composer3.startReplaceGroup(-1304338186);
            ComposerKt.sourceInformation($composer3, "304@11953L8,300@11764L212");
            if (actionLabel4 != null && function2 != null) {
                TextKt.Text--4IGK_g(actionLabel4 + " ›", ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function2, 15, (Object) null), MibotTokens.INSTANCE.m134accentWaAFU9c($composer3, 6), MibotType.INSTANCE.m172getSectionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131056);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            actionLabel2 = actionLabel4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = actionLabel2;
            final Function0<Unit> function3 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotSectionHeader$lambda$6(text, str2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02af  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0345  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX INFO: renamed from: IconChip-7njIho0, reason: not valid java name */
    public static final void m179IconChip7njIho0(final ImageVector icon, final long color, float size, boolean filled, float iconSize, Composer $composer, final int $changed, final int i) {
        float f;
        boolean z;
        float f2;
        float size2;
        boolean filled2;
        float iconSize2;
        int $dirty;
        long jM157iconTintWaAFU9c;
        float f3;
        Modifier modifier$iv$iv;
        boolean propagateMinConstraints$iv;
        Composer $composer2;
        boolean filled3;
        float size3;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer3 = $composer.startRestartGroup(246352920);
        ComposerKt.sourceInformation($composer3, "C(IconChip)P(2,0:c#ui.graphics.Color,4:c#ui.unit.Dp!,3:c#ui.unit.Dp)321@12691L467:MibotUi.kt#42qne1");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(icon) ? 4 : 2;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty2 |= $composer3.changed(f) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            f = size;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
            z = filled;
        } else if (($changed & 3072) == 0) {
            z = filled;
            $dirty2 |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = filled;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                f2 = iconSize;
                int i4 = $composer3.changed(f2) ? 16384 : 8192;
                $dirty2 |= i4;
            } else {
                f2 = iconSize;
            }
            $dirty2 |= i4;
        } else {
            f2 = iconSize;
        }
        if (($dirty2 & 9347) != 9346 || !$composer3.getSkipping()) {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                float size4 = i2 != 0 ? MibotIcon.INSTANCE.m116getRowChipD9Ej5fM() : f;
                boolean filled4 = i3 != 0 ? false : z;
                if ((i & 16) != 0) {
                    $dirty = $dirty2 & (-57345);
                    size2 = size4;
                    filled2 = filled4;
                    iconSize2 = MibotIcon.INSTANCE.m118getStandardD9Ej5fM();
                } else {
                    size2 = size4;
                    filled2 = filled4;
                    iconSize2 = f2;
                    $dirty = $dirty2;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 16) != 0) {
                    size2 = f;
                    filled2 = z;
                    iconSize2 = f2;
                    $dirty = $dirty2 & (-57345);
                } else {
                    size2 = f;
                    filled2 = z;
                    iconSize2 = f2;
                    $dirty = $dirty2;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(246352920, $dirty, -1, "com.openminis.app.mibot.design.IconChip (MibotUi.kt:317)");
            }
            if (filled2) {
                $composer3.startReplaceGroup(-304513681);
                ComposerKt.sourceInformation($composer3, "318@12529L11");
                jM157iconTintWaAFU9c = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                $composer3.startReplaceGroup(-304512506);
                ComposerKt.sourceInformation($composer3, "318@12588L10");
                jM157iconTintWaAFU9c = MibotTokens.INSTANCE.m157iconTintWaAFU9c($composer3, 6);
            }
            $composer3.endReplaceGroup();
            long tint = jM157iconTintWaAFU9c;
            LineGlyph line = MibotIcons.INSTANCE.lineFor(icon);
            float other$iv = Dp.constructor-impl(size2 * 0.3f);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(other$iv);
            Modifier modifier = Modifier.Companion;
            if (filled2) {
                f3 = size2;
            } else {
                int $this$dp$iv = Dp.compareTo-0680j_4(size2, Dp.constructor-impl(28));
                if ($this$dp$iv <= 0) {
                    f3 = size2;
                } else {
                    f3 = Dp.constructor-impl(28);
                }
            }
            Modifier modifier2 = SizeKt.size-3ABfNKs(modifier, f3);
            $composer3.startReplaceGroup(-304505417);
            ComposerKt.sourceInformation($composer3, "324@12862L6,324@12897L10");
            Modifier modifier3 = Modifier.Companion;
            if (filled2) {
                modifier3 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier3, shape), MibotTokens.INSTANCE.m160tileWaAFU9c($composer3, 6), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.m156hairlineWaAFU9c($composer3, 6), shape);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = modifier2.then(modifier3);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                modifier$iv$iv = modifier$iv;
                propagateMinConstraints$iv = false;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -722236919, "C:MibotUi.kt#42qne1");
                if (line != null) {
                    $composer3.startReplaceGroup(-854581500);
                    ComposerKt.sourceInformation($composer3, "327@13011L41");
                    MibotIconsKt.m121Glyph1WOgKVk(line, null, iconSize2, tint, false, null, $composer3, ($dirty >> 6) & 896, 50);
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                } else {
                    $composer3.startReplaceGroup(-722166767);
                    ComposerKt.sourceInformation($composer3, "328@13066L86");
                    $composer2 = $composer3;
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize2), tint, $composer2, ($dirty & 14) | 48, 0);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                filled3 = filled2;
                size3 = size2;
            } else {
                modifier$iv$iv = modifier$iv;
                propagateMinConstraints$iv = false;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -722236919, "C:MibotUi.kt#42qne1");
            if (line != null) {
                $composer3.startReplaceGroup(-854581500);
                ComposerKt.sourceInformation($composer3, "327@13011L41");
                MibotIconsKt.m121Glyph1WOgKVk(line, null, iconSize2, tint, false, null, $composer3, ($dirty >> 6) & 896, 50);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceGroup(-722166767);
                ComposerKt.sourceInformation($composer3, "328@13066L86");
                $composer2 = $composer3;
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize2), tint, $composer2, ($dirty & 14) | 48, 0);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            filled3 = filled2;
            size3 = size2;
        } else {
            $composer3.skipToGroupEnd();
            size3 = f;
            filled3 = z;
            iconSize2 = f2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final float f4 = size3;
            final boolean z2 = filled3;
            final float f5 = iconSize2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.IconChip_7njIho0$lambda$8(icon, color, f4, z2, f5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: lighten-8_81llA, reason: not valid java name */
    private static final long m183lighten8_81llA(long c) {
        return ColorKt.Color$default(Color.getRed-impl(c) + ((1.0f - Color.getRed-impl(c)) * 0.35f), Color.getGreen-impl(c) + ((1.0f - Color.getGreen-impl(c)) * 0.35f), Color.getBlue-impl(c) + ((1.0f - Color.getBlue-impl(c)) * 0.35f), 1.0f, (ColorSpace) null, 16, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0445  */
    /* JADX WARN: Code duplicated, block: B:164:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0508  */
    /* JADX WARN: Code duplicated, block: B:168:0x050c  */
    /* JADX WARN: Code duplicated, block: B:171:0x053a  */
    /* JADX WARN: Code duplicated, block: B:174:0x054d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0550  */
    /* JADX WARN: Code duplicated, block: B:179:0x064e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0654  */
    /* JADX WARN: Code duplicated, block: B:183:0x0658  */
    /* JADX WARN: Code duplicated, block: B:186:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:187:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:190:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:193:0x0759  */
    /* JADX WARN: Code duplicated, block: B:195:0x075f  */
    /* JADX WARN: Code duplicated, block: B:196:0x078d  */
    /* JADX WARN: Code duplicated, block: B:200:0x080f  */
    /* JADX INFO: renamed from: MibotRow-8r3B23s, reason: not valid java name */
    public static final void m180MibotRow8r3B23s(final String title, String subtitle, ImageVector icon, long color, Function0<Unit> function0, boolean showDivider, Function2<? super Composer, ? super Integer, Unit> function2, boolean chevron, Composer $composer, final int $changed, final int i) {
        String subtitle2;
        ImageVector icon2;
        long color2;
        Function0<Unit> function1;
        boolean showDivider2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        boolean chevron2;
        int $dirty;
        boolean showDivider3;
        String subtitle3;
        ImageVector icon3;
        long color3;
        Function0<Unit> function4;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        CompositionLocalMap localMap$iv$iv3;
        boolean z;
        int $dirty2;
        Composer $composer2;
        String str;
        int i2;
        Function2<? super Composer, ? super Integer, Unit> function5;
        float arg0$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(-1480117855);
        ComposerKt.sourceInformation($composer3, "C(MibotRow)P(6,5,2,1:c#ui.graphics.Color,3,4,7)351@13712L1704:MibotUi.kt#42qne1");
        int $dirty3 = $changed;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(title) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty3 |= 48;
            subtitle2 = subtitle;
        } else if (($changed & 48) == 0) {
            subtitle2 = subtitle;
            $dirty3 |= $composer3.changed(subtitle2) ? 32 : 16;
        } else {
            subtitle2 = subtitle;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty3 |= 384;
            icon2 = icon;
        } else if (($changed & 384) == 0) {
            icon2 = icon;
            $dirty3 |= $composer3.changed(icon2) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            icon2 = icon;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty3 |= 3072;
            color2 = color;
        } else if (($changed & 3072) == 0) {
            color2 = color;
            $dirty3 |= $composer3.changed(color2) ? 2048 : 1024;
        } else {
            color2 = color;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty3 |= 24576;
            function1 = function0;
        } else if (($changed & 24576) == 0) {
            function1 = function0;
            $dirty3 |= $composer3.changedInstance(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty3 |= 196608;
            showDivider2 = showDivider;
        } else if (($changed & 196608) == 0) {
            showDivider2 = showDivider;
            $dirty3 |= $composer3.changed(showDivider2) ? 131072 : 65536;
        } else {
            showDivider2 = showDivider;
        }
        int i8 = i & 64;
        if (i8 != 0) {
            $dirty3 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty3 |= ((i & AesGcmKeyCipher.TAG_BITS) == 0 && $composer3.changed(chevron)) ? 8388608 : 4194304;
        }
        if (($dirty3 & 4793491) == 4793490 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function5 = function2;
            chevron2 = chevron;
            showDivider3 = showDivider2;
            subtitle3 = subtitle2;
            icon3 = icon2;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if (i3 != 0) {
                    subtitle2 = null;
                }
                if (i4 != 0) {
                    icon2 = null;
                }
                if (i5 != 0) {
                    color2 = MibotTokens.INSTANCE.m139getBrick0d7_KjU();
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i7 != 0) {
                    showDivider2 = false;
                }
                function3 = i8 != 0 ? null : function2;
                if ((i & AesGcmKeyCipher.TAG_BITS) != 0) {
                    $dirty = $dirty3 & (-29360129);
                    chevron2 = function1 != null;
                    showDivider3 = showDivider2;
                    subtitle3 = subtitle2;
                    icon3 = icon2;
                    color3 = color2;
                    function4 = function1;
                } else {
                    chevron2 = chevron;
                    $dirty = $dirty3;
                    showDivider3 = showDivider2;
                    subtitle3 = subtitle2;
                    icon3 = icon2;
                    color3 = color2;
                    function4 = function1;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & AesGcmKeyCipher.TAG_BITS) != 0) {
                    function3 = function2;
                    chevron2 = chevron;
                    $dirty = $dirty3 & (-29360129);
                    showDivider3 = showDivider2;
                    subtitle3 = subtitle2;
                    icon3 = icon2;
                    color3 = color2;
                    function4 = function1;
                } else {
                    function3 = function2;
                    chevron2 = chevron;
                    $dirty = $dirty3;
                    showDivider3 = showDivider2;
                    subtitle3 = subtitle2;
                    icon3 = icon2;
                    color3 = color2;
                    function4 = function1;
                }
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1480117855, $dirty, -1, "com.openminis.app.mibot.design.MibotRow (MibotUi.kt:350)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -254732723, "C352@13729L1359:MibotUi.kt#42qne1");
            Function2<? super Composer, ? super Integer, Unit> function6 = function3;
            Modifier modifier = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MibotSpace.INSTANCE.m128getRowMinD9Ej5fM(), 0.0f, 2, (Object) null);
            Modifier modifier2 = Modifier.Companion;
            if (function4 != null) {
                modifier2 = ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, function4, 15, (Object) null);
            }
            Modifier modifierThen = modifier.then(modifier2);
            float arg0$iv2 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
            float other$iv = Dp.constructor-impl(2);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifierThen, Dp.constructor-impl(arg0$iv2 + other$iv), MibotSpace.INSTANCE.m129getSD9Ej5fM());
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv5;
                localMap$iv$iv = localMap$iv$iv5;
            } else {
                measurePolicy$iv = measurePolicy$iv5;
                localMap$iv$iv = localMap$iv$iv5;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((384 >> 6) & 112) | 6;
                RowScope $this$MibotRow_8r3B23s_u24lambda_u2411_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1018890384, "C364@14240L527:MibotUi.kt#42qne1");
                $composer3.startReplaceGroup(-1279794272);
                ComposerKt.sourceInformation($composer3, "361@14139L21,362@14177L36");
                if (icon3 != null) {
                    m179IconChip7njIho0(icon3, color3, 0.0f, false, 0.0f, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112), 28);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m127getMD9Ej5fM()), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv3 = RowScope.weight$default($this$MibotRow_8r3B23s_u24lambda_u2411_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv3 = localMap$iv$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i14 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -353369363, "C365@14411L11,365@14286L195:MibotUi.kt#42qne1");
                    z = false;
                    $dirty2 = $dirty;
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m163getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m164getBodyLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680, 3126, 119762);
                    $composer3.startReplaceGroup(1928270210);
                    ComposerKt.sourceInformation($composer3, "367@14658L11,367@14551L184");
                    str = subtitle3;
                    if (str != null || str.length() == 0) {
                        z = true;
                    }
                    if (!z) {
                        TextKt.Text--4IGK_g(subtitle3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m171getSecondaryLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 3126, 119794);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1279772615);
                    ComposerKt.sourceInformation($composer3, "371@14820L36,372@14873L10");
                    if (function6 != null) {
                        i2 = 6;
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m129getSD9Ej5fM()), $composer3, 6);
                        function6.invoke($composer3, Integer.valueOf(($dirty2 >> 18) & 14));
                    } else {
                        i2 = 6;
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1279768404);
                    ComposerKt.sourceInformation($composer3, "375@15016L11,375@14941L123");
                    if (chevron2) {
                        MibotIconsKt.m121Glyph1WOgKVk(LineIcons.INSTANCE.getChevronRight(), null, MibotIcon.INSTANCE.m117getSmallD9Ej5fM(), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), false, null, $composer3, 384, 50);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1393648098);
                    ComposerKt.sourceInformation($composer3, "382@15375L10,379@15128L272");
                    if (showDivider3) {
                        Modifier modifier3 = Modifier.Companion;
                        if (icon3 != null) {
                            float arg0$iv3 = Dp.constructor-impl(28);
                            float arg0$iv4 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                            float arg0$iv5 = Dp.constructor-impl(arg0$iv3 + Dp.constructor-impl(2 * arg0$iv4));
                            float other$iv2 = Dp.constructor-impl(2);
                            arg0$iv = Dp.constructor-impl(arg0$iv5 + other$iv2);
                        } else {
                            float arg0$iv6 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                            float other$iv3 = Dp.constructor-impl(2);
                            arg0$iv = Dp.constructor-impl(arg0$iv6 + other$iv3);
                        }
                        float arg0$iv7 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                        float other$iv4 = Dp.constructor-impl(2);
                        DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(modifier3, arg0$iv, 0.0f, Dp.constructor-impl(arg0$iv7 + other$iv4), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.m156hairlineWaAFU9c($composer3, i2), $composer3, 48, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function6;
                    color2 = color3;
                    function1 = function4;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i15 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -353369363, "C365@14411L11,365@14286L195:MibotUi.kt#42qne1");
                z = false;
                $dirty2 = $dirty;
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m163getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m164getBodyLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680, 3126, 119762);
                $composer3.startReplaceGroup(1928270210);
                ComposerKt.sourceInformation($composer3, "367@14658L11,367@14551L184");
                str = subtitle3;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    TextKt.Text--4IGK_g(subtitle3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m171getSecondaryLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 3126, 119794);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1279772615);
                ComposerKt.sourceInformation($composer3, "371@14820L36,372@14873L10");
                if (function6 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m129getSD9Ej5fM()), $composer3, 6);
                    function6.invoke($composer3, Integer.valueOf(($dirty2 >> 18) & 14));
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1279768404);
                ComposerKt.sourceInformation($composer3, "375@15016L11,375@14941L123");
                if (chevron2) {
                    MibotIconsKt.m121Glyph1WOgKVk(LineIcons.INSTANCE.getChevronRight(), null, MibotIcon.INSTANCE.m117getSmallD9Ej5fM(), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), false, null, $composer3, 384, 50);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1393648098);
                ComposerKt.sourceInformation($composer3, "382@15375L10,379@15128L272");
                if (showDivider3) {
                    Modifier modifier4 = Modifier.Companion;
                    if (icon3 != null) {
                        float arg0$iv8 = Dp.constructor-impl(28);
                        float arg0$iv9 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                        float arg0$iv10 = Dp.constructor-impl(arg0$iv8 + Dp.constructor-impl(2 * arg0$iv9));
                        float other$iv5 = Dp.constructor-impl(2);
                        arg0$iv = Dp.constructor-impl(arg0$iv10 + other$iv5);
                    } else {
                        float arg0$iv11 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                        float other$iv6 = Dp.constructor-impl(2);
                        arg0$iv = Dp.constructor-impl(arg0$iv11 + other$iv6);
                    }
                    float arg0$iv12 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                    float other$iv7 = Dp.constructor-impl(2);
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(modifier4, arg0$iv, 0.0f, Dp.constructor-impl(arg0$iv12 + other$iv7), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.m156hairlineWaAFU9c($composer3, i2), $composer3, 48, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function6;
                color2 = color3;
                function1 = function4;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i18 = ((384 >> 6) & 112) | 6;
            RowScope $this$MibotRow_8r3B23s_u24lambda_u2411_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1018890384, "C364@14240L527:MibotUi.kt#42qne1");
            $composer3.startReplaceGroup(-1279794272);
            ComposerKt.sourceInformation($composer3, "361@14139L21,362@14177L36");
            if (icon3 != null) {
                m179IconChip7njIho0(icon3, color3, 0.0f, false, 0.0f, $composer3, (($dirty >> 6) & 14) | (($dirty >> 6) & 112), 28);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m127getMD9Ej5fM()), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv4 = RowScope.weight$default($this$MibotRow_8r3B23s_u24lambda_u2411_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv3 = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                int i110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -353369363, "C365@14411L11,365@14286L195:MibotUi.kt#42qne1");
                z = false;
                $dirty2 = $dirty;
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m163getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m164getBodyLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680, 3126, 119762);
                $composer3.startReplaceGroup(1928270210);
                ComposerKt.sourceInformation($composer3, "367@14658L11,367@14551L184");
                str = subtitle3;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (!z) {
                    TextKt.Text--4IGK_g(subtitle3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m171getSecondaryLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 3126, 119794);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1279772615);
                ComposerKt.sourceInformation($composer3, "371@14820L36,372@14873L10");
                if (function6 != null) {
                    i2 = 6;
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m129getSD9Ej5fM()), $composer3, 6);
                    function6.invoke($composer3, Integer.valueOf(($dirty2 >> 18) & 14));
                } else {
                    i2 = 6;
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1279768404);
                ComposerKt.sourceInformation($composer3, "375@15016L11,375@14941L123");
                if (chevron2) {
                    MibotIconsKt.m121Glyph1WOgKVk(LineIcons.INSTANCE.getChevronRight(), null, MibotIcon.INSTANCE.m117getSmallD9Ej5fM(), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), false, null, $composer3, 384, 50);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1393648098);
                ComposerKt.sourceInformation($composer3, "382@15375L10,379@15128L272");
                if (showDivider3) {
                    Modifier modifier5 = Modifier.Companion;
                    if (icon3 != null) {
                        float arg0$iv13 = Dp.constructor-impl(28);
                        float arg0$iv14 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                        float arg0$iv15 = Dp.constructor-impl(arg0$iv13 + Dp.constructor-impl(2 * arg0$iv14));
                        float other$iv8 = Dp.constructor-impl(2);
                        arg0$iv = Dp.constructor-impl(arg0$iv15 + other$iv8);
                    } else {
                        float arg0$iv16 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                        float other$iv9 = Dp.constructor-impl(2);
                        arg0$iv = Dp.constructor-impl(arg0$iv16 + other$iv9);
                    }
                    float arg0$iv17 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                    float other$iv10 = Dp.constructor-impl(2);
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(modifier5, arg0$iv, 0.0f, Dp.constructor-impl(arg0$iv17 + other$iv10), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.m156hairlineWaAFU9c($composer3, i2), $composer3, 48, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function6;
                color2 = color3;
                function1 = function4;
            } else {
                measurePolicy$iv3 = measurePolicy$iv2;
                localMap$iv$iv3 = localMap$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i111 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            int i112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -353369363, "C365@14411L11,365@14286L195:MibotUi.kt#42qne1");
            z = false;
            $dirty2 = $dirty;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m163getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m164getBodyLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680, 3126, 119762);
            $composer3.startReplaceGroup(1928270210);
            ComposerKt.sourceInformation($composer3, "367@14658L11,367@14551L184");
            str = subtitle3;
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                TextKt.Text--4IGK_g(subtitle3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m171getSecondaryLineXSAIIZE(), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 3126, 119794);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1279772615);
            ComposerKt.sourceInformation($composer3, "371@14820L36,372@14873L10");
            if (function6 != null) {
                i2 = 6;
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.m129getSD9Ej5fM()), $composer3, 6);
                function6.invoke($composer3, Integer.valueOf(($dirty2 >> 18) & 14));
            } else {
                i2 = 6;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1279768404);
            ComposerKt.sourceInformation($composer3, "375@15016L11,375@14941L123");
            if (chevron2) {
                MibotIconsKt.m121Glyph1WOgKVk(LineIcons.INSTANCE.getChevronRight(), null, MibotIcon.INSTANCE.m117getSmallD9Ej5fM(), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), false, null, $composer3, 384, 50);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1393648098);
            ComposerKt.sourceInformation($composer3, "382@15375L10,379@15128L272");
            if (showDivider3) {
                Modifier modifier6 = Modifier.Companion;
                if (icon3 != null) {
                    float arg0$iv18 = Dp.constructor-impl(28);
                    float arg0$iv19 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                    float arg0$iv110 = Dp.constructor-impl(arg0$iv18 + Dp.constructor-impl(2 * arg0$iv19));
                    float other$iv11 = Dp.constructor-impl(2);
                    arg0$iv = Dp.constructor-impl(arg0$iv110 + other$iv11);
                } else {
                    float arg0$iv111 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                    float other$iv12 = Dp.constructor-impl(2);
                    arg0$iv = Dp.constructor-impl(arg0$iv111 + other$iv12);
                }
                float arg0$iv112 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
                float other$iv13 = Dp.constructor-impl(2);
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(modifier6, arg0$iv, 0.0f, Dp.constructor-impl(arg0$iv112 + other$iv13), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d), MibotTokens.INSTANCE.m156hairlineWaAFU9c($composer3, i2), $composer3, 48, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function6;
            color2 = color3;
            function1 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = subtitle3;
            final ImageVector imageVector = icon3;
            final long j = color2;
            final Function0<Unit> function7 = function1;
            final boolean z2 = showDivider3;
            final Function2<? super Composer, ? super Integer, Unit> function8 = function5;
            final boolean z3 = chevron2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotRow_8r3B23s$lambda$12(title, str2, imageVector, j, function7, z2, function8, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.design.MibotUiKt$MibotGrid$1, reason: invalid class name */
    /* JADX INFO: compiled from: MibotUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ int $columns;
        final /* synthetic */ List<MibotGridItem> $items;

        AnonymousClass1(List<MibotGridItem> list, int i) {
            this.$items = list;
            this.$columns = i;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0195  */
        /* JADX WARN: Code duplicated, block: B:42:0x02a3  */
        /* JADX WARN: Code duplicated, block: B:45:0x02af  */
        /* JADX WARN: Code duplicated, block: B:46:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:58:0x0419 A[LOOP:2: B:57:0x0417->B:58:0x0419, LOOP_END] */
        public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            int $changed2;
            RowScope $this$invoke_u24lambda_u246_u24lambda_u245;
            List $this$forEach$iv;
            int $i$f$forEach;
            int size;
            int i;
            boolean invalid$iv;
            Object it$iv;
            int compositeKeyHash$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            Composer composer = $composer;
            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation(composer, "C*395@15841L1150:MibotUi.kt#42qne1");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1038914877, $changed, -1, "com.openminis.app.mibot.design.MibotGrid.<anonymous> (MibotUi.kt:394)");
                }
                Iterable $this$forEach$iv2 = CollectionsKt.chunked(this.$items, this.$columns);
                int i2 = this.$columns;
                int $i$f$forEach2 = 0;
                Iterator it = $this$forEach$iv2.iterator();
                while (it.hasNext()) {
                    Object element$iv = it.next();
                    List rowItems = (List) element$iv;
                    int i3 = 0;
                    Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Iterable $this$forEach$iv3 = $this$forEach$iv2;
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $i$f$forEach3 = $i$f$forEach2;
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    Iterator it2 = it;
                    String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        composer.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        Object objRememberedValue = $this$Layout_u24lambda_u240$iv$iv2.rememberedValue();
                        Object element$iv2 = Integer.valueOf(compositeKeyHash$iv$iv2);
                        if (!Intrinsics.areEqual(objRememberedValue, element$iv2)) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        $changed2 = ((6 >> 6) & 112) | 6;
                        $this$invoke_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -2130925205, "C:MibotUi.kt#42qne1");
                        $composer.startReplaceGroup(-1315665313);
                        ComposerKt.sourceInformation($composer, "*403@16236L35,397@15935L944");
                        $this$forEach$iv = rowItems;
                        $i$f$forEach = 0;
                        for (Object element$iv3 : $this$forEach$iv) {
                            Iterable $this$forEach$iv4 = $this$forEach$iv;
                            final MibotGridItem item = (MibotGridItem) element$iv3;
                            int $i$f$forEach4 = $i$f$forEach;
                            int $changed3 = $changed2;
                            int i5 = i3;
                            Modifier modifier$iv2 = modifier$iv;
                            Arrangement.Horizontal horizontalArrangement$iv2 = horizontalArrangement$iv;
                            Modifier modifier = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), MibotRadius.INSTANCE.getRowShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, item.getOnClick(), 15, (Object) null), 0.0f, MibotSpace.INSTANCE.m129getSD9Ej5fM(), 1, (Object) null);
                            $composer.startReplaceGroup(33073273);
                            ComposerKt.sourceInformation($composer, "CC(remember):MibotUi.kt#9igjgp");
                            invalid$iv = $composer.changed(item);
                            it$iv = $composer.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.mibot.design.MibotUiKt$MibotGrid$1$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return MibotUiKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$3$lambda$1$lambda$0(item, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv3 = SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null);
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv2 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            String str3 = str;
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            Alignment.Vertical verticalAlignment$iv2 = verticalAlignment$iv;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                $composer.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                                $composer.useNode();
                            }
                            String str4 = str2;
                            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i7 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -265586462, "C406@16397L73,407@16495L29,411@16705L11,408@16549L308:MibotUi.kt#42qne1");
                            MibotUiKt.m179IconChip7njIho0(item.getIcon(), item.m112getColor0d7_KjU(), MibotIcon.INSTANCE.m114getGridChipD9Ej5fM(), true, 0.0f, $composer, 3456, 16);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                            TextKt.Text--4IGK_g(item.getLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            modifier$iv = modifier$iv2;
                            $this$forEach$iv = $this$forEach$iv4;
                            $i$f$forEach = $i$f$forEach4;
                            $changed2 = $changed3;
                            i3 = i5;
                            horizontalArrangement$iv = horizontalArrangement$iv2;
                            str = str3;
                            str2 = str4;
                            verticalAlignment$iv = verticalAlignment$iv2;
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1315633706);
                        ComposerKt.sourceInformation($composer, "*417@16948L27");
                        size = i2 - rowItems.size();
                        for (i = 0; i < size; i++) {
                            SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        composer = $composer;
                        $this$forEach$iv2 = $this$forEach$iv3;
                        $i$f$forEach2 = $i$f$forEach3;
                        it = it2;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    $changed2 = ((6 >> 6) & 112) | 6;
                    $this$invoke_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -2130925205, "C:MibotUi.kt#42qne1");
                    $composer.startReplaceGroup(-1315665313);
                    ComposerKt.sourceInformation($composer, "*403@16236L35,397@15935L944");
                    $this$forEach$iv = rowItems;
                    $i$f$forEach = 0;
                    while (r30.hasNext()) {
                        Iterable $this$forEach$iv5 = $this$forEach$iv;
                        final MibotGridItem item2 = (MibotGridItem) element$iv3;
                        int $i$f$forEach5 = $i$f$forEach;
                        int $changed4 = $changed2;
                        int i9 = i3;
                        Modifier modifier$iv4 = modifier$iv;
                        Arrangement.Horizontal horizontalArrangement$iv3 = horizontalArrangement$iv;
                        Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), MibotRadius.INSTANCE.getRowShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, item2.getOnClick(), 15, (Object) null), 0.0f, MibotSpace.INSTANCE.m129getSD9Ej5fM(), 1, (Object) null);
                        $composer.startReplaceGroup(33073273);
                        ComposerKt.sourceInformation($composer, "CC(remember):MibotUi.kt#9igjgp");
                        invalid$iv = $composer.changed(item2);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.design.MibotUiKt$MibotGrid$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return MibotUiKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$3$lambda$1$lambda$0(item2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                        $composer.endReplaceGroup();
                        Modifier modifier$iv5 = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) it$iv, 1, (Object) null);
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        String str5 = str;
                        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        Alignment.Vertical verticalAlignment$iv3 = verticalAlignment$iv;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv3 = factory$iv$iv$iv2;
                            $composer.createNode(factory$iv$iv$iv3);
                        } else {
                            factory$iv$iv$iv3 = factory$iv$iv$iv2;
                            $composer.useNode();
                        }
                        String str6 = str2;
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i11 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -265586462, "C406@16397L73,407@16495L29,411@16705L11,408@16549L308:MibotUi.kt#42qne1");
                        MibotUiKt.m179IconChip7njIho0(item2.getIcon(), item2.m112getColor0d7_KjU(), MibotIcon.INSTANCE.m114getGridChipD9Ej5fM(), true, 0.0f, $composer, 3456, 16);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                        TextKt.Text--4IGK_g(item2.getLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.m170getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        modifier$iv = modifier$iv4;
                        $this$forEach$iv = $this$forEach$iv5;
                        $i$f$forEach = $i$f$forEach5;
                        $changed2 = $changed4;
                        i3 = i9;
                        horizontalArrangement$iv = horizontalArrangement$iv3;
                        str = str5;
                        str2 = str6;
                        verticalAlignment$iv = verticalAlignment$iv3;
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1315633706);
                    ComposerKt.sourceInformation($composer, "*417@16948L27");
                    size = i2 - rowItems.size();
                    while (i < size) {
                        SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    composer = $composer;
                    $this$forEach$iv2 = $this$forEach$iv3;
                    $i$f$forEach2 = $i$f$forEach3;
                    it = it2;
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
        public static final Unit invoke$lambda$6$lambda$5$lambda$3$lambda$1$lambda$0(MibotGridItem $item, SemanticsPropertyReceiver $this$semantics) {
            Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
            SemanticsPropertiesKt.setContentDescription($this$semantics, $item.getLabel());
            return Unit.INSTANCE;
        }
    }

    public static final void MibotGrid(final List<MibotGridItem> list, final int columns, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(list, "items");
        Composer $composer2 = $composer.startRestartGroup(-876902630);
        ComposerKt.sourceInformation($composer2, "C(MibotGrid)P(1)393@15774L1233,393@15686L1321:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(columns) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                columns = 4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-876902630, $dirty2, -1, "com.openminis.app.mibot.design.MibotGrid (MibotUi.kt:392)");
            }
            MibotCard(null, null, PaddingKt.PaddingValues-YgX7TsA(MibotSpace.INSTANCE.m133getXSD9Ej5fM(), MibotSpace.INSTANCE.m129getSD9Ej5fM()), ComposableLambdaKt.rememberComposableLambda(1038914877, true, new AnonymousClass1(list, columns), $composer2, 54), $composer2, 3072, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotGrid$lambda$13(list, columns, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void StatusChip(final String text, final ChipKind kind, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        long c;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Composer $composer3 = $composer.startRestartGroup(-1873627917);
        ComposerKt.sourceInformation($composer3, "C(StatusChip)P(1)435@17534L7,436@17546L342:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(kind) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1873627917, $dirty2, -1, "com.openminis.app.mibot.design.StatusChip (MibotUi.kt:427)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                    $composer3.startReplaceGroup(1660233374);
                    ComposerKt.sourceInformation($composer3, "429@17273L9");
                    long jM158okColorWaAFU9c = MibotTokens.INSTANCE.m158okColorWaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    c = jM158okColorWaAFU9c;
                    break;
                case 2:
                    $composer3.startReplaceGroup(1660234880);
                    ComposerKt.sourceInformation($composer3, "430@17320L11");
                    long jM162warnColorWaAFU9c = MibotTokens.INSTANCE.m162warnColorWaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    c = jM162warnColorWaAFU9c;
                    break;
                case 3:
                    $composer3.startReplaceGroup(1660236415);
                    ComposerKt.sourceInformation($composer3, "431@17368L10");
                    long jM136errColorWaAFU9c = MibotTokens.INSTANCE.m136errColorWaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    c = jM136errColorWaAFU9c;
                    break;
                case ShellService.START_OK_COLD_IGNORED /* 4 */:
                    $composer3.startReplaceGroup(1660238013);
                    ComposerKt.sourceInformation($composer3, "432@17418L8");
                    long jM134accentWaAFU9c = MibotTokens.INSTANCE.m134accentWaAFU9c($composer3, 6);
                    $composer3.endReplaceGroup();
                    c = jM134accentWaAFU9c;
                    break;
                case ShellService.START_UNRESOLVED /* 5 */:
                    $composer3.startReplaceGroup(1660240037);
                    ComposerKt.sourceInformation($composer3, "433@17469L11");
                    long j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    c = j;
                    break;
                default:
                    $composer3.startReplaceGroup(1660232076);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            CompositionLocal this_$iv = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean dark = ((Boolean) objConsume).booleanValue();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(c, dark ? 0.16f : 0.11f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(2)), c, MibotType.INSTANCE.m166getCaptionXSAIIZE(), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199680, 3072, 122832);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.StatusChip$lambda$14(text, kind, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x037c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0381  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ec  */
    public static final void MibotButton(final String text, final Function0<Unit> function0, Modifier modifier, boolean enabled, boolean tonal, boolean compact, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        boolean tonal2;
        boolean compact2;
        boolean enabled2;
        long bg;
        long j;
        Alignment contentAlignment$iv;
        MibotType mibotType;
        long jM165getButtonXSAIIZE;
        Composer $composer2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer3 = $composer.startRestartGroup(1228667157);
        ComposerKt.sourceInformation($composer3, "C(MibotButton)P(4,3,2,1,5)456@18335L8,467@18717L696:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : AesGcmKeyCipher.TAG_BITS;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            z = enabled;
        } else if (($changed & 3072) == 0) {
            z = enabled;
            $dirty |= $composer3.changed(z) ? 2048 : 1024;
        } else {
            z = enabled;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= 24576;
            tonal2 = tonal;
        } else if (($changed & 24576) == 0) {
            tonal2 = tonal;
            $dirty |= $composer3.changed(tonal2) ? 16384 : 8192;
        } else {
            tonal2 = tonal;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= 196608;
            compact2 = compact;
        } else if (($changed & 196608) == 0) {
            compact2 = compact;
            $dirty |= $composer3.changed(compact2) ? 131072 : 65536;
        } else {
            compact2 = compact;
        }
        if (($dirty & 74899) != 74898 || !$composer3.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            enabled2 = i3 != 0 ? true : z;
            boolean tonal3 = i4 != 0 ? false : tonal2;
            boolean compact3 = i5 != 0 ? false : compact2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1228667157, $dirty, -1, "com.openminis.app.mibot.design.MibotButton (MibotUi.kt:455)");
            }
            long accent = MibotTokens.INSTANCE.m134accentWaAFU9c($composer3, 6);
            if (!enabled2) {
                $composer3.startReplaceGroup(-769372071);
                ComposerKt.sourceInformation($composer3, "458@18398L11");
                long j2 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer3.endReplaceGroup();
                bg = j2;
            } else if (tonal3) {
                $composer3.startReplaceGroup(-769370515);
                ComposerKt.sourceInformation($composer3, "459@18469L7");
                long jM161tonalWaAFU9c = MibotTokens.INSTANCE.m161tonalWaAFU9c($composer3, 6);
                $composer3.endReplaceGroup();
                bg = jM161tonalWaAFU9c;
            } else {
                $composer3.startReplaceGroup(-769369748);
                $composer3.endReplaceGroup();
                bg = accent;
            }
            if (!enabled2) {
                $composer3.startReplaceGroup(-769366887);
                ComposerKt.sourceInformation($composer3, "463@18560L11");
                j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer3.endReplaceGroup();
            } else if (tonal3) {
                $composer3.startReplaceGroup(-769364881);
                ComposerKt.sourceInformation($composer3, "464@18633L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-769363217);
                ComposerKt.sourceInformation($composer3, "465@18685L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnPrimary-0d7_KjU();
                $composer3.endReplaceGroup();
            }
            int $dirty2 = $dirty;
            long fg = j;
            MibotSpace mibotSpace = MibotSpace.INSTANCE;
            Modifier modifier5 = SizeKt.heightIn-VpY3zN4$default(modifier4, compact3 ? mibotSpace.m129getSD9Ej5fM() : mibotSpace.m125getButtonMinD9Ej5fM(), 0.0f, 2, (Object) null);
            $composer3.startReplaceGroup(-769358046);
            ComposerKt.sourceInformation($composer3, "471@18886L25");
            Modifier modifier6 = (tonal3 && enabled2) ? FrostKt.frosted-vM50KUM(Modifier.Companion, MibotRadius.INSTANCE.getPill(), (FrostLevel) null, false, 0.0f, (HazeState) null, 0L, $composer3, 54, 62) : BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, MibotRadius.INSTANCE.getPill()), bg, (Shape) null, 2, (Object) null);
            $composer3.endReplaceGroup();
            Modifier modifierThen = modifier5.then(modifier6).then(enabled2 ? ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null) : Modifier.Companion);
            MibotSpace mibotSpace2 = MibotSpace.INSTANCE;
            float fM127getMD9Ej5fM = compact3 ? mibotSpace2.m127getMD9Ej5fM() : mibotSpace2.m126getLD9Ej5fM();
            MibotSpace mibotSpace3 = MibotSpace.INSTANCE;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifierThen, fM127getMD9Ej5fM, compact3 ? mibotSpace3.m133getXSD9Ej5fM() : mibotSpace3.m129getSD9Ej5fM());
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                contentAlignment$iv = contentAlignment$iv2;
            } else {
                contentAlignment$iv = contentAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -394455044, "C478@19277L130:MibotUi.kt#42qne1");
                mibotType = MibotType.INSTANCE;
                if (compact3) {
                    jM165getButtonXSAIIZE = mibotType.m166getCaptionXSAIIZE();
                } else {
                    jM165getButtonXSAIIZE = mibotType.m165getButtonXSAIIZE();
                }
                $composer2 = $composer3;
                modifier3 = modifier4;
                TextKt.Text--4IGK_g(text, (Modifier) null, fg, jM165getButtonXSAIIZE, (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 196608, 3072, 122834);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                tonal2 = tonal3;
                compact2 = compact3;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -394455044, "C478@19277L130:MibotUi.kt#42qne1");
            mibotType = MibotType.INSTANCE;
            if (compact3) {
                jM165getButtonXSAIIZE = mibotType.m166getCaptionXSAIIZE();
            } else {
                jM165getButtonXSAIIZE = mibotType.m165getButtonXSAIIZE();
            }
            $composer2 = $composer3;
            modifier3 = modifier4;
            TextKt.Text--4IGK_g(text, (Modifier) null, fg, jM165getButtonXSAIIZE, (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 196608, 3072, 122834);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tonal2 = tonal3;
            compact2 = compact3;
        } else {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            enabled2 = z;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            final boolean z2 = enabled2;
            final boolean z3 = tonal2;
            final boolean z4 = compact2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotButton$lambda$16(text, function0, modifier7, z2, z3, z4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotFootnote(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-816151600);
        ComposerKt.sourceInformation($composer3, "C(MibotFootnote)489@19735L11,485@19507L291:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-816151600, $dirty2, -1, "com.openminis.app.mibot.design.MibotFootnote (MibotUi.kt:484)");
            }
            Modifier modifier = Modifier.Companion;
            float arg0$iv = MibotSpace.INSTANCE.m130getScreenD9Ej5fM();
            float other$iv = MibotSpace.INSTANCE.m127getMD9Ej5fM();
            float f = Dp.constructor-impl(arg0$iv + other$iv);
            float arg0$iv2 = MibotSpace.INSTANCE.m130getScreenD9Ej5fM();
            float other$iv2 = MibotSpace.INSTANCE.m127getMD9Ej5fM();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, PaddingKt.padding-qDBjuR0$default(modifier, f, MibotSpace.INSTANCE.m129getSD9Ej5fM(), Dp.constructor-impl(arg0$iv2 + other$iv2), 0.0f, 8, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.m167getFootnoteXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072, 6, 130032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotFootnote$lambda$17(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: MibotSpacer-kHDZbjc, reason: not valid java name */
    public static final void m182MibotSpacerkHDZbjc(final float h, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(-1538782401);
        ComposerKt.sourceInformation($composer2, "C(MibotSpacer)P(0:c#ui.unit.Dp)495@19847L26:MibotUi.kt#42qne1");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(h) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                h = Dp.constructor-impl(12);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538782401, $dirty, -1, "com.openminis.app.mibot.design.MibotSpacer (MibotUi.kt:495)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, h), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotSpacer_kHDZbjc$lambda$18(h, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MibotFilterChips(final List<String> list, final String selected, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        long jM134accentWaAFU9c;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(1721450858);
        ComposerKt.sourceInformation($composer2, "C(MibotFilterChips)P(1,2)503@20095L24,500@20032L1007:MibotUi.kt#42qne1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : AesGcmKeyCipher.TAG_BITS;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1721450858, $dirty, -1, "com.openminis.app.mibot.design.MibotFilterChips (MibotUi.kt:499)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(horizontalScrollCompat(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer2, 6), MibotSpace.INSTANCE.m130getScreenD9Ej5fM(), MibotSpace.INSTANCE.m133getXSD9Ej5fM());
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            int $changed$iv = 48;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1174605876, "C:MibotUi.kt#42qne1");
            $composer2.startReplaceGroup(-1070487897);
            ComposerKt.sourceInformation($composer2, "*512@20435L94,514@20699L17,509@20351L672");
            List<String> $this$forEach$iv = list;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String opt = (String) element$iv;
                boolean sel = Intrinsics.areEqual(opt, selected);
                Modifier modifier = Modifier.Companion;
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                int $i$f$forEach2 = $i$f$forEach;
                $composer2.startReplaceGroup(-1070482512);
                ComposerKt.sourceInformation($composer2, "512@20495L10");
                long jM159selectedWaAFU9c = sel ? MibotTokens.INSTANCE.m159selectedWaAFU9c($composer2, 6) : Color.Companion.getTransparent-0d7_KjU();
                $composer2.endReplaceGroup();
                Modifier modifier2 = FrostKt.frosted-vM50KUM(modifier, shapeRoundedCornerShape, (FrostLevel) null, false, 0.0f, (HazeState) null, jM159selectedWaAFU9c, $composer2, 6, 30);
                $composer2.startReplaceGroup(-1070479832);
                ComposerKt.sourceInformation($composer2, "513@20599L8");
                Modifier modifier3 = sel ? BorderKt.border-xT4_qwU(Modifier.Companion, Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MibotTokens.INSTANCE.m134accentWaAFU9c($composer2, 6), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)) : Modifier.Companion;
                $composer2.endReplaceGroup();
                Modifier modifierThen = modifier2.then(modifier3);
                $composer2.startReplaceGroup(1712362154);
                ComposerKt.sourceInformation($composer2, "CC(remember):MibotUi.kt#9igjgp");
                boolean invalid$iv = (($dirty & 896) == 256) | $composer2.changed(opt);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return MibotUiKt.MibotFilterChips$lambda$22$lambda$21$lambda$20$lambda$19(function1, opt);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier4 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierThen, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), MibotSpace.INSTANCE.m127getMD9Ej5fM(), Dp.constructor-impl(5));
                if (sel) {
                    $composer2.startReplaceGroup(1712366529);
                    ComposerKt.sourceInformation($composer2, "516@20836L8");
                    jM134accentWaAFU9c = MibotTokens.INSTANCE.m134accentWaAFU9c($composer2, 6);
                } else {
                    $composer2.startReplaceGroup(1712367810);
                    ComposerKt.sourceInformation($composer2, "516@20864L11");
                    jM134accentWaAFU9c = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                }
                $composer2.endReplaceGroup();
                long j = jM134accentWaAFU9c;
                MibotType mibotType = MibotType.INSTANCE;
                TextKt.Text--4IGK_g(opt, modifier4, j, MibotType.INSTANCE.m172getSectionXSAIIZE(), (FontStyle) null, sel ? mibotType.getSemi() : mibotType.getRegular(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131024);
                $dirty = $dirty;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv;
                $changed$iv = $changed$iv;
                i2 = i2;
                $changed2 = $changed2;
                measurePolicy$iv = measurePolicy$iv;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.design.MibotUiKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return MibotUiKt.MibotFilterChips$lambda$23(list, selected, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotFilterChips$lambda$22$lambda$21$lambda$20$lambda$19(Function1 $onSelect, String $opt) {
        $onSelect.invoke($opt);
        return Unit.INSTANCE;
    }

    private static final Modifier horizontalScrollCompat(Modifier $this$horizontalScrollCompat, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-685056051);
        ComposerKt.sourceInformation($composer, "C(horizontalScrollCompat)526@21153L21:MibotUi.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-685056051, $changed, -1, "com.openminis.app.mibot.design.horizontalScrollCompat (MibotUi.kt:526)");
        }
        Modifier modifierThen = $this$horizontalScrollCompat.then(ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return modifierThen;
    }
}
