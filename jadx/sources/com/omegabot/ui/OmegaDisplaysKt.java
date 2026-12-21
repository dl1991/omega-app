package com.omegabot.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.ArrowBackKt;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.CloseKt;
import androidx.compose.material.icons.outlined.PhoneAndroidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.tool.ToolGroups;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.MinisApp;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.mikova.vd.MikovaVdController;
import com.openminis.app.mikova.vd.VdBackend;
import com.openminis.app.mikova.vd.VdScreen;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OmegaDisplays.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001aa\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0003¢\u0006\u0002\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!H\u0003¢\u0006\u0002\u0010\"\u001a\u001b\u0010#\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0003¢\u0006\u0002\u0010%¨\u0006&²\u0006\f\u0010'\u001a\u0004\u0018\u00010(X\u008a\u0084\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002²\u0006\u0012\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u0084\u0002²\u0006\n\u00101\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"loadLaunchableApps", "", "Lcom/omegabot/ui/LaunchableApp;", "ctx", "Landroid/content/Context;", "AppIcon", "", "pkg", "", "size", "", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;II)V", "OmegaDisplaysTab", "nav", "Landroidx/navigation/NavController;", "(Landroidx/navigation/NavController;Landroidx/compose/runtime/Composer;I)V", "ScreenCard", "sc", "Lcom/openminis/app/mikova/vd/VdScreen;", UiStates.EXPANDED, "", "onToggle", "Lkotlin/Function0;", "onTap", "Lkotlin/Function2;", "", "onBack", "onClose", "(Lcom/openminis/app/mikova/vd/VdScreen;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Preview", "frame", "Landroid/graphics/Bitmap;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroid/graphics/Bitmap;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "DeviceCommandBox", "onOpenVoiceTest", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "icon", "Landroidx/compose/ui/graphics/ImageBitmap;", ToolGroups.SCREENS, Routes.SHIZUKU, "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "shellUp", "picker", "helperState", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "apps", "text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaDisplaysKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppIcon$lambda$7(String str, int i, int i2, int i3, Composer composer, int i4) {
        AppIcon(str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceCommandBox$lambda$52(Function0 function0, int i, Composer composer, int i2) {
        DeviceCommandBox(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDisplaysTab$lambda$40(NavController navController, int i, Composer composer, int i2) {
        OmegaDisplaysTab(navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDisplaysTab$lambda$9(NavController navController, int i, Composer composer, int i2) {
        OmegaDisplaysTab(navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$44(Bitmap bitmap, Modifier modifier, int i, Composer composer, int i2) {
        Preview(bitmap, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenCard$lambda$42(VdScreen vdScreen, boolean z, Function0 function0, Function2 function2, Function0 function1, Function0 function3, int i, Composer composer, int i2) {
        ScreenCard(vdScreen, z, function0, function2, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<LaunchableApp> loadLaunchableApps(Context ctx) {
        Object objM13175constructorimpl;
        String pkg;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        PackageManager pm = ctx.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(intent, "addCategory(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(pm.queryIntentActivities(intent, 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        Iterable $this$mapNotNull$iv = (Iterable) objM13175constructorimpl;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ResolveInfo ri = (ResolveInfo) element$iv$iv$iv;
            ActivityInfo activityInfo = ri.activityInfo;
            LaunchableApp launchableApp = null;
            if (activityInfo != null && (pkg = activityInfo.packageName) != null && !Intrinsics.areEqual(pkg, ctx.getPackageName())) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ri.loadLabel(pm).toString());
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                Object obj = objM13175constructorimpl2;
                if (Result.m13181isFailureimpl(obj)) {
                    obj = pkg;
                }
                launchableApp = new LaunchableApp(pkg, (String) obj);
            }
            if (launchableApp != null) {
                destination$iv$iv.add(launchableApp);
            }
            pm = pm;
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            LaunchableApp it = (LaunchableApp) e$iv;
            if (set$iv.add(it.getPkg())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        ArrayList $this$sortedBy$iv = $this$distinctBy$iv2;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.omegabot.ui.OmegaDisplaysKt$loadLaunchableApps$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                LaunchableApp it2 = (LaunchableApp) t;
                String lowerCase = it2.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                LaunchableApp it3 = (LaunchableApp) t2;
                String lowerCase2 = it3.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    public static final void AppIcon(final String pkg, int size, Composer $composer, final int $changed, final int i) {
        final int size2;
        int size3;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Composer $composer2 = $composer.startRestartGroup(-1955971005);
        ComposerKt.sourceInformation($composer2, "C(AppIcon)92@4198L7,93@4233L7,94@4295L191,94@4257L229:OmegaDisplays.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(pkg) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            size2 = size;
        } else if (($changed & 48) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 32 : 16;
        } else {
            size2 = size;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            int size4 = i2 != 0 ? 40 : size2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1955971005, $dirty2, -1, "com.omegabot.ui.AppIcon (OmegaDisplays.kt:91)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-972001830);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaDisplays.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(ctx) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new OmegaDisplaysKt$AppIcon$icon$2$1(ctx, pkg, size4, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            State icon$delegate = SnapshotStateKt.produceState((Object) null, pkg, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, (($dirty2 << 3) & 112) | 6);
            ImageBitmap bmp = AppIcon$lambda$6(icon$delegate);
            if (bmp != null) {
                $composer2.startReplaceGroup(-971994517);
                ComposerKt.sourceInformation($composer2, "100@4527L80");
                int $this$dp$iv = size4;
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl($this$dp$iv));
                int $this$dp$iv2 = size4 / 4;
                size3 = size4;
                ImageKt.m326Image5hnEew(bmp, null, ClipKt.clip(modifierM887size3ABfNKs, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl($this$dp$iv2))), null, null, 0.0f, null, 0, $composer2, 48, 248);
                $composer2.endReplaceGroup();
            } else {
                size3 = size4;
                $composer2.startReplaceGroup(-971991642);
                ComposerKt.sourceInformation($composer2, "101@4617L75");
                int $this$dp$iv3 = size3 / 4;
                BoxKt.Box(OmegaNavKt.omegaShimmer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(size3)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl($this$dp$iv3))), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size2 = size3;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDisplaysKt.AppIcon$lambda$7(pkg, size2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ImageBitmap AppIcon$lambda$6(State<? extends ImageBitmap> state) {
        Object thisObj$iv = state.getValue();
        return (ImageBitmap) thisObj$iv;
    }

    public static final void OmegaDisplaysTab(final NavController nav, Composer $composer, final int $changed) {
        Object value$iv;
        final MikovaVdController controller;
        boolean z;
        String str;
        final CoroutineScope scope;
        Composer $composer2;
        final MutableState picker$delegate;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer3 = $composer.startRestartGroup(2145914731);
        ComposerKt.sourceInformation($composer3, "C(OmegaDisplaysTab)114@5209L7,115@5244L7,116@5270L22,117@5309L24,126@5618L33,127@5695L16,128@5731L34,129@5784L34,130@5839L39,131@5904L179,131@5883L200,137@6133L16,139@6253L523,150@6973L169,150@6943L199,172@8182L5264,172@8098L5348,273@13486L59,274@13607L67,274@13566L108,275@13719L18,275@13816L930,275@13683L1063:OmegaDisplays.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2145914731, $dirty2, -1, "com.omegabot.ui.OmegaDisplaysTab (OmegaDisplays.kt:113)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            final OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer3, 0);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope2 = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
            $composer3.startReplaceGroup(-1344022647);
            ComposerKt.sourceInformation($composer3, "120@5415L55");
            if (app == null) {
                Modifier modifier$iv$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 375912686, "C120@5448L20:OmegaDisplays.kt#ekthvz");
                OmegaShellKt.OmegaTabHeader("设备", null, $composer3, 6, 2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaDisplaysKt.OmegaDisplaysTab$lambda$9(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            final MikovaDisplayManager manager = app.getVdManager();
            MikovaVdController controller2 = app.getVdController();
            final State<List<VdScreen>> screens = manager.getScreens();
            $composer3.startReplaceGroup(-1344015357);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = Integer.valueOf(manager.maxScreens());
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final int maxScreens = ((Number) it$iv).intValue();
            $composer3.endReplaceGroup();
            final State shizuku$delegate = SnapshotStateKt.collectAsState(ShizukuManager.INSTANCE.getSnapshot(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-1344011740);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            Object value$iv3 = $composer3.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            final MutableState shellUp$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1344010044);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            Object value$iv4 = $composer3.rememberedValue();
            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            }
            final MutableState mutableState = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1344008279);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            Object value$iv5 = $composer3.rememberedValue();
            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            }
            final MutableState expanded$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1344006059);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(manager);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new OmegaDisplaysKt$OmegaDisplaysTab$3$1(manager, shellUp$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv2 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer3, 6);
            final State helperState$delegate = SnapshotStateKt.collectAsState(OmegaHelperLauncher.INSTANCE.getState(), null, $composer3, 0, 1);
            final boolean starting = Intrinsics.areEqual(OmegaDisplaysTab$lambda$23(helperState$delegate), OmegaHelperLauncher.State.Starting.INSTANCE);
            $composer3.startReplaceGroup(-1343994547);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(ctx) | $composer3.changedInstance(scope2) | $composer3.changedInstance(manager) | $composer3.changedInstance(haptics);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaDisplaysKt.OmegaDisplaysTab$lambda$26$lambda$25(ctx, scope2, haptics, manager, shellUp$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv3 = value$iv7;
            }
            final Function0 startHelper = (Function0) it$iv3;
            $composer3.endReplaceGroup();
            ShizukuManager.State state = OmegaDisplaysTab$lambda$12(shizuku$delegate).getState();
            $composer3.startReplaceGroup(-1343971861);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(shizuku$delegate) | $composer3.changed(helperState$delegate) | $composer3.changed(startHelper);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv = new OmegaDisplaysKt$OmegaDisplaysTab$4$1(startHelper, shizuku$delegate, shellUp$delegate, helperState$delegate, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(state, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(120), 7, null);
            $composer3.startReplaceGroup(-1343928078);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changedInstance(manager) | $composer3.changed(screens) | $composer3.changedInstance(haptics) | $composer3.changedInstance(nav) | $composer3.changed(s) | $composer3.changed(shizuku$delegate) | $composer3.changed(starting) | $composer3.changed(helperState$delegate) | $composer3.changed(startHelper) | $composer3.changedInstance(scope2) | $composer3.changedInstance(controller2);
            Object value$iv8 = $composer3.rememberedValue();
            if (invalid$iv4 || value$iv8 == Composer.INSTANCE.getEmpty()) {
                controller = controller2;
                z = false;
                str = "CC(remember):OmegaDisplays.kt#9igjgp";
                scope = scope2;
                value$iv8 = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaDisplaysKt.OmegaDisplaysTab$lambda$35$lambda$34(manager, screens, haptics, shellUp$delegate, expanded$delegate, nav, s, maxScreens, shizuku$delegate, starting, startHelper, helperState$delegate, mutableState, scope, controller, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
            } else {
                str = "CC(remember):OmegaDisplays.kt#9igjgp";
                controller = controller2;
                scope = scope2;
                z = false;
            }
            $composer3.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) value$iv8, $composer3, 390, 506);
            if (OmegaDisplaysTab$lambda$17(mutableState)) {
                $composer2 = $composer3;
                SheetState sheet = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer2, 6, 2);
                $composer2.startReplaceGroup(-1343759675);
                String str2 = str;
                ComposerKt.sourceInformation($composer2, str2);
                boolean invalid$iv5 = $composer2.changedInstance(ctx);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = (Function2) new OmegaDisplaysKt$OmegaDisplaysTab$apps$2$1(ctx, null);
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv5 = value$iv9;
                }
                $composer2.endReplaceGroup();
                State apps$delegate = SnapshotStateKt.produceState(null, (Function2) it$iv5, $composer2, 6);
                $composer2.startReplaceGroup(-1343756140);
                ComposerKt.sourceInformation($composer2, str2);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    picker$delegate = mutableState;
                    Object value$iv10 = new Function0() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaDisplaysKt.OmegaDisplaysTab$lambda$39$lambda$38(picker$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv6 = value$iv10;
                } else {
                    picker$delegate = mutableState;
                }
                Function0 function1 = (Function0) it$iv6;
                $composer2.endReplaceGroup();
                ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(function1, null, sheet, 0.0f, null, s.getDark() ? s.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1479868390, true, new AnonymousClass7(s, scope, screens, manager, controller, haptics, apps$delegate, picker$delegate, expanded$delegate), $composer2, 54), $composer2, 6, 384, 4058);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaDisplaysKt.OmegaDisplaysTab$lambda$40(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<VdScreen> OmegaDisplaysTab$lambda$10(State<? extends List<VdScreen>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShizukuManager.Snapshot OmegaDisplaysTab$lambda$12(State<ShizukuManager.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ShizukuManager.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaDisplaysTab$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDisplaysTab$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean OmegaDisplaysTab$lambda$17(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDisplaysTab$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer OmegaDisplaysTab$lambda$20(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaHelperLauncher.State OmegaDisplaysTab$lambda$23(State<? extends OmegaHelperLauncher.State> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaHelperLauncher.State) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDisplaysTab$lambda$26$lambda$25(Context $ctx, final CoroutineScope $scope, final OmegaHaptics $haptics, final MikovaDisplayManager $manager, final MutableState $shellUp$delegate) {
        OmegaHelperLauncher.INSTANCE.start($ctx, new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaDisplaysKt.OmegaDisplaysTab$lambda$26$lambda$25$lambda$24($scope, $haptics, $manager, $shellUp$delegate, (OmegaHelperLauncher.State) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDisplaysTab$lambda$26$lambda$25$lambda$24(CoroutineScope $scope, OmegaHaptics $haptics, MikovaDisplayManager $manager, MutableState $shellUp$delegate, OmegaHelperLauncher.State r) {
        Intrinsics.checkNotNullParameter(r, "r");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OmegaDisplaysKt$OmegaDisplaysTab$startHelper$1$1$1$1(r, $haptics, $manager, $shellUp$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaDisplaysTab$openApp(CoroutineScope scope, MikovaDisplayManager manager, MikovaVdController controller, OmegaHaptics haptics, State<? extends List<VdScreen>> state, MutableState<Integer> mutableState, LaunchableApp a) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaDisplaysKt$OmegaDisplaysTab$openApp$1(manager, a, controller, haptics, state, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaDisplaysTab$lambda$35$lambda$34(final MikovaDisplayManager $manager, final State $screens$delegate, final OmegaHaptics $haptics, final MutableState $shellUp$delegate, final MutableState $expanded$delegate, final NavController $nav, final OmegaSkin $s, final int $maxScreens, final State $shizuku$delegate, final boolean $starting, final Function0 $startHelper, final State $helperState$delegate, MutableState $picker$delegate, final CoroutineScope $scope, final MikovaVdController $controller, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(571450304, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1

            /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: OmegaDisplays.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ MutableState<Integer> $expanded$delegate;
                final /* synthetic */ OmegaHaptics $haptics;
                final /* synthetic */ MikovaDisplayManager $manager;
                final /* synthetic */ State<List<VdScreen>> $screens$delegate;
                final /* synthetic */ MutableState<Boolean> $shellUp$delegate;
                final /* synthetic */ LazyItemScope $this_item;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass1(LazyItemScope lazyItemScope, MikovaDisplayManager mikovaDisplayManager, State<? extends List<VdScreen>> state, OmegaHaptics omegaHaptics, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2) {
                    this.$this_item = lazyItemScope;
                    this.$manager = mikovaDisplayManager;
                    this.$screens$delegate = state;
                    this.$haptics = omegaHaptics;
                    this.$shellUp$delegate = mutableState;
                    this.$expanded$delegate = mutableState2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C175@8310L279,175@8263L326:OmegaDisplays.kt#ekthvz");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-979424785, $changed, -1, "com.omegabot.ui.OmegaDisplaysTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:175)");
                    }
                    if (OmegaDisplaysKt.OmegaDisplaysTab$lambda$14(this.$shellUp$delegate)) {
                        ImageVector add = AddKt.getAdd(Icons.Outlined.INSTANCE);
                        $composer.startReplaceGroup(1278384757);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.$this_item) | $composer.changedInstance(this.$manager) | $composer.changed(this.$screens$delegate) | $composer.changedInstance(this.$haptics);
                        final LazyItemScope lazyItemScope = this.$this_item;
                        final MikovaDisplayManager mikovaDisplayManager = this.$manager;
                        final State<List<VdScreen>> state = this.$screens$delegate;
                        final OmegaHaptics omegaHaptics = this.$haptics;
                        final MutableState<Integer> mutableState = this.$expanded$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0082: CONSTRUCTOR (r16v0 'value$iv' java.lang.Object A[D('value$iv' java.lang.Object)]) = 
                                  (r4v0 'lazyItemScope' androidx.compose.foundation.lazy.LazyItemScope A[DONT_INLINE])
                                  (r5v0 'mikovaDisplayManager' com.openminis.app.mikova.vd.MikovaDisplayManager A[DONT_INLINE])
                                  (r6v0 'state' androidx.compose.runtime.State<java.util.List<com.openminis.app.mikova.vd.VdScreen>> A[DONT_INLINE])
                                  (r7v0 'omegaHaptics' com.omegabot.ui.OmegaHaptics A[DONT_INLINE])
                                  (r8v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                 A[DECLARE_VAR, MD:(androidx.compose.foundation.lazy.LazyItemScope, com.openminis.app.mikova.vd.MikovaDisplayManager, androidx.compose.runtime.State, com.omegabot.ui.OmegaHaptics, androidx.compose.runtime.MutableState):void (m)] (LINE:176) call: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.foundation.lazy.LazyItemScope, com.openminis.app.mikova.vd.MikovaDisplayManager, androidx.compose.runtime.State, com.omegabot.ui.OmegaHaptics, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 31 more
                                */
                            /*
                                this = this;
                                r0 = r17
                                r10 = r18
                                r11 = r19
                                java.lang.String r1 = "C175@8310L279,175@8263L326:OmegaDisplays.kt#ekthvz"
                                androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
                                r1 = r11 & 3
                                r2 = 2
                                if (r1 != r2) goto L1c
                                boolean r1 = r18.getSkipping()
                                if (r1 != 0) goto L17
                                goto L1c
                            L17:
                                r18.skipToGroupEnd()
                                goto La8
                            L1c:
                                boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r1 == 0) goto L2b
                                r1 = -1
                                java.lang.String r2 = "com.omegabot.ui.OmegaDisplaysTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:175)"
                                r3 = -979424785(0xffffffffc59f29ef, float:-5093.2417)
                                androidx.compose.runtime.ComposerKt.traceEventStart(r3, r11, r1, r2)
                            L2b:
                                androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r0.$shellUp$delegate
                                boolean r1 = com.omegabot.ui.OmegaDisplaysKt.access$OmegaDisplaysTab$lambda$14(r1)
                                if (r1 == 0) goto L9f
                                androidx.compose.material.icons.Icons$Outlined r1 = androidx.compose.material.icons.Icons.Outlined.INSTANCE
                                androidx.compose.ui.graphics.vector.ImageVector r1 = androidx.compose.material.icons.outlined.AddKt.getAdd(r1)
                                r2 = 1278384757(0x4c329a75, float:4.6819796E7)
                                r10.startReplaceGroup(r2)
                                java.lang.String r2 = "CC(remember):OmegaDisplays.kt#9igjgp"
                                androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
                                androidx.compose.foundation.lazy.LazyItemScope r2 = r0.$this_item
                                boolean r2 = r10.changed(r2)
                                com.openminis.app.mikova.vd.MikovaDisplayManager r3 = r0.$manager
                                boolean r3 = r10.changedInstance(r3)
                                r2 = r2 | r3
                                androidx.compose.runtime.State<java.util.List<com.openminis.app.mikova.vd.VdScreen>> r3 = r0.$screens$delegate
                                boolean r3 = r10.changed(r3)
                                r2 = r2 | r3
                                com.omegabot.ui.OmegaHaptics r3 = r0.$haptics
                                boolean r3 = r10.changedInstance(r3)
                                r2 = r2 | r3
                                androidx.compose.foundation.lazy.LazyItemScope r4 = r0.$this_item
                                com.openminis.app.mikova.vd.MikovaDisplayManager r5 = r0.$manager
                                androidx.compose.runtime.State<java.util.List<com.openminis.app.mikova.vd.VdScreen>> r6 = r0.$screens$delegate
                                com.omegabot.ui.OmegaHaptics r7 = r0.$haptics
                                androidx.compose.runtime.MutableState<java.lang.Integer> r8 = r0.$expanded$delegate
                                r9 = r18
                                r12 = 0
                                java.lang.Object r13 = r9.rememberedValue()
                                r14 = 0
                                if (r2 != 0) goto L7d
                                androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.INSTANCE
                                java.lang.Object r3 = r3.getEmpty()
                                if (r13 != r3) goto L7c
                                goto L7d
                            L7c:
                                goto L8a
                            L7d:
                                r15 = 0
                                com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1$1$$ExternalSyntheticLambda0 r16 = new com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1$1$$ExternalSyntheticLambda0
                                r3 = r16
                                r3.<init>(r4, r5, r6, r7, r8)
                                r9.updateRememberedValue(r3)
                                r13 = r3
                            L8a:
                                r6 = r13
                                kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
                                r18.endReplaceGroup()
                                r8 = 48
                                r9 = 28
                                java.lang.String r2 = "新建虚拟屏"
                                r3 = 0
                                r4 = 0
                                r5 = 0
                                r7 = r18
                                com.omegabot.ui.OmegaComponentsKt.m9137GlassCircleButtonhrj1xCI(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                            L9f:
                                boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r1 == 0) goto La8
                                androidx.compose.runtime.ComposerKt.traceEventEnd()
                            La8:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(LazyItemScope $this_item, MikovaDisplayManager $manager, State $screens$delegate, OmegaHaptics $haptics, MutableState $expanded$delegate) {
                            Object objM13175constructorimpl;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl($manager.create("屏 " + (OmegaDisplaysKt.OmegaDisplaysTab$lambda$10($screens$delegate).size() + 1)));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
                                $haptics.confirm();
                                $expanded$delegate.setValue(Integer.valueOf(((VdScreen) objM13175constructorimpl).getDisplayId()));
                            }
                            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                OmegaToast omegaToast = OmegaToast.INSTANCE;
                                String message = it.getMessage();
                                if (message == null) {
                                    message = "建屏失败";
                                }
                                omegaToast.show(message, OmegaToastData.Tone.BAD);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C174@8232L371,174@8211L392:OmegaDisplays.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed(item) ? 4 : 2;
                        }
                        if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(571450304, $dirty, -1, "com.omegabot.ui.OmegaDisplaysTab.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:174)");
                            }
                            OmegaShellKt.OmegaTabHeader("设备", ComposableLambdaKt.rememberComposableLambda(-979424785, true, new AnonymousClass1(item, $manager, $screens$delegate, $haptics, $shellUp$delegate, $expanded$delegate), $composer, 54), $composer, 54, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }), 3, null);
                LazyListScope.item$default(LazyColumn, "cmd", null, ComposableLambdaKt.composableLambdaInstance(-414993289, true, new OmegaDisplaysKt$OmegaDisplaysTab$5$1$2($nav)), 2, null);
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-492983560, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C:OmegaDisplays.kt#ekthvz");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-492983560, $changed, -1, "com.omegabot.ui.OmegaDisplaysTab.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:186)");
                            }
                            if (OmegaDisplaysKt.OmegaDisplaysTab$lambda$14($shellUp$delegate)) {
                                $composer.startReplaceGroup(-774331544);
                                ComposerKt.sourceInformation($composer, "187@8908L347");
                                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(4));
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                OmegaSkin omegaSkin = $s;
                                int i = $maxScreens;
                                State<List<VdScreen>> state = $screens$delegate;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function0 = constructor;
                                    $composer.createNode(function0);
                                } else {
                                    function0 = constructor;
                                    $composer.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i3 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 975940541, "C188@9037L41,189@9099L28,190@9148L89:OmegaDisplays.kt#ekthvz");
                                OmegaComponentsKt.m9138LiveDotooI7E80(omegaSkin.m9387getOk0d7_KjU(), null, false, Dp.m7946constructorimpl(7), 0L, $composer, 3456, 18);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                TextKt.m3225Text4IGK_g("已就绪 · " + OmegaDisplaysKt.OmegaDisplaysTab$lambda$10(state).size() + " / " + i + " 块屏", (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(-773883439);
                                ComposerKt.sourceInformation($composer, "194@9449L2326,194@9369L2406");
                                boolean needGrant = OmegaDisplaysKt.OmegaDisplaysTab$lambda$12($shizuku$delegate).getState() != ShizukuManager.State.READY;
                                OmegaComponentsKt.GlassCard(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(300872250, true, new AnonymousClass2(needGrant, $s, $starting, $shizuku$delegate, $startHelper, $nav, $helperState$delegate), $composer, 54), $composer, 3078, 6);
                                $composer.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaDisplays.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ State<OmegaHelperLauncher.State> $helperState$delegate;
                        final /* synthetic */ NavController $nav;
                        final /* synthetic */ boolean $needGrant;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ State<ShizukuManager.Snapshot> $shizuku$delegate;
                        final /* synthetic */ Function0<Unit> $startHelper;
                        final /* synthetic */ boolean $starting;

                        /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3$2$WhenMappings */
                        /* JADX INFO: compiled from: OmegaDisplays.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[ShizukuManager.State.values().length];
                                try {
                                    iArr[ShizukuManager.State.NOT_INSTALLED.ordinal()] = 1;
                                } catch (NoSuchFieldError e) {
                                }
                                try {
                                    iArr[ShizukuManager.State.NOT_RUNNING.ordinal()] = 2;
                                } catch (NoSuchFieldError e2) {
                                }
                                try {
                                    iArr[ShizukuManager.State.NEED_PERMISSION.ordinal()] = 3;
                                } catch (NoSuchFieldError e3) {
                                }
                                try {
                                    iArr[ShizukuManager.State.READY.ordinal()] = 4;
                                } catch (NoSuchFieldError e4) {
                                }
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(boolean z, OmegaSkin omegaSkin, boolean z2, State<ShizukuManager.Snapshot> state, Function0<Unit> function0, NavController navController, State<? extends OmegaHelperLauncher.State> state2) {
                            this.$needGrant = z;
                            this.$s = omegaSkin;
                            this.$starting = z2;
                            this.$shizuku$delegate = state;
                            this.$startHelper = function0;
                            this.$nav = navController;
                            this.$helperState$delegate = state2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            String str;
                            String str2;
                            Function0<ComposeUiNode> function1;
                            ComposerKt.sourceInformation($composer, "C195@9471L2286:OmegaDisplays.kt#ekthvz");
                            if (($changed & 3) == 2 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(300872250, $changed, -1, "com.omegabot.ui.OmegaDisplaysTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:195)");
                            }
                            Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18));
                            boolean z = this.$needGrant;
                            OmegaSkin omegaSkin = this.$s;
                            boolean z2 = this.$starting;
                            final State<ShizukuManager.Snapshot> state = this.$shizuku$delegate;
                            final Function0<Unit> function2 = this.$startHelper;
                            final NavController navController = this.$nav;
                            State<OmegaHelperLauncher.State> state2 = this.$helperState$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv = (6 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i2 = ((6 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -1141609464, "C196@9529L197,200@9751L29,201@9805L561,210@10391L30:OmegaDisplays.kt#ekthvz");
                            TextKt.m3225Text4IGK_g(z ? "需要 Shizuku 授权才能在虚拟屏运行其他应用" : "Shizuku 已授权，还需启动手机助手", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 0, 0, 65530);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                            switch (WhenMappings.$EnumSwitchMapping$0[OmegaDisplaysKt.OmegaDisplaysTab$lambda$12(state).getState().ordinal()]) {
                                case 1:
                                    str = "先安装 Shizuku，并用无线调试启动它。";
                                    break;
                                case 2:
                                    str = "打开 Shizuku，用无线调试启动服务后回到这里。";
                                    break;
                                case 3:
                                    str = "点授权，在弹窗里允许 Omega。";
                                    break;
                                case 4:
                                    str = "手机助手以系统 shell 身份运行，用来建可信虚拟屏。";
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            TextKt.m3225Text4IGK_g(str, (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                            if (z2) {
                                $composer.startReplaceGroup(-1140741527);
                                ComposerKt.sourceInformation($composer, "212@10490L356");
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv2 = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function1 = constructor2;
                                    $composer.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    $composer.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i4 = ((384 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1328900215, "C213@10576L85,214@10694L29,215@10756L60:OmegaDisplays.kt#ekthvz");
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9377getAccent0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer, 390, 24);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                TextKt.m3225Text4IGK_g("正在启动手机助手…", (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 6, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endReplaceGroup();
                            } else {
                                $composer.startReplaceGroup(-1140313076);
                                ComposerKt.sourceInformation($composer, "222@11325L384,222@11187L522");
                                OmegaHelperLauncher.State stateOmegaDisplaysTab$lambda$23 = OmegaDisplaysKt.OmegaDisplaysTab$lambda$23(state2);
                                OmegaHelperLauncher.State.Failed it = stateOmegaDisplaysTab$lambda$23 instanceof OmegaHelperLauncher.State.Failed ? (OmegaHelperLauncher.State.Failed) stateOmegaDisplaysTab$lambda$23 : null;
                                $composer.startReplaceGroup(-1283708317);
                                ComposerKt.sourceInformation($composer, "*219@10998L67,220@11098L30");
                                if (it != null) {
                                    TextKt.m3225Text4IGK_g("没能启动：" + it.getReason(), (Modifier) null, omegaSkin.m9379getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                                    Unit unit = Unit.INSTANCE;
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                $composer.endReplaceGroup();
                                if (z) {
                                    str2 = "授权";
                                } else {
                                    str2 = OmegaDisplaysKt.OmegaDisplaysTab$lambda$23(state2) instanceof OmegaHelperLauncher.State.Failed ? "重试" : "启动手机助手";
                                }
                                String str3 = str2;
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                $composer.startReplaceGroup(-1283696451);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(state) | $composer.changed(function2) | $composer.changedInstance(navController);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x04c0: CONSTRUCTOR (r10v1 'value$iv' java.lang.Object) = 
                                          (r8v0 'function2' kotlin.jvm.functions.Function0<kotlin.Unit> A[DONT_INLINE])
                                          (r9v0 'navController' androidx.navigation.NavController A[DONT_INLINE])
                                          (r7v0 'state' androidx.compose.runtime.State<com.openminis.app.offload.ShizukuManager$Snapshot> A[DONT_INLINE])
                                         A[DECLARE_VAR, MD:(kotlin.jvm.functions.Function0, androidx.navigation.NavController, androidx.compose.runtime.State):void (m)] (LINE:223) call: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3$2$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function0, androidx.navigation.NavController, androidx.compose.runtime.State):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3.2.invoke(androidx.compose.runtime.Composer, int):void, file: classes30.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3$2$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 31 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 1294
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$3.AnonymousClass2.invoke(androidx.compose.runtime.Composer, int):void");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function0 $startHelper, NavController $nav, State $shizuku$delegate) {
                                    switch (WhenMappings.$EnumSwitchMapping$0[OmegaDisplaysKt.OmegaDisplaysTab$lambda$12($shizuku$delegate).getState().ordinal()]) {
                                        case 3:
                                            ShizukuManager.INSTANCE.requestPermission();
                                            break;
                                        case 4:
                                            $startHelper.invoke();
                                            break;
                                        default:
                                            NavController.navigate$default($nav, Routes.SHIZUKU, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }), 3, null);
                        if (OmegaDisplaysTab$lambda$14($shellUp$delegate)) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1142196379, true, new OmegaDisplaysKt$OmegaDisplaysTab$5$1$4($picker$delegate)), 3, null);
                        }
                        if (!OmegaDisplaysTab$lambda$10($screens$delegate).isEmpty()) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$OmegaDisplaysKt.INSTANCE.m9045getLambda1$app_githubDebug(), 3, null);
                        }
                        final List<VdScreen> listOmegaDisplaysTab$lambda$10 = OmegaDisplaysTab$lambda$10($screens$delegate);
                        final Function1 key$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OmegaDisplaysKt.OmegaDisplaysTab$lambda$35$lambda$34$lambda$28((VdScreen) obj);
                            }
                        };
                        final Function1 contentType$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$lambda$35$lambda$34$$inlined$items$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke((VdScreen) p1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(VdScreen vdScreen) {
                                return null;
                            }
                        };
                        LazyColumn.items(listOmegaDisplaysTab$lambda$10.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$lambda$35$lambda$34$$inlined$items$default$2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return key$iv.invoke(listOmegaDisplaysTab$lambda$10.get(index));
                            }
                        }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$lambda$35$lambda$34$$inlined$items$default$3
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return contentType$iv.invoke(listOmegaDisplaysTab$lambda$10.get(index));
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$lambda$35$lambda$34$$inlined$items$default$4
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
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
                                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                                    }
                                    int $changed2 = $dirty & 14;
                                    final VdScreen sc = (VdScreen) listOmegaDisplaysTab$lambda$10.get(it);
                                    $composer.startReplaceGroup(-771001554);
                                    ComposerKt.sourceInformation($composer, "C*246@12352L67,247@12445L63,248@12535L68,249@12631L192,243@12240L598:OmegaDisplays.kt#ekthvz");
                                    Integer numOmegaDisplaysTab$lambda$20 = OmegaDisplaysKt.OmegaDisplaysTab$lambda$20($expanded$delegate);
                                    boolean z = numOmegaDisplaysTab$lambda$20 != null && numOmegaDisplaysTab$lambda$20.intValue() == sc.getDisplayId();
                                    $composer.startReplaceGroup(-1133246622);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(sc);
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                        final MutableState mutableState = $expanded$delegate;
                                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                MutableState<Integer> mutableState2 = mutableState;
                                                Integer numOmegaDisplaysTab$lambda$21 = OmegaDisplaysKt.OmegaDisplaysTab$lambda$20(mutableState);
                                                mutableState2.setValue((numOmegaDisplaysTab$lambda$21 != null && numOmegaDisplaysTab$lambda$21.intValue() == sc.getDisplayId()) ? null : Integer.valueOf(sc.getDisplayId()));
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    Function0 function0 = (Function0) it$iv;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(-1133243650);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                    boolean invalid$iv2 = $composer.changedInstance($scope) | $composer.changedInstance($controller) | $composer.changedInstance(sc);
                                    Object it$iv2 = $composer.rememberedValue();
                                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                        final CoroutineScope coroutineScope = $scope;
                                        final MikovaVdController mikovaVdController = $controller;
                                        Object value$iv2 = (Function2) new Function2<Float, Float, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$2$1

                                            /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$2$1$1, reason: invalid class name */
                                            /* JADX INFO: compiled from: OmegaDisplays.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                            @DebugMetadata(c = "com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$2$1$1", f = "OmegaDisplays.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ MikovaVdController $controller;
                                                final /* synthetic */ VdScreen $sc;
                                                final /* synthetic */ float $x;
                                                final /* synthetic */ float $y;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(MikovaVdController mikovaVdController, VdScreen vdScreen, float f, float f2, Continuation<? super AnonymousClass1> continuation) {
                                                    super(2, continuation);
                                                    this.$controller = mikovaVdController;
                                                    this.$sc = vdScreen;
                                                    this.$x = f;
                                                    this.$y = f2;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    return new AnonymousClass1(this.$controller, this.$sc, this.$x, this.$y, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object $result) {
                                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    switch (this.label) {
                                                        case 0:
                                                            ResultKt.throwOnFailure($result);
                                                            this.label = 1;
                                                            if (MikovaVdController.tap$default(this.$controller, this.$sc.getDisplayId(), this.$x, this.$y, null, this, 8, null) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            break;
                                                        case 1:
                                                            ResultKt.throwOnFailure($result);
                                                            break;
                                                        default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                                                invoke(f.floatValue(), f2.floatValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(float x, float y) {
                                                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(mikovaVdController, sc, x, y, null), 3, null);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    Function2 function2 = (Function2) it$iv2;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(-1133240765);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                    boolean invalid$iv3 = $composer.changedInstance($controller) | $composer.changedInstance(sc);
                                    Object it$iv3 = $composer.rememberedValue();
                                    if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                        final MikovaVdController mikovaVdController2 = $controller;
                                        Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$3$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                MikovaVdController.key$default(mikovaVdController2, sc.getDisplayId(), 4, null, 4, null);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv3);
                                        it$iv3 = value$iv3;
                                    }
                                    Function0 function1 = (Function0) it$iv3;
                                    $composer.endReplaceGroup();
                                    $composer.startReplaceGroup(-1133237569);
                                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                    boolean invalid$iv4 = $composer.changedInstance($manager) | $composer.changedInstance(sc);
                                    Object it$iv4 = $composer.rememberedValue();
                                    if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                        final MikovaDisplayManager mikovaDisplayManager = $manager;
                                        final MutableState mutableState2 = $expanded$delegate;
                                        Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$5$1$6$4$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                mikovaDisplayManager.close(sc.getDisplayId());
                                                Integer numOmegaDisplaysTab$lambda$21 = OmegaDisplaysKt.OmegaDisplaysTab$lambda$20(mutableState2);
                                                int displayId = sc.getDisplayId();
                                                if (numOmegaDisplaysTab$lambda$21 != null && numOmegaDisplaysTab$lambda$21.intValue() == displayId) {
                                                    mutableState2.setValue(null);
                                                }
                                                OmegaToast.show$default(OmegaToast.INSTANCE, "已关闭「" + sc.getTaskName() + "」", null, 2, null);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv4);
                                        it$iv4 = value$iv4;
                                    }
                                    $composer.endReplaceGroup();
                                    OmegaDisplaysKt.ScreenCard(sc, z, function0, function2, function1, (Function0) it$iv4, $composer, ($changed2 >> 3) & 14);
                                    $composer.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }
                        }));
                        if (OmegaDisplaysTab$lambda$10($screens$delegate).isEmpty() && OmegaDisplaysTab$lambda$14($shellUp$delegate)) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1761819373, true, new OmegaDisplaysKt$OmegaDisplaysTab$5$1$7($maxScreens, $picker$delegate)), 3, null);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Object OmegaDisplaysTab$lambda$35$lambda$34$lambda$28(VdScreen it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Integer.valueOf(it.getDisplayId());
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaDisplays.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ State<List<LaunchableApp>> $apps$delegate;
                        final /* synthetic */ MikovaVdController $controller;
                        final /* synthetic */ MutableState<Integer> $expanded$delegate;
                        final /* synthetic */ OmegaHaptics $haptics;
                        final /* synthetic */ MikovaDisplayManager $manager;
                        final /* synthetic */ MutableState<Boolean> $picker$delegate;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ State<List<VdScreen>> $screens$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass7(OmegaSkin omegaSkin, CoroutineScope coroutineScope, State<? extends List<VdScreen>> state, MikovaDisplayManager mikovaDisplayManager, MikovaVdController mikovaVdController, OmegaHaptics omegaHaptics, State<? extends List<LaunchableApp>> state2, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2) {
                            this.$s = omegaSkin;
                            this.$scope = coroutineScope;
                            this.$screens$delegate = state;
                            this.$manager = mikovaDisplayManager;
                            this.$controller = mikovaVdController;
                            this.$haptics = omegaHaptics;
                            this.$apps$delegate = state2;
                            this.$picker$delegate = mutableState;
                            this.$expanded$delegate = mutableState2;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                            ComposerKt.sourceInformation($composer, "C276@13830L118,278@14088L648,278@13989L747:OmegaDisplays.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1479868390, $changed, -1, "com.omegabot.ui.OmegaDisplaysTab.<anonymous> (OmegaDisplays.kt:276)");
                            }
                            TextKt.m3225Text4IGK_g("选择应用", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(8)), this.$s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer, 54, 0, 65528);
                            final List list = OmegaDisplaysKt.OmegaDisplaysTab$lambda$37(this.$apps$delegate);
                            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(520));
                            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                            $composer.startReplaceGroup(1536423977);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(list) | $composer.changedInstance(this.$scope) | $composer.changed(this.$screens$delegate) | $composer.changedInstance(this.$manager) | $composer.changedInstance(this.$controller) | $composer.changedInstance(this.$haptics) | $composer.changed(this.$s);
                            final CoroutineScope coroutineScope = this.$scope;
                            final State<List<VdScreen>> state = this.$screens$delegate;
                            final MikovaDisplayManager mikovaDisplayManager = this.$manager;
                            final MikovaVdController mikovaVdController = this.$controller;
                            final OmegaHaptics omegaHaptics = this.$haptics;
                            final MutableState<Boolean> mutableState = this.$picker$delegate;
                            final MutableState<Integer> mutableState2 = this.$expanded$delegate;
                            final OmegaSkin omegaSkin = this.$s;
                            Object value$iv = $composer.rememberedValue();
                            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaDisplaysKt.AnonymousClass7.invoke$lambda$5$lambda$4(list, coroutineScope, state, mikovaDisplayManager, mikovaVdController, omegaHaptics, mutableState, mutableState2, omegaSkin, (LazyListScope) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            LazyDslKt.LazyColumn(modifierM873height3ABfNKs, null, paddingValuesM832PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) value$iv, $composer, 390, 506);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(final List $list, final CoroutineScope $scope, final State $screens$delegate, final MikovaDisplayManager $manager, final MikovaVdController $controller, final OmegaHaptics $haptics, final MutableState $picker$delegate, final MutableState $expanded$delegate, final OmegaSkin $s, LazyListScope LazyColumn) {
                            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                            if ($list == null) {
                                LazyListScope.items$default(LazyColumn, 8, null, null, ComposableSingletons$OmegaDisplaysKt.INSTANCE.m9046getLambda2$app_githubDebug(), 6, null);
                            } else {
                                final Function1 key$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaDisplaysKt.AnonymousClass7.invoke$lambda$5$lambda$4$lambda$0((LaunchableApp) obj);
                                    }
                                };
                                final Function1 contentType$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$invoke$lambda$5$lambda$4$$inlined$items$default$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        return invoke((LaunchableApp) p1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Void invoke(LaunchableApp launchableApp) {
                                        return null;
                                    }
                                };
                                LazyColumn.items($list.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$invoke$lambda$5$lambda$4$$inlined$items$default$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                        return invoke(num.intValue());
                                    }

                                    public final Object invoke(int index) {
                                        return key$iv.invoke($list.get(index));
                                    }
                                }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$invoke$lambda$5$lambda$4$$inlined$items$default$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                        return invoke(num.intValue());
                                    }

                                    public final Object invoke(int index) {
                                        return contentType$iv.invoke($list.get(index));
                                    }
                                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$invoke$lambda$5$lambda$4$$inlined$items$default$4
                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                        Function0<ComposeUiNode> function0;
                                        ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                                        int $dirty = $changed;
                                        if (($changed & 6) == 0) {
                                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                                        }
                                        if (($changed & 48) == 0) {
                                            $dirty |= $composer.changed(it) ? 32 : 16;
                                        }
                                        boolean z = true;
                                        if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                            $composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                                        }
                                        int $changed2 = $dirty & 14;
                                        final LaunchableApp a = (LaunchableApp) $list.get(it);
                                        $composer.startReplaceGroup(981099530);
                                        ComposerKt.sourceInformation($composer, "C*282@14292L30,281@14229L475:OmegaDisplays.kt#ekthvz");
                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        $composer.startReplaceGroup(1278575932);
                                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                                        boolean zChangedInstance = $composer.changedInstance($scope) | $composer.changed($screens$delegate) | $composer.changedInstance($manager) | $composer.changedInstance($controller) | $composer.changedInstance($haptics);
                                        if (((($changed2 & 112) ^ 48) <= 32 || !$composer.changed(a)) && ($changed2 & 48) != 32) {
                                            z = false;
                                        }
                                        boolean invalid$iv = zChangedInstance | z;
                                        Object value$iv = $composer.rememberedValue();
                                        if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                                            final MutableState mutableState = $picker$delegate;
                                            final CoroutineScope coroutineScope = $scope;
                                            final MikovaDisplayManager mikovaDisplayManager = $manager;
                                            final MikovaVdController mikovaVdController = $controller;
                                            final OmegaHaptics omegaHaptics = $haptics;
                                            final State state = $screens$delegate;
                                            final MutableState mutableState2 = $expanded$delegate;
                                            value$iv = new Function0<Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$7$1$1$2$1$1
                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Unit invoke() {
                                                    invoke2();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2() {
                                                    OmegaDisplaysKt.OmegaDisplaysTab$lambda$18(mutableState, false);
                                                    OmegaDisplaysKt.OmegaDisplaysTab$openApp(coroutineScope, mikovaDisplayManager, mikovaVdController, omegaHaptics, state, mutableState2, a);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                        }
                                        r15.endReplaceGroup();
                                        Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierFillMaxWidth$default, false, false, (Function0) value$iv, 3, null), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(10));
                                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                        int $changed$iv$iv = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer.startReusableNode();
                                        if ($composer.getInserting()) {
                                            function0 = constructor;
                                            $composer.createNode(function0);
                                        } else {
                                            function0 = constructor;
                                            $composer.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                        }
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                        int i2 = ((384 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer, -1136750586, "C285@14490L14,286@14529L29,287@14583L99:OmegaDisplays.kt#ekthvz");
                                        OmegaDisplaysKt.AppIcon(a.getPkg(), 0, $composer, 0, 2);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                                        TextKt.m3225Text4IGK_g(a.getLabel(), (Modifier) null, $s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer, 0, 3120, 55290);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        $composer.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        ComposerKt.sourceInformationMarkerEnd($composer);
                                        $composer.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Object invoke$lambda$5$lambda$4$lambda$0(LaunchableApp it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.getPkg();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final List<LaunchableApp> OmegaDisplaysTab$lambda$37(State<? extends List<LaunchableApp>> state) {
                        Object thisObj$iv = state.getValue();
                        return (List) thisObj$iv;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit OmegaDisplaysTab$lambda$39$lambda$38(MutableState $picker$delegate) {
                        OmegaDisplaysTab$lambda$18($picker$delegate, false);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void ScreenCard(final VdScreen sc, final boolean expanded, final Function0<Unit> function0, final Function2<? super Float, ? super Float, Unit> function2, final Function0<Unit> function1, final Function0<Unit> function3, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(-457284307);
                        ComposerKt.sourceInformation($composer2, "C(ScreenCard)P(5!1,4,3)304@14974L7,305@15009L16,306@15151L2564,306@15030L2685:OmegaDisplays.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changedInstance(sc) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changed(expanded) ? 32 : 16;
                        }
                        if (($changed & 384) == 0) {
                            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
                        }
                        if (($changed & 3072) == 0) {
                            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
                        }
                        if (($changed & CpioConstants.C_ISBLK) == 0) {
                            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
                        }
                        if ((196608 & $changed) == 0) {
                            $dirty |= $composer2.changedInstance(function3) ? 131072 : 65536;
                        }
                        if ((74899 & $dirty) != 74898 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-457284307, $dirty, -1, "com.omegabot.ui.ScreenCard (OmegaDisplays.kt:303)");
                            }
                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(localOmegaSkin);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            final OmegaSkin s = (OmegaSkin) objConsume;
                            final State frame$delegate = SnapshotStateKt.collectAsState(sc.getFrames(), null, $composer2, 0, 1);
                            OmegaComponentsKt.GlassCard(AnimationModifierKt.animateContentSize$default(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(5)), 0.0f, 1, null), null, null, 3, null), null, function0, ComposableLambdaKt.rememberComposableLambda(2040964431, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt.ScreenCard.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Code duplicated, block: B:102:0x08ca  */
                                /* JADX WARN: Code duplicated, block: B:105:0x08d6  */
                                /* JADX WARN: Code duplicated, block: B:106:0x08dc  */
                                /* JADX WARN: Code duplicated, block: B:109:0x090f  */
                                /* JADX WARN: Code duplicated, block: B:113:0x0925 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:117:0x0a28  */
                                /* JADX WARN: Code duplicated, block: B:120:0x0a34  */
                                /* JADX WARN: Code duplicated, block: B:121:0x0a3a  */
                                /* JADX WARN: Code duplicated, block: B:124:0x0a6b  */
                                /* JADX WARN: Code duplicated, block: B:128:0x0a81 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:133:0x0c0b  */
                                /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:28:0x01e2  */
                                /* JADX WARN: Code duplicated, block: B:31:0x01ee  */
                                /* JADX WARN: Code duplicated, block: B:32:0x01f4  */
                                /* JADX WARN: Code duplicated, block: B:35:0x0227  */
                                /* JADX WARN: Code duplicated, block: B:38:0x023a  */
                                /* JADX WARN: Code duplicated, block: B:39:0x023d  */
                                /* JADX WARN: Code duplicated, block: B:43:0x0350  */
                                /* JADX WARN: Code duplicated, block: B:46:0x035c  */
                                /* JADX WARN: Code duplicated, block: B:47:0x0362  */
                                /* JADX WARN: Code duplicated, block: B:50:0x0395  */
                                /* JADX WARN: Code duplicated, block: B:54:0x03ab A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:58:0x043f  */
                                /* JADX WARN: Code duplicated, block: B:59:0x0453  */
                                /* JADX WARN: Code duplicated, block: B:62:0x0565  */
                                /* JADX WARN: Code duplicated, block: B:65:0x0571  */
                                /* JADX WARN: Code duplicated, block: B:66:0x0577  */
                                /* JADX WARN: Code duplicated, block: B:69:0x05aa  */
                                /* JADX WARN: Code duplicated, block: B:73:0x05c0 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:77:0x0677  */
                                /* JADX WARN: Code duplicated, block: B:79:0x06f7  */
                                /* JADX WARN: Code duplicated, block: B:82:0x0703  */
                                /* JADX WARN: Code duplicated, block: B:83:0x0709  */
                                /* JADX WARN: Code duplicated, block: B:86:0x073c  */
                                /* JADX WARN: Code duplicated, block: B:90:0x0752 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:94:0x07fc  */
                                /* JADX WARN: Code duplicated, block: B:98:0x0808 A[ADDED_TO_REGION] */
                                public final void invoke(Composer $composer3, int $changed2) {
                                    Function0<ComposeUiNode> function4;
                                    MeasurePolicy measurePolicy$iv;
                                    MeasurePolicy measurePolicy$iv2;
                                    int compositeKeyHash$iv$iv;
                                    CompositionLocalMap localMap$iv$iv;
                                    Function0<ComposeUiNode> constructor;
                                    Function0<ComposeUiNode> function5;
                                    Composer $this$Layout_u24lambda_u240$iv$iv;
                                    MeasurePolicy measurePolicy$iv3;
                                    CompositionLocalMap localMap$iv$iv2;
                                    int compositeKeyHash$iv$iv2;
                                    Function0<ComposeUiNode> constructor2;
                                    Function0<ComposeUiNode> function6;
                                    Composer $this$Layout_u24lambda_u240$iv$iv2;
                                    StringBuilder sbAppend;
                                    String str;
                                    int compositeKeyHash$iv$iv3;
                                    Function0<ComposeUiNode> constructor3;
                                    Function0<ComposeUiNode> function7;
                                    Composer $this$Layout_u24lambda_u240$iv$iv3;
                                    int compositeKeyHash$iv$iv4;
                                    Function0<ComposeUiNode> constructor4;
                                    Function0<ComposeUiNode> function8;
                                    Composer $this$Layout_u24lambda_u240$iv$iv4;
                                    boolean invalid$iv;
                                    Object it$iv;
                                    int compositeKeyHash$iv$iv5;
                                    Function0<ComposeUiNode> constructor5;
                                    Function0<ComposeUiNode> function9;
                                    Composer $this$Layout_u24lambda_u240$iv$iv5;
                                    int compositeKeyHash$iv$iv6;
                                    Function0<ComposeUiNode> constructor6;
                                    Function0<ComposeUiNode> function10;
                                    Composer $this$Layout_u24lambda_u240$iv$iv6;
                                    ComposerKt.sourceInformation($composer3, "C307@15161L2548:OmegaDisplays.kt#ekthvz");
                                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(2040964431, $changed2, -1, "com.omegabot.ui.ScreenCard.<anonymous> (OmegaDisplays.kt:307)");
                                        }
                                        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14));
                                        boolean z = expanded;
                                        VdScreen vdScreen = sc;
                                        OmegaSkin omegaSkin = s;
                                        Function0<Unit> function11 = function3;
                                        State<Bitmap> state = frame$delegate;
                                        Function2<Float, Float, Unit> function12 = function2;
                                        Function0<Unit> function13 = function1;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                        int $changed$iv$iv = (6 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                        Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function4 = constructor7;
                                            $composer3.createNode(function4);
                                        } else {
                                            function4 = constructor7;
                                            $composer3.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                                            measurePolicy$iv = measurePolicy$iv4;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            int i2 = ((6 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -2093235954, "C308@15207L843:OmegaDisplays.kt#ekthvz");
                                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Modifier modifier$iv2 = Modifier.INSTANCE;
                                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv2 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function5 = constructor;
                                                $composer3.createNode(function5);
                                            } else {
                                                function5 = constructor;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                                measurePolicy$iv3 = measurePolicy$iv2;
                                                localMap$iv$iv2 = localMap$iv$iv;
                                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i4 = ((384 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u247_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -2131035692, "C309@15277L91,310@15385L29,311@15431L335,315@15783L253:OmegaDisplays.kt#ekthvz");
                                                OmegaDisplaysKt.Preview(OmegaDisplaysKt.ScreenCard$lambda$41(state), AspectRatioKt.aspectRatio$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(54)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null), $composer3, 0);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                                                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                int $changed$iv$iv3 = (0 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function6 = constructor2;
                                                    $composer3.createNode(function6);
                                                } else {
                                                    function6 = constructor2;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                                int i6 = ((0 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1463695711, "C312@15481L103,313@15605L143:OmegaDisplays.kt#ekthvz");
                                                TextKt.m3225Text4IGK_g(vdScreen.getTaskName(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 3120, 55290);
                                                if (vdScreen.getBackend() == VdBackend.SHELL) {
                                                    sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                    str = " · 可运行任何应用";
                                                } else {
                                                    sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                    str = " · 仅本应用内容";
                                                }
                                                TextKt.m3225Text4IGK_g(sbAppend.append(str).toString(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                Modifier modifier$iv$iv2 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function11, 3, null);
                                                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                                int $changed$iv$iv4 = (48 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function7 = constructor3;
                                                    $composer3.createNode(function7);
                                                } else {
                                                    function7 = constructor3;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                int i8 = ((48 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1463251047, "C316@15935L83:OmegaDisplays.kt#ekthvz");
                                                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), "关闭这块屏", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9385getInk20d7_KjU(), $composer3, 432, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.startReplaceGroup(1595070781);
                                                ComposerKt.sourceInformation($composer3, "320@16095L30,322@16240L551,333@16808L30,334@16855L830");
                                                if (z) {
                                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                                                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                                    int $changed$iv$iv5 = (54 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                    CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                    if (!($composer3.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer3.startReusableNode();
                                                    if ($composer3.getInserting()) {
                                                        function8 = constructor4;
                                                        $composer3.createNode(function8);
                                                    } else {
                                                        function8 = constructor4;
                                                        $composer3.useNode();
                                                    }
                                                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                                                    }
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                                    int i10 = ((54 >> 6) & 112) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -2130002834, "C326@16526L224,323@16328L445:OmegaDisplays.kt#ekthvz");
                                                    Bitmap bitmapScreenCard$lambda$41 = OmegaDisplaysKt.ScreenCard$lambda$41(state);
                                                    Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(380)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null);
                                                    Integer numValueOf = Integer.valueOf(vdScreen.getDisplayId());
                                                    $composer3.startReplaceGroup(2009506328);
                                                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
                                                    invalid$iv = $composer3.changed(function12) | $composer3.changedInstance(vdScreen);
                                                    it$iv = $composer3.rememberedValue();
                                                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                        Object value$iv = (PointerInputEventHandler) new OmegaDisplaysKt$ScreenCard$1$1$2$1$1(function12, vdScreen);
                                                        $composer3.updateRememberedValue(value$iv);
                                                        it$iv = value$iv;
                                                    }
                                                    $composer3.endReplaceGroup();
                                                    OmegaDisplaysKt.Preview(bitmapScreenCard$lambda$41, SuspendingPointerInputFilterKt.pointerInput(modifierAspectRatio$default, numValueOf, (PointerInputEventHandler) it$iv), $composer3, 0);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    $composer3.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                    Modifier modifier$iv4 = Modifier.INSTANCE;
                                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                                    int $changed$iv$iv6 = (48 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                                                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                    if (!($composer3.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer3.startReusableNode();
                                                    if ($composer3.getInserting()) {
                                                        function9 = constructor5;
                                                        $composer3.createNode(function9);
                                                    } else {
                                                        function9 = constructor5;
                                                        $composer3.useNode();
                                                    }
                                                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash6);
                                                    }
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                    int i12 = ((48 >> 6) & 112) | 6;
                                                    RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -2129393715, "C335@16933L596,343@17550L117:OmegaDisplays.kt#ekthvz");
                                                    Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function13, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                                                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                                                    MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                    int $changed$iv$iv7 = (384 << 3) & 112;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                                                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                                                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                    if (!($composer3.getApplier() instanceof Applier)) {
                                                        ComposablesKt.invalidApplier();
                                                    }
                                                    $composer3.startReusableNode();
                                                    if ($composer3.getInserting()) {
                                                        function10 = constructor6;
                                                        $composer3.createNode(function10);
                                                    } else {
                                                        function10 = constructor6;
                                                        $composer3.useNode();
                                                    }
                                                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash7);
                                                    }
                                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                                    int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                    int i14 = ((384 >> 6) & 112) | 6;
                                                    ComposerKt.sourceInformationMarkerStart($composer3, -1461945978, "C339@17245L96,340@17366L28,341@17419L88:OmegaDisplays.kt#ekthvz");
                                                    IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), omegaSkin.m9384getInk0d7_KjU(), $composer3, 432, 0);
                                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                                                    TextStyle caption = OmegaType.INSTANCE.getCaption();
                                                    TextKt.m3225Text4IGK_g("返回键", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65530);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    $composer3.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    TextKt.m3225Text4IGK_g("点画面即在虚拟屏上点击", $this$invoke_u24lambda_u247_u24lambda_u246.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 6, 0, 65528);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    $composer3.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                                }
                                                $composer3.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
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
                                            measurePolicy$iv3 = measurePolicy$iv2;
                                            localMap$iv$iv2 = localMap$iv$iv;
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i15 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i16 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u247_u24lambda_u243 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -2131035692, "C309@15277L91,310@15385L29,311@15431L335,315@15783L253:OmegaDisplays.kt#ekthvz");
                                            OmegaDisplaysKt.Preview(OmegaDisplaysKt.ScreenCard$lambda$41(state), AspectRatioKt.aspectRatio$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(54)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null), $composer3, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                                            Modifier modifier$iv$iv3 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                            int $changed$iv$iv8 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function6 = constructor2;
                                                $composer3.createNode(function6);
                                            } else {
                                                function6 = constructor2;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                            int i18 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1463695711, "C312@15481L103,313@15605L143:OmegaDisplays.kt#ekthvz");
                                            TextKt.m3225Text4IGK_g(vdScreen.getTaskName(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 3120, 55290);
                                            if (vdScreen.getBackend() == VdBackend.SHELL) {
                                                sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                str = " · 可运行任何应用";
                                            } else {
                                                sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                str = " · 仅本应用内容";
                                            }
                                            TextKt.m3225Text4IGK_g(sbAppend.append(str).toString(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            Modifier modifier$iv$iv4 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function11, 3, null);
                                            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                            int $changed$iv$iv9 = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function7 = constructor3;
                                                $composer3.createNode(function7);
                                            } else {
                                                function7 = constructor3;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                            int i20 = ((48 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1463251047, "C316@15935L83:OmegaDisplays.kt#ekthvz");
                                            IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), "关闭这块屏", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9385getInk20d7_KjU(), $composer3, 432, 0);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.startReplaceGroup(1595070781);
                                            ComposerKt.sourceInformation($composer3, "320@16095L30,322@16240L551,333@16808L30,334@16855L830");
                                            if (z) {
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                                                Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                                                int $changed$iv$iv10 = (54 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                                                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function8 = constructor4;
                                                    $composer3.createNode(function8);
                                                } else {
                                                    function8 = constructor4;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash10);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i21 = ($changed$iv$iv$iv10 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                                int i110 = ((54 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -2130002834, "C326@16526L224,323@16328L445:OmegaDisplays.kt#ekthvz");
                                                Bitmap bitmapScreenCard$lambda$42 = OmegaDisplaysKt.ScreenCard$lambda$41(state);
                                                Modifier modifierAspectRatio$default2 = AspectRatioKt.aspectRatio$default(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(380)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null);
                                                Integer numValueOf2 = Integer.valueOf(vdScreen.getDisplayId());
                                                $composer3.startReplaceGroup(2009506328);
                                                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
                                                invalid$iv = $composer3.changed(function12) | $composer3.changedInstance(vdScreen);
                                                it$iv = $composer3.rememberedValue();
                                                if (!invalid$iv) {
                                                }
                                                Object value$iv2 = (PointerInputEventHandler) new OmegaDisplaysKt$ScreenCard$1$1$2$1$1(function12, vdScreen);
                                                $composer3.updateRememberedValue(value$iv2);
                                                it$iv = value$iv2;
                                                $composer3.endReplaceGroup();
                                                OmegaDisplaysKt.Preview(bitmapScreenCard$lambda$42, SuspendingPointerInputFilterKt.pointerInput(modifierAspectRatio$default2, numValueOf2, (PointerInputEventHandler) it$iv), $composer3, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv7 = Modifier.INSTANCE;
                                                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                                                MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                                int $changed$iv$iv11 = (48 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                                                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function9 = constructor5;
                                                    $composer3.createNode(function9);
                                                } else {
                                                    function9 = constructor5;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash11);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i111 = ($changed$iv$iv$iv11 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i112 = ((48 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u247_u24lambda_u247 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -2129393715, "C335@16933L596,343@17550L117:OmegaDisplays.kt#ekthvz");
                                                Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function13, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                                                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                                                MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                int $changed$iv$iv12 = (384 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                                                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function10 = constructor6;
                                                    $composer3.createNode(function10);
                                                } else {
                                                    function10 = constructor6;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash12);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i113 = ($changed$iv$iv$iv12 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                                int i114 = ((384 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1461945978, "C339@17245L96,340@17366L28,341@17419L88:OmegaDisplays.kt#ekthvz");
                                                IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), omegaSkin.m9384getInk0d7_KjU(), $composer3, 432, 0);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                                                TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                                                TextKt.m3225Text4IGK_g("返回键", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65530);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                TextKt.m3225Text4IGK_g("点画面即在虚拟屏上点击", $this$invoke_u24lambda_u247_u24lambda_u247.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 6, 0, 65528);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                            }
                                            $composer3.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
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
                                        measurePolicy$iv = measurePolicy$iv4;
                                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i22 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                        int i23 = ((6 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -2093235954, "C308@15207L843:OmegaDisplays.kt#ekthvz");
                                        Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getCenterVertically();
                                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        Modifier modifier$iv9 = Modifier.INSTANCE;
                                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                                        measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                        int $changed$iv$iv13 = (384 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function5 = constructor;
                                            $composer3.createNode(function5);
                                        } else {
                                            function5 = constructor;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            measurePolicy$iv3 = measurePolicy$iv2;
                                            localMap$iv$iv2 = localMap$iv$iv;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i115 = ($changed$iv$iv$iv13 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i116 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u247_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -2131035692, "C309@15277L91,310@15385L29,311@15431L335,315@15783L253:OmegaDisplays.kt#ekthvz");
                                            OmegaDisplaysKt.Preview(OmegaDisplaysKt.ScreenCard$lambda$41(state), AspectRatioKt.aspectRatio$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(54)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null), $composer3, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                                            Modifier modifier$iv$iv5 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                                            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                            int $changed$iv$iv14 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv5);
                                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function6 = constructor2;
                                                $composer3.createNode(function6);
                                            } else {
                                                function6 = constructor2;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash14);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i117 = ($changed$iv$iv$iv14 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                            int i118 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1463695711, "C312@15481L103,313@15605L143:OmegaDisplays.kt#ekthvz");
                                            TextKt.m3225Text4IGK_g(vdScreen.getTaskName(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 3120, 55290);
                                            if (vdScreen.getBackend() == VdBackend.SHELL) {
                                                sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                str = " · 可运行任何应用";
                                            } else {
                                                sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                                str = " · 仅本应用内容";
                                            }
                                            TextKt.m3225Text4IGK_g(sbAppend.append(str).toString(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            Modifier modifier$iv$iv6 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function11, 3, null);
                                            Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                                            int $changed$iv$iv15 = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv6);
                                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function7 = constructor3;
                                                $composer3.createNode(function7);
                                            } else {
                                                function7 = constructor3;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i119 = ($changed$iv$iv$iv15 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                            int i24 = ((48 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1463251047, "C316@15935L83:OmegaDisplays.kt#ekthvz");
                                            IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), "关闭这块屏", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9385getInk20d7_KjU(), $composer3, 432, 0);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.startReplaceGroup(1595070781);
                                            ComposerKt.sourceInformation($composer3, "320@16095L30,322@16240L551,333@16808L30,334@16855L830");
                                            if (z) {
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                                                Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                                                int $changed$iv$iv16 = (54 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                                                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function8 = constructor4;
                                                    $composer3.createNode(function8);
                                                } else {
                                                    function8 = constructor4;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash16);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i25 = ($changed$iv$iv$iv16 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                                                int i1110 = ((54 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -2130002834, "C326@16526L224,323@16328L445:OmegaDisplays.kt#ekthvz");
                                                Bitmap bitmapScreenCard$lambda$43 = OmegaDisplaysKt.ScreenCard$lambda$41(state);
                                                Modifier modifierAspectRatio$default3 = AspectRatioKt.aspectRatio$default(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(380)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null);
                                                Integer numValueOf3 = Integer.valueOf(vdScreen.getDisplayId());
                                                $composer3.startReplaceGroup(2009506328);
                                                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
                                                invalid$iv = $composer3.changed(function12) | $composer3.changedInstance(vdScreen);
                                                it$iv = $composer3.rememberedValue();
                                                if (!invalid$iv) {
                                                }
                                                Object value$iv3 = (PointerInputEventHandler) new OmegaDisplaysKt$ScreenCard$1$1$2$1$1(function12, vdScreen);
                                                $composer3.updateRememberedValue(value$iv3);
                                                it$iv = value$iv3;
                                                $composer3.endReplaceGroup();
                                                OmegaDisplaysKt.Preview(bitmapScreenCard$lambda$43, SuspendingPointerInputFilterKt.pointerInput(modifierAspectRatio$default3, numValueOf3, (PointerInputEventHandler) it$iv), $composer3, 0);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv11 = Modifier.INSTANCE;
                                                Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getTop();
                                                MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                                int $changed$iv$iv17 = (48 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                                                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function9 = constructor5;
                                                    $composer3.createNode(function9);
                                                } else {
                                                    function9 = constructor5;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash17);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i1111 = ($changed$iv$iv$iv17 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i1112 = ((48 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u247_u24lambda_u248 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -2129393715, "C335@16933L596,343@17550L117:OmegaDisplays.kt#ekthvz");
                                                Modifier modifier$iv12 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function13, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                                                Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getCenterVertically();
                                                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                                                MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                int $changed$iv$iv18 = (384 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                                CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                                                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer3.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer3.startReusableNode();
                                                if ($composer3.getInserting()) {
                                                    function10 = constructor6;
                                                    $composer3.createNode(function10);
                                                } else {
                                                    function10 = constructor6;
                                                    $composer3.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash18);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i1113 = ($changed$iv$iv$iv18 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                                int i1114 = ((384 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer3, -1461945978, "C339@17245L96,340@17366L28,341@17419L88:OmegaDisplays.kt#ekthvz");
                                                IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), omegaSkin.m9384getInk0d7_KjU(), $composer3, 432, 0);
                                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                                                TextStyle caption3 = OmegaType.INSTANCE.getCaption();
                                                TextKt.m3225Text4IGK_g("返回键", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption3.platformStyle : null, (16777183 & 1048576) != 0 ? caption3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption3.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65530);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                TextKt.m3225Text4IGK_g("点画面即在虚拟屏上点击", $this$invoke_u24lambda_u247_u24lambda_u248.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 6, 0, 65528);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                $composer3.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                            }
                                            $composer3.endReplaceGroup();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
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
                                        measurePolicy$iv3 = measurePolicy$iv2;
                                        localMap$iv$iv2 = localMap$iv$iv;
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash13);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i1115 = ($changed$iv$iv$iv13 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        int i1116 = ((384 >> 6) & 112) | 6;
                                        RowScope $this$invoke_u24lambda_u247_u24lambda_u245 = RowScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -2131035692, "C309@15277L91,310@15385L29,311@15431L335,315@15783L253:OmegaDisplays.kt#ekthvz");
                                        OmegaDisplaysKt.Preview(OmegaDisplaysKt.ScreenCard$lambda$41(state), AspectRatioKt.aspectRatio$default(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(54)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null), $composer3, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
                                        Modifier modifier$iv$iv7 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv19 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv19 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv7);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function6 = constructor2;
                                            $composer3.createNode(function6);
                                        } else {
                                            function6 = constructor2;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash19);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i1117 = ($changed$iv$iv$iv19 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                                        int i1118 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1463695711, "C312@15481L103,313@15605L143:OmegaDisplays.kt#ekthvz");
                                        TextKt.m3225Text4IGK_g(vdScreen.getTaskName(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 3120, 55290);
                                        if (vdScreen.getBackend() == VdBackend.SHELL) {
                                            sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                            str = " · 可运行任何应用";
                                        } else {
                                            sbAppend = new StringBuilder().append("屏 ").append(vdScreen.getOrdinal());
                                            str = " · 仅本应用内容";
                                        }
                                        TextKt.m3225Text4IGK_g(sbAppend.append(str).toString(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 0, 65530);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        Modifier modifier$iv$iv8 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function11, 3, null);
                                        Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv111 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                                        int $changed$iv$iv110 = (48 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                        CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv8);
                                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function7 = constructor3;
                                            $composer3.createNode(function7);
                                        } else {
                                            function7 = constructor3;
                                            $composer3.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash110);
                                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i1119 = ($changed$iv$iv$iv110 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                                        int i26 = ((48 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1463251047, "C316@15935L83:OmegaDisplays.kt#ekthvz");
                                        IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.Outlined.INSTANCE), "关闭这块屏", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), omegaSkin.m9385getInk20d7_KjU(), $composer3, 432, 0);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.startReplaceGroup(1595070781);
                                        ComposerKt.sourceInformation($composer3, "320@16095L30,322@16240L551,333@16808L30,334@16855L830");
                                        if (z) {
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                                            Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                                            int $changed$iv$iv111 = (54 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function8 = constructor4;
                                                $composer3.createNode(function8);
                                            } else {
                                                function8 = constructor4;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i27 = ($changed$iv$iv$iv111 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                                            int i11110 = ((54 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -2130002834, "C326@16526L224,323@16328L445:OmegaDisplays.kt#ekthvz");
                                            Bitmap bitmapScreenCard$lambda$44 = OmegaDisplaysKt.ScreenCard$lambda$41(state);
                                            Modifier modifierAspectRatio$default4 = AspectRatioKt.aspectRatio$default(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(380)), vdScreen.getWidth() / vdScreen.getHeight(), false, 2, null);
                                            Integer numValueOf4 = Integer.valueOf(vdScreen.getDisplayId());
                                            $composer3.startReplaceGroup(2009506328);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaDisplays.kt#9igjgp");
                                            invalid$iv = $composer3.changed(function12) | $composer3.changedInstance(vdScreen);
                                            it$iv = $composer3.rememberedValue();
                                            if (!invalid$iv) {
                                            }
                                            Object value$iv4 = (PointerInputEventHandler) new OmegaDisplaysKt$ScreenCard$1$1$2$1$1(function12, vdScreen);
                                            $composer3.updateRememberedValue(value$iv4);
                                            it$iv = value$iv4;
                                            $composer3.endReplaceGroup();
                                            OmegaDisplaysKt.Preview(bitmapScreenCard$lambda$44, SuspendingPointerInputFilterKt.pointerInput(modifierAspectRatio$default4, numValueOf4, (PointerInputEventHandler) it$iv), $composer3, 0);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                                            Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Modifier modifier$iv14 = Modifier.INSTANCE;
                                            Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getTop();
                                            MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                            int $changed$iv$iv112 = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv112 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                                            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function9 = constructor5;
                                                $composer3.createNode(function9);
                                            } else {
                                                function9 = constructor5;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash112);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i11111 = ($changed$iv$iv$iv112 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i11112 = ((48 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u247_u24lambda_u249 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -2129393715, "C335@16933L596,343@17550L117:OmegaDisplays.kt#ekthvz");
                                            Modifier modifier$iv15 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), omegaSkin.m9382getGlass0d7_KjU(), null, 2, null), false, false, function13, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                                            Alignment.Vertical verticalAlignment$iv10 = Alignment.INSTANCE.getCenterVertically();
                                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv113 = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                                            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function10 = constructor6;
                                                $composer3.createNode(function10);
                                            } else {
                                                function10 = constructor6;
                                                $composer3.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash113);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i11113 = ($changed$iv$iv$iv113 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                                            int i11114 = ((384 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1461945978, "C339@17245L96,340@17366L28,341@17419L88:OmegaDisplays.kt#ekthvz");
                                            IconKt.m2682Iconww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), omegaSkin.m9384getInk0d7_KjU(), $composer3, 432, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                                            TextStyle caption4 = OmegaType.INSTANCE.getCaption();
                                            TextKt.m3225Text4IGK_g("返回键", (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65530);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            TextKt.m3225Text4IGK_g("点画面即在虚拟屏上点击", $this$invoke_u24lambda_u247_u24lambda_u249.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 6, 0, 65528);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            $composer3.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
                                        }
                                        $composer3.endReplaceGroup();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
                            }, $composer2, 54), $composer2, ($dirty & 896) | 3072, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaDisplaysKt.ScreenCard$lambda$42(sc, expanded, function0, function2, function1, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Bitmap ScreenCard$lambda$41(State<Bitmap> state) {
                        Object thisObj$iv = state.getValue();
                        return (Bitmap) thisObj$iv;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void Preview(final Bitmap frame, final Modifier modifier, Composer $composer, final int $changed) {
                        Function0<ComposeUiNode> function0;
                        Composer $composer2 = $composer.startRestartGroup(586711373);
                        ComposerKt.sourceInformation($composer2, "C(Preview)352@17816L7,353@17828L432:OmegaDisplays.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changedInstance(frame) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer2.changed(modifier) ? 32 : 16;
                        }
                        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(586711373, $dirty, -1, "com.omegabot.ui.Preview (OmegaDisplays.kt:351)");
                            }
                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(localOmegaSkin);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            OmegaSkin s = (OmegaSkin) objConsume;
                            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), s.getDark() ? ColorKt.Color(4278979598L) : s.m9390getSurface20d7_KjU(), null, 2, null);
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function0 = constructor;
                                $composer2.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i2 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1103681496, "C:OmegaDisplays.kt#ekthvz");
                            if (frame != null && !frame.isRecycled()) {
                                $composer2.startReplaceGroup(-1103646684);
                                ComposerKt.sourceInformation($composer2, "355@18033L94");
                                ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(frame), "虚拟屏画面", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, $composer2, 25008, 232);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-1103523893);
                                ComposerKt.sourceInformation($composer2, "357@18157L87");
                                IconKt.m2682Iconww6aTOc(PhoneAndroidKt.getPhoneAndroid(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), s.m9385getInk20d7_KjU(), $composer2, 432, 0);
                                $composer2.endReplaceGroup();
                            }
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
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaDisplaysKt.Preview$lambda$44(frame, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void DeviceCommandBox(final Function0<Unit> function0, Composer $composer, final int $changed) {
                        Composer $composer2 = $composer.startRestartGroup(1083393855);
                        ComposerKt.sourceInformation($composer2, "C(DeviceCommandBox)366@18457L7,367@18481L31,368@18544L53,368@18527L70,369@18613L268,378@18998L1378,378@18886L1490:OmegaDisplays.kt#ekthvz");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1083393855, $dirty2, -1, "com.omegabot.ui.DeviceCommandBox (OmegaDisplays.kt:365)");
                            }
                            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(localOmegaSkin);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            OmegaSkin s = (OmegaSkin) objConsume;
                            $composer2.startReplaceGroup(-933290284);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaDisplays.kt#9igjgp");
                            Object it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            final MutableState text$delegate = (MutableState) it$iv;
                            $composer2.endReplaceGroup();
                            $composer2.startReplaceGroup(-933288246);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaDisplays.kt#9igjgp");
                            Object it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaDisplaysKt.DeviceCommandBox$lambda$49$lambda$48(text$delegate, (String) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            OmegaMicController mic = OmegaVoiceKt.rememberOmegaMic((Function1) it$iv2, $composer2, 6);
                            $composer2.startReplaceGroup(-933285823);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaDisplays.kt#9igjgp");
                            Object it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OmegaDisplaysKt.DeviceCommandBox$lambda$51$lambda$50(text$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            Function0 send = (Function0) it$iv3;
                            $composer2.endReplaceGroup();
                            OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6)), 0.0f, 1, null), "omega_device_command"), ComposableLambdaKt.rememberComposableLambda(577919668, true, new AnonymousClass1(mic, function0, s, send, text$delegate), $composer2, 54), $composer2, 54, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaDisplaysKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OmegaDisplaysKt.DeviceCommandBox$lambda$52(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final String DeviceCommandBox$lambda$46(MutableState<String> mutableState) {
                        MutableState<String> $this$getValue$iv = mutableState;
                        return $this$getValue$iv.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void DeviceCommandBox$lambda$47(MutableState<String> mutableState, String str) {
                        mutableState.setValue(str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit DeviceCommandBox$lambda$49$lambda$48(MutableState $text$delegate, String t) {
                        String str;
                        Intrinsics.checkNotNullParameter(t, "t");
                        if (StringsKt.isBlank(DeviceCommandBox$lambda$46($text$delegate))) {
                            str = t;
                        } else {
                            str = DeviceCommandBox$lambda$46($text$delegate) + StringUtils.SPACE + t;
                        }
                        $text$delegate.setValue(str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit DeviceCommandBox$lambda$51$lambda$50(MutableState $text$delegate) {
                        String t = StringsKt.trim((CharSequence) DeviceCommandBox$lambda$46($text$delegate)).toString();
                        if (t.length() > 0) {
                            OmegaHomeChat.INSTANCE.newChat(t);
                            OmegaShellState.INSTANCE.request(0);
                            OmegaToast.INSTANCE.show("已放进对话框，确认后发送", OmegaToastData.Tone.OK);
                            $text$delegate.setValue("");
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaDisplaysKt$DeviceCommandBox$1, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaDisplays.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ OmegaMicController $mic;
                        final /* synthetic */ Function0<Unit> $onOpenVoiceTest;
                        final /* synthetic */ OmegaSkin $s;
                        final /* synthetic */ Function0<Unit> $send;
                        final /* synthetic */ MutableState<String> $text$delegate;

                        AnonymousClass1(OmegaMicController omegaMicController, Function0<Unit> function0, OmegaSkin omegaSkin, Function0<Unit> function1, MutableState<String> mutableState) {
                            this.$mic = omegaMicController;
                            this.$onOpenVoiceTest = function0;
                            this.$s = omegaSkin;
                            this.$send = function1;
                            this.$text$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer, int $changed) {
                            Function0<ComposeUiNode> function0;
                            Function0<ComposeUiNode> function1;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer, "C379@19008L1177,397@20249L111:OmegaDisplays.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(577919668, $changed, -1, "com.omegabot.ui.DeviceCommandBox.<anonymous> (OmegaDisplays.kt:379)");
                            }
                            Modifier modifier$iv = PaddingKt.m838paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            final OmegaSkin omegaSkin = this.$s;
                            OmegaMicController omegaMicController = this.$mic;
                            Function0<Unit> function2 = this.$send;
                            final MutableState<String> mutableState = this.$text$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 2028470010, "C381@19256L13,384@19519L172,380@19194L512,388@19719L28,389@19760L19,390@19792L28,391@19833L342:OmegaDisplays.kt#ekthvz");
                            String strDeviceCommandBox$lambda$46 = OmegaDisplaysKt.DeviceCommandBox$lambda$46(mutableState);
                            TextStyle body = OmegaType.INSTANCE.getBody();
                            TextStyle textStyleM7406copyp1EtxEg = body.m7406copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m7321getColor0d7_KjU() : omegaSkin.m9384getInk0d7_KjU(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                            SolidColor solidColor = new SolidColor(omegaSkin.m9377getAccent0d7_KjU(), null);
                            Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m7946constructorimpl(8), 1, null);
                            $composer.startReplaceGroup(758173216);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaDisplays.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$DeviceCommandBox$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OmegaDisplaysKt.AnonymousClass1.invoke$lambda$3$lambda$1$lambda$0(mutableState, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            BasicTextFieldKt.BasicTextField(strDeviceCommandBox$lambda$46, (Function1<? super String, Unit>) it$iv, modifierM837paddingVpY3zN4$default, false, false, textStyleM7406copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(2028808435, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaDisplaysKt$DeviceCommandBox$1$1$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function3, Composer composer, Integer num) {
                                    invoke((Function2<? super Composer, ? super Integer, Unit>) function3, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer2, int $changed2) {
                                    Function0<ComposeUiNode> function3;
                                    Intrinsics.checkNotNullParameter(inner, "inner");
                                    ComposerKt.sourceInformation($composer2, "C385@19550L123:OmegaDisplays.kt#ekthvz");
                                    int $dirty = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty |= $composer2.changedInstance(inner) ? 4 : 2;
                                    }
                                    if (($dirty & 19) == 18 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2028808435, $dirty, -1, "com.omegabot.ui.DeviceCommandBox.<anonymous>.<anonymous>.<anonymous> (OmegaDisplays.kt:385)");
                                    }
                                    OmegaSkin omegaSkin2 = omegaSkin;
                                    MutableState<String> mutableState2 = mutableState;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Modifier modifier$iv2 = Modifier.INSTANCE;
                                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function3 = constructor2;
                                        $composer2.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    int i4 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1853429761, "C385@19664L7:OmegaDisplays.kt#ekthvz");
                                    $composer2.startReplaceGroup(910043259);
                                    ComposerKt.sourceInformation($composer2, "385@19576L86");
                                    if (OmegaDisplaysKt.DeviceCommandBox$lambda$46(mutableState2).length() == 0) {
                                        TextStyle body2 = OmegaType.INSTANCE.getBody();
                                        long jM9385getInk20d7_KjU = omegaSkin2.m9385getInk20d7_KjU();
                                        TextKt.m3225Text4IGK_g("让 Omega 在虚拟屏上做点什么…", (Modifier) null, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body2, $composer2, 6, 0, 65530);
                                    }
                                    $composer2.endReplaceGroup();
                                    inner.invoke($composer2, Integer.valueOf($dirty & 14));
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54), $composer, 805306416, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 15832);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                            OmegaVoiceKt.m9426OmegaMicButton6a0pyJM(omegaMicController, null, 0.0f, $composer, 0, 6);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                            Modifier modifier$iv2 = OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape()), StringsKt.isBlank(OmegaDisplaysKt.DeviceCommandBox$lambda$46(mutableState)) ? omegaSkin.m9382getGlass0d7_KjU() : omegaSkin.m9377getAccent0d7_KjU(), null, 2, null), true ^ StringsKt.isBlank(OmegaDisplaysKt.DeviceCommandBox$lambda$46(mutableState)), false, function2, 2, null);
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function1 = constructor2;
                                $composer.createNode(function1);
                            } else {
                                function1 = constructor2;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i4 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 37539052, "C394@20072L101:OmegaDisplays.kt#ekthvz");
                            OmegaIconsKt.m9205OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getArrowUp(), "发送", null, Dp.m7946constructorimpl(20), StringsKt.isBlank(OmegaDisplaysKt.DeviceCommandBox$lambda$46(mutableState)) ? omegaSkin.m9385getInk20d7_KjU() : omegaSkin.m9388getOnAccent0d7_KjU(), false, 0L, null, false, $composer, 3126, 484);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (!(this.$mic.getState() instanceof OmegaVoice.State.Idle)) {
                                OmegaVoiceKt.OmegaMicStatus(this.$mic, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10), 2, null), this.$onOpenVoiceTest, $composer, 48, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$1$lambda$0(MutableState $text$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            OmegaDisplaysKt.DeviceCommandBox$lambda$47($text$delegate, it);
                            return Unit.INSTANCE;
                        }
                    }
                }
