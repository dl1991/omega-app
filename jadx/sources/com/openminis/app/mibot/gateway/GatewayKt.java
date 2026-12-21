package com.openminis.app.mibot.gateway;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AccountTreeKt;
import androidx.compose.material.icons.outlined.BarChartKt;
import androidx.compose.material.icons.outlined.DnsKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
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
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: Gateway.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0002\u001aY\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007¢\u0006\u0002\u0010\u0017\u001a-\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0003¢\u0006\u0002\u0010\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0002X\u008a\u008e\u0002"}, d2 = {"gatewayStatus", "Lkotlin/Pair;", "", "Lcom/openminis/app/mibot/design/ChipKind;", "ctx", "Landroid/content/Context;", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "s", "Lcom/openminis/app/mibot/gateway/GatewayHealth$State;", MainScreenWatch.KEY_NOW, "", "poolKey", "i", "GatewayScreen", "", "onBack", "Lkotlin/Function0;", "onProvider", "Lkotlin/Function1;", "onModelGroups", "onUsage", "onAddProvider", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SmallAction", "text", "enabled", "", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "v", "checking", "mirrorFor"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GatewayKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GatewayScreen$lambda$16(Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        GatewayScreen(function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallAction$lambda$17(String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        SmallAction(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Pair<String, ChipKind> gatewayStatus(Context ctx, ProviderInstance inst, GatewayHealth.State s, long now) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(s, "s");
        if (!inst.isEnabled()) {
            return TuplesKt.to(LangKt.tc(ctx, "已停用", "Off"), ChipKind.NEUTRAL);
        }
        if (s.getRepair() == GatewayHealth.Repair.RUNNING) {
            return TuplesKt.to(LangKt.tc(ctx, "修复中…", "Repairing…"), ChipKind.WARN);
        }
        if (s.getDead() || s.getKind() == GatewayNet.Kind.AUTH) {
            return TuplesKt.to(LangKt.tc(ctx, "Key 无效", "Invalid key"), ChipKind.ERR);
        }
        if (s.getKind() == GatewayNet.Kind.QUOTA) {
            return TuplesKt.to(LangKt.tc(ctx, "余额不足", "No credit"), ChipKind.ERR);
        }
        if (s.getKind() == GatewayNet.Kind.RATE && s.getCooldownUntil() > now) {
            return TuplesKt.to(LangKt.tc(ctx, "限流 ", "Rate-limited ") + ((s.getCooldownUntil() - now) / ((long) 1000)) + "s", ChipKind.WARN);
        }
        if (s.getKind() == GatewayNet.Kind.RATE) {
            return TuplesKt.to(LangKt.tc(ctx, "限流", "Rate-limited"), ChipKind.WARN);
        }
        if (s.getKind() == GatewayNet.Kind.NETWORK) {
            return TuplesKt.to(LangKt.tc(ctx, "网络异常", "Network error"), ChipKind.WARN);
        }
        if (s.getKind() == GatewayNet.Kind.SERVER) {
            return TuplesKt.to(LangKt.tc(ctx, "服务异常", "Server error"), ChipKind.WARN);
        }
        if (s.getKind() == GatewayNet.Kind.UNSUPPORTED) {
            return TuplesKt.to(LangKt.tc(ctx, "无法检测", "Can't check"), ChipKind.NEUTRAL);
        }
        if (s.getKind() == GatewayNet.Kind.OK && s.getCooldownUntil() > now) {
            return TuplesKt.to(LangKt.tc(ctx, "冷却中 ", "Cooling ") + ((s.getCooldownUntil() - now) / ((long) 1000)) + "s", ChipKind.WARN);
        }
        if (s.getKind() == GatewayNet.Kind.OK) {
            return TuplesKt.to(LangKt.tc(ctx, "可用", "OK"), ChipKind.OK);
        }
        return (s.getKind() == GatewayNet.Kind.NOT_FOUND || s.getKind() == GatewayNet.Kind.OTHER || s.getKind() == GatewayNet.Kind.REGION) ? TuplesKt.to(LangKt.tc(ctx, "异常", "Error"), ChipKind.WARN) : TuplesKt.to(LangKt.tc(ctx, "未检测", "Unchecked"), ChipKind.NEUTRAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public static final String poolKey(ProviderInstance i) {
        String str;
        Object objM13175constructorimpl;
        String it = i.getEffectiveBaseURL();
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new URI(it).getHost());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            str = (String) objM13175constructorimpl;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String host = str;
        return host.length() > 0 ? host : i.getProviderType().getDisplayName();
    }

    public static final void GatewayScreen(final Function0<Unit> onBack, final Function1<? super String, Unit> onProvider, final Function0<Unit> onModelGroups, final Function0<Unit> onUsage, final Function0<Unit> onAddProvider, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onProvider, "onProvider");
        Intrinsics.checkNotNullParameter(onModelGroups, "onModelGroups");
        Intrinsics.checkNotNullParameter(onUsage, "onUsage");
        Intrinsics.checkNotNullParameter(onAddProvider, "onAddProvider");
        Composer $composer3 = $composer.startRestartGroup(1014722074);
        ComposerKt.sourceInformation($composer3, "C(GatewayScreen)P(1,3,2,4)378@19379L7,379@19402L68,380@19501L16,381@19522L39,382@19626L16,383@19659L24,384@19704L34,385@19754L59,386@19835L52,387@19913L67,387@19892L88,389@20008L24,389@20051L8156,389@19986L8221:Gateway.kt#d6c5px");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onProvider) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onModelGroups) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onUsage) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(onAddProvider) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1014722074, $dirty2, -1, "com.openminis.app.mibot.gateway.GatewayScreen (Gateway.kt:377)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(-252095663);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = ctx.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv = ((MinisApp) applicationContext).getProviderRepository();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            ProviderRepository repo = (ProviderRepository) it$iv;
            $composer3.endReplaceGroup();
            State config$delegate = SnapshotStateKt.collectAsState(repo.getConfig(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-252091852);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                GatewayHealth.INSTANCE.init(ctx);
                $composer3.updateRememberedValue(0);
                it$iv2 = 0;
            }
            ((Number) it$iv2).intValue();
            $composer3.endReplaceGroup();
            SnapshotStateKt.collectAsState(GatewayHealth.INSTANCE.getVersion(), null, $composer3, 0, 1);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-252086033);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState checking$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-252084408);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-252081823);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState mirrorFor$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-252079312);
            ComposerKt.sourceInformation($composer3, "CC(remember):Gateway.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new GatewayKt$GatewayScreen$2$1(now$delegate, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer3, 6);
            $composer2 = $composer3;
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("AI 网关", "AI gateway", $composer3, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1362496039, true, new AnonymousClass3(scope, config$delegate, ctx, repo, onAddProvider, checking$delegate, onProvider, now$delegate, mirrorFor$delegate, onModelGroups, onUsage), $composer3, 54), $composer2, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.gateway.GatewayKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GatewayKt.GatewayScreen$lambda$16(onBack, onProvider, onModelGroups, onUsage, onAddProvider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig GatewayScreen$lambda$3(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final long GatewayScreen$lambda$5(State<Long> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GatewayScreen$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GatewayScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long GatewayScreen$lambda$10(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderInstance GatewayScreen$lambda$13(MutableState<ProviderInstance> mutableState) {
        MutableState<ProviderInstance> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GatewayScreen$lambda$14(MutableState<ProviderInstance> mutableState, ProviderInstance providerInstance) {
        mutableState.setValue(providerInstance);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.gateway.GatewayKt$GatewayScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $checking$delegate;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MutableState<ProviderInstance> $mirrorFor$delegate;
        final /* synthetic */ MutableLongState $now$delegate;
        final /* synthetic */ Function0<Unit> $onAddProvider;
        final /* synthetic */ Function0<Unit> $onModelGroups;
        final /* synthetic */ Function1<String, Unit> $onProvider;
        final /* synthetic */ Function0<Unit> $onUsage;
        final /* synthetic */ ProviderRepository $repo;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(CoroutineScope coroutineScope, State<ProviderConfig> state, Context context, ProviderRepository providerRepository, Function0<Unit> function0, MutableState<Boolean> mutableState, Function1<? super String, Unit> function1, MutableLongState mutableLongState, MutableState<ProviderInstance> mutableState2, Function0<Unit> function2, Function0<Unit> function3) {
            this.$scope = coroutineScope;
            this.$config$delegate = state;
            this.$ctx = context;
            this.$repo = providerRepository;
            this.$onAddProvider = function0;
            this.$checking$delegate = mutableState;
            this.$onProvider = function1;
            this.$now$delegate = mutableLongState;
            this.$mirrorFor$delegate = mutableState2;
            this.$onModelGroups = function2;
            this.$onUsage = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            int $changed$iv;
            String str;
            String str2;
            Object answer$iv$iv$iv;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C390@20075L424,390@20061L439,394@20509L1080,503@27404L29,503@27385L49,504@27453L748,504@27443L758:Gateway.kt#d6c5px");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1362496039, $changed, -1, "com.openminis.app.mibot.gateway.GatewayScreen.<anonymous> (Gateway.kt:390)");
            }
            MibotUiKt.MibotFootnote(LangKt.t("每个服务商实例就是池中的一个账号。状态取自最近一次真实检测：网络不通会自动修复（重试、DoH 解析、备用地址），401/403 标记 Key 无效，429 限流，402 余额不足；模型组按“回退/负载均衡”在可用账号之间自动切换。", "Each provider instance is one account in a pool. Status comes from the latest real check: network failures auto-repair (retry, DNS-over-HTTPS, fallback URL); 401/403 = invalid key, 429 = rate-limited, 402 = no credit; model groups fail over across healthy accounts.", $composer, 54), $composer, 0);
            Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            final CoroutineScope coroutineScope = this.$scope;
            final State<ProviderConfig> state = this.$config$delegate;
            final Context context = this.$ctx;
            final ProviderRepository providerRepository = this.$repo;
            Function0<Unit> function1 = this.$onAddProvider;
            final MutableState<Boolean> mutableState = this.$checking$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1035574201, "C395@20768L689,395@20620L838,408@21483L24,408@21471L108:Gateway.kt#d6c5px");
            if (GatewayKt.GatewayScreen$lambda$7(mutableState)) {
                $composer.startReplaceGroup(-1352067807);
                ComposerKt.sourceInformation($composer, "395@20646L22");
                str = "体检中…";
                str2 = "Checking…";
                $changed$iv = 54;
            } else {
                $changed$iv = 54;
                $composer.startReplaceGroup(-1352066904);
                ComposerKt.sourceInformation($composer, "395@20674L29");
                str = "全部体检";
                str2 = "Health-check all";
            }
            String strT = LangKt.t(str, str2, $composer, $changed$iv);
            $composer.endReplaceGroup();
            boolean z = !GatewayKt.GatewayScreen$lambda$7(mutableState);
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(-1352063236);
            ComposerKt.sourceInformation($composer, "CC(remember):Gateway.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(state) | $composer.changedInstance(context) | $composer.changedInstance(providerRepository);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.gateway.GatewayKt$GatewayScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GatewayKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(coroutineScope, mutableState, state, context, providerRepository);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT, (Function0) it$iv, modifierWeight$default, z, false, false, $composer, 0, 48);
            MibotUiKt.MibotButton(LangKt.t("添加账号", "Add account", $composer, 54), function1, RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), false, true, false, $composer, CpioConstants.C_ISBLK, 40);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Iterable $this$groupBy$iv = GatewayKt.GatewayScreen$lambda$3(this.$config$delegate).getInstances();
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                ProviderInstance it = (ProviderInstance) element$iv$iv;
                String strPoolKey = GatewayKt.poolKey(it);
                Object value$iv$iv$iv = destination$iv$iv.get(strPoolKey);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(strPoolKey, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
            }
            $composer.startReplaceGroup(2010276947);
            ComposerKt.sourceInformation($composer, "413@21709L75,413@21695L90");
            if (destination$iv$iv.isEmpty()) {
                MibotUiKt.MibotFootnote(LangKt.t("还没有服务商。先添加一个（免费可用的也行）。", "No providers yet — add one (free ones work).", $composer, 54), $composer, 0);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(2010285363);
            ComposerKt.sourceInformation($composer, "*416@21848L42,417@21913L3638,417@21903L3648");
            Context context2 = this.$ctx;
            Function1<String, Unit> function2 = this.$onProvider;
            MutableLongState mutableLongState = this.$now$delegate;
            State<ProviderConfig> state2 = this.$config$delegate;
            CoroutineScope coroutineScope2 = this.$scope;
            ProviderRepository providerRepository2 = this.$repo;
            MutableState<ProviderInstance> mutableState2 = this.$mirrorFor$delegate;
            for (Map.Entry element$iv : destination$iv$iv.entrySet()) {
                String pool = (String) element$iv.getKey();
                List list = (List) element$iv.getValue();
                MibotUiKt.MibotSectionHeader(pool + ScheduledTaskDetailModel.CARD_SEPARATOR + list.size(), null, null, $composer, 0, 6);
                MutableState<ProviderInstance> mutableState3 = mutableState2;
                ProviderRepository providerRepository3 = providerRepository2;
                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(708307633, true, new GatewayKt$GatewayScreen$3$2$1(list, context2, function2, mutableLongState, state2, coroutineScope2, providerRepository3, mutableState3), $composer, 54), $composer, 3072, 7);
                mutableState2 = mutableState3;
                providerRepository2 = providerRepository3;
                coroutineScope2 = coroutineScope2;
                state2 = state2;
            }
            $composer.endReplaceGroup();
            ProviderInstance inst = GatewayKt.GatewayScreen$lambda$13(this.$mirrorFor$delegate);
            $composer.startReplaceGroup(2010404109);
            ComposerKt.sourceInformation($composer, "*475@25620L82,477@25790L20,490@26813L251,495@27098L252,479@25957L822,476@25742L1623");
            if (inst != null) {
                Context context3 = this.$ctx;
                final MutableState<ProviderInstance> mutableState4 = this.$mirrorFor$delegate;
                Object id = inst.getId();
                $composer.startReplaceGroup(-1351908579);
                ComposerKt.sourceInformation($composer, "CC(remember):Gateway.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(id);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    String strMirror = GatewayHealth.INSTANCE.mirror(context3, inst.getId());
                    if (strMirror == null) {
                        strMirror = "";
                    }
                    Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strMirror, null, 2, null);
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                MutableState text$delegate = (MutableState) it$iv2;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1351903201);
                ComposerKt.sourceInformation($composer, "CC(remember):Gateway.kt#9igjgp");
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.mibot.gateway.GatewayKt$GatewayScreen$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GatewayKt.AnonymousClass3.invoke$lambda$10$lambda$9$lambda$8(mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(28247480, true, new GatewayKt$GatewayScreen$3$3$2(context3, inst, text$delegate, mutableState4), $composer, 54), null, ComposableLambdaKt.rememberComposableLambda(594781114, true, new GatewayKt$GatewayScreen$3$3$3(context3, inst, mutableState4), $composer, 54), null, ComposableSingletons$GatewayKt.INSTANCE.m9874getLambda3$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-702902083, true, new GatewayKt$GatewayScreen$3$3$4(text$delegate), $composer, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer, 1772598, 0, 16276);
                Unit unit = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotSectionHeader(LangKt.t("路由与用量", "Routing & usage", $composer, 54), null, null, $composer, 0, 6);
            final Function0<Unit> function3 = this.$onModelGroups;
            final Function0<Unit> function4 = this.$onUsage;
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1745976554, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.gateway.GatewayKt.GatewayScreen.3.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer2, "C505@27476L24,505@27502L115,505@27467L259,507@27748L28,507@27778L56,507@27739L195,509@27956L55,509@28030L24,509@27947L244:Gateway.kt#d6c5px");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1745976554, $changed2, -1, "com.openminis.app.mibot.gateway.GatewayScreen.<anonymous>.<anonymous> (Gateway.kt:505)");
                        }
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("模型组", "Model groups", $composer2, 54), LangKt.t("别名：一个逻辑模型 → 多个账号/服务商；回退或负载均衡", "Aliases: one logical model → many accounts/providers; fallback or load-balance", $composer2, 54), AccountTreeKt.getAccountTree(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9812getSlate0d7_KjU(), function3, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("Token 用量", "Token usage", $composer2, 54), LangKt.t("按服务商统计请求与 Token", "Requests and tokens per provider", $composer2, 54), BarChartKt.getBarChart(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9803getGreen0d7_KjU(), function4, true, null, false, $composer2, 199680, 192);
                        MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("本地 OpenAI 兼容端点", "Local OpenAI-compatible endpoint", $composer2, 54), "127.0.0.1 · " + LangKt.t("即将支持", "coming soon", $composer2, 54), DnsKt.getDns(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.m9813getSteel0d7_KjU(), null, false, ComposableSingletons$GatewayKt.INSTANCE.m9875getLambda4$app_githubDebug(), false, $composer2, 14158848, 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, MutableState $checking$delegate, State $config$delegate, Context $ctx, ProviderRepository $repo) {
            GatewayKt.GatewayScreen$lambda$8($checking$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GatewayKt$GatewayScreen$3$1$1$1$1($config$delegate, $ctx, $repo, $checking$delegate, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$10$lambda$6(MutableState<String> mutableState) {
            MutableState<String> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(MutableState $mirrorFor$delegate) {
            GatewayKt.GatewayScreen$lambda$14($mirrorFor$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallAction(final String text, boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean enabled2;
        Composer $composer2 = $composer.startRestartGroup(-844362069);
        ComposerKt.sourceInformation($composer2, "C(SmallAction)P(2)517@28338L8,518@28378L506:Gateway.kt#d6c5px");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            z = enabled;
        } else if (($changed & 48) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 32 : 16;
        } else {
            z = enabled;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        } else {
            boolean enabled3 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-844362069, $dirty, -1, "com.openminis.app.mibot.gateway.SmallAction (Gateway.kt:516)");
            }
            long accent = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
            long jM9827getCaptionXSAIIZE = MibotType.INSTANCE.m9827getCaptionXSAIIZE();
            $composer2.startReplaceGroup(135818456);
            ComposerKt.sourceInformation($composer2, "521@28549L11");
            long onSurfaceVariant = enabled3 ? accent : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            $composer2.endReplaceGroup();
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : enabled3 ? 0.12f : 0.05f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f), null, 2, null), (15 & 1) != 0 ? true : enabled3, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(5)), onSurfaceVariant, jM9827getCaptionXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty & 14) | 3072, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.gateway.GatewayKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GatewayKt.SmallAction$lambda$17(text, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
