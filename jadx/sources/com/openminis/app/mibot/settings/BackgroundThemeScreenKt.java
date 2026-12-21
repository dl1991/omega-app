package com.openminis.app.mibot.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.glass.BackdropMode;
import com.openminis.app.ui.glass.BackdropMotion;
import com.openminis.app.ui.glass.GlassPrefs;
import com.openminis.app.ui.glass.GlassSettings;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: BackgroundThemeScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\u001a)\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006²\u0006\n\u0010\u0007\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"BackgroundThemeScreen", "", "onBack", "Lkotlin/Function0;", "onMoreAppearance", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", Routes.SETTINGS, "Lcom/openminis/app/ui/glass/GlassSettings;", "themeMode", "", "photoError", "", "importing", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackgroundThemeScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundThemeScreen$lambda$18(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        BackgroundThemeScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BackgroundThemeScreen(final Function0<Unit> onBack, Function0<Unit> onMoreAppearance, Composer $composer, final int $changed) {
        Composer $composer2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onMoreAppearance, "onMoreAppearance");
        Composer $composer3 = $composer.startRestartGroup(122097094);
        ComposerKt.sourceInformation($composer3, "C(BackgroundThemeScreen)74@3250L7,75@3278L38,75@3317L16,76@3350L76,77@3448L63,78@3534L42,79@3598L34,80@3649L24,96@4338L42,96@4261L119,97@4475L42,97@4401L116,103@4745L32,103@4796L6436,103@4723L6509:BackgroundThemeScreen.kt#3ndvb8");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onMoreAppearance) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function0 = onMoreAppearance;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(122097094, $dirty2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen (BackgroundThemeScreen.kt:73)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(1615360731);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(ctx);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = GlassPrefs.INSTANCE.flow(ctx);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            State settings$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1615363073);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = ctx.getSharedPreferences(AppearanceScreenKt.PREF_APPEARANCE, 0);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            SharedPreferences prefs = (SharedPreferences) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1615366196);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(AppearanceScreenKt.KEY_THEME_MODE, 0));
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableIntState themeMode$delegate = (MutableIntState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1615368927);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            final MutableState photoError$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1615370967);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            final MutableState importing$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            $composer3.startReplaceGroup(1615394655);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(scope) | $composer3.changedInstance(ctx);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$13$lambda$12(scope, importing$delegate, ctx, photoError$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher picker = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) it$iv6, $composer3, 0);
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            $composer3.startReplaceGroup(1615399039);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(scope) | $composer3.changedInstance(ctx);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$15$lambda$14(scope, importing$delegate, ctx, photoError$delegate, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer3.endReplaceGroup();
            ManagedActivityResultLauncher docPicker = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) it$iv7, $composer3, 0);
            $composer2 = $composer3;
            function0 = onMoreAppearance;
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("背景与主题", "Background & theme", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-525848857, true, new AnonymousClass1(prefs, themeMode$delegate, ctx, settings$delegate, picker, docPicker, importing$delegate, photoError$delegate, onMoreAppearance), $composer3, 54), $composer3, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$18(onBack, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlassSettings BackgroundThemeScreen$lambda$1(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BackgroundThemeScreen$lambda$4(MutableIntState $themeMode$delegate) {
        MutableIntState $this$getValue$iv = $themeMode$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundThemeScreen$lambda$5(MutableIntState $themeMode$delegate, int i) {
        $themeMode$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BackgroundThemeScreen$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundThemeScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundThemeScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void BackgroundThemeScreen$importUri(CoroutineScope scope, MutableState<Boolean> mutableState, Context ctx, MutableState<String> mutableState2, Uri uri) {
        BackgroundThemeScreen$lambda$11(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1(ctx, uri, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundThemeScreen$lambda$13$lambda$12(CoroutineScope $scope, MutableState $importing$delegate, Context $ctx, MutableState $photoError$delegate, Uri uri) {
        if (uri != null) {
            BackgroundThemeScreen$importUri($scope, $importing$delegate, $ctx, $photoError$delegate, uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundThemeScreen$lambda$15$lambda$14(CoroutineScope $scope, MutableState $importing$delegate, Context $ctx, MutableState $photoError$delegate, Uri uri) {
        if (uri != null) {
            BackgroundThemeScreen$importUri($scope, $importing$delegate, $ctx, $photoError$delegate, uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundThemeScreen$pick(ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            managedActivityResultLauncher2.launch(new String[]{"image/*"});
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $docPicker;
        final /* synthetic */ MutableState<Boolean> $importing$delegate;
        final /* synthetic */ Function0<Unit> $onMoreAppearance;
        final /* synthetic */ MutableState<String> $photoError$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> $picker;
        final /* synthetic */ SharedPreferences $prefs;
        final /* synthetic */ State<GlassSettings> $settings$delegate;
        final /* synthetic */ MutableIntState $themeMode$delegate;

        AnonymousClass1(SharedPreferences sharedPreferences, MutableIntState mutableIntState, Context context, State<GlassSettings> state, ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Function0<Unit> function0) {
            this.$prefs = sharedPreferences;
            this.$themeMode$delegate = mutableIntState;
            this.$ctx = context;
            this.$settings$delegate = state;
            this.$picker = managedActivityResultLauncher;
            this.$docPicker = managedActivityResultLauncher2;
            this.$importing$delegate = mutableState;
            this.$photoError$delegate = mutableState2;
            this.$onMoreAppearance = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C01941 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ SharedPreferences $prefs;
            final /* synthetic */ MutableIntState $themeMode$delegate;

            C01941(SharedPreferences sharedPreferences, MutableIntState mutableIntState) {
                this.$prefs = sharedPreferences;
                this.$themeMode$delegate = mutableIntState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C*107@4905L26,107@4935L59,108@5019L33,108@5056L74,109@5155L31,109@5190L64,113@5462L138,117@5633L59,111@5322L389:BackgroundThemeScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-518300598, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:106)");
                    }
                    boolean z = true;
                    int i = 2;
                    Iterable $this$forEachIndexed$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(0, TuplesKt.to(LangKt.t("跟随系统", "Follow system", $composer, 54), LangKt.t("跟随系统浅色 / 深色", "Follows the system light / dark setting", $composer, 54))), TuplesKt.to(1, TuplesKt.to(LangKt.t("浅色 · 暖瓷", "Light · porcelain", $composer, 54), LangKt.t("暖瓷白底，低对比天空，朱砂强调色", "Warm porcelain, low-contrast sky, cinnabar accent", $composer, 54))), TuplesKt.to(2, TuplesKt.to(LangKt.t("深色 · 石墨", "Dark · graphite", $composer, 54), LangKt.t("冷石墨底，层叠玻璃，微光星点", "Cool graphite, layered glass, faint stars", $composer, 54)))});
                    final SharedPreferences sharedPreferences = this.$prefs;
                    final MutableIntState mutableIntState = this.$themeMode$delegate;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair = (Pair) item$iv;
                        int i2 = index$iv;
                        final int mode = ((Number) pair.component1()).intValue();
                        Pair txt = (Pair) pair.component2();
                        String str = (String) txt.getFirst();
                        String str2 = (String) txt.getSecond();
                        boolean z2 = i2 < i ? z : false;
                        $composer.startReplaceGroup(426401852);
                        ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(mode) | $composer.changedInstance(sharedPreferences);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BackgroundThemeScreenKt.AnonymousClass1.C01941.invoke$lambda$2$lambda$1$lambda$0(mode, sharedPreferences, mutableIntState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MibotUiKt.m9841MibotRow8r3B23s(str, str2, null, 0L, (Function0) it$iv, z2, ComposableLambdaKt.rememberComposableLambda(227641993, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C117@5658L32:BackgroundThemeScreen.kt#3ndvb8");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(227641993, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:117)");
                                }
                                if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$4(mutableIntState) == mode) {
                                    MibotUiKt.StatusChip("✓", ChipKind.ACCENT, $composer2, 54);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), false, $composer, 14155776, 12);
                        index$iv = index$iv2;
                        mutableIntState = mutableIntState;
                        i = 2;
                        sharedPreferences = sharedPreferences;
                        z = true;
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
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(int $mode, SharedPreferences $prefs, MutableIntState $themeMode$delegate) {
                BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$5($themeMode$delegate, $mode);
                $prefs.edit().putInt(AppearanceScreenKt.KEY_THEME_MODE, $mode).apply();
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            int i;
            Function0<ComposeUiNode> function0;
            long jColor;
            long jM9817hairlineWaAFU9c;
            Function0<ComposeUiNode> function1;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C104@4825L16,104@4806L36,105@4861L874,105@4851L884,122@5764L21,122@5745L41,123@5805L1502,123@5795L1512,200@11040L20,200@11021L40,201@11080L110,201@11070L120,204@11199L27:BackgroundThemeScreen.kt#3ndvb8");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-525848857, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous> (BackgroundThemeScreen.kt:104)");
            }
            MibotUiKt.MibotSectionHeader(LangKt.t("主题", "Theme", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-518300598, true, new C01941(this.$prefs, this.$themeMode$delegate), $composer, 54), $composer, 3072, 7);
            MibotUiKt.MibotSectionHeader(LangKt.t("背景", "Background", $composer, 54), null, null, $composer, 0, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(243030259, true, new AnonymousClass2(this.$ctx, this.$settings$delegate, this.$picker, this.$docPicker, this.$importing$delegate), $composer, 54), $composer, 3072, 7);
            $composer.startReplaceGroup(1578429066);
            ComposerKt.sourceInformation($composer, "148@7458L30,148@7439L50,149@7512L968,149@7502L978");
            if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getMode() == BackdropMode.AMBIENT || (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getMode() == BackdropMode.PHOTO && BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getFogOverPhoto())) {
                MibotUiKt.MibotSectionHeader(LangKt.t("动态背景", "Background motion", $composer, 54), null, null, $composer, 0, 6);
                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-818878641, true, new AnonymousClass3(this.$ctx, this.$settings$delegate), $composer, 54), $composer, 3072, 7);
            }
            $composer.endReplaceGroup();
            String it = BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$7(this.$photoError$delegate);
            $composer.startReplaceGroup(1578466401);
            ComposerKt.sourceInformation($composer, "*164@8534L41,164@8604L11,164@8529L241");
            if (it != null) {
                TextKt.m3225Text4IGK_g(LangKt.t("无法加载图片：", "Couldn't load the image: ", $composer, 54) + it, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(28), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(28), 0.0f, 8, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131056);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1578476130);
            ComposerKt.sourceInformation($composer, "168@8863L23,168@8844L43,169@8972L336,169@8900L408,173@9361L400,173@9321L440,181@9774L107");
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getMode() == BackdropMode.PHOTO) {
                MibotUiKt.MibotSectionHeader(LangKt.t("照片遮罩", "Photo veil", $composer, 54), null, null, $composer, 0, 6);
                MibotUiKt.MibotCard(null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), ComposableLambdaKt.rememberComposableLambda(-849660232, true, new AnonymousClass5(this.$ctx, this.$settings$delegate), $composer, 54), $composer, 3456, 3);
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null);
                final Context context = this.$ctx;
                final State<GlassSettings> state = this.$settings$delegate;
                MibotUiKt.MibotCard(modifierM839paddingqDBjuR0$default, null, null, ComposableLambdaKt.rememberComposableLambda(1503755745, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt.BackgroundThemeScreen.1.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer2, "C175@9409L35,176@9466L66,178@9602L126,174@9379L368:BackgroundThemeScreen.kt#3ndvb8");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1503755745, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:174)");
                            }
                            MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("照片上叠加薄雾", "Haze over the photo", $composer2, 54), LangKt.t("在照片上缓慢飘过一层极淡的薄雾", "A very faint drifting haze over your photo", $composer2, 54), null, 0L, null, false, ComposableLambdaKt.rememberComposableLambda(-913881949, true, new C01961(context, state), $composer2, 54), false, $composer2, 14155776, 60);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$6$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01961 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ Context $ctx;
                        final /* synthetic */ State<GlassSettings> $settings$delegate;

                        C01961(Context context, State<GlassSettings> state) {
                            this.$ctx = context;
                            this.$settings$delegate = state;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(Context $ctx, final boolean on) {
                            GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$6$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass6.C01961.invoke$lambda$2$lambda$1$lambda$0(on, (GlassSettings) obj);
                                }
                            });
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final GlassSettings invoke$lambda$2$lambda$1$lambda$0(boolean $on, GlassSettings it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : null, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : $on, (254 & 128) != 0 ? it.motion : null);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "C178@9662L63,178@9604L122:BackgroundThemeScreen.kt#3ndvb8");
                            if (($changed & 3) == 2 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-913881949, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:178)");
                            }
                            boolean fogOverPhoto = BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getFogOverPhoto();
                            $composer.startReplaceGroup(426536177);
                            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$ctx);
                            final Context context = this.$ctx;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$6$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass6.C01961.invoke$lambda$2$lambda$1(context, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SwitchKt.Switch(fogOverPhoto, (Function1) it$iv, null, null, false, null, null, $composer, 0, ConfigOffloadHandler.EXIT_TIMEOUT);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }
                }, $composer, 54), $composer, 3078, 6);
                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                final ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher = this.$picker;
                final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2 = this.$docPicker;
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, str);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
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
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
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
                int i3 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1581275718, "C181@9817L25,181@9868L10,181@9805L74:BackgroundThemeScreen.kt#3ndvb8");
                String strT = LangKt.t("更换照片", "Change photo", $composer, 54);
                $composer.startReplaceGroup(-1057367811);
                ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(managedActivityResultLauncher2);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackgroundThemeScreenKt.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(managedActivityResultLauncher, managedActivityResultLauncher2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT, (Function0) it$iv, null, false, true, false, $composer, CpioConstants.C_ISBLK, 44);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1578511691);
            ComposerKt.sourceInformation($composer, "184@9974L17,184@9955L37,187@10226L690,197@10943L57,197@10929L72");
            if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getMode() == BackdropMode.PLAIN) {
                MibotUiKt.MibotSectionHeader(LangKt.t("颜色", "Colour", $composer, 54), null, null, $composer, 0, 6);
                List swatches = CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4294243574L))), Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4294967295L))), Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4293585645L))), Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4279374354L))), Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4278190080L))), Integer.valueOf(ColorKt.m5257toArgb8_81llA(ColorKt.Color(4279966492L)))});
                Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(24), 0.0f, 2, null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                final Context context2 = this.$ctx;
                State<GlassSettings> state2 = this.$settings$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, str);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv2 = (54 << 3) & 112;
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
                    function0 = constructor2;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor2;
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
                int $changed$iv = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((54 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1581835020, "C:BackgroundThemeScreen.kt#3ndvb8");
                $composer.startReplaceGroup(-1057351442);
                ComposerKt.sourceInformation($composer, "*193@10804L57,190@10502L382");
                List $this$forEach$iv = swatches;
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    List swatches2 = swatches;
                    final int argb = ((Number) element$iv).intValue();
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    $composer.startReplaceGroup(-1057350437);
                    ComposerKt.sourceInformation($composer, "189@10436L8");
                    if (argb == 0) {
                        long jM9795accentWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6);
                        jColor = Color.m5201copywmQWz5c(jM9795accentWaAFU9c, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9795accentWaAFU9c) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9795accentWaAFU9c) : 0.0f);
                    } else {
                        jColor = ColorKt.Color(argb);
                    }
                    long c = jColor;
                    $composer.endReplaceGroup();
                    int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                    Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), RoundedCornerShapeKt.getCircleShape()), c, null, 2, null);
                    float fM7946constructorimpl = BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state2).getSolidColor() == argb ? Dp.m7946constructorimpl(3) : Dp.m7946constructorimpl(1);
                    if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state2).getSolidColor() == argb) {
                        $composer.startReplaceGroup(426569786);
                        ComposerKt.sourceInformation($composer, "192@10714L8");
                        jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6);
                    } else {
                        $composer.startReplaceGroup(426570620);
                        ComposerKt.sourceInformation($composer, "192@10740L10");
                        jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer, 6);
                    }
                    $composer.endReplaceGroup();
                    RowScope $this$invoke_u24lambda_u249 = $this$invoke_u24lambda_u248;
                    int $changed$iv2 = $changed$iv;
                    Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, jM9817hairlineWaAFU9c, RoundedCornerShapeKt.getCircleShape());
                    $composer.startReplaceGroup(426572715);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(context2) | $composer.changed(argb);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BackgroundThemeScreenKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$6$lambda$5(context2, argb);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BoxKt.Box(ClickableKt.m300clickableoSLSa3U(modifierM272borderxT4_qwU, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), $composer, 0);
                    $this$invoke_u24lambda_u248 = $this$invoke_u24lambda_u249;
                    swatches = swatches2;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach;
                    state2 = state2;
                    $changed$iv = $changed$iv2;
                    $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                i = 54;
                MibotUiKt.MibotFootnote(LangKt.t("第一个 = 跟随主题的默认底色。", "The first one follows the theme.", $composer, 54), $composer, 0);
            } else {
                i = 54;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader(LangKt.t("界面", "Interface", $composer, i), null, null, $composer, 0, 6);
            final Function0<Unit> function2 = this.$onMoreAppearance;
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-739963118, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt.BackgroundThemeScreen.1.9
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer2, "C202@11103L42,202@11094L86:BackgroundThemeScreen.kt#3ndvb8");
                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-739963118, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:202)");
                    }
                    MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("字体、语言与显示", "Fonts, language & display", $composer2, 54), null, null, 0L, function2, false, null, false, $composer2, 48, 236);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 3072, 7);
            BoxKt.Box(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $docPicker;
            final /* synthetic */ MutableState<Boolean> $importing$delegate;
            final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> $picker;
            final /* synthetic */ State<GlassSettings> $settings$delegate;

            AnonymousClass2(Context context, State<GlassSettings> state, ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2, MutableState<Boolean> mutableState) {
                this.$ctx = context;
                this.$settings$delegate = state;
                this.$picker = managedActivityResultLauncher;
                this.$docPicker = managedActivityResultLauncher2;
                this.$importing$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C125@5845L28,126@5891L180,128@6152L67,129@6248L79,124@5819L523,132@6381L16,135@6606L148,136@6783L200,131@6355L643,142@7037L23,143@7111L65,144@7205L77,141@7011L286:BackgroundThemeScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(243030259, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:124)");
                    }
                    String strT = LangKt.t("氛围天空", "Atmospheric sky", $composer, 54);
                    String strT2 = LangKt.t("随时段变化的柔和天色与极淡薄雾；天气只做克制的叠加（细雨、微雪、星点、阴天降饱和）", "Soft time-of-day sky with a faint haze; weather is a restrained overlay (thin rain, tiny snow, faint stars, overcast desaturation)", $composer, 54);
                    $composer.startReplaceGroup(-1057486666);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$ctx);
                    final Context context = this.$ctx;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1(context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    final State<GlassSettings> state = this.$settings$delegate;
                    MibotUiKt.m9841MibotRow8r3B23s(strT, strT2, null, 0L, (Function0) it$iv, true, ComposableLambdaKt.rememberComposableLambda(1976873653, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt.BackgroundThemeScreen.1.2.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C129@6293L32:BackgroundThemeScreen.kt#3ndvb8");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1976873653, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:129)");
                            }
                            if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state).getMode() == BackdropMode.AMBIENT) {
                                MibotUiKt.StatusChip("✓", ChipKind.ACCENT, $composer2, 54);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), false, $composer, 14352384, 12);
                    String strT3 = LangKt.t("照片", "Photo", $composer, 54);
                    if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getPhotoPath() != null) {
                        $composer.startReplaceGroup(-1057477252);
                        ComposerKt.sourceInformation($composer, "133@6447L41");
                        str = "已选择 · 点此更换";
                        str2 = "Chosen · tap to change";
                    } else {
                        $composer.startReplaceGroup(-1057475758);
                        ComposerKt.sourceInformation($composer, "133@6494L31");
                        str = "从相册选择";
                        str2 = "Pick from gallery";
                    }
                    String strT4 = LangKt.t(str, str2, $composer, 54);
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1057472057);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(this.$settings$delegate) | $composer.changedInstance(this.$picker) | $composer.changedInstance(this.$docPicker) | $composer.changedInstance(this.$ctx);
                    final Context context2 = this.$ctx;
                    final State<GlassSettings> state2 = this.$settings$delegate;
                    final ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher = this.$picker;
                    final ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher2 = this.$docPicker;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(context2, state2, managedActivityResultLauncher, managedActivityResultLauncher2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    final MutableState<Boolean> mutableState = this.$importing$delegate;
                    final State<GlassSettings> state3 = this.$settings$delegate;
                    MibotUiKt.m9841MibotRow8r3B23s(strT3, strT4, null, 0L, (Function0) it$iv2, true, ComposableLambdaKt.rememberComposableLambda(-1059775252, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt.BackgroundThemeScreen.1.2.4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C:BackgroundThemeScreen.kt#3ndvb8");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1059775252, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:137)");
                                }
                                if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$10(mutableState)) {
                                    $composer2.startReplaceGroup(426445216);
                                    ComposerKt.sourceInformation($composer2, "137@6831L19,137@6820L46");
                                    MibotUiKt.StatusChip(LangKt.t("处理中", "Working", $composer2, 54), ChipKind.WARN, $composer2, 48);
                                    $composer2.endReplaceGroup();
                                } else {
                                    if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state3).getMode() == BackdropMode.PHOTO) {
                                        $composer2.startReplaceGroup(426448818);
                                        ComposerKt.sourceInformation($composer2, "138@6933L32");
                                        MibotUiKt.StatusChip("✓", ChipKind.ACCENT, $composer2, 54);
                                    } else {
                                        $composer2.startReplaceGroup(335042224);
                                    }
                                    $composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), false, $composer, 14352384, 12);
                    String strT5 = LangKt.t("纯色", "Solid colour", $composer, 54);
                    $composer.startReplaceGroup(-1057455980);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(this.$ctx);
                    final Context context3 = this.$ctx;
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$8$lambda$7(context3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    final State<GlassSettings> state4 = this.$settings$delegate;
                    MibotUiKt.m9841MibotRow8r3B23s(strT5, null, null, 0L, (Function0) it$iv3, false, ComposableLambdaKt.rememberComposableLambda(-1617759315, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt.BackgroundThemeScreen.1.2.6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C144@7248L32:BackgroundThemeScreen.kt#3ndvb8");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1617759315, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:144)");
                            }
                            if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state4).getMode() == BackdropMode.PLAIN) {
                                MibotUiKt.StatusChip("✓", ChipKind.ACCENT, $composer2, 54);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), false, $composer, 14155824, 44);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(Context $ctx) {
                GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0((GlassSettings) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GlassSettings invoke$lambda$2$lambda$1$lambda$0(GlassSettings it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : BackdropMode.AMBIENT, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(Context $ctx, State $settings$delegate, ManagedActivityResultLauncher $picker, ManagedActivityResultLauncher $docPicker) {
                if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1($settings$delegate).getPhotoPath() == null || BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1($settings$delegate).getMode() == BackdropMode.PHOTO) {
                    BackgroundThemeScreenKt.BackgroundThemeScreen$pick($picker, $docPicker);
                } else {
                    GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3((GlassSettings) obj);
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GlassSettings invoke$lambda$5$lambda$4$lambda$3(GlassSettings it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : BackdropMode.PHOTO, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(Context $ctx) {
                GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$8$lambda$7$lambda$6((GlassSettings) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GlassSettings invoke$lambda$8$lambda$7$lambda$6(GlassSettings it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : BackdropMode.PLAIN, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ State<GlassSettings> $settings$delegate;

            AnonymousClass3(Context context, State<GlassSettings> state) {
                this.$ctx = context;
                this.$settings$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C*151@7609L12,151@7625L143,152@7845L20,152@7869L53,153@7995L13,153@8012L43,157@8276L50,158@8363L62,155@8128L320:BackgroundThemeScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-818878641, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:150)");
                    }
                    boolean z = true;
                    int i = 2;
                    Iterable $this$forEachIndexed$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(BackdropMotion.FULL, TuplesKt.to(LangKt.t("开", "On", $composer, 54), LangKt.t("薄雾缓慢流动，最高 30 帧；后台、熄屏、省电或关闭系统动画时自动暂停", "Haze drifts slowly, ≤30 fps; pauses in background, screen off, battery saver or with animations off", $composer, 54))), TuplesKt.to(BackdropMotion.REDUCED, TuplesKt.to(LangKt.t("降低动态", "Reduced", $composer, 54), LangKt.t("更慢更省电（约 8 帧）", "Slower and lighter (about 8 fps)", $composer, 54))), TuplesKt.to(BackdropMotion.OFF, TuplesKt.to(LangKt.t("关", "Off", $composer, 54), LangKt.t("静态天色，不播放动画", "Static sky, no animation", $composer, 54)))});
                    final Context context = this.$ctx;
                    final State<GlassSettings> state = this.$settings$delegate;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Pair pair = (Pair) item$iv;
                        int i2 = index$iv;
                        final BackdropMotion m = (BackdropMotion) pair.component1();
                        Pair txt = (Pair) pair.component2();
                        String str = (String) txt.getFirst();
                        String str2 = (String) txt.getSecond();
                        boolean z2 = i2 < i ? z : false;
                        $composer.startReplaceGroup(426491812);
                        ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(m);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$1(context, m);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MibotUiKt.m9841MibotRow8r3B23s(str, str2, null, 0L, (Function0) it$iv, z2, ComposableLambdaKt.rememberComposableLambda(479040206, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$3$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C158@8391L32:BackgroundThemeScreen.kt#3ndvb8");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(479040206, $changed2, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:158)");
                                }
                                if (BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(state).getMotion() == m) {
                                    MibotUiKt.StatusChip("✓", ChipKind.ACCENT, $composer2, 54);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), false, $composer, 14155776, 12);
                        index$iv = index$iv2;
                        state = state;
                        i = 2;
                        context = context;
                        z = true;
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
            public static final Unit invoke$lambda$3$lambda$2$lambda$1(Context $ctx, final BackdropMotion $m) {
                GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$1$lambda$0($m, (GlassSettings) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GlassSettings invoke$lambda$3$lambda$2$lambda$1$lambda$0(BackdropMotion $m, GlassSettings it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : null, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : $m);
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: BackgroundThemeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ State<GlassSettings> $settings$delegate;

            AnonymousClass5(Context context, State<GlassSettings> state) {
                this.$ctx = context;
                this.$settings$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(Context $ctx, final float v) {
                GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$2$lambda$1$lambda$0(v, (GlassSettings) obj);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GlassSettings invoke$lambda$2$lambda$1$lambda$0(float $v, GlassSettings it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : null, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : $v, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C170@9035L52,170@8990L124,171@9136L42,171@9265L11,171@9131L163:BackgroundThemeScreen.kt#3ndvb8");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-849660232, $changed, -1, "com.openminis.app.mibot.settings.BackgroundThemeScreen.<anonymous>.<anonymous> (BackgroundThemeScreen.kt:170)");
                }
                float dim = BackgroundThemeScreenKt.BackgroundThemeScreen$lambda$1(this.$settings$delegate).getDim();
                $composer.startReplaceGroup(-1057394425);
                ComposerKt.sourceInformation($composer, "CC(remember):BackgroundThemeScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$ctx);
                final Context context = this.$ctx;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackgroundThemeScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$2$lambda$1(context, ((Float) obj).floatValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SliderKt.Slider(dim, (Function1) it$iv, null, false, RangesKt.rangeTo(0.15f, 0.9f), 0, null, null, null, $composer, 0, 492);
                TextKt.m3225Text4IGK_g(LangKt.t("越高文字越清楚", "Higher = more legible text", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(ManagedActivityResultLauncher $picker, ManagedActivityResultLauncher $docPicker) {
            BackgroundThemeScreenKt.BackgroundThemeScreen$pick($picker, $docPicker);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(Context $ctx, final int $argb) {
            GlassPrefs.INSTANCE.update($ctx, new Function1() { // from class: com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackgroundThemeScreenKt.AnonymousClass1.invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4($argb, (GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(int $argb, GlassSettings it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : null, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : 0.0f, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : $argb, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
        }
    }
}
