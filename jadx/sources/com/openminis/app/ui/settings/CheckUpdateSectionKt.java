package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.ClickableTextKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AutorenewKt;
import androidx.compose.material.icons.outlined.ScienceKt;
import androidx.compose.material.icons.outlined.SystemUpdateKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.BuildConfig;
import com.openminis.app.R;
import com.openminis.app.data.UpdateAutoChecker;
import com.openminis.app.data.UpdateChecker;
import com.openminis.app.data.UpdatePolicy;
import com.openminis.app.data.UpdateStateStore;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001aw\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002\u001a7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u0019\u001aP\u0010\u001a\u001a\u00020\u00012\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u001c2\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u001c2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u001c2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"CheckUpdateSection", "", "(Landroidx/compose/runtime/Composer;I)V", "UpdateDialog", "update", "Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;", "downloadProgress", "", "downloadError", "", "needsInstallPerm", "", "onSkip", "Lkotlin/Function0;", "onOpenRelease", "onDownload", "onOpenSettings", "onDismiss", "(Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;Ljava/lang/Float;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "UpdateBadgeDot", "ChannelPickerDialog", "current", "Lcom/openminis/app/data/UpdatePolicy$Channel;", "onPick", "Lkotlin/Function1;", "(Lcom/openminis/app/data/UpdatePolicy$Channel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "UpdateDialogButtonRow", "skip", "Landroidx/compose/runtime/Composable;", "later", "primary", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "hasBadge", "channel", "autoEnabled", "showChannelPicker", "confirmBeta", "checking", "statusMessage", "showReleasesLink", "awaitingInstallPerm"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CheckUpdateSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChannelPickerDialog$lambda$55(UpdatePolicy.Channel channel, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ChannelPickerDialog(channel, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CheckUpdateSection$lambda$0(int i, Composer composer, int i2) {
        CheckUpdateSection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$52(int i, Composer composer, int i2) {
        CheckUpdateSection(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateBadgeDot$lambda$54(int i, Composer composer, int i2) {
        UpdateBadgeDot(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDialog$lambda$53(UpdateChecker.CheckResult.UpdateAvailable updateAvailable, Float f, String str, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        UpdateDialog(updateAvailable, f, str, z, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDialogButtonRow$lambda$58(Function2 function2, Function2 function3, Function2 function4, Modifier modifier, int i, int i2, Composer composer, int i3) {
        UpdateDialogButtonRow(function2, function3, function4, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckUpdateSection(Composer $composer, final int $changed) {
        CoroutineScope scope;
        Composer $composer2;
        boolean z;
        final MutableState update$delegate;
        final MutableState awaitingInstallPerm$delegate;
        Object value$iv;
        Composer $composer3;
        Composer $composer4 = $composer.startRestartGroup(-806521629);
        ComposerKt.sourceInformation($composer4, "C(CheckUpdateSection)78@3548L7,79@3572L24,80@3601L43,82@3774L16,83@3835L16,84@3904L16,85@3950L34,86@4008L34,88@4064L34,89@4124L42,93@4426L34,94@4479L77,95@4585L41,96@4652L42,97@4726L34,115@5761L7,116@5804L778,116@5773L809,135@6622L52,136@6693L169,140@6870L5231,134@6588L5513,*290@13787L178,295@13995L343,304@14365L2131,344@16527L56,345@16609L204,285@13584L3240:CheckUpdateSection.kt#jsbuih");
        if ($changed == 0 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-806521629, $changed, -1, "com.openminis.app.ui.settings.CheckUpdateSection (CheckUpdateSection.kt:74)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer4.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4);
                $composer4.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope2 = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(1102156262);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            if ($composer4.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                UpdateStateStore.INSTANCE.init(context);
                $composer4.updateRememberedValue(Unit.INSTANCE);
            }
            $composer4.endReplaceGroup();
            State hasBadge$delegate = SnapshotStateKt.collectAsState(UpdateStateStore.INSTANCE.getHasUpdateBadge(), null, $composer4, 0, 1);
            final State channel$delegate = SnapshotStateKt.collectAsState(UpdateStateStore.INSTANCE.getChannel(), null, $composer4, 0, 1);
            State autoEnabled$delegate = SnapshotStateKt.collectAsState(UpdateStateStore.INSTANCE.getAutoEnabled(), null, $composer4, 0, 1);
            $composer4.startReplaceGroup(1102167421);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv = $composer4.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            final MutableState showChannelPicker$delegate = (MutableState) it$iv;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102169277);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            final MutableState confirmBeta$delegate = (MutableState) it$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102171069);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            MutableState checking$delegate = (MutableState) it$iv3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102172997);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv4 = $composer4.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            MutableState statusMessage$delegate = (MutableState) it$iv4;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102182653);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState showReleasesLink$delegate = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102184392);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv6 = $composer4.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv6 = mutableStateMutableStateOf$default2;
            }
            MutableState update$delegate2 = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102187748);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv7 = $composer4.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            final MutableState downloadProgress$delegate = (MutableState) it$iv7;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102189893);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv8 = $composer4.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer4.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv8 = mutableStateMutableStateOf$default3;
            }
            final MutableState downloadError$delegate = (MutableState) it$iv8;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102192253);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv9 = $composer4.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(value$iv7);
                it$iv9 = value$iv7;
            }
            final MutableState awaitingInstallPerm$delegate2 = (MutableState) it$iv9;
            $composer4.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer4.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            $composer4.startReplaceGroup(1102227493);
            ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(context) | $composer4.changedInstance(lifecycleOwner);
            Object value$iv8 = $composer4.rememberedValue();
            if (invalid$iv || value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new CheckUpdateSectionKt$CheckUpdateSection$3$1(lifecycleOwner, context, awaitingInstallPerm$delegate2, update$delegate2, downloadProgress$delegate, downloadError$delegate, null);
                $composer4.updateRememberedValue(value$iv8);
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(lifecycleOwner, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv8, $composer4, 0);
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.check_update_section_header, $composer4, 0), StringResources_androidKt.stringResource(R.string.check_update_current_version, new Object[]{UpdatePolicy.INSTANCE.displayVersion(BuildConfig.VERSION_NAME, 11)}, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1452064697, true, new AnonymousClass4(scope2, context, checking$delegate, statusMessage$delegate, hasBadge$delegate, showReleasesLink$delegate, update$delegate2, channel$delegate, showChannelPicker$delegate, autoEnabled$delegate), $composer4, 54), $composer4, 3072, 4);
            $composer4.startReplaceGroup(1102428971);
            ComposerKt.sourceInformation($composer4, "253@12213L382,262@12621L29,251@12140L521");
            if (CheckUpdateSection$lambda$6(showChannelPicker$delegate)) {
                UpdatePolicy.Channel channelCheckUpdateSection$lambda$3 = CheckUpdateSection$lambda$3(channel$delegate);
                $composer4.startReplaceGroup(1102432185);
                ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv2 = $composer4.changed(channel$delegate) | $composer4.changedInstance(context);
                Object it$iv10 = $composer4.rememberedValue();
                if (invalid$iv2 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$34$lambda$33(context, showChannelPicker$delegate, channel$delegate, confirmBeta$delegate, (UpdatePolicy.Channel) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv9);
                    it$iv10 = value$iv9;
                }
                Function1 function1 = (Function1) it$iv10;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(1102444888);
                ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
                Object it$iv11 = $composer4.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$36$lambda$35(showChannelPicker$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv10);
                    it$iv11 = value$iv10;
                }
                $composer4.endReplaceGroup();
                ChannelPickerDialog(channelCheckUpdateSection$lambda$3, function1, (Function0) it$iv11, $composer4, 384);
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1102447370);
            ComposerKt.sourceInformation($composer4, "267@12743L23,270@12974L406,278@13410L124,266@12699L846");
            if (CheckUpdateSection$lambda$9(confirmBeta$delegate)) {
                $composer4.startReplaceGroup(1102448786);
                ComposerKt.sourceInformation($composer4, "CC(remember):CheckUpdateSection.kt#9igjgp");
                Object it$iv12 = $composer4.rememberedValue();
                if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$38$lambda$37(confirmBeta$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11);
                    it$iv12 = value$iv11;
                }
                $composer4.endReplaceGroup();
                z = false;
                $composer2 = $composer4;
                scope = scope2;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv12, ComposableLambdaKt.rememberComposableLambda(566496046, true, new AnonymousClass8(context, confirmBeta$delegate), $composer4, 54), null, ComposableLambdaKt.rememberComposableLambda(-526139156, true, new AnonymousClass9(confirmBeta$delegate), $composer4, 54), null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11880getLambda4$app_githubDebug(), ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11881getLambda5$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                scope = scope2;
                $composer2 = $composer4;
                z = false;
            }
            $composer2.endReplaceGroup();
            final UpdateChecker.CheckResult.UpdateAvailable u = CheckUpdateSection$lambda$21(update$delegate2);
            if (u == null) {
                $composer3 = $composer2;
            } else {
                Float fCheckUpdateSection$lambda$24 = CheckUpdateSection$lambda$24(downloadProgress$delegate);
                String strCheckUpdateSection$lambda$27 = CheckUpdateSection$lambda$27(downloadError$delegate);
                boolean zCheckUpdateSection$lambda$30 = CheckUpdateSection$lambda$30(awaitingInstallPerm$delegate2);
                Composer $composer5 = $composer2;
                $composer5.startReplaceGroup(-189383380);
                ComposerKt.sourceInformation($composer5, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv3 = $composer5.changedInstance(context) | $composer5.changed(u);
                Object it$iv13 = $composer5.rememberedValue();
                if (invalid$iv3 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                    update$delegate = update$delegate2;
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$51$lambda$40$lambda$39(context, u, update$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv12);
                    it$iv13 = value$iv12;
                } else {
                    update$delegate = update$delegate2;
                }
                Function0 function0 = (Function0) it$iv13;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(-189376559);
                ComposerKt.sourceInformation($composer5, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv4 = $composer5.changedInstance(context) | $composer5.changed(u);
                Object it$iv14 = $composer5.rememberedValue();
                if (invalid$iv4 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$51$lambda$44$lambda$43(context, u, update$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv13);
                    it$iv14 = value$iv13;
                }
                Function0 function2 = (Function0) it$iv14;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(-189362931);
                ComposerKt.sourceInformation($composer5, "CC(remember):CheckUpdateSection.kt#9igjgp");
                final CoroutineScope scope3 = scope;
                boolean invalid$iv5 = $composer5.changedInstance(context) | $composer5.changed(u) | $composer5.changedInstance(scope3);
                Object value$iv14 = $composer5.rememberedValue();
                if (invalid$iv5 || value$iv14 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState = update$delegate;
                    value$iv14 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$51$lambda$46$lambda$45(context, u, scope3, downloadError$delegate, downloadProgress$delegate, mutableState, awaitingInstallPerm$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv14);
                }
                Function0 function3 = (Function0) value$iv14;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(-189295822);
                ComposerKt.sourceInformation($composer5, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv6 = $composer5.changedInstance(context);
                Object it$iv15 = $composer5.rememberedValue();
                if (invalid$iv6 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$51$lambda$48$lambda$47(context);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv15);
                    it$iv15 = value$iv15;
                }
                Function0 function4 = (Function0) it$iv15;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(-189293050);
                ComposerKt.sourceInformation($composer5, "CC(remember):CheckUpdateSection.kt#9igjgp");
                Object it$iv16 = $composer5.rememberedValue();
                if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                    awaitingInstallPerm$delegate = awaitingInstallPerm$delegate2;
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.CheckUpdateSection$lambda$51$lambda$50$lambda$49(downloadProgress$delegate, update$delegate, downloadError$delegate, awaitingInstallPerm$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv);
                } else {
                    awaitingInstallPerm$delegate = awaitingInstallPerm$delegate2;
                    value$iv = it$iv16;
                }
                $composer5.endReplaceGroup();
                $composer3 = $composer5;
                UpdateDialog(u, fCheckUpdateSection$lambda$24, strCheckUpdateSection$lambda$27, zCheckUpdateSection$lambda$30, function0, function2, function3, function4, (Function0) value$iv, $composer5, 100663296);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckUpdateSectionKt.CheckUpdateSection$lambda$52($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CheckUpdateSection$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdatePolicy.Channel CheckUpdateSection$lambda$3(State<? extends UpdatePolicy.Channel> state) {
        Object thisObj$iv = state.getValue();
        return (UpdatePolicy.Channel) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CheckUpdateSection$lambda$4(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean CheckUpdateSection$lambda$6(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean CheckUpdateSection$lambda$9(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CheckUpdateSection$lambda$12(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CheckUpdateSection$lambda$15(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$16(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CheckUpdateSection$lambda$18(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final UpdateChecker.CheckResult.UpdateAvailable CheckUpdateSection$lambda$21(MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState) {
        MutableState<UpdateChecker.CheckResult.UpdateAvailable> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final Float CheckUpdateSection$lambda$24(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String CheckUpdateSection$lambda$27(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean CheckUpdateSection$lambda$30(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CheckUpdateSection$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4, reason: invalid class name */
    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $autoEnabled$delegate;
        final /* synthetic */ State<UpdatePolicy.Channel> $channel$delegate;
        final /* synthetic */ MutableState<Boolean> $checking$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<Boolean> $hasBadge$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showChannelPicker$delegate;
        final /* synthetic */ MutableState<Boolean> $showReleasesLink$delegate;
        final /* synthetic */ MutableState<String> $statusMessage$delegate;
        final /* synthetic */ MutableState<UpdateChecker.CheckResult.UpdateAvailable> $update$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(CoroutineScope coroutineScope, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, State<Boolean> state, MutableState<Boolean> mutableState3, MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState4, State<? extends UpdatePolicy.Channel> state2, MutableState<Boolean> mutableState5, State<Boolean> state3) {
            this.$scope = coroutineScope;
            this.$context = context;
            this.$checking$delegate = mutableState;
            this.$statusMessage$delegate = mutableState2;
            this.$hasBadge$delegate = state;
            this.$showReleasesLink$delegate = mutableState3;
            this.$update$delegate = mutableState4;
            this.$channel$delegate = state2;
            this.$showChannelPicker$delegate = mutableState5;
            this.$autoEnabled$delegate = state3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(final ColumnScope SettingsSection, Composer $composer, int $changed) {
            Function0 function0;
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C144@7021L146,141@6880L2336,187@9438L45,188@9508L153,192@9742L28,184@9304L477,211@10608L51,230@11328L10,234@11517L553,228@11241L844:CheckUpdateSection.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(SettingsSection) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1452064697, $dirty2, -1, "com.openminis.app.ui.settings.CheckUpdateSection.<anonymous> (CheckUpdateSection.kt:141)");
            }
            ImageVector systemUpdate = SystemUpdateKt.getSystemUpdate(Icons.Outlined.INSTANCE);
            long jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            String strStringResource = StringResources_androidKt.stringResource(CheckUpdateSectionKt.CheckUpdateSection$lambda$12(this.$checking$delegate) ? R.string.check_update_checking : R.string.check_update_check_button, $composer, 0);
            String strCheckUpdateSection$lambda$15 = CheckUpdateSectionKt.CheckUpdateSection$lambda$15(this.$statusMessage$delegate);
            Function2<Composer, Integer, Unit> function2M11874getLambda1$app_githubDebug = (!CheckUpdateSectionKt.CheckUpdateSection$lambda$2(this.$hasBadge$delegate) || CheckUpdateSectionKt.CheckUpdateSection$lambda$12(this.$checking$delegate)) ? null : ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11874getLambda1$app_githubDebug();
            $composer.startReplaceGroup(-189586695);
            ComposerKt.sourceInformation($composer, "152@7424L1767");
            if (CheckUpdateSectionKt.CheckUpdateSection$lambda$12(this.$checking$delegate)) {
                function0 = null;
            } else {
                $composer.startReplaceGroup(-189585407);
                ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$context);
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$checking$delegate;
                final MutableState<String> mutableState2 = this.$statusMessage$delegate;
                final MutableState<Boolean> mutableState3 = this.$showReleasesLink$delegate;
                final Context context = this.$context;
                final MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState4 = this.$update$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.AnonymousClass4.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, mutableState3, context, mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                function0 = (Function0) it$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strCheckUpdateSection$lambda$15, systemUpdate, jM9409getAccent0d7_KjU, function0, false, false, 0L, function2M11874getLambda1$app_githubDebug, 0.0f, null, $composer, 0, 0, 1760);
            ImageVector science = ScienceKt.getScience(Icons.Outlined.INSTANCE);
            long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.update_channel_title, $composer, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(CheckUpdateSectionKt.CheckUpdateSection$lambda$3(this.$channel$delegate) == UpdatePolicy.Channel.BETA ? R.string.update_channel_beta : R.string.update_channel_stable, $composer, 0);
            $composer.startReplaceGroup(-189512970);
            ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
            final MutableState<Boolean> mutableState5 = this.$showChannelPicker$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CheckUpdateSectionKt.AnonymousClass4.invoke$lambda$3$lambda$2(mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource2, strStringResource3, science, jM9419getWarn0d7_KjU, (Function0) it$iv2, false, true, 0L, null, 0.0f, null, $composer, 1597440, 0, 1952);
            $composer.startReplaceGroup(-189506613);
            ComposerKt.sourceInformation($composer, "200@10123L48,202@10246L239,197@9971L566");
            ImageVector autorenew = AutorenewKt.getAutorenew(Icons.Outlined.INSTANCE);
            long jM9415getOk0d7_KjU = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.update_auto_check_title, $composer, 0);
            boolean zCheckUpdateSection$lambda$4 = CheckUpdateSectionKt.CheckUpdateSection$lambda$4(this.$autoEnabled$delegate);
            $composer.startReplaceGroup(-189496631);
            ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$context);
            final Context context2 = this.$context;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CheckUpdateSectionKt.AnonymousClass4.invoke$lambda$5$lambda$4(context2, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource4, null, zCheckUpdateSection$lambda$4, (Function1) it$iv3, autorenew, jM9415getOk0d7_KjU, false, false, $composer, 12582912, 66);
            $composer.endReplaceGroup();
            if (CheckUpdateSectionKt.CheckUpdateSection$lambda$18(this.$showReleasesLink$delegate)) {
                String linkLabel = StringResources_androidKt.stringResource(R.string.update_error_open_releases, $composer, 0);
                $composer.startReplaceGroup(-189482186);
                ComposerKt.sourceInformation($composer, "*215@10815L11");
                AnnotatedString.Builder $this$invoke_u24lambda_u247 = new AnnotatedString.Builder(0, 1, null);
                SpanStyle style$iv = new SpanStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null);
                int index$iv = $this$invoke_u24lambda_u247.pushStyle(style$iv);
                try {
                    $this$invoke_u24lambda_u247.append(linkLabel);
                    Unit unit = Unit.INSTANCE;
                    $this$invoke_u24lambda_u247.pop(index$iv);
                    $this$invoke_u24lambda_u247.addStringAnnotation("URL", UpdateChecker.RELEASES_URL, 0, $this$invoke_u24lambda_u247.getLength());
                    final AnnotatedString annotated = $this$invoke_u24lambda_u247.toAnnotatedString();
                    $composer.endReplaceGroup();
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                    Modifier modifierM836paddingVpY3zN4 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                    $composer.startReplaceGroup(-189455645);
                    ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changed(annotated) | (($dirty2 & 14) == 4) | $composer.changedInstance(this.$context);
                    final Context context3 = this.$context;
                    Object it$iv4 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CheckUpdateSectionKt.AnonymousClass4.invoke$lambda$11$lambda$10(annotated, SettingsSection, context3, ((Integer) obj).intValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                        it$iv4 = value$iv4;
                    }
                    $composer.endReplaceGroup();
                    ClickableTextKt.m1244ClickableText4YKlhWE(annotated, modifierM836paddingVpY3zN4, bodyMedium, false, 0, 0, null, (Function1) it$iv4, $composer, 48, 120);
                } catch (Throwable th) {
                    $this$invoke_u24lambda_u247.pop(index$iv);
                    throw th;
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $checking$delegate, MutableState $statusMessage$delegate, MutableState $showReleasesLink$delegate, Context $context, MutableState $update$delegate) {
            CheckUpdateSectionKt.CheckUpdateSection$lambda$13($checking$delegate, true);
            CheckUpdateSectionKt.CheckUpdateSection$lambda$16($statusMessage$delegate, null);
            CheckUpdateSectionKt.CheckUpdateSection$lambda$19($showReleasesLink$delegate, false);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1($context, $update$delegate, $statusMessage$delegate, $showReleasesLink$delegate, $checking$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $showChannelPicker$delegate) {
            CheckUpdateSectionKt.CheckUpdateSection$lambda$7($showChannelPicker$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Context $context, boolean on) {
            UpdateStateStore.INSTANCE.setAutoEnabled($context, on);
            if (on) {
                UpdateAutoChecker.INSTANCE.maybeCheck($context, "switch-on");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(AnnotatedString $annotated, ColumnScope $this_SettingsSection, Context $context, int offset) {
            AnnotatedString.Range ann = (AnnotatedString.Range) CollectionsKt.firstOrNull((List) $annotated.getStringAnnotations("URL", offset, offset));
            if (ann != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    $context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) ann.getItem())).addFlags(268435456));
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$34$lambda$33(Context $context, MutableState $showChannelPicker$delegate, State $channel$delegate, MutableState $confirmBeta$delegate, UpdatePolicy.Channel picked) {
        Intrinsics.checkNotNullParameter(picked, "picked");
        CheckUpdateSection$lambda$7($showChannelPicker$delegate, false);
        if (picked == UpdatePolicy.Channel.BETA && CheckUpdateSection$lambda$3($channel$delegate) != UpdatePolicy.Channel.BETA) {
            CheckUpdateSection$lambda$10($confirmBeta$delegate, true);
        } else {
            UpdateStateStore.INSTANCE.setChannel($context, picked);
            UpdateAutoChecker.INSTANCE.maybeCheck($context, "channel");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$36$lambda$35(MutableState $showChannelPicker$delegate) {
        CheckUpdateSection$lambda$7($showChannelPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$38$lambda$37(MutableState $confirmBeta$delegate) {
        CheckUpdateSection$lambda$10($confirmBeta$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$8, reason: invalid class name */
    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmBeta$delegate;
        final /* synthetic */ Context $context;

        AnonymousClass8(Context context, MutableState<Boolean> mutableState) {
            this.$context = context;
            this.$confirmBeta$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C271@13014L288,271@12992L374:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(566496046, $changed, -1, "com.openminis.app.ui.settings.CheckUpdateSection.<anonymous> (CheckUpdateSection.kt:271)");
            }
            $composer.startReplaceGroup(-189408006);
            ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$confirmBeta$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CheckUpdateSectionKt.AnonymousClass8.invoke$lambda$1$lambda$0(context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11878getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $confirmBeta$delegate) {
            CheckUpdateSectionKt.CheckUpdateSection$lambda$10($confirmBeta$delegate, false);
            UpdateStateStore.INSTANCE.setChannel($context, UpdatePolicy.Channel.BETA);
            UpdateAutoChecker.INSTANCE.maybeCheck($context, "channel");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$9, reason: invalid class name */
    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmBeta$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$confirmBeta$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmBeta$delegate) {
            CheckUpdateSectionKt.CheckUpdateSection$lambda$10($confirmBeta$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C279@13454L23,279@13428L92:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-526139156, $changed, -1, "com.openminis.app.ui.settings.CheckUpdateSection.<anonymous> (CheckUpdateSection.kt:279)");
            }
            $composer.startReplaceGroup(-189394191);
            ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmBeta$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CheckUpdateSectionKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11879getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$51$lambda$40$lambda$39(Context $context, UpdateChecker.CheckResult.UpdateAvailable $u, MutableState $update$delegate) {
        UpdateStateStore.INSTANCE.skip($context, $u.getVersionCode());
        $update$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$51$lambda$44$lambda$43(Context $context, UpdateChecker.CheckResult.UpdateAvailable $u, MutableState $update$delegate) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String releaseUrl = $u.getReleaseUrl();
            if (StringsKt.isBlank(releaseUrl)) {
                releaseUrl = UpdateChecker.RELEASES_URL;
            }
            $context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(releaseUrl)).addFlags(268435456));
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        $update$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$51$lambda$46$lambda$45(Context $context, UpdateChecker.CheckResult.UpdateAvailable $u, CoroutineScope $scope, MutableState $downloadError$delegate, MutableState $downloadProgress$delegate, MutableState $update$delegate, MutableState $awaitingInstallPerm$delegate) {
        $downloadError$delegate.setValue(null);
        $downloadProgress$delegate.setValue(Float.valueOf(0.0f));
        UpdateStateStore.INSTANCE.markDownloaded($context, $u.getVersionCode());
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1($context, $u, $downloadProgress$delegate, $downloadError$delegate, $update$delegate, $awaitingInstallPerm$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$51$lambda$48$lambda$47(Context $context) {
        UpdateChecker.INSTANCE.openInstallPermissionSettings($context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckUpdateSection$lambda$51$lambda$50$lambda$49(MutableState $downloadProgress$delegate, MutableState $update$delegate, MutableState $downloadError$delegate, MutableState $awaitingInstallPerm$delegate) {
        if (CheckUpdateSection$lambda$24($downloadProgress$delegate) == null) {
            $update$delegate.setValue(null);
            $downloadError$delegate.setValue(null);
            CheckUpdateSection$lambda$31($awaitingInstallPerm$delegate, false);
        }
        return Unit.INSTANCE;
    }

    private static final void UpdateDialog(final UpdateChecker.CheckResult.UpdateAvailable update, final Float downloadProgress, final String downloadError, final boolean needsInstallPerm, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1275109557);
        ComposerKt.sourceInformation($composer2, "C(UpdateDialog)P(8,1!2,7,5,4,6)440@20760L2877,370@17233L700,385@17950L2332,368@17166L6508:CheckUpdateSection.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(update) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(downloadProgress) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(downloadError) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(needsInstallPerm) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 67108864 : 33554432;
        }
        int $dirty2 = $dirty;
        if ((38347923 & $dirty2) != 38347922 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275109557, $dirty2, -1, "com.openminis.app.ui.settings.UpdateDialog (CheckUpdateSection.kt:367)");
            }
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(function4, ComposableLambdaKt.rememberComposableLambda(376120323, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C443@20900L274,449@21244L270,454@21542L2070,442@20854L2773:CheckUpdateSection.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(376120323, $changed2, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous> (CheckUpdateSection.kt:441)");
                    }
                    final PaddingValues compactText = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8));
                    final Function0<Unit> function5 = function0;
                    final Float f = downloadProgress;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(956090327, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed3) {
                            ComposerKt.sourceInformation($composer4, "C444@20922L234:CheckUpdateSection.kt#jsbuih");
                            if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(956090327, $changed3, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous>.<anonymous> (CheckUpdateSection.kt:444)");
                                }
                                MinisButtonKt.MinisTextButton(function5, null, f == null, null, null, null, null, compactText, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11882getLambda6$app_githubDebug(), $composer4, 817889280, 378);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54);
                    final Function0<Unit> function6 = function4;
                    final Float f2 = downloadProgress;
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(119295384, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.1.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed3) {
                            ComposerKt.sourceInformation($composer4, "C450@21266L230:CheckUpdateSection.kt#jsbuih");
                            if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(119295384, $changed3, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous>.<anonymous> (CheckUpdateSection.kt:450)");
                                }
                                MinisButtonKt.MinisTextButton(function6, null, f2 == null, null, null, null, null, compactText, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11883getLambda7$app_githubDebug(), $composer4, 817889280, 378);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54);
                    final boolean z = needsInstallPerm;
                    final Function0<Unit> function7 = function3;
                    final Function0<Unit> function8 = function1;
                    final Function0<Unit> function9 = function2;
                    final Float f3 = downloadProgress;
                    CheckUpdateSectionKt.UpdateDialogButtonRow(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, ComposableLambdaKt.rememberComposableLambda(-717499559, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.1.3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed3) {
                            ComposerKt.sourceInformation($composer4, "C:CheckUpdateSection.kt#jsbuih");
                            if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-717499559, $changed3, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous>.<anonymous> (CheckUpdateSection.kt:455)");
                            }
                            PaddingValues compact = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
                            if (z) {
                                $composer4.startReplaceGroup(656484581);
                                ComposerKt.sourceInformation($composer4, "457@21697L215");
                                MinisButtonKt.MinisButton(function7, null, false, null, null, null, null, compact, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11884getLambda8$app_githubDebug(), $composer4, 817889280, 382);
                                $composer4.endReplaceGroup();
                            } else {
                                $composer4.startReplaceGroup(657233727);
                                ComposerKt.sourceInformation($composer4, "471@22630L942,467@22423L1149");
                                Function0<Unit> function10 = function9;
                                boolean z2 = f3 == null;
                                final Float f4 = f3;
                                MinisButtonKt.MinisButton(function10, null, z2, null, null, null, null, compact, null, ComposableLambdaKt.rememberComposableLambda(-1246030065, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.1.3.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope MinisButton, Composer $composer5, int $changed4) {
                                        Function0<ComposeUiNode> function11;
                                        Intrinsics.checkNotNullParameter(MinisButton, "$this$MinisButton");
                                        ComposerKt.sourceInformation($composer5, "C:CheckUpdateSection.kt#jsbuih");
                                        if (($changed4 & 17) != 16 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1246030065, $changed4, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous>.<anonymous>.<anonymous> (CheckUpdateSection.kt:472)");
                                            }
                                            if (f4 != null && f4.floatValue() < 1.0f) {
                                                $composer5.startReplaceGroup(129668813);
                                                ComposerKt.sourceInformation($composer5, "473@22749L608");
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                                Float f5 = f4;
                                                ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv = Modifier.INSTANCE;
                                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer5, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                                int $changed$iv$iv = (432 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                                                CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer5.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer5.startReusableNode();
                                                if ($composer5.getInserting()) {
                                                    function11 = constructor;
                                                    $composer5.createNode(function11);
                                                } else {
                                                    function11 = constructor;
                                                    $composer5.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                int i2 = ((432 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer5, 1354488522, "C477@22998L199,481@23239L83,481@23234L89:CheckUpdateSection.kt#jsbuih");
                                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), 0L, Dp.m7946constructorimpl((float) 1.5d), 0L, 0, $composer5, 390, 26);
                                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_downloading, new Object[]{Integer.valueOf((int) (f5.floatValue() * 100))}, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                $composer5.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                ComposerKt.sourceInformationMarkerEnd($composer5);
                                                $composer5.endReplaceGroup();
                                            } else {
                                                $composer5.startReplaceGroup(130325300);
                                                ComposerKt.sourceInformation($composer5, "484@23432L53,484@23427L89");
                                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_download_button, $composer5, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 130558);
                                                $composer5.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 817889280, 378);
                                $composer4.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer3, 54), null, $composer3, 438, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, null, null, ComposableLambdaKt.rememberComposableLambda(522621311, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.UpdateDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function5;
                    ComposerKt.sourceInformation($composer3, "C371@17247L676:CheckUpdateSection.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(522621311, $changed2, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous> (CheckUpdateSection.kt:371)");
                        }
                        UpdateChecker.CheckResult.UpdateAvailable updateAvailable = update;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 652132368, "C372@17277L53,372@17272L59,375@17453L301,380@17798L10,381@17862L11,373@17348L561:CheckUpdateSection.kt#jsbuih");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_available_title, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_available_subtitle, new Object[]{UpdatePolicy.INSTANCE.displayVersion(BuildConfig.VERSION_NAME, 11), UpdatePolicy.INSTANCE.displayVersion(updateAvailable.getVersionName(), updateAvailable.getVersionCode())}, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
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
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-514495266, true, new AnonymousClass3(update, downloadProgress, downloadError, needsInstallPerm), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 24) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckUpdateSectionKt.UpdateDialog$lambda$53(update, downloadProgress, downloadError, needsInstallPerm, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.CheckUpdateSectionKt$UpdateDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $downloadError;
        final /* synthetic */ Float $downloadProgress;
        final /* synthetic */ boolean $needsInstallPerm;
        final /* synthetic */ UpdateChecker.CheckResult.UpdateAvailable $update;

        AnonymousClass3(UpdateChecker.CheckResult.UpdateAvailable updateAvailable, Float f, String str, boolean z) {
            this.$update = updateAvailable;
            this.$downloadProgress = f;
            this.$downloadError = str;
            this.$needsInstallPerm = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C386@17964L2308:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-514495266, $changed, -1, "com.openminis.app.ui.settings.UpdateDialog.<anonymous> (CheckUpdateSection.kt:386)");
                }
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                UpdateChecker.CheckResult.UpdateAvailable updateAvailable = this.$update;
                final Float f = this.$downloadProgress;
                String str = this.$downloadError;
                boolean z = this.$needsInstallPerm;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 652977831, "C404@18899L50,405@18993L10,406@19057L11,403@18873L231:CheckUpdateSection.kt#jsbuih");
                $composer.startReplaceGroup(-948768926);
                ComposerKt.sourceInformation($composer, "389@18163L54,389@18218L21,390@18287L10,392@18412L11,388@18133L330,396@18585L10,399@18739L21,394@18484L354");
                if (!StringsKt.isBlank(updateAvailable.getChangelog())) {
                    TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(StringResources_androidKt.stringResource(R.string.check_update_changelog_header, $composer, 0), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextKt.m3225Text4IGK_g(updateAvailable.getChangelog(), PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65532);
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_install_hint, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                $composer.startReplaceGroup(-948735791);
                ComposerKt.sourceInformation($composer, "410@19233L37,409@19173L180,414@19404L83,415@19535L10,413@19374L204");
                if (f != null) {
                    $composer.startReplaceGroup(-948732645);
                    ComposerKt.sourceInformation($composer, "CC(remember):CheckUpdateSection.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(f);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$UpdateDialog$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(CheckUpdateSectionKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(f));
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer, 48, ConfigOffloadHandler.EXIT_TIMEOUT);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_downloading, new Object[]{Integer.valueOf((int) (f.floatValue() * 100))}, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-948720201);
                ComposerKt.sourceInformation($composer, "420@19692L68,421@19808L11,422@19873L10,419@19662L254");
                if (str != null) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_download_failed, new Object[]{str}, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-948709399);
                ComposerKt.sourceInformation($composer, "427@20025L59,428@20132L11,429@20197L10,426@19995L245");
                if (z) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.check_update_install_perm_required, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                }
                $composer.endReplaceGroup();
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
        public static final float invoke$lambda$2$lambda$1$lambda$0(Float $downloadProgress) {
            return RangesKt.coerceIn($downloadProgress.floatValue(), 0.0f, 1.0f);
        }
    }

    public static final void UpdateBadgeDot(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1838868696);
        ComposerKt.sourceInformation($composer2, "C(UpdateBadgeDot)498@23807L7:CheckUpdateSection.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1838868696, $changed, -1, "com.openminis.app.ui.settings.UpdateBadgeDot (CheckUpdateSection.kt:497)");
            }
            BadgeKt.m2321BadgeeopBjH0(null, 0L, 0L, null, $composer2, 0, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckUpdateSectionKt.UpdateBadgeDot$lambda$54($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ChannelPickerDialog(final UpdatePolicy.Channel current, final Function1<? super UpdatePolicy.Channel, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1234740316);
        ComposerKt.sourceInformation($composer3, "C(ChannelPickerDialog)P(!1,2)542@25634L102,510@24116L1464,507@23977L1766:CheckUpdateSection.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1234740316, $dirty2, -1, "com.openminis.app.ui.settings.ChannelPickerDialog (CheckUpdateSection.kt:506)");
            }
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(function0, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11875getLambda10$app_githubDebug(), null, ComposableLambdaKt.rememberComposableLambda(326454994, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt.ChannelPickerDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C543@25648L78:CheckUpdateSection.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(326454994, $changed2, -1, "com.openminis.app.ui.settings.ChannelPickerDialog.<anonymous> (CheckUpdateSection.kt:543)");
                    }
                    MinisButtonKt.MinisTextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11876getLambda11$app_githubDebug(), $composer4, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableSingletons$CheckUpdateSectionKt.INSTANCE.m11877getLambda12$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1194195601, true, new AnonymousClass2(function1, current), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 6) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckUpdateSectionKt.ChannelPickerDialog$lambda$55(current, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.CheckUpdateSectionKt$ChannelPickerDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ UpdatePolicy.Channel $current;
        final /* synthetic */ Function1<UpdatePolicy.Channel, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super UpdatePolicy.Channel, Unit> function1, UpdatePolicy.Channel channel) {
            this.$onPick = function1;
            this.$current = channel;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            ComposerKt.sourceInformation($composer, "C511@24130L1440:CheckUpdateSection.kt#jsbuih");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1194195601, $changed, -1, "com.openminis.app.ui.settings.ChannelPickerDialog.<anonymous> (CheckUpdateSection.kt:511)");
            }
            final Function1<UpdatePolicy.Channel, Unit> function3 = this.$onPick;
            UpdatePolicy.Channel channel = this.$current;
            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            int $i$f$Layout = 0;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Composer $composer$iv = $composer;
            int i2 = 0;
            String str4 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1300740346, "C:CheckUpdateSection.kt#jsbuih");
            $composer$iv.startReplaceGroup(-927871959);
            ComposerKt.sourceInformation($composer$iv, "*516@24350L14,513@24218L1320");
            Iterator<UpdatePolicy.Channel> it = UpdatePolicy.Channel.getEntries().iterator();
            while (it.hasNext()) {
                final UpdatePolicy.Channel ch = it.next();
                Iterator<UpdatePolicy.Channel> it2 = it;
                int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                int i4 = i2;
                MeasurePolicy measurePolicy$iv2 = measurePolicy$iv;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer$iv.startReplaceGroup(-927867106);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv = $composer$iv.changed(function3) | $composer$iv.changed(ch);
                Object it$iv = $composer$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$ChannelPickerDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.AnonymousClass2.invoke$lambda$6$lambda$1$lambda$0(function3, ch);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer$iv.endReplaceGroup();
                int $i$f$getDp = $changed$iv$iv;
                Modifier modifier$iv$iv2 = modifier$iv$iv;
                Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                int $i$f$Layout2 = $i$f$Layout;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = ((((384 << 3) & 112) << 6) & 896) | 6;
                Composer $composer$iv2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function1 = constructor2;
                    $composer$iv.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer$iv);
                String str5 = str4;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1909731516, "C520@24588L14,520@24540L63,521@24628L888:CheckUpdateSection.kt#jsbuih");
                boolean z = ch == channel;
                $composer$iv.startReplaceGroup(1600964317);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):CheckUpdateSection.kt#9igjgp");
                boolean invalid$iv2 = $composer$iv.changed(function3) | $composer$iv.changed(ch);
                UpdatePolicy.Channel channel2 = channel;
                Object it$iv2 = $composer$iv.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$ChannelPickerDialog$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CheckUpdateSectionKt.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$3$lambda$2(function3, ch);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer$iv.endReplaceGroup();
                RadioButtonKt.RadioButton(z, (Function0) it$iv2, null, false, null, null, $composer$iv, 0, 60);
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, str);
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                Function1<UpdatePolicy.Channel, Unit> function4 = function3;
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                String str6 = str2;
                CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = ((((0 << 3) & 112) << 6) & 896) | 6;
                String str7 = str;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function2 = constructor3;
                    $composer$iv.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv);
                String str8 = str3;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, str5);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1424838076, "C523@24703L188,526@24947L10,522@24665L333,529@25065L234,533@25355L10,534@25431L11,528@25027L463:CheckUpdateSection.kt#jsbuih");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(ch == UpdatePolicy.Channel.BETA ? R.string.update_channel_beta : R.string.update_channel_stable, $composer$iv, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyLarge(), $composer$iv, 0, 0, 65534);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(ch == UpdatePolicy.Channel.BETA ? R.string.update_channel_beta_desc : R.string.update_channel_stable_desc, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                str4 = str5;
                $changed$iv$iv$iv = $changed$iv$iv$iv2;
                it = it2;
                i2 = i4;
                measurePolicy$iv = measurePolicy$iv2;
                $changed$iv$iv = $i$f$getDp;
                modifier$iv$iv = modifier$iv$iv2;
                $i$f$Layout = $i$f$Layout2;
                channel = channel2;
                $composer$iv = $composer$iv2;
                function3 = function4;
                str2 = str6;
                str = str7;
                str3 = str8;
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(Function1 $onPick, UpdatePolicy.Channel $ch) {
            $onPick.invoke($ch);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$3$lambda$2(Function1 $onPick, UpdatePolicy.Channel $ch) {
            $onPick.invoke($ch);
            return Unit.INSTANCE;
        }
    }

    public static final void UpdateDialogButtonRow(final Function2<? super Composer, ? super Integer, Unit> skip, final Function2<? super Composer, ? super Integer, Unit> later, final Function2<? super Composer, ? super Integer, Unit> primary, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(later, "later");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Composer $composer2 = $composer.startRestartGroup(1955442326);
        ComposerKt.sourceInformation($composer2, "C(UpdateDialogButtonRow)P(3!1,2)567@26585L1790,564@26477L1898:CheckUpdateSection.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(skip) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(later) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(primary) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1955442326, $dirty2, -1, "com.openminis.app.ui.settings.UpdateDialogButtonRow (CheckUpdateSection.kt:563)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
            $composer2.startReplaceGroup(-766964498);
            ComposerKt.sourceInformation($composer2, "CC(remember):CheckUpdateSection.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (MeasurePolicy) CheckUpdateSectionKt$UpdateDialogButtonRow$2$1.INSTANCE;
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MeasurePolicy measurePolicy$iv = (MeasurePolicy) it$iv;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv = ((384 << 6) & 896) | 6;
            Modifier modifier5 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv, localMap$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv))) {
                $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv, materialized$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 908606234, "C565@26505L6,565@26513L7,565@26522L9:CheckUpdateSection.kt#jsbuih");
            skip.invoke($composer2, Integer.valueOf($dirty2 & 14));
            later.invoke($composer2, Integer.valueOf(($dirty2 >> 3) & 14));
            primary.invoke($composer2, Integer.valueOf(($dirty2 >> 6) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckUpdateSectionKt.UpdateDialogButtonRow$lambda$58(skip, later, primary, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
