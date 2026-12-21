package com.openminis.app.ui.navigation;

import android.content.Context;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.animation.SharedTransitionScopeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavController;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.omegabot.ui.OmegaNavKt;
import com.openminis.app.MinisApp;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.GlassBackdropKt;
import com.openminis.app.ui.glass.GlassNavigationKt;
import com.openminis.app.ui.glass.GlassTab;
import com.openminis.app.ui.glass.GlassTabBarKt;
import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import com.openminis.app.ui.theme.ThemeKt;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\u001ac\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a0\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00040\u001d¢\u0006\u0002\b\u001eH\u0003¢\u0006\u0002\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"EmphasizedDecelerate", "Landroidx/compose/animation/core/CubicBezierEasing;", "EmphasizedAccelerate", "AppNavigation", "", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "mcpRepository", "Lcom/openminis/app/data/repository/MCPRepository;", "memoryRepository", "Lcom/openminis/app/data/repository/MemoryRepository;", "navController", "Landroidx/navigation/NavHostController;", "initialDeepLink", "Lcom/openminis/app/deeplink/DeepLinkAction;", "(Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/repository/EnvVarRepository;Lcom/openminis/app/data/repository/SkillRepository;Lcom/openminis/app/data/repository/MCPRepository;Lcom/openminis/app/data/repository/MemoryRepository;Landroidx/navigation/NavHostController;Lcom/openminis/app/deeplink/DeepLinkAction;Landroidx/compose/runtime/Composer;II)V", "mibotOpenRootfsFiles", "context", "Landroid/content/Context;", "GlassSettingsFrame", "glass", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLandroidx/navigation/NavHostController;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "shareBufferVersion", ""}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class AppNavigationKt {
    private static final CubicBezierEasing EmphasizedDecelerate = new CubicBezierEasing(0.05f, 0.7f, 0.1f, 1.0f);
    private static final CubicBezierEasing EmphasizedAccelerate = new CubicBezierEasing(0.3f, 0.0f, 0.8f, 0.15f);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppNavigation$lambda$6(ChatRepository chatRepository, ProviderRepository providerRepository, EnvVarRepository envVarRepository, SkillRepository skillRepository, MCPRepository mCPRepository, MemoryRepository memoryRepository, NavHostController navHostController, DeepLinkAction deepLinkAction, int i, int i2, Composer composer, int i3) {
        AppNavigation(chatRepository, providerRepository, envVarRepository, skillRepository, mCPRepository, memoryRepository, navHostController, deepLinkAction, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSettingsFrame$lambda$10(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassSettingsFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSettingsFrame$lambda$7(boolean z, NavHostController navHostController, Function2 function2, int i, Composer composer, int i2) {
        GlassSettingsFrame(z, navHostController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AppNavigation(final ChatRepository chatRepository, final ProviderRepository providerRepository, EnvVarRepository envVarRepository, SkillRepository skillRepository, MCPRepository mcpRepository, MemoryRepository memoryRepository, NavHostController navController, DeepLinkAction initialDeepLink, Composer $composer, final int $changed, final int i) {
        MCPRepository mcpRepository2;
        MemoryRepository memoryRepository2;
        NavHostController navController2;
        int $dirty;
        EnvVarRepository envVarRepository2;
        SkillRepository skillRepository2;
        MCPRepository mcpRepository3;
        MemoryRepository memoryRepository3;
        DeepLinkAction initialDeepLink2;
        String strChat;
        final String startDestination;
        Function0 factory$iv$iv$iv;
        boolean z;
        DeepLinkAction initialDeepLink3;
        NavHostController navController3;
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Composer $composer2 = $composer.startRestartGroup(1093367888);
        ComposerKt.sourceInformation($composer2, "C(AppNavigation)P(!1,6!1,7,3,4,5)280@15393L7,288@15853L103,293@16044L3252,293@16012L3284,371@20466L1872,371@20445L1893,413@23088L16,414@23144L760,414@23109L795,483@26880L7,484@26927L81763:AppNavigation.kt#j3vj9k");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= ($changed & 8) == 0 ? $composer2.changed(chatRepository) : $composer2.changedInstance(chatRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(providerRepository) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(envVarRepository) ? 256 : 128;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(skillRepository) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty2 |= 24576;
            mcpRepository2 = mcpRepository;
        } else if (($changed & 24576) == 0) {
            mcpRepository2 = mcpRepository;
            $dirty2 |= $composer2.changedInstance(mcpRepository2) ? 16384 : 8192;
        } else {
            mcpRepository2 = mcpRepository;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty2 |= 196608;
            memoryRepository2 = memoryRepository;
        } else if ((196608 & $changed) == 0) {
            memoryRepository2 = memoryRepository;
            $dirty2 |= $composer2.changedInstance(memoryRepository2) ? 131072 : 65536;
        } else {
            memoryRepository2 = memoryRepository;
        }
        if ((1572864 & $changed) == 0) {
            if ((i & 64) == 0) {
                navController2 = navController;
                int i6 = $composer2.changedInstance(navController2) ? 1048576 : 524288;
                $dirty2 |= i6;
            } else {
                navController2 = navController;
            }
            $dirty2 |= i6;
        } else {
            navController2 = navController;
        }
        int i7 = i & 128;
        if (i7 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer2.changed(initialDeepLink) ? 8388608 : 4194304;
        }
        if (($dirty2 & 4793491) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            envVarRepository2 = envVarRepository;
            skillRepository2 = skillRepository;
            initialDeepLink3 = initialDeepLink;
            mcpRepository3 = mcpRepository2;
            memoryRepository3 = memoryRepository2;
            navController3 = navController2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "277@15288L23");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                EnvVarRepository envVarRepository3 = i2 != 0 ? null : envVarRepository;
                SkillRepository skillRepository3 = i3 != 0 ? null : skillRepository;
                if (i4 != 0) {
                    mcpRepository2 = null;
                }
                if (i5 != 0) {
                    memoryRepository2 = null;
                }
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                    navController2 = NavHostControllerKt.rememberNavController(new Navigator[0], $composer2, 0);
                }
                if (i7 != 0) {
                    $dirty = $dirty2;
                    envVarRepository2 = envVarRepository3;
                    skillRepository2 = skillRepository3;
                    mcpRepository3 = mcpRepository2;
                    memoryRepository3 = memoryRepository2;
                    initialDeepLink2 = null;
                } else {
                    $dirty = $dirty2;
                    envVarRepository2 = envVarRepository3;
                    skillRepository2 = skillRepository3;
                    mcpRepository3 = mcpRepository2;
                    memoryRepository3 = memoryRepository2;
                    initialDeepLink2 = initialDeepLink;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 64) != 0) {
                    $dirty2 &= -3670017;
                }
                envVarRepository2 = envVarRepository;
                skillRepository2 = skillRepository;
                $dirty = $dirty2;
                mcpRepository3 = mcpRepository2;
                memoryRepository3 = memoryRepository2;
                initialDeepLink2 = initialDeepLink;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1093367888, $dirty, -1, "com.openminis.app.ui.navigation.AppNavigation (AppNavigation.kt:279)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1969609606);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppNavigation.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MinisApp applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv = applicationContext.getMountedFoldersStore();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MountedFoldersStore mountedFoldersStore = (MountedFoldersStore) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1969618867);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv = ((29360128 & $dirty) == 8388608) | $composer2.changedInstance(navController2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AppNavigationKt$AppNavigation$1$1(initialDeepLink2, navController2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(initialDeepLink2, (Function2) it$iv2, $composer2, ($dirty >> 21) & 14);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1969758991);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv2 = ((29360128 & $dirty) == 8388608) | $composer2.changedInstance(navController2);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new AppNavigationKt$AppNavigation$2$1(initialDeepLink2, navController2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv3, $composer2, 6);
            State shareBufferVersion$delegate = SnapshotStateKt.collectAsState(ShareCoordinator.INSTANCE.getBufferVersion(), (CoroutineContext) null, $composer2, 0, 1);
            Integer numValueOf = Integer.valueOf(AppNavigation$lambda$3(shareBufferVersion$delegate));
            $composer2.startReplaceGroup(1969843575);
            ComposerKt.sourceInformation($composer2, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(shareBufferVersion$delegate) | $composer2.changedInstance(navController2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new AppNavigationKt$AppNavigation$3$1(navController2, shareBufferVersion$delegate, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2) it$iv4, $composer2, 0);
            DeepLinkAction.OpenHtmlPreview htmlShortcut = initialDeepLink2 instanceof DeepLinkAction.OpenHtmlPreview ? (DeepLinkAction.OpenHtmlPreview) initialDeepLink2 : null;
            if (initialDeepLink2 instanceof DeepLinkAction.NewVoiceChat) {
                DeepLinkCoordinator.INSTANCE.setPendingChatAction(DeepLinkCoordinator.ChatAction.START_VOICE);
                strChat = Routes.INSTANCE.chat("__new__" + UUID.randomUUID());
            } else if (initialDeepLink2 instanceof DeepLinkAction.NewCameraChat) {
                DeepLinkCoordinator.INSTANCE.setPendingChatAction(DeepLinkCoordinator.ChatAction.OPEN_CAMERA);
                strChat = Routes.INSTANCE.chat("__new__" + UUID.randomUUID());
            } else {
                strChat = initialDeepLink2 instanceof DeepLinkAction.NewChat ? Routes.INSTANCE.chat("__new__" + UUID.randomUUID()) : null;
            }
            String quickActionStart = strChat;
            if (htmlShortcut != null) {
                DeepLinkCoordinator.INSTANCE.setPendingHtmlPreview(htmlShortcut.getSessionId(), htmlShortcut.getResourcePath(), htmlShortcut.getTitle());
                startDestination = Routes.INSTANCE.chat(htmlShortcut.getSessionId());
            } else if (quickActionStart == null) {
                startDestination = initialDeepLink2 instanceof DeepLinkAction.OpenSettingsScreen ? ((DeepLinkAction.OpenSettingsScreen) initialDeepLink2).getRoute() : "omega_home";
            } else {
                startDestination = quickActionStart;
            }
            CompositionLocal this_$iv2 = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean mibotOn = ((Boolean) objConsume2).booleanValue();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i9 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 960350410, "C487@27208L81366,487@27161L81413,2055@108668L16:AppNavigation.kt#j3vj9k");
            $composer2.startReplaceGroup(-384744597);
            ComposerKt.sourceInformation($composer2, "485@27024L13,485@27001L37");
            if (mibotOn) {
                z = false;
                GlassBackdropKt.MibotBackdrop(FrostKt.frostSource(Modifier.Companion, $composer2, 6), $composer2, 0, 0);
            } else {
                z = false;
            }
            $composer2.endReplaceGroup();
            final NavHostController navHostController = navController2;
            final MemoryRepository memoryRepository4 = memoryRepository3;
            final SkillRepository skillRepository4 = skillRepository2;
            final MCPRepository mCPRepository = mcpRepository3;
            initialDeepLink3 = initialDeepLink2;
            navController3 = navController2;
            final EnvVarRepository envVarRepository4 = envVarRepository2;
            SharedTransitionScopeKt.SharedTransitionLayout(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(1147754004, true, new Function3<SharedTransitionScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((SharedTransitionScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(SharedTransitionScope $this$SharedTransitionLayout, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SharedTransitionLayout, "$this$SharedTransitionLayout");
                    ComposerKt.sourceInformation($composer3, "C489@27341L11,492@27496L81072,488@27239L81329:AppNavigation.kt#j3vj9k");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer3.changed($this$SharedTransitionLayout) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1147754004, $dirty3, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous> (AppNavigation.kt:488)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnBackground-0d7_KjU())), OmegaNavKt.getLocalOmegaNav().provides(navHostController), OmegaNavKt.getLocalOmegaSharedScope().provides($this$SharedTransitionLayout)}, ComposableLambdaKt.rememberComposableLambda(2085370580, true, new AnonymousClass1(navHostController, startDestination, mibotOn, chatRepository, providerRepository, memoryRepository4, skillRepository4, mCPRepository, mountedFoldersStore, envVarRepository4), $composer3, 54), $composer3, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: AppNavigation.kt */
                @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ ChatRepository $chatRepository;
                    final /* synthetic */ EnvVarRepository $envVarRepository;
                    final /* synthetic */ MCPRepository $mcpRepository;
                    final /* synthetic */ MemoryRepository $memoryRepository;
                    final /* synthetic */ boolean $mibotOn;
                    final /* synthetic */ MountedFoldersStore $mountedFoldersStore;
                    final /* synthetic */ NavHostController $navController;
                    final /* synthetic */ ProviderRepository $providerRepository;
                    final /* synthetic */ SkillRepository $skillRepository;
                    final /* synthetic */ String $startDestination;

                    AnonymousClass1(NavHostController navHostController, String str, boolean z, ChatRepository chatRepository, ProviderRepository providerRepository, MemoryRepository memoryRepository, SkillRepository skillRepository, MCPRepository mCPRepository, MountedFoldersStore mountedFoldersStore, EnvVarRepository envVarRepository) {
                        this.$navController = navHostController;
                        this.$startDestination = str;
                        this.$mibotOn = z;
                        this.$chatRepository = chatRepository;
                        this.$providerRepository = providerRepository;
                        this.$memoryRepository = memoryRepository;
                        this.$skillRepository = skillRepository;
                        this.$mcpRepository = mCPRepository;
                        this.$mountedFoldersStore = mountedFoldersStore;
                        this.$envVarRepository = envVarRepository;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C525@29491L585,534@30103L470,542@30604L482,550@31116L467,558@31591L76971,493@27502L81060:AppNavigation.kt#j3vj9k");
                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2085370580, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:493)");
                            }
                            NavHostController navHostController = this.$navController;
                            String str = this.$startDestination;
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            $composer.startReplaceGroup(-609044368);
                            ComposerKt.sourceInformation($composer, "505@28186L11");
                            Modifier modifier = this.$mibotOn ? (Modifier) Modifier.Companion : BackgroundKt.background-bw27NRU$default(Modifier.Companion, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                            $composer.endReplaceGroup();
                            Modifier modifierThen = modifierFillMaxSize$default.then(modifier);
                            $composer.startReplaceGroup(-609000155);
                            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(this.$mibotOn);
                            final boolean z = this.$mibotOn;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0097: CONSTRUCTOR (r12v0 'value$iv' java.lang.Object) = (r6v3 'z' boolean A[DONT_INLINE]) A[DECLARE_VAR, MD:(boolean):void (m)] (LINE:526) call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda37.<init>(boolean):void type: CONSTRUCTOR in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes22.dex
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
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda37, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 29 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 514
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final EnterTransition invoke$lambda$2$lambda$1(boolean $mibotOn, AnimatedContentTransitionScope $this$NavHost) {
                                Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
                                if ($mibotOn) {
                                    return EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(ChatViewModel.LONG_SESSION_THRESHOLD, 0, AppNavigationKt.EmphasizedDecelerate, 2, (Object) null), 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0031: RETURN 
                                          (wrap androidx.compose.animation.EnterTransition:0x0031: INVOKE 
                                          (wrap androidx.compose.animation.EnterTransition:0x001e: INVOKE 
                                          (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0013: INVOKE 
                                          (wrap int:SGET  A[WRAPPED] com.openminis.app.ui.chat.ChatViewModel.LONG_SESSION_THRESHOLD int)
                                          (0 int)
                                          (wrap androidx.compose.animation.core.Easing:0x000d: SGET  A[MD:():androidx.compose.animation.core.CubicBezierEasing (m), WRAPPED] (LINE:1) com.openminis.app.ui.navigation.AppNavigationKt.EmphasizedDecelerate androidx.compose.animation.core.CubicBezierEasing)
                                          (2 int)
                                          (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                         STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:1))
                                          (wrap kotlin.jvm.functions.Function1:0x001b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda42.<init>():void type: CONSTRUCTOR)
                                         STATIC call: androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function1):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:1))
                                          (wrap androidx.compose.animation.EnterTransition:0x002d: INVOKE 
                                          (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0027: INVOKE 
                                          (240 int)
                                          (60 int)
                                          (wrap androidx.compose.animation.core.Easing:?: CAST (androidx.compose.animation.core.Easing) (null androidx.compose.animation.core.Easing))
                                          (4 int)
                                          (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                         STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:529))
                                          (0.0f float)
                                          (2 int)
                                          (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                         STATIC call: androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.FiniteAnimationSpec, float, int, java.lang.Object):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:528))
                                         VIRTUAL call: androidx.compose.animation.EnterTransition.plus(androidx.compose.animation.EnterTransition):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:528))
                                         A[SYNTHETIC] (LINE:528) in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke$lambda$2$lambda$1(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.EnterTransition, file: /tmp/omega108dex/classes22.dex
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda42, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.addArgDot(InsnGen.java:97)
                                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:878)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 23 more
                                        */
                                    /*
                                        java.lang.String r0 = "$this$NavHost"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                        r0 = 0
                                        r1 = 0
                                        r2 = 300(0x12c, float:4.2E-43)
                                        r3 = 2
                                        r4 = 0
                                        if (r12 == 0) goto L36
                                        androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                        androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                        androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r5, r3, r4)
                                        androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                        com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda42 r2 = new com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda42
                                        r2.<init>()
                                        androidx.compose.animation.EnterTransition r1 = androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(r1, r2)
                                        r2 = 60
                                        r5 = 4
                                        r6 = 240(0xf0, float:3.36E-43)
                                        androidx.compose.animation.core.TweenSpec r2 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r6, r2, r4, r5, r4)
                                        androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
                                        androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r2, r0, r3, r4)
                                        androidx.compose.animation.EnterTransition r0 = r1.plus(r0)
                                        goto L66
                                    L36:
                                        androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r5 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
                                        int r7 = r5.getStart-DKzdypw()
                                        androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                        androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                        androidx.compose.animation.core.TweenSpec r5 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r5, r3, r4)
                                        r8 = r5
                                        androidx.compose.animation.core.FiniteAnimationSpec r8 = (androidx.compose.animation.core.FiniteAnimationSpec) r8
                                        r10 = 4
                                        r11 = 0
                                        r9 = 0
                                        r6 = r13
                                        androidx.compose.animation.EnterTransition r5 = androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer-mOhB8PU$default(r6, r7, r8, r9, r10, r11)
                                        androidx.compose.animation.core.CubicBezierEasing r6 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                        androidx.compose.animation.core.Easing r6 = (androidx.compose.animation.core.Easing) r6
                                        androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r6, r3, r4)
                                        androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                        androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r1, r0, r3, r4)
                                        androidx.compose.animation.EnterTransition r0 = r5.plus(r0)
                                    L66:
                                        return r0
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke$lambda$2$lambda$1(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.EnterTransition");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final int invoke$lambda$2$lambda$1$lambda$0(int it) {
                                    return it / 10;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final ExitTransition invoke$lambda$5$lambda$4(boolean $mibotOn, AnimatedContentTransitionScope $this$NavHost) {
                                    Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
                                    if ($mibotOn) {
                                        return EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(220, 0, AppNavigationKt.EmphasizedAccelerate, 2, (Object) null), 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002f: RETURN 
                                              (wrap androidx.compose.animation.ExitTransition:0x002f: INVOKE 
                                              (wrap androidx.compose.animation.ExitTransition:0x001e: INVOKE 
                                              (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0013: INVOKE 
                                              (220 int)
                                              (0 int)
                                              (wrap androidx.compose.animation.core.Easing:0x000b: SGET  A[MD:():androidx.compose.animation.core.CubicBezierEasing (m), WRAPPED] (LINE:1) com.openminis.app.ui.navigation.AppNavigationKt.EmphasizedAccelerate androidx.compose.animation.core.CubicBezierEasing)
                                              (2 int)
                                              (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                             STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:1))
                                              (wrap kotlin.jvm.functions.Function1:0x001b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda35.<init>():void type: CONSTRUCTOR)
                                             STATIC call: androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function1):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:1))
                                              (wrap androidx.compose.animation.ExitTransition:0x002b: INVOKE 
                                              (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0025: INVOKE 
                                              (wrap int:SGET  A[WRAPPED] com.openminis.app.ui.chat.SessionEnteringDots.ENTER_DELAY_MS int)
                                              (0 int)
                                              (wrap androidx.compose.animation.core.Easing:?: CAST (androidx.compose.animation.core.Easing) (null androidx.compose.animation.core.Easing))
                                              (6 int)
                                              (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                             STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:537))
                                              (0.0f float)
                                              (2 int)
                                              (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                             STATIC call: androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.FiniteAnimationSpec, float, int, java.lang.Object):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:536))
                                             VIRTUAL call: androidx.compose.animation.ExitTransition.plus(androidx.compose.animation.ExitTransition):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:536))
                                             A[SYNTHETIC] (LINE:536) in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke$lambda$5$lambda$4(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.ExitTransition, file: /tmp/omega108dex/classes22.dex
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda35, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.addArgDot(InsnGen.java:97)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:878)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 23 more
                                            */
                                        /*
                                            java.lang.String r0 = "$this$NavHost"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                            r0 = 0
                                            r1 = 0
                                            r2 = 2
                                            r3 = 0
                                            if (r12 == 0) goto L34
                                            androidx.compose.animation.core.CubicBezierEasing r4 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                            androidx.compose.animation.core.Easing r4 = (androidx.compose.animation.core.Easing) r4
                                            r5 = 220(0xdc, float:3.08E-43)
                                            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r1, r4, r2, r3)
                                            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
                                            com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda35 r5 = new com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda35
                                            r5.<init>()
                                            androidx.compose.animation.ExitTransition r4 = androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(r4, r5)
                                            r5 = 120(0x78, float:1.68E-43)
                                            r6 = 6
                                            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r1, r3, r6, r3)
                                            androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r1, r0, r2, r3)
                                            androidx.compose.animation.ExitTransition r0 = r4.plus(r0)
                                            goto L66
                                        L34:
                                            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r4 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
                                            int r6 = r4.getStart-DKzdypw()
                                            androidx.compose.animation.core.CubicBezierEasing r4 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                            androidx.compose.animation.core.Easing r4 = (androidx.compose.animation.core.Easing) r4
                                            r11 = 200(0xc8, float:2.8E-43)
                                            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r1, r4, r2, r3)
                                            r7 = r4
                                            androidx.compose.animation.core.FiniteAnimationSpec r7 = (androidx.compose.animation.core.FiniteAnimationSpec) r7
                                            r9 = 4
                                            r10 = 0
                                            r8 = 0
                                            r5 = r13
                                            androidx.compose.animation.ExitTransition r4 = androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer-mOhB8PU$default(r5, r6, r7, r8, r9, r10)
                                            androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                            androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r1, r5, r2, r3)
                                            androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r1, r0, r2, r3)
                                            androidx.compose.animation.ExitTransition r0 = r4.plus(r0)
                                        L66:
                                            return r0
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke$lambda$5$lambda$4(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.ExitTransition");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final int invoke$lambda$5$lambda$4$lambda$3(int it) {
                                        return (-it) / 16;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final EnterTransition invoke$lambda$8$lambda$7(boolean $mibotOn, AnimatedContentTransitionScope $this$NavHost) {
                                        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
                                        if ($mibotOn) {
                                            return EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(ChatViewModel.LONG_SESSION_THRESHOLD, 0, AppNavigationKt.EmphasizedDecelerate, 2, (Object) null), 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0031: RETURN 
                                                  (wrap androidx.compose.animation.EnterTransition:0x0031: INVOKE 
                                                  (wrap androidx.compose.animation.EnterTransition:0x001e: INVOKE 
                                                  (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0013: INVOKE 
                                                  (wrap int:SGET  A[WRAPPED] com.openminis.app.ui.chat.ChatViewModel.LONG_SESSION_THRESHOLD int)
                                                  (0 int)
                                                  (wrap androidx.compose.animation.core.Easing:0x000d: SGET  A[MD:():androidx.compose.animation.core.CubicBezierEasing (m), WRAPPED] (LINE:1) com.openminis.app.ui.navigation.AppNavigationKt.EmphasizedDecelerate androidx.compose.animation.core.CubicBezierEasing)
                                                  (2 int)
                                                  (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                 STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:1))
                                                  (wrap kotlin.jvm.functions.Function1:0x001b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda43.<init>():void type: CONSTRUCTOR)
                                                 STATIC call: androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function1):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:1))
                                                  (wrap androidx.compose.animation.EnterTransition:0x002d: INVOKE 
                                                  (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0027: INVOKE 
                                                  (240 int)
                                                  (60 int)
                                                  (wrap androidx.compose.animation.core.Easing:?: CAST (androidx.compose.animation.core.Easing) (null androidx.compose.animation.core.Easing))
                                                  (4 int)
                                                  (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                 STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:545))
                                                  (0.0f float)
                                                  (2 int)
                                                  (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                 STATIC call: androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.FiniteAnimationSpec, float, int, java.lang.Object):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:544))
                                                 VIRTUAL call: androidx.compose.animation.EnterTransition.plus(androidx.compose.animation.EnterTransition):androidx.compose.animation.EnterTransition A[WRAPPED] (LINE:544))
                                                 A[SYNTHETIC] (LINE:544) in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke$lambda$8$lambda$7(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.EnterTransition, file: /tmp/omega108dex/classes22.dex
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
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda43, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                	at jadx.core.codegen.InsnGen.addArgDot(InsnGen.java:97)
                                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:878)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 23 more
                                                */
                                            /*
                                                java.lang.String r0 = "$this$NavHost"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                                r0 = 0
                                                r1 = 0
                                                r2 = 300(0x12c, float:4.2E-43)
                                                r3 = 2
                                                r4 = 0
                                                if (r12 == 0) goto L36
                                                androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                                androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                                androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r5, r3, r4)
                                                androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                                com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda43 r2 = new com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda43
                                                r2.<init>()
                                                androidx.compose.animation.EnterTransition r1 = androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(r1, r2)
                                                r2 = 60
                                                r5 = 4
                                                r6 = 240(0xf0, float:3.36E-43)
                                                androidx.compose.animation.core.TweenSpec r2 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r6, r2, r4, r5, r4)
                                                androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
                                                androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r2, r0, r3, r4)
                                                androidx.compose.animation.EnterTransition r0 = r1.plus(r0)
                                                goto L66
                                            L36:
                                                androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r5 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
                                                int r7 = r5.getEnd-DKzdypw()
                                                androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                                androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                                androidx.compose.animation.core.TweenSpec r5 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r5, r3, r4)
                                                r8 = r5
                                                androidx.compose.animation.core.FiniteAnimationSpec r8 = (androidx.compose.animation.core.FiniteAnimationSpec) r8
                                                r10 = 4
                                                r11 = 0
                                                r9 = 0
                                                r6 = r13
                                                androidx.compose.animation.EnterTransition r5 = androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer-mOhB8PU$default(r6, r7, r8, r9, r10, r11)
                                                androidx.compose.animation.core.CubicBezierEasing r6 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedDecelerate$p()
                                                androidx.compose.animation.core.Easing r6 = (androidx.compose.animation.core.Easing) r6
                                                androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r2, r1, r6, r3, r4)
                                                androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                                androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r1, r0, r3, r4)
                                                androidx.compose.animation.EnterTransition r0 = r5.plus(r0)
                                            L66:
                                                return r0
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke$lambda$8$lambda$7(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.EnterTransition");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final int invoke$lambda$8$lambda$7$lambda$6(int it) {
                                            return (-it) / 16;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final ExitTransition invoke$lambda$11$lambda$10(boolean $mibotOn, AnimatedContentTransitionScope $this$NavHost) {
                                            Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
                                            if ($mibotOn) {
                                                return EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(220, 0, AppNavigationKt.EmphasizedAccelerate, 2, (Object) null), 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002f: RETURN 
                                                      (wrap androidx.compose.animation.ExitTransition:0x002f: INVOKE 
                                                      (wrap androidx.compose.animation.ExitTransition:0x001e: INVOKE 
                                                      (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0013: INVOKE 
                                                      (220 int)
                                                      (0 int)
                                                      (wrap androidx.compose.animation.core.Easing:0x000b: SGET  A[MD:():androidx.compose.animation.core.CubicBezierEasing (m), WRAPPED] (LINE:1) com.openminis.app.ui.navigation.AppNavigationKt.EmphasizedAccelerate androidx.compose.animation.core.CubicBezierEasing)
                                                      (2 int)
                                                      (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                     STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:1))
                                                      (wrap kotlin.jvm.functions.Function1:0x001b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda36.<init>():void type: CONSTRUCTOR)
                                                     STATIC call: androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function1):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:1))
                                                      (wrap androidx.compose.animation.ExitTransition:0x002b: INVOKE 
                                                      (wrap androidx.compose.animation.core.FiniteAnimationSpec:0x0025: INVOKE 
                                                      (wrap int:SGET  A[WRAPPED] com.openminis.app.ui.chat.SessionEnteringDots.ENTER_DELAY_MS int)
                                                      (0 int)
                                                      (wrap androidx.compose.animation.core.Easing:?: CAST (androidx.compose.animation.core.Easing) (null androidx.compose.animation.core.Easing))
                                                      (6 int)
                                                      (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                     STATIC call: androidx.compose.animation.core.AnimationSpecKt.tween$default(int, int, androidx.compose.animation.core.Easing, int, java.lang.Object):androidx.compose.animation.core.TweenSpec A[WRAPPED] (LINE:553))
                                                      (0.0f float)
                                                      (2 int)
                                                      (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                     STATIC call: androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.FiniteAnimationSpec, float, int, java.lang.Object):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:552))
                                                     VIRTUAL call: androidx.compose.animation.ExitTransition.plus(androidx.compose.animation.ExitTransition):androidx.compose.animation.ExitTransition A[WRAPPED] (LINE:552))
                                                     A[SYNTHETIC] (LINE:552) in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke$lambda$11$lambda$10(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.ExitTransition, file: /tmp/omega108dex/classes22.dex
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
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda36, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.addArgDot(InsnGen.java:97)
                                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:878)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 23 more
                                                    */
                                                /*
                                                    java.lang.String r0 = "$this$NavHost"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                                    r0 = 0
                                                    r1 = 0
                                                    r2 = 2
                                                    r3 = 0
                                                    if (r12 == 0) goto L34
                                                    androidx.compose.animation.core.CubicBezierEasing r4 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                                    androidx.compose.animation.core.Easing r4 = (androidx.compose.animation.core.Easing) r4
                                                    r5 = 220(0xdc, float:3.08E-43)
                                                    androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r1, r4, r2, r3)
                                                    androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
                                                    com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda36 r5 = new com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$$ExternalSyntheticLambda36
                                                    r5.<init>()
                                                    androidx.compose.animation.ExitTransition r4 = androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(r4, r5)
                                                    r5 = 120(0x78, float:1.68E-43)
                                                    r6 = 6
                                                    androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r1, r3, r6, r3)
                                                    androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                                    androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r1, r0, r2, r3)
                                                    androidx.compose.animation.ExitTransition r0 = r4.plus(r0)
                                                    goto L66
                                                L34:
                                                    androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r4 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
                                                    int r6 = r4.getEnd-DKzdypw()
                                                    androidx.compose.animation.core.CubicBezierEasing r4 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                                    androidx.compose.animation.core.Easing r4 = (androidx.compose.animation.core.Easing) r4
                                                    r11 = 200(0xc8, float:2.8E-43)
                                                    androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r1, r4, r2, r3)
                                                    r7 = r4
                                                    androidx.compose.animation.core.FiniteAnimationSpec r7 = (androidx.compose.animation.core.FiniteAnimationSpec) r7
                                                    r9 = 4
                                                    r10 = 0
                                                    r8 = 0
                                                    r5 = r13
                                                    androidx.compose.animation.ExitTransition r4 = androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer-mOhB8PU$default(r5, r6, r7, r8, r9, r10)
                                                    androidx.compose.animation.core.CubicBezierEasing r5 = com.openminis.app.ui.navigation.AppNavigationKt.access$getEmphasizedAccelerate$p()
                                                    androidx.compose.animation.core.Easing r5 = (androidx.compose.animation.core.Easing) r5
                                                    androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r1, r5, r2, r3)
                                                    androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
                                                    androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r1, r0, r2, r3)
                                                    androidx.compose.animation.ExitTransition r0 = r4.plus(r0)
                                                L66:
                                                    return r0
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke$lambda$11$lambda$10(boolean, androidx.compose.animation.AnimatedContentTransitionScope):androidx.compose.animation.ExitTransition");
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final int invoke$lambda$11$lambda$10$lambda$9(int it) {
                                                return it / 10;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53(final NavHostController $navController, final ChatRepository $chatRepository, final ProviderRepository $providerRepository, final MemoryRepository $memoryRepository, final SkillRepository $skillRepository, final MCPRepository $mcpRepository, MountedFoldersStore $mountedFoldersStore, EnvVarRepository $envVarRepository, NavGraphBuilder $this$NavHost) {
                                                Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
                                                NavGraphBuilderKt.composable$default($this$NavHost, "omega_home", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(984366199, true, 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003e: INVOKE 
                                                      (r45v0 '$this$NavHost' androidx.navigation.NavGraphBuilder A[D('$this$NavHost' androidx.navigation.NavGraphBuilder)])
                                                      ("omega_home")
                                                      (wrap java.util.List:?: CAST (java.util.List) (null java.util.List))
                                                      (wrap java.util.List:?: CAST (java.util.List) (null java.util.List))
                                                      (wrap kotlin.jvm.functions.Function1:?: CAST (kotlin.jvm.functions.Function1) (null kotlin.jvm.functions.Function1))
                                                      (wrap kotlin.jvm.functions.Function1:?: CAST (kotlin.jvm.functions.Function1) (null kotlin.jvm.functions.Function1))
                                                      (wrap kotlin.jvm.functions.Function1:?: CAST (kotlin.jvm.functions.Function1) (null kotlin.jvm.functions.Function1))
                                                      (wrap kotlin.jvm.functions.Function1:?: CAST (kotlin.jvm.functions.Function1) (null kotlin.jvm.functions.Function1))
                                                      (wrap kotlin.jvm.functions.Function1:?: CAST (kotlin.jvm.functions.Function1) (null kotlin.jvm.functions.Function1))
                                                      (wrap kotlin.jvm.functions.Function4:0x0020: INVOKE 
                                                      (984366199 int)
                                                      true
                                                      (wrap kotlin.jvm.functions.Function4<androidx.compose.animation.AnimatedContentScope, androidx.navigation.NavBackStackEntry, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>:0x0019: CONSTRUCTOR 
                                                      (r37v0 '$navController' androidx.navigation.NavHostController A[D('$navController' androidx.navigation.NavHostController), DONT_INLINE])
                                                     A[MD:(androidx.navigation.NavHostController):void (m), WRAPPED] (LINE:569) call: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$1.<init>(androidx.navigation.NavHostController):void type: CONSTRUCTOR)
                                                     STATIC call: androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(int, boolean, java.lang.Object):androidx.compose.runtime.internal.ComposableLambda A[WRAPPED] (LINE:569))
                                                      (254 int)
                                                      (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
                                                     STATIC call: androidx.navigation.compose.NavGraphBuilderKt.composable$default(androidx.navigation.NavGraphBuilder, java.lang.String, java.util.List, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, int, java.lang.Object):void (LINE:569) in method: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.1.invoke$lambda$54$lambda$53(androidx.navigation.NavHostController, com.openminis.app.data.repository.ChatRepository, com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.repository.MemoryRepository, com.openminis.app.data.repository.SkillRepository, com.openminis.app.data.repository.MCPRepository, com.openminis.app.data.MountedFoldersStore, com.openminis.app.data.repository.EnvVarRepository, androidx.navigation.NavGraphBuilder):kotlin.Unit, file: /tmp/omega108dex/classes22.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$1, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 15 more
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 3510
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1.AnonymousClass1.invoke$lambda$54$lambda$53(androidx.navigation.NavHostController, com.openminis.app.data.repository.ChatRepository, com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.repository.MemoryRepository, com.openminis.app.data.repository.SkillRepository, com.openminis.app.data.repository.MCPRepository, com.openminis.app.data.MountedFoldersStore, com.openminis.app.data.repository.EnvVarRepository, androidx.navigation.NavGraphBuilder):kotlin.Unit");
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$12(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setDefaultValue("");
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$13(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setDefaultValue("");
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$14(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$15(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$16(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$17(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$18(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$19(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$20(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$21(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$22(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$23(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$24(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$25(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$26(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$27(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$28(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$29(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$30(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$31(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$32(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$33(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$34(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setNullable(true);
                                                $this$navArgument.setDefaultValue((Object) null);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$35(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$36(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$37(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$38(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setNullable(true);
                                                $this$navArgument.setDefaultValue((Object) null);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$39(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setNullable(true);
                                                $this$navArgument.setDefaultValue((Object) null);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$40(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$41(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.BoolType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$42(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$43(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$44(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$45(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$46(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$47(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                $this$navArgument.setNullable(true);
                                                $this$navArgument.setDefaultValue((Object) null);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$48(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$49(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$50(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$51(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$54$lambda$53$lambda$52(NavArgumentBuilder $this$navArgument) {
                                                Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
                                                $this$navArgument.setType(NavType.StringType);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }, $composer2, 54), $composer2, 54, 0);
                                    OmegaNavKt.OmegaToastHost-rAjV9yQ((Modifier) null, 0.0f, $composer2, 0, 3);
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
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    final EnvVarRepository envVarRepository5 = envVarRepository2;
                                    final SkillRepository skillRepository5 = skillRepository2;
                                    final MCPRepository mCPRepository2 = mcpRepository3;
                                    final MemoryRepository memoryRepository5 = memoryRepository3;
                                    final NavHostController navHostController2 = navController3;
                                    final DeepLinkAction deepLinkAction = initialDeepLink3;
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$$ExternalSyntheticLambda0
                                        public final Object invoke(Object obj, Object obj2) {
                                            return AppNavigationKt.AppNavigation$lambda$6(chatRepository, providerRepository, envVarRepository5, skillRepository5, mCPRepository2, memoryRepository5, navHostController2, deepLinkAction, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final int AppNavigation$lambda$3(State<Integer> state) {
                                Object thisObj$iv = state.getValue();
                                return ((Number) thisObj$iv).intValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void mibotOpenRootfsFiles(Context context, NavHostController navController) {
                                RootfsManager.Companion companion = RootfsManager.Companion;
                                Context applicationContext = context.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                RootfsManager rootfs = companion.getInstance(applicationContext);
                                FilePreviewHolder.INSTANCE.setFileBrowserViewModel(new FileBrowserViewModel(rootfs.getRootfsDir(), (File) null, "/", (String) null, (String) null, (Context) null, "/", 58, (DefaultConstructorMarker) null));
                                SafeNavigateKt.safeNavigate$default((NavController) navController, Routes.FILE_BROWSER, null, 2, null);
                            }

                            private static final void GlassSettingsFrame(final boolean glass, final NavHostController navController, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
                                Composer $composer2 = $composer.startRestartGroup(-1772069949);
                                ComposerKt.sourceInformation($composer2, "C(GlassSettingsFrame)P(1,2)2079@109553L40,2082@109659L13,2077@109455L217:AppNavigation.kt#j3vj9k");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer2.changed(glass) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer2.changedInstance(navController) ? 32 : 16;
                                }
                                if (($changed & 384) == 0) {
                                    $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1772069949, $dirty2, -1, "com.openminis.app.ui.navigation.GlassSettingsFrame (AppNavigation.kt:2072)");
                                    }
                                    $composer2.startReplaceGroup(-1535031400);
                                    ComposerKt.sourceInformation($composer2, "2074@109393L9");
                                    if (!glass) {
                                        function2.invoke($composer2, Integer.valueOf(($dirty2 >> 6) & 14));
                                        $composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup != null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$$ExternalSyntheticLambda1
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return AppNavigationKt.GlassSettingsFrame$lambda$7(glass, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.endReplaceGroup();
                                    GlassTab glassTab = GlassTab.SETTINGS;
                                    $composer2.startReplaceGroup(-1535025588);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):AppNavigation.kt#9igjgp");
                                    boolean invalid$iv = $composer2.changedInstance(navController);
                                    Object it$iv = $composer2.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$$ExternalSyntheticLambda2
                                            public final Object invoke(Object obj) {
                                                return AppNavigationKt.GlassSettingsFrame$lambda$9$lambda$8(navController, (GlassTab) obj);
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv);
                                        it$iv = value$iv;
                                    }
                                    $composer2.endReplaceGroup();
                                    GlassTabBarKt.GlassTabShell(glassTab, (Function1) it$iv, true, false, ComposableLambdaKt.rememberComposableLambda(-1262970092, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.navigation.AppNavigationKt.GlassSettingsFrame.3
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(BoxScope $this$GlassTabShell, Composer $composer3, int $changed2) {
                                            Intrinsics.checkNotNullParameter($this$GlassTabShell, "$this$GlassTabShell");
                                            ComposerKt.sourceInformation($composer3, "C2082@109661L9:AppNavigation.kt#j3vj9k");
                                            if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                                                $composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1262970092, $changed2, -1, "com.openminis.app.ui.navigation.GlassSettingsFrame.<anonymous> (AppNavigation.kt:2082)");
                                            }
                                            function2.invoke($composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer2, 54), $composer2, 28038, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup2 != null) {
                                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$$ExternalSyntheticLambda3
                                        public final Object invoke(Object obj, Object obj2) {
                                            return AppNavigationKt.GlassSettingsFrame$lambda$10(glass, navController, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit GlassSettingsFrame$lambda$9$lambda$8(NavHostController $navController, GlassTab it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                GlassNavigationKt.navigateToGlassTab($navController, it);
                                return Unit.INSTANCE;
                            }
                        }
