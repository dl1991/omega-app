package com.openminis.app.mikova.accounts;

import android.content.Context;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.KeyKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotRadius;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConnectedAccountsScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\b\u001a\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\u001f\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u001c\u001a[\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u000326\u0010\u001e\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010\u001fH\u0003¢\u0006\u0002\u0010#¨\u0006$²\u0006\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"ConnectedAccountsScreen", "", "onBack", "Lkotlin/Function0;", "onOpenOAuth", "Lkotlin/Function1;", "", "onOpenBrowser", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ago", "ts", "", "kindLabel", "kind", "authLabel", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lcom/openminis/app/mikova/accounts/AuthType;", "PermissionBullet", "text", "accent", "Landroidx/compose/ui/graphics/Color;", "PermissionBullet-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "ConsentSheet", "tpl", "Lcom/openminis/app/mikova/accounts/AppTemplate;", "onDismiss", "onConfirm", "(Lcom/openminis/app/mikova/accounts/AppTemplate;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ApiKeySheet", "onSave", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "key", "(Lcom/openminis/app/mikova/accounts/AppTemplate;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "accounts", "", "Lcom/openminis/app/mikova/accounts/ConnectedAccount;", "showCatalog", "", "consentFor", "apikeyFor"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConnectedAccountsScreenKt {

    /* JADX INFO: compiled from: ConnectedAccountsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthType.values().length];
            try {
                iArr[AuthType.OAUTH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AuthType.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AuthType.APIKEY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeySheet$lambda$33(AppTemplate appTemplate, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        ApiKeySheet(appTemplate, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectedAccountsScreen$lambda$21(Function0 function0, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        ConnectedAccountsScreen(function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConsentSheet$lambda$25(AppTemplate appTemplate, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ConsentSheet(appTemplate, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermissionBullet_RPmYEkk$lambda$23(String str, long j, int i, Composer composer, int i2) {
        m10079PermissionBulletRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ConnectedAccountsScreen(final Function0<Unit> onBack, final Function1<? super String, Unit> onOpenOAuth, final Function1<? super String, Unit> onOpenBrowser, Composer $composer, final int $changed) {
        String str;
        final MutableState consentFor$delegate;
        final MutableState consentFor$delegate2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenOAuth, "onOpenOAuth");
        Intrinsics.checkNotNullParameter(onOpenBrowser, "onOpenBrowser");
        Composer $composer2 = $composer.startRestartGroup(812034743);
        ComposerKt.sourceInformation($composer2, "C(ConnectedAccountsScreen)P(!1,2)77@3123L7,78@3147L37,79@3220L16,81@3261L34,82@3318L47,83@3387L47,93@3693L26,93@3738L5137,93@3671L5204,*211@9505L20,212@9548L694,209@9445L808:ConnectedAccountsScreen.kt#t8bqz7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onOpenOAuth) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onOpenBrowser) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(812034743, $dirty2, -1, "com.openminis.app.mikova.accounts.ConnectedAccountsScreen (ConnectedAccountsScreen.kt:76)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(-1742523099);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = AccountStore.INSTANCE.shared(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            AccountStore store = (AccountStore) it$iv;
            $composer2.endReplaceGroup();
            State accounts$delegate = SnapshotStateKt.collectAsState(store.getAccounts(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-1742519454);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState showCatalog$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1742517617);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv3 = objMutableStateOf$default;
            }
            MutableState consentFor$delegate3 = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1742515409);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState apikeyFor$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("账号连接中心", "Account hub", $composer2, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(709690230, true, new AnonymousClass1(accounts$delegate, store, ctx, showCatalog$delegate, consentFor$delegate3, apikeyFor$delegate), $composer2, 54), $composer2, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            final AppTemplate tpl = ConnectedAccountsScreen$lambda$6(consentFor$delegate3);
            $composer2.startReplaceGroup(-1742336503);
            ComposerKt.sourceInformation($composer2, "*196@9050L21,197@9097L215,194@8989L334");
            if (tpl == null) {
                consentFor$delegate = consentFor$delegate3;
                str = "CC(remember):ConnectedAccountsScreen.kt#9igjgp";
            } else {
                $composer2.startReplaceGroup(1808460020);
                str = "CC(remember):ConnectedAccountsScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    consentFor$delegate = consentFor$delegate3;
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$15$lambda$12$lambda$11(consentFor$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv5 = value$iv4;
                } else {
                    consentFor$delegate = consentFor$delegate3;
                }
                Function0 function0 = (Function0) it$iv5;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1808461718);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv = $composer2.changedInstance(tpl) | (($dirty2 & 896) == 256) | (($dirty2 & 112) == 32);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$15$lambda$14$lambda$13(tpl, onOpenBrowser, onOpenOAuth, consentFor$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv6 = value$iv5;
                }
                $composer2.endReplaceGroup();
                ConsentSheet(tpl, function0, (Function0) it$iv6, $composer2, 48);
                Unit unit = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            final AppTemplate tpl2 = ConnectedAccountsScreen$lambda$9(apikeyFor$delegate);
            if (tpl2 != null) {
                $composer2.startReplaceGroup(1808474579);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    consentFor$delegate2 = apikeyFor$delegate;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$20$lambda$17$lambda$16(consentFor$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv7 = value$iv6;
                } else {
                    consentFor$delegate2 = apikeyFor$delegate;
                }
                Function0 function1 = (Function0) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1808476629);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv2 = $composer2.changedInstance(ctx) | $composer2.changedInstance(tpl2);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function2() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$20$lambda$19$lambda$18(ctx, tpl2, consentFor$delegate2, (String) obj, (String) obj2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv8 = value$iv7;
                }
                $composer2.endReplaceGroup();
                ApiKeySheet(tpl2, function1, (Function2) it$iv8, $composer2, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$21(onBack, onOpenOAuth, onOpenBrowser, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ConnectedAccount> ConnectedAccountsScreen$lambda$1(State<? extends List<ConnectedAccount>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConnectedAccountsScreen$lambda$3(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectedAccountsScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final AppTemplate ConnectedAccountsScreen$lambda$6(MutableState<AppTemplate> mutableState) {
        MutableState<AppTemplate> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final AppTemplate ConnectedAccountsScreen$lambda$9(MutableState<AppTemplate> mutableState) {
        MutableState<AppTemplate> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectedAccountsScreen$startConnect(MutableState<AppTemplate> mutableState, MutableState<AppTemplate> mutableState2, AppTemplate tpl) {
        switch (WhenMappings.$EnumSwitchMapping$0[tpl.getAuthType().ordinal()]) {
            case 1:
                mutableState.setValue(tpl);
                return;
            case 2:
                mutableState.setValue(tpl);
                return;
            case 3:
                mutableState2.setValue(tpl);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$ConnectedAccountsScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectedAccountsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<List<ConnectedAccount>> $accounts$delegate;
        final /* synthetic */ MutableState<AppTemplate> $apikeyFor$delegate;
        final /* synthetic */ MutableState<AppTemplate> $consentFor$delegate;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MutableState<Boolean> $showCatalog$delegate;
        final /* synthetic */ AccountStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(State<? extends List<ConnectedAccount>> state, AccountStore accountStore, Context context, MutableState<Boolean> mutableState, MutableState<AppTemplate> mutableState2, MutableState<AppTemplate> mutableState3) {
            this.$accounts$delegate = state;
            this.$store = accountStore;
            this.$ctx = context;
            this.$showCatalog$delegate = mutableState;
            this.$consentFor$delegate = mutableState2;
            this.$apikeyFor$delegate = mutableState3;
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
            Iterable $this$filter$iv;
            State<List<ConnectedAccount>> state;
            boolean z;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C96@3937L28,96@3918L48,152@7092L25,153@7126L318,185@8616L242,184@8589L280:ConnectedAccountsScreen.kt#t8bqz7");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(709690230, $changed, -1, "com.openminis.app.mikova.accounts.ConnectedAccountsScreen.<anonymous> (ConnectedAccountsScreen.kt:95)");
            }
            Iterable $this$filter$iv2 = AppCatalog.INSTANCE.getAll();
            State<List<ConnectedAccount>> state2 = this.$accounts$delegate;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                AppTemplate tpl = (AppTemplate) element$iv$iv;
                Iterable $this$any$iv = ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$1(state2);
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    $this$filter$iv = $this$filter$iv2;
                    state = state2;
                    z = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            $this$filter$iv = $this$filter$iv2;
                            state = state2;
                            z = false;
                            break;
                        }
                        Object element$iv = it.next();
                        ConnectedAccount it2 = (ConnectedAccount) element$iv;
                        $this$filter$iv = $this$filter$iv2;
                        state = state2;
                        if (Intrinsics.areEqual(it2.getServiceId(), tpl.getId())) {
                            z = true;
                            break;
                        } else {
                            $this$filter$iv2 = $this$filter$iv;
                            state2 = state;
                        }
                    }
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv2 = $this$filter$iv;
                state2 = state;
            }
            List connected = (List) destination$iv$iv;
            MibotUiKt.MibotSectionHeader(LangKt.t("已连接应用", "Connected apps", $composer, 54), null, null, $composer, 0, 6);
            if (connected.isEmpty()) {
                $composer.startReplaceGroup(222686466);
                ComposerKt.sourceInformation($composer, "98@4014L329");
                MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(14)), ComposableSingletons$ConnectedAccountsScreenKt.INSTANCE.m10076getLambda1$app_githubDebug(), $composer, 3456, 3);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(223113832);
                ComposerKt.sourceInformation($composer, "*108@4538L2448,108@4486L2500");
                List $this$forEach$iv = connected;
                State<List<ConnectedAccount>> state3 = this.$accounts$delegate;
                final AccountStore accountStore = this.$store;
                final Context context = this.$ctx;
                for (Object element$iv2 : $this$forEach$iv) {
                    final AppTemplate tpl2 = (AppTemplate) element$iv2;
                    Iterable $this$filter$iv3 = ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$1(state3);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv3) {
                        ConnectedAccount it3 = (ConnectedAccount) element$iv$iv2;
                        if (Intrinsics.areEqual(it3.getServiceId(), tpl2.getId())) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    final List list = (List) destination$iv$iv2;
                    MibotUiKt.MibotCard(null, null, PaddingKt.m830PaddingValuesYgX7TsA$default(0.0f, Dp.m7946constructorimpl(6), 1, null), ComposableLambdaKt.rememberComposableLambda(628446139, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$ConnectedAccountsScreen$1$1$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                            Function0<ComposeUiNode> function1;
                            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C109@4560L680,*123@5542L23,129@5922L952,121@5419L1527:ConnectedAccountsScreen.kt#t8bqz7");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(628446139, $changed2, -1, "com.openminis.app.mikova.accounts.ConnectedAccountsScreen.<anonymous>.<anonymous>.<anonymous> (ConnectedAccountsScreen.kt:109)");
                                }
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                                float other$iv = Dp.m7946constructorimpl(2);
                                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default, Dp.m7946constructorimpl(arg0$iv + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                AppTemplate appTemplate = tpl2;
                                List<ConnectedAccount> list2 = list;
                                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $i$f$Row = $changed$iv$iv << 6;
                                int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function1 = constructor;
                                    $composer2.createNode(function1);
                                } else {
                                    function1 = constructor;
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
                                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i2 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 686466374, "C113@4801L58,114@4884L36,115@5044L11,115@4945L121,116@5091L36,117@5166L21,117@5152L66:ConnectedAccountsScreen.kt#t8bqz7");
                                MibotUiKt.m9840IconChip7njIho0(appTemplate.getIcon(), appTemplate.m10075getColor0d7_KjU(), Dp.m7946constructorimpl(36), true, 0.0f, $composer2, 3456, 16);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer2, 6);
                                TextKt.m3225Text4IGK_g(appTemplate.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9835getTitleSmallXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer2, 6);
                                String strT = LangKt.t("已连接", "Connected", $composer2, 54);
                                int size = list2.size();
                                StringBuilder sbAppend = new StringBuilder().append(strT);
                                String str3 = ScheduledTaskDetailModel.CARD_SEPARATOR;
                                MibotUiKt.StatusChip(sbAppend.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(size).toString(), ChipKind.OK, $composer2, 48);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                Iterable $this$forEachIndexed$iv = list;
                                AppTemplate appTemplate2 = tpl2;
                                List<ConnectedAccount> list3 = list;
                                AccountStore accountStore2 = accountStore;
                                Context context2 = context;
                                int index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    ConnectedAccount acc = (ConnectedAccount) item$iv;
                                    int i3 = index$iv;
                                    boolean expired = acc.getExpiresAt() > 0 && acc.getExpiresAt() < System.currentTimeMillis();
                                    String displayName = acc.getDisplayName();
                                    if (StringsKt.isBlank(displayName)) {
                                        displayName = appTemplate2.getName();
                                    }
                                    String str4 = displayName;
                                    String strT2 = LangKt.t("连接于 ", "Connected ", $composer2, 54);
                                    String strAgo = ConnectedAccountsScreenKt.ago(acc.getConnectedAt());
                                    $composer2.startReplaceGroup(-1193374387);
                                    ComposerKt.sourceInformation($composer2, "124@5645L19");
                                    String str5 = expired ? str3 + LangKt.t("已过期", "expired", $composer2, 54) : "";
                                    $composer2.endReplaceGroup();
                                    MibotUiKt.m9841MibotRow8r3B23s(str4, strT2 + strAgo + str5, KeyKt.getKey(Icons.Outlined.INSTANCE), appTemplate2.m10075getColor0d7_KjU(), null, i3 < CollectionsKt.getLastIndex(list3), ComposableLambdaKt.rememberComposableLambda(738300070, true, new ConnectedAccountsScreenKt$ConnectedAccountsScreen$1$1$1$2$2(acc, accountStore2, context2), $composer2, 54), false, $composer2, 14180352, 0);
                                    list3 = list3;
                                    appTemplate2 = appTemplate2;
                                    index$iv = index$iv2;
                                    context2 = context2;
                                    str3 = str3;
                                    accountStore2 = accountStore2;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 3456, 3);
                    context = context;
                    state3 = state3;
                    accountStore = accountStore;
                }
                $composer.endReplaceGroup();
            }
            MibotUiKt.m9843MibotSpacerkHDZbjc(MibotSpace.INSTANCE.m9790getSD9Ej5fM(), $composer, 6, 0);
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotTokens.INSTANCE.m9810getScreenPaddingD9Ej5fM(), 0.0f, 2, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
            final MutableState<Boolean> mutableState = this.$showCatalog$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1373261848, "C157@7389L30,157@7293L141:ConnectedAccountsScreen.kt#t8bqz7");
            if (ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$3(mutableState)) {
                $composer.startReplaceGroup(1983962227);
                ComposerKt.sourceInformation($composer, "157@7322L21");
                str = "收起目录";
                str2 = "Collapse";
                $changed$iv = 54;
            } else {
                $changed$iv = 54;
                $composer.startReplaceGroup(1983963098);
                ComposerKt.sourceInformation($composer, "157@7349L28");
                str = "+ 添加账号";
                str2 = "+ Add account";
            }
            String strT = LangKt.t(str, str2, $composer, $changed$iv);
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1983964380);
            ComposerKt.sourceInformation($composer, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$ConnectedAccountsScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConnectedAccountsScreenKt.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotButton(strT, (Function0) value$iv, null, false, true, false, $composer, 24624, 44);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1808412315);
            ComposerKt.sourceInformation($composer, "*163@7620L26,164@7715L840,164@7663L892");
            if (ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$3(this.$showCatalog$delegate)) {
                Iterable $this$forEach$iv2 = AppCatalog.INSTANCE.grouped();
                State<List<ConnectedAccount>> state4 = this.$accounts$delegate;
                MutableState<AppTemplate> mutableState2 = this.$consentFor$delegate;
                MutableState<AppTemplate> mutableState3 = this.$apikeyFor$delegate;
                for (Object element$iv3 : $this$forEach$iv2) {
                    Pair pair = (Pair) element$iv3;
                    AppCategory cat = (AppCategory) pair.component1();
                    List tpls = (List) pair.component2();
                    MibotUiKt.MibotSectionHeader(cat.getZh(), null, null, $composer, 0, 6);
                    MibotUiKt.MibotCard(null, null, PaddingKt.m830PaddingValuesYgX7TsA$default(0.0f, Dp.m7946constructorimpl(6), 1, null), ComposableLambdaKt.rememberComposableLambda(889601668, true, new ConnectedAccountsScreenKt$ConnectedAccountsScreen$1$3$1(tpls, state4, mutableState2, mutableState3), $composer, 54), $composer, 3456, 3);
                }
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFootnote(LangKt.t("账号与密钥只保存在本机（Android Keystore 加密），不会上传；连接后每个应用的可用范围见上方权限说明。", "Accounts and keys stay on this device (encrypted with the Android Keystore) and never leave it. See each app's scope note above.", $composer, 54), $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $showCatalog$delegate) {
            ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$4($showCatalog$delegate, !ConnectedAccountsScreenKt.ConnectedAccountsScreen$lambda$3($showCatalog$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectedAccountsScreen$lambda$15$lambda$12$lambda$11(MutableState $consentFor$delegate) {
        $consentFor$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectedAccountsScreen$lambda$15$lambda$14$lambda$13(AppTemplate $tpl, Function1 $onOpenBrowser, Function1 $onOpenOAuth, MutableState $consentFor$delegate) {
        $consentFor$delegate.setValue(null);
        if (WhenMappings.$EnumSwitchMapping$0[$tpl.getAuthType().ordinal()] == 2) {
            $onOpenBrowser.invoke($tpl.getId());
        } else {
            $onOpenOAuth.invoke($tpl.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectedAccountsScreen$lambda$20$lambda$17$lambda$16(MutableState $apikeyFor$delegate) {
        $apikeyFor$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectedAccountsScreen$lambda$20$lambda$19$lambda$18(Context $ctx, AppTemplate $tpl, MutableState $apikeyFor$delegate, String name, String key) throws Throwable {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        AccountStore s = AccountStore.INSTANCE.shared($ctx);
        s.add(new ConnectedAccount(s.newId(), $tpl.getId(), StringsKt.trim((CharSequence) name).toString(), System.currentTimeMillis(), $tpl.getScopes(), s.seal(StringsKt.trim((CharSequence) key).toString()), "apikey", 0L, 128, null));
        $apikeyFor$delegate.setValue(null);
        Toast.makeText($ctx, LangKt.tc($ctx, "已保存（仅本机）", "Saved on this device"), 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ago(long ts) {
        if (ts <= 0) {
            return "";
        }
        long mins = RangesKt.coerceAtLeast((System.currentTimeMillis() - ts) / 60000, 0L);
        if (mins < 1) {
            return "刚刚";
        }
        if (mins < 60) {
            return mins + " 分钟前";
        }
        if (mins < 1440) {
            return (mins / ((long) 60)) + " 小时前";
        }
        return (mins / ((long) UserAskSettingsSpec.MAX_TIMEOUT_MINUTES)) + " 天前";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String kindLabel(String kind) {
        if (Intrinsics.areEqual(kind, "apikey")) {
            return "API Key";
        }
        return Intrinsics.areEqual(kind, "cookie") ? "浏览器凭据" : "OAuth Token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String authLabel(AuthType type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return "OAuth";
            case 2:
                return "浏览器";
            case 3:
                return "API Key";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0242  */
    /* JADX INFO: renamed from: PermissionBullet-RPmYEkk, reason: not valid java name */
    public static final void m10079PermissionBulletRPmYEkk(final String text, final long accent, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(258196829);
        ComposerKt.sourceInformation($composer3, "C(PermissionBullet)P(1,0:c#ui.graphics.Color)257@10939L368:ConnectedAccountsScreen.kt#t8bqz7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(accent) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(258196829, $dirty2, -1, "com.openminis.app.mikova.accounts.PermissionBullet (ConnectedAccountsScreen.kt:256)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(3), 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -649471631, "C258@11038L122,259@11272L11,259@11169L132:ConnectedAccountsScreen.kt#t8bqz7");
                TextKt.m3225Text4IGK_g("•", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null), accent, MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 << 3) & 896) | 199734, 0, 131024);
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(text, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 6, 130034);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i4 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -649471631, "C258@11038L122,259@11272L11,259@11169L132:ConnectedAccountsScreen.kt#t8bqz7");
            TextKt.m3225Text4IGK_g("•", PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(8), 0.0f, 11, null), accent, MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 << 3) & 896) | 199734, 0, 131024);
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 6, 130034);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectedAccountsScreenKt.PermissionBullet_RPmYEkk$lambda$23(text, accent, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ConsentSheet(final AppTemplate tpl, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function2;
        Composer $composer2 = $composer.startRestartGroup(-678171824);
        ComposerKt.sourceInformation($composer2, "C(ConsentSheet)P(2,1)269@11522L2644:ConnectedAccountsScreen.kt#t8bqz7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(tpl) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678171824, $dirty2, -1, "com.openminis.app.mikova.accounts.ConsentSheet (ConnectedAccountsScreen.kt:268)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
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
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -434424765, "C277@11882L2278,273@11695L2465:ConnectedAccountsScreen.kt#t8bqz7");
            FrostKt.m11206FrostedSurfaceWHejsw(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(22), 0.0f, 2, null), MibotRadius.INSTANCE.getCardShape()), null, FrostLevel.Sheet, false, Dp.m7946constructorimpl(4), ComposableLambdaKt.rememberComposableLambda(1306310089, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$ConsentSheet$1$1

                /* JADX INFO: compiled from: ConnectedAccountsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[AuthType.values().length];
                        try {
                            iArr[AuthType.BROWSER.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[AuthType.APIKEY.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
                    invoke(boxScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxScope FrostedSurface, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    Function0<ComposeUiNode> function5;
                    String str;
                    Intrinsics.checkNotNullParameter(FrostedSurface, "$this$FrostedSurface");
                    ComposerKt.sourceInformation($composer3, "C278@11896L2254:ConnectedAccountsScreen.kt#t8bqz7");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1306310089, $changed2, -1, "com.openminis.app.mikova.accounts.ConsentSheet.<anonymous>.<anonymous> (ConnectedAccountsScreen.kt:278)");
                        }
                        Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18));
                        AppTemplate appTemplate = tpl;
                        Function0<Unit> function6 = function0;
                        Function0<Unit> function7 = function1;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv2 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor2;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i4 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 242843352, "C279@11946L858,295@12821L37,296@12975L11,296@12875L122,297@13014L37,298@13164L11,298@13068L125,300@13297L37,301@13447L11,301@13351L125,307@13783L37,308@13837L299:ConnectedAccountsScreen.kt#t8bqz7");
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor3;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i6 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1099215497, "C280@12020L58,281@12099L36,282@12156L630:ConnectedAccountsScreen.kt#t8bqz7");
                        MibotUiKt.m9840IconChip7njIho0(appTemplate.getIcon(), appTemplate.m10075getColor0d7_KjU(), Dp.m7946constructorimpl(40), true, 0.0f, $composer3, 3456, 16);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        int $changed$iv$iv$iv4 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, $changed$iv$iv$iv4);
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function5 = constructor4;
                            $composer3.createNode(function5);
                        } else {
                            function5 = constructor4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1562239529, "C283@12291L11,283@12189L124,291@12709L11,284@12338L426:ConnectedAccountsScreen.kt#t8bqz7");
                        TextKt.m3225Text4IGK_g("连接 " + appTemplate.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9834getTitleXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        switch (WhenMappings.$EnumSwitchMapping$0[appTemplate.getAuthType().ordinal()]) {
                            case 1:
                                str = "浏览器登录捕获";
                                break;
                            case 2:
                                str = "API Key";
                                break;
                            default:
                                str = "OAuth 授权";
                                break;
                        }
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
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
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                        TextKt.m3225Text4IGK_g(appTemplate.getSummary(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 6, 130034);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                        TextKt.m3225Text4IGK_g("它将获得", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                        $composer3.startReplaceGroup(-1516148328);
                        ComposerKt.sourceInformation($composer3, "*299@13268L9,299@13236L42");
                        Iterable $this$forEach$iv = appTemplate.getScopes();
                        for (Object element$iv : $this$forEach$iv) {
                            String s = (String) element$iv;
                            ConnectedAccountsScreenKt.m10079PermissionBulletRPmYEkk(s, MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer3, 6), $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                        TextKt.m3225Text4IGK_g("隐私承诺", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                        $composer3.startReplaceGroup(-1516132745);
                        ComposerKt.sourceInformation($composer3, "*306@13755L8,306@13723L41");
                        Iterable $this$forEach$iv2 = CollectionsKt.listOf((Object[]) new String[]{"凭据只加密存本机（Android Keystore），Omega 不上传、不同步到任何服务器。", "Omega 只在你明确发起时才使用该连接，敏感操作（发信、写入、删除）每次都会向你确认。", "你随时可在连接中心一键断开，断开后本地凭据立即删除。"});
                        for (Object element$iv2 : $this$forEach$iv2) {
                            String p = (String) element$iv2;
                            ConnectedAccountsScreenKt.m10079PermissionBulletRPmYEkk(p, MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer3, 6);
                        Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv5 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor5);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i10 = ((54 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u245_u24lambda_u244 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1101102870, "C309@13941L84,310@14046L72:ConnectedAccountsScreen.kt#t8bqz7");
                        MibotUiKt.MibotButton("取消", function6, RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), false, true, false, $composer3, 24582, 40);
                        MibotUiKt.MibotButton("继续连接", function7, RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), false, false, false, $composer3, 6, 56);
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
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 221574, 10);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectedAccountsScreenKt.ConsentSheet$lambda$25(tpl, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ApiKeySheet(final AppTemplate tpl, final Function0<Unit> function0, final Function2<? super String, ? super String, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1970908043);
        ComposerKt.sourceInformation($composer3, "C(ApiKeySheet)P(2)324@14377L7,325@14400L31,326@14448L31,327@14484L2502:ConnectedAccountsScreen.kt#t8bqz7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(tpl) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1970908043, $dirty2, -1, "com.openminis.app.mikova.accounts.ApiKeySheet (ConnectedAccountsScreen.kt:323)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(-1030783330);
            ComposerKt.sourceInformation($composer3, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState key$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1030781794);
            ComposerKt.sourceInformation($composer3, "CC(remember):ConnectedAccountsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState name$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
                $composer3.createNode(constructor);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 982270706, "C335@14844L2136,331@14657L2323:ConnectedAccountsScreen.kt#t8bqz7");
            $composer2 = $composer3;
            FrostKt.m11206FrostedSurfaceWHejsw(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(22), 0.0f, 2, null), MibotRadius.INSTANCE.getCardShape()), null, FrostLevel.Sheet, false, Dp.m7946constructorimpl(4), ComposableLambdaKt.rememberComposableLambda(-382871844, true, new ConnectedAccountsScreenKt$ApiKeySheet$1$1(tpl, key$delegate, name$delegate, function0, ctx, function2), $composer3, 54), $composer3, 221574, 10);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.accounts.ConnectedAccountsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectedAccountsScreenKt.ApiKeySheet$lambda$33(tpl, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ApiKeySheet$lambda$27(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ApiKeySheet$lambda$30(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }
}
