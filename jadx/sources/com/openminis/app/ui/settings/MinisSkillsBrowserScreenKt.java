package com.openminis.app.ui.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.compose.BackHandlerKt;
import androidx.autofill.HintConstants;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.ErrorKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.browser.GoogleAuthRouter;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import java.util.Collection;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a@\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\rH\u0082@¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002"}, d2 = {"MinisSkillsBrowserScreen", "", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "onBack", "Lkotlin/Function0;", "(Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "importSkillFromCurrentUrl", "context", "Landroid/content/Context;", ImagesContract.URL, "", "onStateChange", "Lkotlin/Function2;", "Lcom/openminis/app/ui/settings/HudState;", "(Landroid/content/Context;Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSkillDirectoryUrl", "", "toRawGitHubUrl", "parseSkillName", "content", "extractBody", "slugify", HintConstants.AUTOFILL_HINT_NAME, "app_githubDebug", "currentUrl", "hudState", "hudMessage", "webViewRef", "Landroid/webkit/WebView;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MinisSkillsBrowserScreenKt {

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt", f = "MinisSkillsBrowserScreen.kt", i = {0, 1, 1, 1, 1, 2, 3, 3, 3, 4, 5, 6, 7, 8}, l = {269, 284, 287, 296, 305, 318, 322, 327, 332}, m = "importSkillFromCurrentUrl", n = {"onStateChange", "context", ImagesContract.URL, "skillRepository", "onStateChange", "onStateChange", "context", "skillRepository", "onStateChange", "onStateChange", "onStateChange", "onStateChange", "onStateChange", "onStateChange"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2", "L$0", "L$0", "L$0", "L$0", "L$0"})
    static final class C19511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C19511(Continuation<? super C19511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MinisSkillsBrowserScreenKt.importSkillFromCurrentUrl(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSkillsBrowserScreen$lambda$14(SkillRepository skillRepository, Function0 function0, int i, Composer composer, int i2) {
        MinisSkillsBrowserScreen(skillRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MinisSkillsBrowserScreen(final SkillRepository skillRepository, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(skillRepository, "skillRepository");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1470815870);
        ComposerKt.sourceInformation($composer3, "C(MinisSkillsBrowserScreen)P(1)72@2909L7,73@2939L71,74@3031L44,75@3098L31,76@3152L43,77@3212L24,82@3484L151,90@3640L32,93@3705L1939,131@5685L11,132@5715L7146,92@3678L9183:MinisSkillsBrowserScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(skillRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1470815870, $dirty2, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen (MinisSkillsBrowserScreen.kt:71)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-2011559996);
            ComposerKt.sourceInformation($composer3, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("https://github.com/OpenMinis/MinisSkills", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState currentUrl$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2011557079);
            ComposerKt.sourceInformation($composer3, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(HudState.HIDDEN, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState hudState$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2011554948);
            ComposerKt.sourceInformation($composer3, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState hudMessage$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2011553208);
            ComposerKt.sourceInformation($composer3, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState webViewRef$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-2011542476);
            ComposerKt.sourceInformation($composer3, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$13$lambda$12(onBack, webViewRef$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final Function0 handleBack = (Function0) it$iv5;
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(false, handleBack, $composer3, 0, 1);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1763336250, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C101@4288L221,106@4537L928,127@5578L11,126@5510L109,99@4127L1507:MinisSkillsBrowserScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1763336250, $changed2, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen.<anonymous> (MinisSkillsBrowserScreen.kt:99)");
                        }
                        Function2<Composer, Integer, Unit> function2M11955getLambda1$app_githubDebug = ComposableSingletons$MinisSkillsBrowserScreenKt.INSTANCE.m11955getLambda1$app_githubDebug();
                        final Function0<Unit> function0 = handleBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M11955getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(1123123444, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C102@4310L181:MinisSkillsBrowserScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1123123444, $changed3, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen.<anonymous>.<anonymous> (MinisSkillsBrowserScreen.kt:102)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MinisSkillsBrowserScreenKt.INSTANCE.m11956getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(1312200541, true, new AnonymousClass2(scope, context, skillRepository, currentUrl$delegate, hudState$delegate, hudMessage$delegate), $composer4, 54), 0.0f, null, TopAppBarDefaults.INSTANCE.m3396topAppBarColorszjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getBackground(), 0L, 0L, 0L, 0L, $composer4, TopAppBarDefaults.$stable << 15, 30), null, $composer4, 3462, 178);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ MutableState<String> $currentUrl$delegate;
                    final /* synthetic */ MutableState<String> $hudMessage$delegate;
                    final /* synthetic */ MutableState<HudState> $hudState$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ SkillRepository $skillRepository;

                    AnonymousClass2(CoroutineScope coroutineScope, Context context, SkillRepository skillRepository, MutableState<String> mutableState, MutableState<HudState> mutableState2, MutableState<String> mutableState3) {
                        this.$scope = coroutineScope;
                        this.$context = context;
                        this.$skillRepository = skillRepository;
                        this.$currentUrl$delegate = mutableState;
                        this.$hudState$delegate = mutableState2;
                        this.$hudMessage$delegate = mutableState3;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C108@4610L594,107@4559L888:MinisSkillsBrowserScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1312200541, $changed, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen.<anonymous>.<anonymous> (MinisSkillsBrowserScreen.kt:107)");
                            }
                            $composer.startReplaceGroup(1992823085);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$context) | $composer.changedInstance(this.$skillRepository);
                            final CoroutineScope coroutineScope = this.$scope;
                            final Context context = this.$context;
                            final SkillRepository skillRepository = this.$skillRepository;
                            final MutableState<String> mutableState = this.$currentUrl$delegate;
                            final MutableState<HudState> mutableState2 = this.$hudState$delegate;
                            final MutableState<String> mutableState3 = this.$hudMessage$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MinisSkillsBrowserScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(coroutineScope, context, skillRepository, mutableState, mutableState2, mutableState3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            Function0 function0 = (Function0) it$iv;
                            $composer.endReplaceGroup();
                            MinisButtonKt.MinisTextButton(function0, null, MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$4(this.$hudState$delegate) != HudState.IMPORTING, null, null, null, null, null, null, ComposableSingletons$MinisSkillsBrowserScreenKt.INSTANCE.m11957getLambda3$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 506);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, Context $context, SkillRepository $skillRepository, MutableState $currentUrl$delegate, MutableState $hudState$delegate, MutableState $hudMessage$delegate) {
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$1$2$1$1$1($context, $skillRepository, $currentUrl$delegate, $hudState$delegate, $hudMessage$delegate, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54);
            long background = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(626126159, true, new AnonymousClass2(currentUrl$delegate, webViewRef$delegate, hudState$delegate, hudMessage$delegate), $composer3, 54);
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, null, null, null, 0, background, 0L, null, composableLambdaRememberComposableLambda2, $composer2, 805306416, 445);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$14(skillRepository, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MinisSkillsBrowserScreen$lambda$1(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HudState MinisSkillsBrowserScreen$lambda$4(MutableState<HudState> mutableState) {
        MutableState<HudState> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MinisSkillsBrowserScreen$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final WebView MinisSkillsBrowserScreen$lambda$10(MutableState<WebView> mutableState) {
        MutableState<WebView> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MinisSkillsBrowserScreen$lambda$11(MutableState<WebView> mutableState, WebView webView) {
        mutableState.setValue(webView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSkillsBrowserScreen$lambda$13$lambda$12(Function0 $onBack, MutableState $webViewRef$delegate) {
        WebView wv = MinisSkillsBrowserScreen$lambda$10($webViewRef$delegate);
        if (wv != null && wv.canGoBack()) {
            wv.goBack();
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $currentUrl$delegate;
        final /* synthetic */ MutableState<String> $hudMessage$delegate;
        final /* synthetic */ MutableState<HudState> $hudState$delegate;
        final /* synthetic */ MutableState<WebView> $webViewRef$delegate;

        AnonymousClass2(MutableState<String> mutableState, MutableState<WebView> mutableState2, MutableState<HudState> mutableState3, MutableState<String> mutableState4) {
            this.$currentUrl$delegate = mutableState;
            this.$webViewRef$delegate = mutableState2;
            this.$hudState$delegate = mutableState3;
            this.$hudMessage$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C133@5736L7119:MinisSkillsBrowserScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(626126159, $dirty, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen.<anonymous> (MinisSkillsBrowserScreen.kt:133)");
                }
                Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                final MutableState<String> mutableState = this.$currentUrl$delegate;
                final MutableState<WebView> mutableState2 = this.$webViewRef$delegate;
                final MutableState<HudState> mutableState3 = this.$hudState$delegate;
                final MutableState<String> mutableState4 = this.$hudMessage$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1649436601, "C140@5925L4120,139@5886L4225,211@10296L6,212@10374L6,216@10542L2303,209@10162L2683:MinisSkillsBrowserScreen.kt#jsbuih");
                $composer.startReplaceGroup(1992868691);
                ComposerKt.sourceInformation($composer, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MinisSkillsBrowserScreenKt.AnonymousClass2.invoke$lambda$8$lambda$3$lambda$2(mutableState, mutableState2, (Context) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                AndroidView_androidKt.AndroidView((Function1) value$iv, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, $composer, 54, 4);
                boolean z = MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$4(mutableState3) != HudState.HIDDEN;
                $composer.startReplaceGroup(1993004449);
                ComposerKt.sourceInformation($composer, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MinisSkillsBrowserScreenKt.AnonymousClass2.invoke$lambda$8$lambda$5$lambda$4(((Integer) obj).intValue()));
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                EnterTransition enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(null, (Function1) it$iv, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
                $composer.startReplaceGroup(1993006945);
                ComposerKt.sourceInformation($composer, "CC(remember):MinisSkillsBrowserScreen.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MinisSkillsBrowserScreenKt.AnonymousClass2.invoke$lambda$8$lambda$7$lambda$6(((Integer) obj).intValue()));
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                AnimatedVisibilityKt.AnimatedVisibility(z, PaddingKt.m839paddingqDBjuR0$default($this$invoke_u24lambda_u248.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(60), 7, null), enterTransitionPlus, EnterExitTransitionKt.slideOutVertically$default(null, (Function1) it$iv2, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(521290797, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2$1$4

                    /* JADX INFO: compiled from: MinisSkillsBrowserScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[HudState.values().length];
                            try {
                                iArr[HudState.IMPORTING.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[HudState.SUCCESS.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[HudState.ERROR.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[HudState.HINT.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            try {
                                iArr[HudState.HIDDEN.ordinal()] = 5;
                            } catch (NoSuchFieldError e5) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                        invoke(animatedVisibilityScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function1;
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        ComposerKt.sourceInformation($composer2, "C217@10560L2271:MinisSkillsBrowserScreen.kt#jsbuih");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(521290797, $changed2, -1, "com.openminis.app.ui.settings.MinisSkillsBrowserScreen.<anonymous>.<anonymous>.<anonymous> (MinisSkillsBrowserScreen.kt:217)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                        Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(companion, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        MutableState<HudState> mutableState5 = mutableState3;
                        MutableState<String> mutableState6 = mutableState4;
                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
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
                            function1 = constructor2;
                            $composer2.createNode(function1);
                        } else {
                            function1 = constructor2;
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
                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 554517038, "C:MinisSkillsBrowserScreen.kt#jsbuih");
                        switch (WhenMappings.$EnumSwitchMapping$0[MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$4(mutableState5).ordinal()]) {
                            case 1:
                                $composer2.startReplaceGroup(554538427);
                                ComposerKt.sourceInformation($composer2, "228@11055L226,233@11310L29,234@11373L53,234@11471L10,234@11368L125");
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), Color.INSTANCE.m5240getWhite0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer2, 438, 24);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_browser_hud_importing, $composer2, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 384, 0, 65530);
                                $composer2.endReplaceGroup();
                                break;
                            case 2:
                                $composer2.startReplaceGroup(555069209);
                                ComposerKt.sourceInformation($composer2, "237@11594L129,238@11752L29,239@11870L10,239@11810L96");
                                IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), OmegaTokens.INSTANCE.m9415getOk0d7_KjU(), $composer2, 432, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                                TextKt.m3225Text4IGK_g(MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$7(mutableState6), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 384, 3072, 57338);
                                $composer2.endReplaceGroup();
                                break;
                            case 3:
                                $composer2.startReplaceGroup(555476766);
                                ComposerKt.sourceInformation($composer2, "242@12005L124,243@12158L29,244@12276L10,244@12216L96");
                                IconKt.m2682Iconww6aTOc(ErrorKt.getError(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer2, 432, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                                TextKt.m3225Text4IGK_g(MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$7(mutableState6), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 384, 3072, 57338);
                                $composer2.endReplaceGroup();
                                break;
                            case 4:
                                $composer2.startReplaceGroup(555878588);
                                ComposerKt.sourceInformation($composer2, "247@12410L126,248@12565L29,249@12683L10,249@12623L96");
                                IconKt.m2682Iconww6aTOc(InfoKt.getInfo(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), $composer2, 432, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                                TextKt.m3225Text4IGK_g(MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$7(mutableState6), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, 384, 3072, 57338);
                                $composer2.endReplaceGroup();
                                break;
                            case 5:
                                $composer2.startReplaceGroup(556273063);
                                $composer2.endReplaceGroup();
                                break;
                            default:
                                $composer2.startReplaceGroup(-1367585675);
                                $composer2.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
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
                    }
                }, $composer, 54), $composer, 200064, 16);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebView invoke$lambda$8$lambda$3$lambda$2(final MutableState $currentUrl$delegate, MutableState $webViewRef$delegate, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            WebView $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240 = new WebView(context);
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.getSettings().setJavaScriptEnabled(true);
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.getSettings().setDomStorageEnabled(true);
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Mobile Safari/537.36");
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.setWebViewClient(new WebViewClient() { // from class: com.openminis.app.ui.settings.MinisSkillsBrowserScreenKt$MinisSkillsBrowserScreen$2$1$1$1$1$1
                @Override // android.webkit.WebViewClient
                public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                    if (handler != null) {
                        if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                            return;
                        }
                    }
                    super.onReceivedHttpAuthRequest(view, handler, host, realm);
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                    return WebViewRenderProcess.INSTANCE.handle("MinisSkillsBrowserScreen", detail);
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    if (url == null) {
                        return;
                    }
                    $currentUrl$delegate.setValue(url);
                }

                @Override // android.webkit.WebViewClient
                public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                    if (url == null) {
                        return;
                    }
                    $currentUrl$delegate.setValue(url);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Context ctx;
                    Uri url;
                    if (view == null || (ctx = view.getContext()) == null) {
                        return false;
                    }
                    String urlStr = (request == null || (url = request.getUrl()) == null) ? null : url.toString();
                    if (GoogleAuthRouter.INSTANCE.shouldRouteExternally(urlStr)) {
                        if (urlStr != null) {
                            GoogleAuthRouter.INSTANCE.openInCustomTab(ctx, urlStr);
                            return true;
                        }
                        return true;
                    }
                    return BrowserExternalSchemeHandler.INSTANCE.handle(ctx, request != null ? request.getUrl() : null, BrowserExternalSchemeHandler.Origin.USER_INITIATED);
                }
            });
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.setWebChromeClient(new WebChromeClient());
            $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240.loadUrl("https://github.com/OpenMinis/MinisSkills");
            MinisSkillsBrowserScreenKt.MinisSkillsBrowserScreen$lambda$11($webViewRef$delegate, $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240);
            return $this$invoke_u24lambda_u248_u24lambda_u243_u24lambda_u242_u24lambda_u240;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$8$lambda$5$lambda$4(int it) {
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$8$lambda$7$lambda$6(int it) {
            return it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x0107 A[Catch: Exception -> 0x00a4, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[Catch: Exception -> 0x00a4, TRY_ENTER, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163 A[Catch: Exception -> 0x00a4, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c A[Catch: Exception -> 0x00a4, TRY_ENTER, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0193 A[Catch: Exception -> 0x00a4, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01aa A[Catch: Exception -> 0x00a4, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4 A[Catch: Exception -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fb A[Catch: Exception -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a4, blocks: (B:26:0x0074, B:64:0x015e, B:66:0x0163, B:72:0x018c, B:74:0x0193, B:76:0x01aa, B:82:0x01d4, B:88:0x01fb, B:34:0x009f, B:52:0x0103, B:54:0x0107, B:60:0x0138), top: B:105:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:90:0x021b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00a6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY] A[D('onStateChange' kotlin.jvm.functions.Function2)]), block:B:37:0x00a5 */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    public static final Object importSkillFromCurrentUrl(Context context, String str, SkillRepository skillRepository, Function2<? super HudState, ? super String, Unit> function2, Continuation<? super Unit> continuation) {
        C19511 c19511;
        Exception exc;
        Object obj;
        ?? r0;
        ?? r1;
        String str2;
        Object objImportFromGitHub;
        Context context2;
        SkillRepository skillRepository2;
        Function2<? super HudState, ? super String, Unit> function3;
        Function2<? super HudState, ? super String, Unit> function4;
        SkillRepository.Skill skill;
        Object objWithContext;
        SkillRepository skillRepository3;
        Context context3;
        Function2<? super HudState, ? super String, Unit> function5;
        String str3;
        String skillName;
        Function2<? super HudState, ? super String, Unit> function6;
        Function2<? super HudState, ? super String, Unit> function7;
        Function2<? super HudState, ? super String, Unit> function8;
        Function2<? super HudState, ? super String, Unit> function9;
        if (continuation instanceof C19511) {
            c19511 = (C19511) continuation;
            if ((c19511.label & Integer.MIN_VALUE) != 0) {
                c19511.label -= Integer.MIN_VALUE;
            } else {
                c19511 = new C19511(continuation);
            }
        } else {
            c19511 = new C19511(continuation);
        }
        C19511 c19512 = c19511;
        Object obj2 = c19512.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c19512.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj2);
                        str2 = str;
                        if (!isSkillDirectoryUrl(str2)) {
                            HudState hudState = HudState.HINT;
                            String string = context.getString(R.string.skills_browser_error_not_folder);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            function2.invoke(hudState, string);
                            c19512.L$0 = function2;
                            c19512.label = 1;
                            if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function4 = function2;
                            function4.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        function2.invoke(HudState.IMPORTING, "");
                        try {
                            c19512.L$0 = context;
                            c19512.L$1 = str2;
                            c19512.L$2 = skillRepository;
                            c19512.L$3 = function2;
                            c19512.label = 2;
                            objImportFromGitHub = skillRepository.importFromGitHub(str2, c19512);
                            if (objImportFromGitHub == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context2 = context;
                            skillRepository2 = skillRepository;
                            function3 = function2;
                            skill = (SkillRepository.Skill) objImportFromGitHub;
                            if (skill != null) {
                                HudState hudState2 = HudState.SUCCESS;
                                String string2 = context2.getString(R.string.skills_browser_success_imported, skill.getName());
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                function3.invoke(hudState2, string2);
                                c19512.L$0 = function3;
                                c19512.L$1 = null;
                                c19512.L$2 = null;
                                c19512.L$3 = null;
                                c19512.label = 3;
                                if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function5 = function3;
                                function5.invoke(HudState.HIDDEN, "");
                                return Unit.INSTANCE;
                            }
                            String rawGitHubUrl = toRawGitHubUrl(str2);
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1 minisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1 = new MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1(rawGitHubUrl, null);
                            c19512.L$0 = context2;
                            c19512.L$1 = skillRepository2;
                            c19512.L$2 = function3;
                            c19512.L$3 = null;
                            c19512.label = 4;
                            objWithContext = BuildersKt.withContext(io2, minisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1, c19512);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            skillRepository3 = skillRepository2;
                            context3 = context2;
                            str3 = (String) objWithContext;
                            if (str3 == null) {
                                HudState hudState3 = HudState.HINT;
                                String string3 = context3.getString(R.string.skills_browser_error_no_skillmd);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                function3.invoke(hudState3, string3);
                                c19512.L$0 = function3;
                                c19512.L$1 = null;
                                c19512.L$2 = null;
                                c19512.label = 5;
                                if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function9 = function3;
                                function9.invoke(HudState.HIDDEN, "");
                                return Unit.INSTANCE;
                            }
                            skillName = parseSkillName(str3);
                            if (skillName == null) {
                                HudState hudState4 = HudState.ERROR;
                                String string4 = context3.getString(R.string.skills_browser_error_format);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                function3.invoke(hudState4, string4);
                                c19512.L$0 = function3;
                                c19512.L$1 = null;
                                c19512.L$2 = null;
                                c19512.label = 8;
                                if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function6 = function3;
                                function6.invoke(HudState.HIDDEN, "");
                                return Unit.INSTANCE;
                            }
                            if (SkillRepository.update$default(skillRepository3, slugify(skillName), null, null, extractBody(str3), 6, null)) {
                                HudState hudState5 = HudState.SUCCESS;
                                String string5 = context3.getString(R.string.skills_browser_success_updated, skillName);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                function3.invoke(hudState5, string5);
                                c19512.L$0 = function3;
                                c19512.L$1 = null;
                                c19512.L$2 = null;
                                c19512.label = 6;
                                if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function8 = function3;
                                function8.invoke(HudState.HIDDEN, "");
                                return Unit.INSTANCE;
                            }
                            HudState hudState6 = HudState.ERROR;
                            String string6 = context3.getString(R.string.skills_browser_error_invalid);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            function3.invoke(hudState6, string6);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 7;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function7 = function3;
                            function7.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        } catch (Exception e) {
                            exc = e;
                            r0 = function2;
                            HudState hudState7 = HudState.ERROR;
                            String message = exc.getMessage();
                            if (message == null) {
                                message = "Import failed";
                            }
                            r0.invoke(hudState7, message);
                            c19512.L$0 = r0;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.L$3 = null;
                            c19512.label = 9;
                            r1 = r0;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r1.invoke(HudState.HIDDEN, "");
                        }
                        break;
                    case 1:
                        function4 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function4.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 2:
                        function3 = (Function2) c19512.L$3;
                        skillRepository2 = (SkillRepository) c19512.L$2;
                        str2 = (String) c19512.L$1;
                        context2 = (Context) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        objImportFromGitHub = obj2;
                        skill = (SkillRepository.Skill) objImportFromGitHub;
                        if (skill != null) {
                            HudState hudState8 = HudState.SUCCESS;
                            String string7 = context2.getString(R.string.skills_browser_success_imported, skill.getName());
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            function3.invoke(hudState8, string7);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.L$3 = null;
                            c19512.label = 3;
                            if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function5 = function3;
                            function5.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        String rawGitHubUrl2 = toRawGitHubUrl(str2);
                        CoroutineDispatcher io3 = Dispatchers.getIO();
                        MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1 minisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$2 = new MinisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$1(rawGitHubUrl2, null);
                        c19512.L$0 = context2;
                        c19512.L$1 = skillRepository2;
                        c19512.L$2 = function3;
                        c19512.L$3 = null;
                        c19512.label = 4;
                        objWithContext = BuildersKt.withContext(io3, minisSkillsBrowserScreenKt$importSkillFromCurrentUrl$content$2, c19512);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        skillRepository3 = skillRepository2;
                        context3 = context2;
                        str3 = (String) objWithContext;
                        if (str3 == null) {
                            HudState hudState9 = HudState.HINT;
                            String string8 = context3.getString(R.string.skills_browser_error_no_skillmd);
                            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                            function3.invoke(hudState9, string8);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 5;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function9 = function3;
                            function9.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        skillName = parseSkillName(str3);
                        if (skillName == null) {
                            HudState hudState10 = HudState.ERROR;
                            String string9 = context3.getString(R.string.skills_browser_error_format);
                            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                            function3.invoke(hudState10, string9);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 8;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function6 = function3;
                            function6.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        if (SkillRepository.update$default(skillRepository3, slugify(skillName), null, null, extractBody(str3), 6, null)) {
                            HudState hudState11 = HudState.SUCCESS;
                            String string10 = context3.getString(R.string.skills_browser_success_updated, skillName);
                            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                            function3.invoke(hudState11, string10);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 6;
                            if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function8 = function3;
                            function8.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        HudState hudState12 = HudState.ERROR;
                        String string11 = context3.getString(R.string.skills_browser_error_invalid);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        function3.invoke(hudState12, string11);
                        c19512.L$0 = function3;
                        c19512.L$1 = null;
                        c19512.L$2 = null;
                        c19512.label = 7;
                        if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function7 = function3;
                        function7.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 3:
                        function5 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function5.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 4:
                        function3 = (Function2) c19512.L$2;
                        SkillRepository skillRepository4 = (SkillRepository) c19512.L$1;
                        context3 = (Context) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        skillRepository3 = skillRepository4;
                        objWithContext = obj2;
                        str3 = (String) objWithContext;
                        if (str3 == null) {
                            HudState hudState13 = HudState.HINT;
                            String string12 = context3.getString(R.string.skills_browser_error_no_skillmd);
                            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                            function3.invoke(hudState13, string12);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 5;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function9 = function3;
                            function9.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        skillName = parseSkillName(str3);
                        if (skillName == null) {
                            HudState hudState14 = HudState.ERROR;
                            String string13 = context3.getString(R.string.skills_browser_error_format);
                            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                            function3.invoke(hudState14, string13);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 8;
                            if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function6 = function3;
                            function6.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        if (SkillRepository.update$default(skillRepository3, slugify(skillName), null, null, extractBody(str3), 6, null)) {
                            HudState hudState15 = HudState.SUCCESS;
                            String string14 = context3.getString(R.string.skills_browser_success_updated, skillName);
                            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                            function3.invoke(hudState15, string14);
                            c19512.L$0 = function3;
                            c19512.L$1 = null;
                            c19512.L$2 = null;
                            c19512.label = 6;
                            if (DelayKt.delay(3000L, c19512) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function8 = function3;
                            function8.invoke(HudState.HIDDEN, "");
                            return Unit.INSTANCE;
                        }
                        HudState hudState16 = HudState.ERROR;
                        String string15 = context3.getString(R.string.skills_browser_error_invalid);
                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                        function3.invoke(hudState16, string15);
                        c19512.L$0 = function3;
                        c19512.L$1 = null;
                        c19512.L$2 = null;
                        c19512.label = 7;
                        if (DelayKt.delay(4000L, c19512) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function7 = function3;
                        function7.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 5:
                        function9 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function9.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 6:
                        function8 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function8.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 7:
                        function7 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function7.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 8:
                        function6 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        function6.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    case 9:
                        Function2 function10 = (Function2) c19512.L$0;
                        ResultKt.throwOnFailure(obj2);
                        r1 = function10;
                        r1.invoke(HudState.HIDDEN, "");
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e2) {
                exc = e2;
                r0 = 3000;
            }
        } catch (Exception e3) {
            exc = e3;
            r0 = obj;
        }
    }

    private static final boolean isSkillDirectoryUrl(String url) {
        boolean z = true;
        if (!StringsKt.contains$default((CharSequence) url, (CharSequence) "github.com", false, 2, (Object) null) || StringsKt.endsWith$default(url, "SKILL.md", false, 2, (Object) null)) {
            return true;
        }
        Regex treePattern = new Regex("github\\.com/[^/]+/[^/]+/(tree|blob)/[^/]+/.+");
        if (treePattern.containsMatchIn(url)) {
            return true;
        }
        Iterable nonSkillPages = CollectionsKt.listOf((Object[]) new String[]{"/issues", "/pulls", "/pull/", "/actions", "/settings", "/wiki"});
        Iterable $this$any$iv = nonSkillPages;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.contains$default((CharSequence) url, (CharSequence) it, false, 2, (Object) null)) {
                }
            }
            z = false;
        }
        return z ? false : false;
    }

    private static final String toRawGitHubUrl(String url) {
        String withFile;
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "github.com", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) url, (CharSequence) "/blob/", false, 2, (Object) null)) {
            return StringsKt.replace$default(StringsKt.replace$default(url, "github.com", "raw.githubusercontent.com", false, 4, (Object) null), "/blob/", "/", false, 4, (Object) null);
        }
        if (StringsKt.contains$default((CharSequence) url, (CharSequence) "github.com", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) url, (CharSequence) "raw.githubusercontent.com", false, 2, (Object) null)) {
            if (!StringsKt.endsWith$default(url, "SKILL.md", false, 2, (Object) null)) {
                String cleaned = StringsKt.trimEnd(StringsKt.replace$default(url, "/tree/", "/", false, 4, (Object) null), IOUtils.DIR_SEPARATOR_UNIX);
                withFile = cleaned + "/SKILL.md";
            } else {
                withFile = url;
            }
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(withFile, "github.com", "raw.githubusercontent.com", false, 4, (Object) null), "/blob/", "/", false, 4, (Object) null), "/tree/", "/", false, 4, (Object) null);
        }
        return url;
    }

    private static final String parseSkillName(String content) {
        int endIdx;
        String trimmed = StringsKt.trimStart((CharSequence) content).toString();
        if (!StringsKt.startsWith$default(trimmed, "---", false, 2, (Object) null) || (endIdx = StringsKt.indexOf$default((CharSequence) trimmed, "---", 3, false, 4, (Object) null)) < 0) {
            return null;
        }
        String frontmatter = trimmed.substring(3, endIdx);
        Intrinsics.checkNotNullExpressionValue(frontmatter, "substring(...)");
        for (String line : StringsKt.lines(frontmatter)) {
            int colonIdx = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (colonIdx >= 0) {
                String strSubstring = line.substring(0, colonIdx);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String key = StringsKt.trim((CharSequence) strSubstring).toString();
                String strSubstring2 = line.substring(colonIdx + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String value = StringsKt.trim((CharSequence) strSubstring2).toString();
                if (Intrinsics.areEqual(key, HintConstants.AUTOFILL_HINT_NAME)) {
                    return value;
                }
            }
        }
        return null;
    }

    private static final String extractBody(String content) {
        int endIdx;
        String trimmed = StringsKt.trimStart((CharSequence) content).toString();
        if (!StringsKt.startsWith$default(trimmed, "---", false, 2, (Object) null) || (endIdx = StringsKt.indexOf$default((CharSequence) trimmed, "---", 3, false, 4, (Object) null)) < 0) {
            return content;
        }
        String strSubstring = trimmed.substring(endIdx + 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trimStart((CharSequence) strSubstring).toString();
    }

    private static final String slugify(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "-"), Soundex.SILENT_MARKER);
    }
}
