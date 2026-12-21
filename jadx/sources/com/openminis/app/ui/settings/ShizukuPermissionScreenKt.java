package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.DnsKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.FullscreenKt;
import androidx.compose.material.icons.filled.LaunchKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.PhoneAndroidKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.filled.TouchAppKt;
import androidx.compose.material.icons.filled.WifiKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.R;
import com.openminis.app.offload.ShizukuBackend;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\r\"\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"ShizukuPermissionScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "stateTitle", "", "s", "Lcom/openminis/app/offload/ShizukuManager$State;", "stateSubtitle", "stateBadge", "stateColor", "Landroidx/compose/ui/graphics/Color;", "(Lcom/openminis/app/offload/ShizukuManager$State;Landroidx/compose/runtime/Composer;I)J", "ShizukuCapabilities", "", "Lcom/openminis/app/ui/settings/ShizukuCapability;", "app_githubDebug", "snap", "Lcom/openminis/app/offload/ShizukuManager$Snapshot;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShizukuPermissionScreenKt {
    private static final List<ShizukuCapability> ShizukuCapabilities = CollectionsKt.listOf((Object[]) new ShizukuCapability[]{new ShizukuCapability(MainScreenWatch.KEY_PACKAGE, R.string.shizuku_cap_package_desc, AppsKt.getApps(Icons.INSTANCE.getDefault())), new ShizukuCapability("permission", R.string.shizuku_cap_permission_desc, LockKt.getLock(Icons.INSTANCE.getDefault())), new ShizukuCapability(MainScreenWatch.KEY_ACTIVITY, R.string.shizuku_cap_activity_desc, LaunchKt.getLaunch(Icons.INSTANCE.getDefault())), new ShizukuCapability("display", R.string.shizuku_cap_display_desc, FullscreenKt.getFullscreen(Icons.INSTANCE.getDefault())), new ShizukuCapability(Routes.SETTINGS, R.string.shizuku_cap_settings_desc, SettingsKt.getSettings(Icons.INSTANCE.getDefault())), new ShizukuCapability("user", R.string.shizuku_cap_user_desc, PersonKt.getPerson(Icons.INSTANCE.getDefault())), new ShizukuCapability(Routes.NETWORK, R.string.shizuku_cap_network_desc, WifiKt.getWifi(Icons.INSTANCE.getDefault())), new ShizukuCapability("input", R.string.shizuku_cap_input_desc, TouchAppKt.getTouchApp(Icons.INSTANCE.getDefault())), new ShizukuCapability("notification", R.string.shizuku_cap_notification_desc, NotificationsKt.getNotifications(Icons.INSTANCE.getDefault())), new ShizukuCapability("file", R.string.shizuku_cap_file_desc, FolderKt.getFolder(Icons.INSTANCE.getDefault())), new ShizukuCapability("device", R.string.shizuku_cap_device_desc, PhoneAndroidKt.getPhoneAndroid(Icons.INSTANCE.getDefault())), new ShizukuCapability(NotificationCompat.CATEGORY_SERVICE, R.string.shizuku_cap_service_desc, DnsKt.getDns(Icons.INSTANCE.getDefault()))});

    /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShizukuPermissionScreen$lambda$2(Function0 function0, int i, Composer composer, int i2) {
        ShizukuPermissionScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ShizukuPermissionScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-509444013);
        ComposerKt.sourceInformation($composer2, "C(ShizukuPermissionScreen)54@2463L7,55@2511L16,57@2554L28,57@2533L49,60@2622L38,62@2693L7397,59@2588L7502:ShizukuPermissionScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-509444013, $dirty2, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen (ShizukuPermissionScreen.kt:53)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            final State snap$delegate = SnapshotStateKt.collectAsState(ShizukuManager.INSTANCE.getSnapshot(), null, $composer2, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1914879575);
            ComposerKt.sourceInformation($composer2, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new ShizukuPermissionScreenKt$ShizukuPermissionScreen$1$1(null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, 6);
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.shizuku_title, $composer2, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(2016941749, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt.ShizukuPermissionScreen.2

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$WhenMappings */
                /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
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

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SettingsScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C64@2741L46,65@2810L46,66@2868L1068,63@2703L1233,202@10054L30:ShizukuPermissionScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2016941749, $changed2, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous> (ShizukuPermissionScreen.kt:63)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.shizuku_status_header, $composer3, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.shizuku_status_footer, $composer3, 0);
                        final State<ShizukuManager.Snapshot> state = snap$delegate;
                        SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2, null, ComposableLambdaKt.rememberComposableLambda(-842588207, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt.ShizukuPermissionScreen.2.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope SettingsSection, Composer $composer4, int $changed3) {
                                String str;
                                String strStringResource3;
                                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer4, "C68@2919L38,80@3610L264,67@2882L1044:ShizukuPermissionScreen.kt#jsbuih");
                                if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-842588207, $changed3, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:67)");
                                }
                                String strStringResource4 = StringResources_androidKt.stringResource(ShizukuPermissionScreenKt.stateTitle(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getState()), $composer4, 0);
                                if (ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getState() == ShizukuManager.State.READY) {
                                    $composer4.startReplaceGroup(-1561752183);
                                    ComposerKt.sourceInformation($composer4, "");
                                    if (ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).isSui()) {
                                        $composer4.startReplaceGroup(-1561568260);
                                        ComposerKt.sourceInformation($composer4, "73@3254L75");
                                        strStringResource3 = StringResources_androidKt.stringResource(R.string.shizuku_ready_subtitle_sui, new Object[]{Integer.valueOf(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getVersion()), Integer.valueOf(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getUid())}, $composer4, 0);
                                        $composer4.endReplaceGroup();
                                    } else {
                                        $composer4.startReplaceGroup(-1561440416);
                                        ComposerKt.sourceInformation($composer4, "75@3383L71");
                                        strStringResource3 = StringResources_androidKt.stringResource(R.string.shizuku_ready_subtitle, new Object[]{Integer.valueOf(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getVersion()), Integer.valueOf(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getUid())}, $composer4, 0);
                                        $composer4.endReplaceGroup();
                                    }
                                    $composer4.endReplaceGroup();
                                    str = strStringResource3;
                                } else {
                                    $composer4.startReplaceGroup(-1561299738);
                                    ComposerKt.sourceInformation($composer4, "78@3522L41");
                                    String strStringResource5 = StringResources_androidKt.stringResource(ShizukuPermissionScreenKt.stateSubtitle(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state).getState()), $composer4, 0);
                                    $composer4.endReplaceGroup();
                                    str = strStringResource5;
                                }
                                final State<ShizukuManager.Snapshot> state2 = state;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource4, str, null, 0L, null, false, false, 0L, ComposableLambdaKt.rememberComposableLambda(-575916459, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt.ShizukuPermissionScreen.2.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed4) {
                                        ComposerKt.sourceInformation($composer5, "C82@3669L38,83@3755L10,84@3811L22,81@3632L224:ShizukuPermissionScreen.kt#jsbuih");
                                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-575916459, $changed4, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:81)");
                                            }
                                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(ShizukuPermissionScreenKt.stateBadge(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state2).getState()), $composer5, 0), (Modifier) null, ShizukuPermissionScreenKt.stateColor(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(state2).getState(), $composer5, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getLabelMedium(), $composer5, 0, 0, 65530);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), 0.0f, null, $composer4, 102236160, 0, 1724);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 3072, 4);
                        switch (WhenMappings.$EnumSwitchMapping$0[ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(snap$delegate).getState().ordinal()]) {
                            case 1:
                                $composer3.startReplaceGroup(-851615506);
                                ComposerKt.sourceInformation($composer3, "98@4414L47,99@4488L47,100@4551L1263,97@4372L1442");
                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.shizuku_actions_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.shizuku_install_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(1781322073, true, new C03202(context), $composer3, 54), $composer3, 3072, 4);
                                $composer3.endReplaceGroup();
                                break;
                            case 2:
                                $composer3.startReplaceGroup(-851568433);
                                ComposerKt.sourceInformation($composer3, "123@5906L47,124@5980L45,125@6041L594,122@5864L771");
                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.shizuku_actions_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.shizuku_start_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1537390832, true, new AnonymousClass3(context), $composer3, 54), $composer3, 3072, 4);
                                $composer3.endReplaceGroup();
                                break;
                            case 3:
                                $composer3.startReplaceGroup(-851541712);
                                ComposerKt.sourceInformation($composer3, "140@6731L47,141@6805L159,145@6980L801,139@6689L1092");
                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.shizuku_actions_header, $composer3, 0), StringResources_androidKt.stringResource(ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(snap$delegate).isSui() ? R.string.shizuku_grant_footer_sui : R.string.shizuku_grant_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-737816303, true, new AnonymousClass4(context, snap$delegate), $composer3, 54), $composer3, 3072, 4);
                                $composer3.endReplaceGroup();
                                break;
                            case 4:
                                $composer3.startReplaceGroup(-851477086);
                                ComposerKt.sourceInformation($composer3, "176@8743L52,177@8822L52,178@8890L1145,175@8701L1334");
                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.shizuku_capabilities_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.shizuku_capabilities_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(61758226, true, new AnonymousClass5(context, snap$delegate), $composer3, 54), $composer3, 3072, 4);
                                $composer3.endReplaceGroup();
                                break;
                            default:
                                $composer3.startReplaceGroup(-851624481);
                                $composer3.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C03202 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;

                    C03202(Context context) {
                        this.$context = context;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C102@4610L44,103@4687L53,104@4772L78,101@4569L300,107@4927L54,108@5014L63,109@5109L80,106@4886L322,115@5496L48,116@5577L57,117@5666L74,114@5455L345:ShizukuPermissionScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1781322073, $changed, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:101)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.shizuku_install_btn, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.shizuku_install_btn_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327418471);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context);
                            final Context context = this.$context;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.C03202.invoke$lambda$1$lambda$0(context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strStringResource2, null, 0L, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2028);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.shizuku_install_btn_axmanager, $composer, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.shizuku_install_btn_axmanager_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327407685);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(this.$context);
                            final Context context2 = this.$context;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.C03202.invoke$lambda$3$lambda$2(context2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource3, strStringResource4, null, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2028);
                            String strStringResource5 = StringResources_androidKt.stringResource(R.string.shizuku_install_btn_sui, $composer, 0);
                            String strStringResource6 = StringResources_androidKt.stringResource(R.string.shizuku_install_btn_sui_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327389867);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(this.$context);
                            final Context context3 = this.$context;
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.C03202.invoke$lambda$5$lambda$4(context3);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource5, strStringResource6, null, 0L, (Function0) it$iv3, false, false, 0L, null, 0.0f, null, $composer, 1572864, 0, 1964);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context) {
                        ShizukuManager.INSTANCE.openInstallPage($context, ShizukuBackend.SHIZUKU_GITHUB_URL);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Context $context) {
                        ShizukuManager.INSTANCE.openInstallPage($context, ShizukuBackend.AXMANAGER_GITHUB_URL);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(Context $context) {
                        ShizukuManager.INSTANCE.openInstallPage($context, ShizukuBackend.SUI_GITHUB_URL);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;

                    AnonymousClass3(Context context) {
                        this.$context = context;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C127@6100L41,128@6174L50,129@6256L42,126@6059L258,132@6375L44,133@6452L49,134@6533L28,131@6334L287:ShizukuPermissionScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1537390832, $changed, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:126)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.shizuku_open_btn, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.shizuku_open_btn_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327371019);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context);
                            final Context context = this.$context;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$1$lambda$0(context);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strStringResource2, null, 0L, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2028);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.shizuku_recheck_btn, $composer, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.shizuku_recheck_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327362169);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$3$lambda$2();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource3, strStringResource4, null, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1597440, 0, 1964);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Context $context) {
                        ShizukuManager.INSTANCE.openShizukuApp($context);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2() {
                        ShizukuManager.INSTANCE.refresh();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$4, reason: invalid class name */
                /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ State<ShizukuManager.Snapshot> $snap$delegate;

                    AnonymousClass4(Context context, State<ShizukuManager.Snapshot> state) {
                        this.$context = context;
                        this.$snap$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C147@7039L42,148@7114L47,149@7193L38,146@6998L376,155@7475L41,156@7553L50,157@7639L42,154@7430L319:ShizukuPermissionScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-737816303, $changed, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:146)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.shizuku_grant_btn, $composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.shizuku_grant_subtitle, $composer, 0);
                            $composer.startReplaceGroup(-327341039);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ShizukuPermissionScreenKt.AnonymousClass2.AnonymousClass4.invoke$lambda$1$lambda$0();
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strStringResource2, null, 0L, (Function0) it$iv, false, !ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(this.$snap$delegate).isSui(), 0L, null, 0.0f, null, $composer, CpioConstants.C_ISBLK, 0, 1964);
                            if (!ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(this.$snap$delegate).isSui()) {
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.shizuku_open_btn, $composer, 0);
                                String strStringResource4 = StringResources_androidKt.stringResource(R.string.shizuku_open_btn_subtitle, $composer, 0);
                                $composer.startReplaceGroup(-327326763);
                                ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$context);
                                final Context context = this.$context;
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$4$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ShizukuPermissionScreenKt.AnonymousClass2.AnonymousClass4.invoke$lambda$3$lambda$2(context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource3, strStringResource4, null, 0L, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1572864, 0, 1964);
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
                    public static final Unit invoke$lambda$1$lambda$0() {
                        ShizukuManager.INSTANCE.requestPermission();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Context $context) {
                        ShizukuManager.INSTANCE.openShizukuApp($context);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: ShizukuPermissionScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ State<ShizukuManager.Snapshot> $snap$delegate;

                    AnonymousClass5(Context context, State<ShizukuManager.Snapshot> state) {
                        this.$context = context;
                        this.$snap$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*193@9715L34,189@9484L519:ShizukuPermissionScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(61758226, $changed, -1, "com.openminis.app.ui.settings.ShizukuPermissionScreen.<anonymous>.<anonymous> (ShizukuPermissionScreen.kt:181)");
                            }
                            $composer.startReplaceGroup(-327280842);
                            ComposerKt.sourceInformation($composer, "183@9149L41,184@9227L50,185@9313L42,182@9104L274");
                            if (!ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$0(this.$snap$delegate).isSui()) {
                                String strStringResource = StringResources_androidKt.stringResource(R.string.shizuku_open_btn, $composer, 0);
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.shizuku_open_btn_subtitle, $composer, 0);
                                $composer.startReplaceGroup(-327273195);
                                ComposerKt.sourceInformation($composer, "CC(remember):ShizukuPermissionScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$context);
                                final Context context = this.$context;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$ShizukuPermissionScreen$2$5$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return ShizukuPermissionScreenKt.AnonymousClass2.AnonymousClass5.invoke$lambda$1$lambda$0(context);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strStringResource2, null, 0L, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2028);
                            }
                            $composer.endReplaceGroup();
                            Iterable $this$forEachIndexed$iv = ShizukuPermissionScreenKt.ShizukuCapabilities;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                ShizukuCapability cap = (ShizukuCapability) item$iv;
                                int index = index$iv;
                                SettingsComponentsKt.m12361SettingsRowGQfvpZY(cap.getName(), StringResources_androidKt.stringResource(cap.getDescriptionRes(), $composer, 0), cap.getIcon(), 0L, null, false, index != CollectionsKt.getLastIndex(ShizukuPermissionScreenKt.ShizukuCapabilities), 0L, null, Dp.m7946constructorimpl(72), null, $composer, LZMA2Options.DICT_SIZE_MAX, 0, 1464);
                                index$iv = index$iv2;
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
                    public static final Unit invoke$lambda$1$lambda$0(Context $context) {
                        ShizukuManager.INSTANCE.openShizukuApp($context);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ShizukuPermissionScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShizukuPermissionScreenKt.ShizukuPermissionScreen$lambda$2(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShizukuManager.Snapshot ShizukuPermissionScreen$lambda$0(State<ShizukuManager.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ShizukuManager.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int stateTitle(ShizukuManager.State s) {
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return R.string.shizuku_state_not_installed;
            case 2:
                return R.string.shizuku_state_not_running;
            case 3:
                return R.string.shizuku_state_need_permission;
            case 4:
                return R.string.shizuku_state_ready;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int stateSubtitle(ShizukuManager.State s) {
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return R.string.shizuku_state_not_installed_subtitle;
            case 2:
                return R.string.shizuku_state_not_running_subtitle;
            case 3:
                return R.string.shizuku_state_need_permission_subtitle;
            case 4:
                return R.string.shizuku_state_ready;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int stateBadge(ShizukuManager.State s) {
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return R.string.shizuku_badge_not_installed;
            case 2:
                return R.string.shizuku_badge_not_running;
            case 3:
                return R.string.shizuku_badge_need_permission;
            case 4:
                return R.string.shizuku_badge_ready;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long stateColor(ShizukuManager.State s, Composer $composer, int $changed) {
        long error;
        $composer.startReplaceGroup(-1354086433);
        ComposerKt.sourceInformation($composer, "C(stateColor):ShizukuPermissionScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1354086433, $changed, -1, "com.openminis.app.ui.settings.stateColor (ShizukuPermissionScreen.kt:228)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(320497854);
                ComposerKt.sourceInformation($composer, "232@11589L11");
                error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError();
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(320495393);
                ComposerKt.sourceInformation($composer, "231@11512L11");
                error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiary();
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(320492993);
                ComposerKt.sourceInformation($composer, "230@11437L11");
                error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiary();
                $composer.endReplaceGroup();
                break;
            case 4:
                $composer.startReplaceGroup(320490496);
                ComposerKt.sourceInformation($composer, "229@11359L11");
                error = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(320488525);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return error;
    }
}
