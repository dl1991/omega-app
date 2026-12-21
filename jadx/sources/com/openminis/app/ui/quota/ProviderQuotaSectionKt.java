package com.openminis.app.ui.quota;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.GroupKt;
import androidx.compose.material.icons.outlined.WarningAmberKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.quota.PoolStatus;
import com.openminis.app.quota.QuotaConsoleLink;
import com.openminis.app.quota.QuotaError;
import com.openminis.app.quota.QuotaInstanceDescriptor;
import com.openminis.app.quota.QuotaInstanceDisplay;
import com.openminis.app.quota.QuotaPool;
import com.openminis.app.quota.QuotaPoolBinding;
import com.openminis.app.quota.QuotaProvenance;
import com.openminis.app.quota.QuotaRefreshRecord;
import com.openminis.app.quota.QuotaSource;
import com.openminis.app.quota.QuotaState;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.quota.QuotaSubject;
import com.openminis.app.quota.QuotaSubjectID;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadServer;
import com.openminis.app.sandbox.SessionMounts;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.UrlPreviewSheetKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ProviderQuotaSection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\r\u0010\t\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\n\u001a!\u0010\u000b\u001a\u00020\u0001*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\u0010\u0013\u001a/\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0002\u0010\u001a\u001a#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010 \u001a-\u0010!\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010#2\b\b\u0002\u0010$\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010%\u001aM\u0010&\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010'\u001a\u0004\u0018\u00010\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010)H\u0003¢\u0006\u0002\u0010*\u001a5\u0010+\u001a\u00020\u00012\b\u0010,\u001a\u0004\u0018\u00010\u00162\u001c\u0010-\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010)¢\u0006\u0002\b.¢\u0006\u0002\b/H\u0003¢\u0006\u0002\u00100\u001a(\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u00162\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00010#¢\u0006\u0002\b.H\u0003¢\u0006\u0002\u00104\u001aM\u00105\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00106\u001a\u0002072\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010'\u001a\u0004\u0018\u00010\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010)H\u0003¢\u0006\u0002\u00108\u001a*\u00109\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010#¢\u0006\u0002\b.2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010:\u001a\u001d\u0010;\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020=H\u0003¢\u0006\u0002\u0010>¨\u0006?²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\f\u0010A\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020CX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\f\u0010A\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002"}, d2 = {"ProviderQuotaSection", "", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "(Lcom/openminis/app/data/model/ProviderInstance;Landroidx/compose/runtime/Composer;I)V", "canRefresh", "", "display", "Lcom/openminis/app/quota/QuotaInstanceDisplay;", "QuotaDivider", "(Landroidx/compose/runtime/Composer;I)V", "SectionContent", "Landroidx/compose/foundation/layout/ColumnScope;", "st", "Lcom/openminis/app/quota/QuotaState;", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/quota/QuotaInstanceDisplay;Landroidx/compose/runtime/Composer;I)V", "CheckingRow", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SectionFooter", "blocked", "", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/quota/QuotaInstanceDisplay;Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "rememberProviderRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/data/repository/ProviderRepository;", "sharingLabels", "", "instanceId", "(Lcom/openminis/app/quota/QuotaState;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/util/List;", "relayDetectionLine", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/data/model/ProviderInstance;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "QuotaDetailSheet", "onDismiss", "Lkotlin/Function0;", "halfHeight", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "SheetBody", "linkUrl", "openLink", "Lkotlin/Function1;", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/quota/QuotaInstanceDisplay;Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SheetSection", "header", "content", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "LabeledRow", "title", "value", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AccountSection", "sid", "Lcom/openminis/app/quota/QuotaSubjectID;", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/quota/QuotaSubjectID;Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "relaySheetRows", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/data/model/ProviderInstance;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "PoolSection", "pool", "Lcom/openminis/app/quota/QuotaPool;", "(Lcom/openminis/app/quota/QuotaState;Lcom/openminis/app/quota/QuotaPool;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "blockedMessage", "consoleUrl", "config", "Lcom/openminis/app/data/model/ProviderConfig;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderQuotaSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountSection$lambda$54(QuotaState quotaState, QuotaSubjectID quotaSubjectID, ProviderInstance providerInstance, String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        AccountSection(quotaState, quotaSubjectID, providerInstance, str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckingRow$lambda$26(Modifier modifier, int i, int i2, Composer composer, int i3) {
        CheckingRow(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LabeledRow$lambda$53(String str, Function2 function2, int i, Composer composer, int i2) {
        LabeledRow(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PoolSection$lambda$57(QuotaState quotaState, QuotaPool quotaPool, int i, Composer composer, int i2) {
        PoolSection(quotaState, quotaPool, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ProviderQuotaSection$lambda$1(ProviderInstance providerInstance, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ProviderQuotaSection(providerInstance, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ProviderQuotaSection$lambda$18(ProviderInstance providerInstance, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ProviderQuotaSection(providerInstance, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaDetailSheet$lambda$47(String str, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        QuotaDetailSheet(str, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaDivider$lambda$19(int i, Composer composer, int i2) {
        QuotaDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit SectionContent$lambda$24(ColumnScope columnScope, QuotaState quotaState, QuotaInstanceDisplay quotaInstanceDisplay, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        SectionContent(columnScope, quotaState, quotaInstanceDisplay, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit SectionFooter$lambda$30(QuotaState quotaState, QuotaInstanceDisplay quotaInstanceDisplay, ProviderInstance providerInstance, String str, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        SectionFooter(quotaState, quotaInstanceDisplay, providerInstance, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit SectionFooter$lambda$32(QuotaState quotaState, QuotaInstanceDisplay quotaInstanceDisplay, ProviderInstance providerInstance, String str, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        SectionFooter(quotaState, quotaInstanceDisplay, providerInstance, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit SheetBody$lambda$48(QuotaState quotaState, QuotaInstanceDisplay quotaInstanceDisplay, ProviderInstance providerInstance, String str, String str2, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        SheetBody(quotaState, quotaInstanceDisplay, providerInstance, str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetSection$lambda$50(String str, Function3 function3, int i, Composer composer, int i2) {
        SheetSection(str, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:104:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:113:0x075a  */
    /* JADX WARN: Code duplicated, block: B:116:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x07de  */
    /* JADX WARN: Code duplicated, block: B:120:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x0803  */
    /* JADX WARN: Code duplicated, block: B:59:0x0357  */
    /* JADX WARN: Code duplicated, block: B:62:0x0363  */
    /* JADX WARN: Code duplicated, block: B:63:0x0369  */
    /* JADX WARN: Code duplicated, block: B:74:0x0485  */
    /* JADX WARN: Code duplicated, block: B:76:0x0493  */
    /* JADX WARN: Code duplicated, block: B:77:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x0558  */
    /* JADX WARN: Code duplicated, block: B:89:0x063b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0647  */
    /* JADX WARN: Code duplicated, block: B:93:0x064d  */
    public static final void ProviderQuotaSection(final ProviderInstance instance, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        final Context context;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        final MutableState consoleUrl$delegate;
        final String linkUrl;
        final MutableState consoleUrl$delegate2;
        String url;
        Object it$iv;
        boolean invalid$iv;
        Object value$iv;
        boolean invalid$iv2;
        Object it$iv2;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Composer $composer2 = $composer.startRestartGroup(-4448898);
        ComposerKt.sourceInformation($composer2, "C(ProviderQuotaSection)74@3539L7,75@3578L16,82@3874L41,84@3933L24,85@3984L55,86@4062L42,89@4161L2371,*144@6602L21,144@6563L61:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(instance) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4448898, $dirty2, -1, "com.openminis.app.ui.quota.ProviderQuotaSection (ProviderQuotaSection.kt:73)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context2 = (Context) objConsume;
            State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer2, 0, 1);
            QuotaInstanceDescriptor descriptor = QuotaStore.INSTANCE.descriptor(instance);
            QuotaInstanceDisplay display = ProviderQuotaSection$lambda$0(st$delegate).display(descriptor);
            if (display instanceof QuotaInstanceDisplay.Hidden) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda14
                        public final Object invoke(Object obj, Object obj2) {
                            return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$1(instance, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            QuotaUiKt.QuotaWatch(instance.getId(), "detailAppeared", $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            String id = instance.getId();
            $composer2.startReplaceGroup(1991544719);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(id);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            final MutableState blockedMessage$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1991547202);
            ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv4 = mutableStateMutableStateOf$default2;
            }
            MutableState consoleUrl$delegate3 = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            String linkUrl2 = QuotaConsoleLink.INSTANCE.url(descriptor);
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(24), 0.0f, 0.0f, 13, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv6;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2062744348, "C91@4302L1636,127@5947L29,133@6210L11,128@5985L480,141@6474L52:ProviderQuotaSection.kt#flmudw");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv$iv2 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(32), 0.0f, Dp.constructor-impl(20), 0.0f, 10, (Object) null), Dp.constructor-impl(28));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                context = context2;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -527144690, "C96@4511L36,96@4548L21,97@4609L10,98@4670L11,95@4489L312,102@4814L27:ProviderQuotaSection.kt#flmudw");
                TextKt.Text--4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(StringResources_androidKt.stringResource(R.string.quota_title, $composer2, 0), $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 12779520, 0, 65370);
                SpacerKt.Spacer(RowScope.weight$default($this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                $composer2.startReplaceGroup(537195976);
                ComposerKt.sourceInformation($composer2, "");
                if (!canRefresh(display)) {
                    if (ProviderQuotaSection$lambda$0(st$delegate).isRefreshing(instance.getId())) {
                        $composer2.startReplaceGroup(-526747457);
                        ComposerKt.sourceInformation($composer2, "105@4953L69");
                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), 0L, Dp.constructor-impl((float) 1.5d), 0L, 0, $composer2, 390, 26);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-526609848);
                        ComposerKt.sourceInformation($composer2, "108@5114L352,107@5068L828");
                        $composer2.startReplaceGroup(537203574);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                        invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(instance) | $composer2.changed(blockedMessage$delegate) | $composer2.changedInstance(context);
                        it$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda15
                                public final Object invoke() {
                                    return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$14$lambda$10$lambda$9$lambda$8(scope, instance, context, blockedMessage$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer2.endReplaceGroup();
                        context = context;
                        IconButtonKt.IconButton((Function0) it$iv2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m92getLambda1$app_githubDebug(), $composer2, 196656, 28);
                        $composer2.endReplaceGroup();
                    }
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow-0d7_KjU(), (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope $this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2413 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -525418734, "C135@6268L27:ProviderQuotaSection.kt#flmudw");
                SectionContent($this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2413, ProviderQuotaSection$lambda$0(st$delegate), display, $composer2, (((0 >> 6) & 112) | 6) & 14);
                $composer2.startReplaceGroup(537241577);
                ComposerKt.sourceInformation($composer2, "137@6347L14,138@6416L24,138@6378L63");
                if (linkUrl2 != null) {
                    QuotaDivider($composer2, 0);
                    $composer2.startReplaceGroup(537244910);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                    linkUrl = linkUrl2;
                    invalid$iv = $composer2.changed(linkUrl);
                    value$iv = $composer2.rememberedValue();
                    if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                        consoleUrl$delegate = consoleUrl$delegate3;
                        value$iv = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda16
                            public final Object invoke() {
                                return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$14$lambda$13$lambda$12$lambda$11(linkUrl, consoleUrl$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    } else {
                        consoleUrl$delegate = consoleUrl$delegate3;
                    }
                    $composer2.endReplaceGroup();
                    QuotaUiKt.QuotaConsoleLinkRow(linkUrl, (Function0) value$iv, null, $composer2, 0, 4);
                } else {
                    consoleUrl$delegate = consoleUrl$delegate3;
                    linkUrl = linkUrl2;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                consoleUrl$delegate2 = consoleUrl$delegate;
                SectionFooter(ProviderQuotaSection$lambda$0(st$delegate), display, instance, ProviderQuotaSection$lambda$3(blockedMessage$delegate), $composer2, ($dirty2 << 6) & 896);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                url = ProviderQuotaSection$lambda$6(consoleUrl$delegate2);
                if (url == null) {
                    $composer2.startReplaceGroup(-1180314452);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$17$lambda$16$lambda$15(consoleUrl$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv, $composer2, 48);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i7 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2062744348, "C91@4302L1636,127@5947L29,133@6210L11,128@5985L480,141@6474L52:ProviderQuotaSection.kt#flmudw");
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv3 = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(32), 0.0f, Dp.constructor-impl(20), 0.0f, 10, (Object) null), Dp.constructor-impl(28));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv4 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            context = context2;
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((390 >> 6) & 112) | 6;
            RowScope $this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -527144690, "C96@4511L36,96@4548L21,97@4609L10,98@4670L11,95@4489L312,102@4814L27:ProviderQuotaSection.kt#flmudw");
            TextKt.Text--4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(StringResources_androidKt.stringResource(R.string.quota_title, $composer2, 0), $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 12779520, 0, 65370);
            SpacerKt.Spacer(RowScope.weight$default($this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            $composer2.startReplaceGroup(537195976);
            ComposerKt.sourceInformation($composer2, "");
            if (!canRefresh(display)) {
                if (ProviderQuotaSection$lambda$0(st$delegate).isRefreshing(instance.getId())) {
                    $composer2.startReplaceGroup(-526747457);
                    ComposerKt.sourceInformation($composer2, "105@4953L69");
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), 0L, Dp.constructor-impl((float) 1.5d), 0L, 0, $composer2, 390, 26);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-526609848);
                    ComposerKt.sourceInformation($composer2, "108@5114L352,107@5068L828");
                    $composer2.startReplaceGroup(537203574);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                    invalid$iv2 = $composer2.changedInstance(scope) | $composer2.changedInstance(instance) | $composer2.changed(blockedMessage$delegate) | $composer2.changedInstance(context);
                    it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$14$lambda$10$lambda$9$lambda$8(scope, instance, context, blockedMessage$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv2 = value$iv4;
                    $composer2.endReplaceGroup();
                    context = context;
                    IconButtonKt.IconButton((Function0) it$iv2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m92getLambda1$app_githubDebug(), $composer2, 196656, 28);
                    $composer2.endReplaceGroup();
                }
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow-0d7_KjU(), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope $this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2414 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -525418734, "C135@6268L27:ProviderQuotaSection.kt#flmudw");
            SectionContent($this$ProviderQuotaSection_u24lambda_u2414_u24lambda_u2414, ProviderQuotaSection$lambda$0(st$delegate), display, $composer2, (((0 >> 6) & 112) | 6) & 14);
            $composer2.startReplaceGroup(537241577);
            ComposerKt.sourceInformation($composer2, "137@6347L14,138@6416L24,138@6378L63");
            if (linkUrl2 != null) {
                QuotaDivider($composer2, 0);
                $composer2.startReplaceGroup(537244910);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                linkUrl = linkUrl2;
                invalid$iv = $composer2.changed(linkUrl);
                value$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                }
                consoleUrl$delegate = consoleUrl$delegate3;
                value$iv = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$14$lambda$13$lambda$12$lambda$11(linkUrl, consoleUrl$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                $composer2.endReplaceGroup();
                QuotaUiKt.QuotaConsoleLinkRow(linkUrl, (Function0) value$iv, null, $composer2, 0, 4);
            } else {
                consoleUrl$delegate = consoleUrl$delegate3;
                linkUrl = linkUrl2;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            consoleUrl$delegate2 = consoleUrl$delegate;
            SectionFooter(ProviderQuotaSection$lambda$0(st$delegate), display, instance, ProviderQuotaSection$lambda$3(blockedMessage$delegate), $composer2, ($dirty2 << 6) & 896);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            url = ProviderQuotaSection$lambda$6(consoleUrl$delegate2);
            if (url == null) {
                $composer2.startReplaceGroup(-1180314452);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$17$lambda$16$lambda$15(consoleUrl$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer2.endReplaceGroup();
                UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv, $composer2, 48);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.ProviderQuotaSection$lambda$18(instance, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final QuotaState ProviderQuotaSection$lambda$0(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    private static final String ProviderQuotaSection$lambda$3(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String ProviderQuotaSection$lambda$6(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderQuotaSection$lambda$14$lambda$10$lambda$9$lambda$8(CoroutineScope $scope, ProviderInstance $instance, Context $context, MutableState $blockedMessage$delegate) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderQuotaSectionKt$ProviderQuotaSection$2$1$1$1$1($instance, $context, $blockedMessage$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderQuotaSection$lambda$14$lambda$13$lambda$12$lambda$11(String $linkUrl, MutableState $consoleUrl$delegate) {
        $consoleUrl$delegate.setValue($linkUrl);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProviderQuotaSection$lambda$17$lambda$16$lambda$15(MutableState $consoleUrl$delegate) {
        $consoleUrl$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final boolean canRefresh(QuotaInstanceDisplay display) {
        if (Intrinsics.areEqual(display, QuotaInstanceDisplay.Hidden.INSTANCE)) {
            return false;
        }
        return !(display instanceof QuotaInstanceDisplay.Unsupported) || ((QuotaInstanceDisplay.Unsupported) display).getReason() == QuotaSubject.UnsupportedReason.capabilityProbeFailed;
    }

    public static final void QuotaDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-339643545);
        ComposerKt.sourceInformation($composer2, "C(QuotaDivider)160@7098L11,155@6933L218:ProviderQuotaSection.kt#flmudw");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-339643545, $changed, -1, "com.openminis.app.ui.quota.QuotaDivider (ProviderQuotaSection.kt:154)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.QuotaDivider$lambda$19($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void SectionContent(final ColumnScope $this$SectionContent, final QuotaState st, final QuotaInstanceDisplay display, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        boolean z;
        Composer $composer2;
        boolean z2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer3 = $composer.startRestartGroup(-742849426);
        ComposerKt.sourceInformation($composer3, "C(SectionContent)P(1)166@7286L7:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(st) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(display) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 145) == 144 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742849426, $dirty2, -1, "com.openminis.app.ui.quota.SectionContent (ProviderQuotaSection.kt:165)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            Modifier rowPadding = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(12));
            if (Intrinsics.areEqual(display, QuotaInstanceDisplay.Hidden.INSTANCE)) {
                $composer3.startReplaceGroup(1994060818);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else if (display instanceof QuotaInstanceDisplay.Unsupported) {
                $composer3.startReplaceGroup(1686401806);
                ComposerKt.sourceInformation($composer3, "172@7582L10,173@7638L11,170@7482L230");
                TextKt.Text--4IGK_g(QuotaText.INSTANCE.unsupported(context, ((QuotaInstanceDisplay.Unsupported) display).getReason()), rowPadding, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65528);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else if (Intrinsics.areEqual(display, QuotaInstanceDisplay.Loading.INSTANCE)) {
                $composer3.startReplaceGroup(1994071173);
                ComposerKt.sourceInformation($composer3, "176@7753L23");
                CheckingRow(rowPadding, $composer3, 6, 0);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else if (display instanceof QuotaInstanceDisplay.Empty) {
                $composer3.startReplaceGroup(1686734808);
                ComposerKt.sourceInformation($composer3, "178@7836L36,179@7908L10,180@7964L11,177@7818L220");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_empty, $composer3, 0), rowPadding, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65528);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else if (display instanceof QuotaInstanceDisplay.Failed) {
                $composer3.startReplaceGroup(1687000013);
                ComposerKt.sourceInformation($composer3, "183@8081L359");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, rowPadding);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv3;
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1338653806, "C184@8217L13,184@8170L94,185@8277L28,186@8386L10,186@8416L13,186@8318L112:ProviderQuotaSection.kt#flmudw");
                IconKt.Icon-ww6aTOc(WarningAmberKt.getWarningAmber(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), QuotaUiKt.quotaOrange($composer3, 0), $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                TextKt.Text--4IGK_g(QuotaText.INSTANCE.error(context, ((QuotaInstanceDisplay.Failed) display).getError()), (Modifier) null, QuotaUiKt.quotaOrange($composer3, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
            } else {
                Modifier rowPadding2 = rowPadding;
                if (!(display instanceof QuotaInstanceDisplay.Pools)) {
                    $composer3.startReplaceGroup(1994061268);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer3.startReplaceGroup(1687421768);
                ComposerKt.sourceInformation($composer3, "*210@9528L62");
                Iterable pools = st.poolsOf(((QuotaInstanceDisplay.Pools) display).getSubjectId());
                Iterable $this$any$iv = st.bindingsOf(((QuotaInstanceDisplay.Pools) display).getSubjectId());
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it.next();
                        QuotaPoolBinding it2 = (QuotaPoolBinding) element$iv;
                        if (Intrinsics.areEqual(it2.getTarget(), QuotaPoolBinding.Target.Subject.INSTANCE)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                boolean shared = z;
                $composer3.startReplaceGroup(1994100968);
                ComposerKt.sourceInformation($composer3, "192@8691L718");
                if (shared) {
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(10), Dp.constructor-impl(14), 0.0f, 8, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i4 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1337928251, "C198@8995L11,196@8894L185,200@9100L28,202@9179L44,203@9271L10,204@9340L11,201@9149L242:ProviderQuotaSection.kt#flmudw");
                    IconKt.Icon-ww6aTOc(GroupKt.getGroup(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(5)), $composer3, 6);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_shared_by_all, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                Iterable $this$forEachIndexed$iv = pools;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    QuotaPool pool = (QuotaPool) item$iv;
                    int i5 = index$iv;
                    $composer3.startReplaceGroup(1994126631);
                    ComposerKt.sourceInformation($composer3, "209@9497L14");
                    if (i5 > 0) {
                        z2 = false;
                        QuotaDivider($composer3, 0);
                    } else {
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    Modifier rowPadding3 = rowPadding2;
                    Composer $composer4 = $composer3;
                    QuotaUiKt.QuotaPoolRow(pool, QuotaState.poolStatus$default(st, pool, 0L, 2, (Object) null), false, rowPadding3, $composer4, 3072, 4);
                    $composer3 = $composer4;
                    index$iv = index$iv2;
                    rowPadding2 = rowPadding3;
                }
                $composer2 = $composer3;
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.SectionContent$lambda$24($this$SectionContent, st, display, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CheckingRow(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-934614125);
        ComposerKt.sourceInformation($composer2, "C(CheckingRow)218@9698L391:ProviderQuotaSection.kt#flmudw");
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
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-934614125, $dirty, -1, "com.openminis.app.ui.quota.CheckingRow (ProviderQuotaSection.kt:217)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            int $changed$iv = ($dirty & 14) | 384;
            Modifier modifier$iv = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Modifier modifier4 = modifier3;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 893955120, "C219@9781L67,220@9857L28,222@9912L39,223@9987L10,224@10044L11,221@9894L189:ProviderQuotaSection.kt#flmudw");
            ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, Dp.constructor-impl(2), 0L, 0, $composer2, 390, 26);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer2, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_checking, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.CheckingRow$lambda$26(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void SectionFooter(final QuotaState st, final QuotaInstanceDisplay display, final ProviderInstance instance, final String blocked, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        long jQuotaOrange;
        Long lValueOf;
        QuotaRefreshRecord lastRefresh;
        QuotaError it;
        QuotaProvenance provenance;
        Composer $composer2 = $composer.startRestartGroup(1917752355);
        ComposerKt.sourceInformation($composer2, "C(SectionFooter)P(3,1,2)231@10257L7,252@11258L32,254@11357L472:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(st) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(display) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(instance) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(blocked) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1917752355, $dirty2, -1, "com.openminis.app.ui.quota.SectionFooter (ProviderQuotaSection.kt:230)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            List lines = new ArrayList();
            $composer2.startReplaceGroup(-1882752221);
            ComposerKt.sourceInformation($composer2, "248@11078L30");
            if (display instanceof QuotaInstanceDisplay.Pools) {
                QuotaSubject subject = (QuotaSubject) st.getSubjects().get(((QuotaInstanceDisplay.Pools) display).getSubjectId());
                List pools = st.poolsOf(((QuotaInstanceDisplay.Pools) display).getSubjectId());
                Iterator it2 = pools.iterator();
                QuotaSource source = null;
                if (it2.hasNext()) {
                    lValueOf = Long.valueOf(((QuotaPool) it2.next()).getObservedAt());
                    while (it2.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((QuotaPool) it2.next()).getObservedAt());
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                Long newest = lValueOf;
                QuotaPool quotaPool = (QuotaPool) CollectionsKt.firstOrNull(pools);
                if (quotaPool != null && (provenance = quotaPool.getProvenance()) != null) {
                    source = provenance.getSource();
                }
                QuotaSource source2 = source;
                if (newest != null && source2 != null) {
                    lines.add(TuplesKt.to(context.getString(R.string.quota_source_updated, new QuotaResourceStrings(context).source(source2), QuotaText.relative$default(QuotaText.INSTANCE, context, newest.longValue(), 0L, 4, null)), false));
                }
                if (subject != null && (lastRefresh = subject.getLastRefresh()) != null && (it = lastRefresh.getError()) != null) {
                    lines.add(TuplesKt.to(context.getString(R.string.quota_last_refresh_failed, QuotaText.INSTANCE.error(context, it)), true));
                }
                List<String> listSharingLabels = sharingLabels(st, instance.getId(), $composer2, $dirty2 & 14);
                if (!listSharingLabels.isEmpty()) {
                    lines.add(TuplesKt.to(QuotaText.INSTANCE.sharing(context, listSharingLabels), false));
                }
            }
            $composer2.endReplaceGroup();
            if (blocked != null) {
                lines.add(TuplesKt.to(blocked, false));
            }
            String it3 = relayDetectionLine(st, instance, $composer2, ($dirty2 & 14) | (($dirty2 >> 3) & 112));
            if (it3 != null) {
                lines.add(TuplesKt.to(it3, false));
            }
            if (lines.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj, Object obj2) {
                            return ProviderQuotaSectionKt.SectionFooter$lambda$30(st, display, instance, blocked, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(8), Dp.constructor-impl(32), Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 765267578, "C:ProviderQuotaSection.kt#flmudw");
            $composer2.startReplaceGroup(-1914976599);
            ComposerKt.sourceInformation($composer2, "*261@11642L10,259@11576L237");
            Iterator it4 = lines.iterator();
            while (it4.hasNext()) {
                Pair pair = (Pair) it4.next();
                String text = (String) pair.component1();
                boolean warning = ((Boolean) pair.component2()).booleanValue();
                Iterator it5 = it4;
                int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
                if (warning) {
                    $composer2.startReplaceGroup(-1914971438);
                    ComposerKt.sourceInformation($composer2, "262@11701L13");
                    jQuotaOrange = QuotaUiKt.quotaOrange($composer2, 0);
                } else {
                    $composer2.startReplaceGroup(-1914969995);
                    ComposerKt.sourceInformation($composer2, "262@11734L11");
                    jQuotaOrange = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                }
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(text, (Modifier) null, jQuotaOrange, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1) null, bodySmall, $composer2, 0, 6, 64506);
                it4 = it5;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.SectionFooter$lambda$32(st, display, instance, blocked, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ProviderRepository rememberProviderRepository(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1419490587);
        ComposerKt.sourceInformation($composer, "C(rememberProviderRepository)271@11962L7:ProviderQuotaSection.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1419490587, $changed, -1, "com.openminis.app.ui.quota.rememberProviderRepository (ProviderQuotaSection.kt:271)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        MinisApp applicationContext = ((Context) objConsume).getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        ProviderRepository providerRepositoryOrNull = minisApp != null ? minisApp.getProviderRepositoryOrNull() : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return providerRepositoryOrNull;
    }

    public static final List<String> sharingLabels(QuotaState st, String instanceId, Composer $composer, int $changed) {
        Object next;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        $composer.startReplaceGroup(623884401);
        ComposerKt.sourceInformation($composer, "C(sharingLabels)P(1)276@12212L28,277@12293L16:ProviderQuotaSection.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(623884401, $changed, -1, "com.openminis.app.ui.quota.sharingLabels (ProviderQuotaSection.kt:275)");
        }
        ProviderRepository repo = rememberProviderRepository($composer, 0);
        if (repo == null) {
            List<String> listEmptyList = CollectionsKt.emptyList();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return listEmptyList;
        }
        State config$delegate = SnapshotStateKt.collectAsState(repo.getConfig(), (CoroutineContext) null, $composer, 0, 1);
        Iterable $this$mapNotNull$iv = st.sharingInstanceIds(instanceId);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String id = (String) element$iv$iv$iv;
            Iterator it2 = sharingLabels$lambda$33(config$delegate).getInstances().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (ProviderInstance) next;
            } while (!Intrinsics.areEqual(it.getId(), id));
            ProviderInstance providerInstance = (ProviderInstance) next;
            String label = providerInstance != null ? providerInstance.getLabel() : null;
            if (label != null) {
                destination$iv$iv.add(label);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return arrayList;
    }

    private static final ProviderConfig sharingLabels$lambda$33(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    public static final String relayDetectionLine(QuotaState st, ProviderInstance instance, Composer $composer, int $changed) {
        String string;
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(instance, "instance");
        $composer.startReplaceGroup(-1149567834);
        ComposerKt.sourceInformation($composer, "C(relayDetectionLine)P(1)287@12688L7:ProviderQuotaSection.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1149567834, $changed, -1, "com.openminis.app.ui.quota.relayDetectionLine (ProviderQuotaSection.kt:286)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        QuotaState.RelayDetection d = st.relayDetection(QuotaStore.INSTANCE.descriptor(instance));
        if (d == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        String ago = QuotaText.relative$default(QuotaText.INSTANCE, context, d.getAt(), 0L, 4, null);
        if (d.getFound()) {
            string = context.getString(R.string.quota_relay_type_detected, d.getText(), ago);
        } else {
            string = context.getString(R.string.quota_relay_none_found, d.getText(), ago);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return string;
    }

    public static final void QuotaDetailSheet(final String instanceId, final Function0<Unit> function0, boolean halfHeight, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean halfHeight2;
        ProviderInstance instance;
        Composer $composer2;
        List instances;
        Object next;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-1723713053);
        ComposerKt.sourceInformation($composer3, "C(QuotaDetailSheet)P(1,2)321@13956L7,322@13995L16,323@14027L28,326@14194L24,327@14245L54,328@14322L42,330@14370L37,341@14699L66,342@14806L11,353@15266L2483,339@14622L3127,*403@17819L21,403@17780L61:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = halfHeight;
        } else if (($changed & 384) == 0) {
            z = halfHeight;
            $dirty |= $composer3.changed(z) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        } else {
            z = halfHeight;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            halfHeight2 = z;
            $composer2 = $composer3;
        } else {
            halfHeight2 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1723713053, $dirty2, -1, "com.openminis.app.ui.quota.QuotaDetailSheet (ProviderQuotaSection.kt:320)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            ProviderRepository repo = rememberProviderRepository($composer3, 0);
            StateFlow config = repo != null ? repo.getConfig() : null;
            $composer3.startReplaceGroup(180967776);
            ComposerKt.sourceInformation($composer3, "324@14087L16");
            State stateCollectAsState = config == null ? null : SnapshotStateKt.collectAsState(config, (CoroutineContext) null, $composer3, 0, 1);
            $composer3.endReplaceGroup();
            ProviderConfig config2 = stateCollectAsState != null ? (ProviderConfig) stateCollectAsState.getValue() : null;
            if (config2 == null || (instances = config2.getInstances()) == null) {
                instance = null;
            } else {
                Iterator it2 = instances.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        it = (ProviderInstance) next;
                    }
                } while (!Intrinsics.areEqual(it.getId(), instanceId));
                instance = (ProviderInstance) next;
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(180972870);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState blockedMessage$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(180975322);
            ComposerKt.sourceInformation($composer3, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState consoleUrl$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            QuotaUiKt.QuotaWatch(instanceId, "detailSheet", $composer3, ($dirty2 & 14) | 48);
            $composer2 = $composer3;
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, ModalBottomSheetKt.rememberModalBottomSheetState(!halfHeight2, (Function1) null, $composer3, 0, 2), 0.0f, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerLowest-0d7_KjU(), 0L, 0.0f, 0L, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m93getLambda2$app_githubDebug(), (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-334627418, true, new C00391(instanceId, scope, blockedMessage$delegate, context, instance, function0, st$delegate, consoleUrl$delegate), $composer3, 54), $composer2, (($dirty2 >> 3) & 14) | 805306368, 384, 3546);
            String url = QuotaDetailSheet$lambda$42(consoleUrl$delegate);
            if (url != null) {
                $composer2.startReplaceGroup(571688420);
                ComposerKt.sourceInformation($composer2, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ProviderQuotaSectionKt.QuotaDetailSheet$lambda$46$lambda$45$lambda$44(consoleUrl$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv3, $composer2, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = halfHeight2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.QuotaDetailSheet$lambda$47(instanceId, function0, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaState QuotaDetailSheet$lambda$36(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String QuotaDetailSheet$lambda$39(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String QuotaDetailSheet$lambda$42(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuotaDetailSheet$refresh(CoroutineScope scope, String $instanceId, Context context, MutableState<String> mutableState) {
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1($instanceId, context, mutableState, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderQuotaSection.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    static final class C00391 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $blockedMessage$delegate;
        final /* synthetic */ MutableState<String> $consoleUrl$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<QuotaState> $st$delegate;

        C00391(String str, CoroutineScope coroutineScope, MutableState<String> mutableState, Context context, ProviderInstance providerInstance, Function0<Unit> function0, State<QuotaState> state, MutableState<String> mutableState2) {
            this.$instanceId = str;
            this.$scope = coroutineScope;
            this.$blockedMessage$delegate = mutableState;
            this.$context = context;
            this.$instance = providerInstance;
            this.$onDismiss = function0;
            this.$st$delegate = state;
            this.$consoleUrl$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0757  */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x032a  */
        /* JADX WARN: Code duplicated, block: B:46:0x0336  */
        /* JADX WARN: Code duplicated, block: B:47:0x033c  */
        /* JADX WARN: Code duplicated, block: B:58:0x0436  */
        /* JADX WARN: Code duplicated, block: B:59:0x043b  */
        /* JADX WARN: Code duplicated, block: B:62:0x044b  */
        /* JADX WARN: Code duplicated, block: B:63:0x0453  */
        /* JADX WARN: Code duplicated, block: B:66:0x0509  */
        /* JADX WARN: Code duplicated, block: B:69:0x0515  */
        /* JADX WARN: Code duplicated, block: B:70:0x051b  */
        /* JADX WARN: Code duplicated, block: B:81:0x05be  */
        /* JADX WARN: Code duplicated, block: B:82:0x060b  */
        /* JADX WARN: Code duplicated, block: B:97:0x06eb  */
        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            CompositionLocalMap localMap$iv$iv;
            int compositeKeyHash$iv$iv;
            Function0 factory$iv$iv$iv3;
            Function0 factory$iv$iv$iv4;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            String strStringResource;
            int compositeKeyHash$iv$iv2;
            Function0 factory$iv$iv$iv5;
            Function0 factory$iv$iv$iv6;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            final Context context;
            boolean invalid$iv;
            Object it$iv;
            boolean invalid$iv2;
            Object it$iv2;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C354@15276L2467:ProviderQuotaSection.kt#flmudw");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-334627418, $changed, -1, "com.openminis.app.ui.quota.QuotaDetailSheet.<anonymous> (ProviderQuotaSection.kt:354)");
            }
            Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.9f));
            final String str = this.$instanceId;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<String> mutableState = this.$blockedMessage$delegate;
            Context context2 = this.$context;
            ProviderInstance providerInstance = this.$instance;
            Function0<Unit> function0 = this.$onDismiss;
            State<QuotaState> state = this.$st$delegate;
            MutableState<String> mutableState2 = this.$consoleUrl$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv7;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i2 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$invoke_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1031370392, "C356@15416L1358,385@16893L13,387@16985L748,383@16787L946:ProviderQuotaSection.kt#flmudw");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv8;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv8;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u247_u24lambda_u244 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -52901381, "C360@15613L189,365@15944L10,363@15819L254,369@16090L670:ProviderQuotaSection.kt#flmudw");
                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1428630341, "C361@15702L82:ProviderQuotaSection.kt#flmudw");
                MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m94getLambda3$app_githubDebug(), $composer, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (providerInstance != null) {
                    strStringResource = providerInstance.getLabel();
                } else {
                    strStringResource = null;
                }
                $composer.startReplaceGroup(275394500);
                ComposerKt.sourceInformation($composer, "364@15864L36");
                if (strStringResource == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.quota_title, $composer, 0);
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 196608, 3072, 57310);
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv4 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i8 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1429116514, "C:ProviderQuotaSection.kt#flmudw");
                if (ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state).isRefreshing(str)) {
                    $composer.startReplaceGroup(1429135764);
                    ComposerKt.sourceInformation($composer, "371@16236L82");
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), Dp.constructor-impl(18)), 0L, Dp.constructor-impl(2), 0L, 0, $composer, 390, 26);
                    $composer.endReplaceGroup();
                    context = context2;
                } else {
                    $composer.startReplaceGroup(1429278922);
                    ComposerKt.sourceInformation($composer, "373@16393L13,373@16372L348");
                    $composer.startReplaceGroup(461748889);
                    ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                    context = context2;
                    invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(str) | $composer.changed(mutableState) | $composer.changedInstance(context);
                    it$iv = $composer.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ProviderQuotaSectionKt.C00391.invoke$lambda$7$lambda$4$lambda$3$lambda$2$lambda$1(coroutineScope, str, context, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m95getLambda4$app_githubDebug(), $composer, 196608, 30);
                    $composer.endReplaceGroup();
                }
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
                boolean zIsRefreshing = ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state).isRefreshing(str);
                $composer.startReplaceGroup(-310319717);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changed(str) | $composer.changed(mutableState) | $composer.changedInstance(context);
                it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ProviderQuotaSectionKt.C00391.invoke$lambda$7$lambda$6$lambda$5(coroutineScope, str, context, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                PullToRefreshKt.PullToRefreshBox(zIsRefreshing, (Function0) it$iv2, ColumnScope.weight$default($this$invoke_u24lambda_u247, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (PullToRefreshState) null, (Alignment) null, (Function3) null, ComposableLambdaKt.rememberComposableLambda(328359798, true, new ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3(providerInstance, state, mutableState2, mutableState), $composer, 54), $composer, 1572864, 56);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            localMap$iv$iv = localMap$iv$iv3;
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((390 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u247_u24lambda_u245 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -52901381, "C360@15613L189,365@15944L10,363@15819L254,369@16090L670:ProviderQuotaSection.kt#flmudw");
            Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Alignment contentAlignment$iv3 = Alignment.Companion.getCenterStart();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1428630341, "C361@15702L82:ProviderQuotaSection.kt#flmudw");
            MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m94getLambda3$app_githubDebug(), $composer, 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (providerInstance != null) {
                strStringResource = providerInstance.getLabel();
            } else {
                strStringResource = null;
            }
            $composer.startReplaceGroup(275394500);
            ComposerKt.sourceInformation($composer, "364@15864L36");
            if (strStringResource == null) {
                strStringResource = StringResources_androidKt.stringResource(R.string.quota_title, $composer, 0);
            }
            $composer.endReplaceGroup();
            TextKt.Text--4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 196608, 3072, 57310);
            Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Alignment contentAlignment$iv4 = Alignment.Companion.getCenterEnd();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1429116514, "C:ProviderQuotaSection.kt#flmudw");
            if (ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state).isRefreshing(str)) {
                $composer.startReplaceGroup(1429135764);
                ComposerKt.sourceInformation($composer, "371@16236L82");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), Dp.constructor-impl(18)), 0L, Dp.constructor-impl(2), 0L, 0, $composer, 390, 26);
                $composer.endReplaceGroup();
                context = context2;
            } else {
                $composer.startReplaceGroup(1429278922);
                ComposerKt.sourceInformation($composer, "373@16393L13,373@16372L348");
                $composer.startReplaceGroup(461748889);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                context = context2;
                invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(str) | $composer.changed(mutableState) | $composer.changedInstance(context);
                it$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderQuotaSectionKt.C00391.invoke$lambda$7$lambda$4$lambda$3$lambda$2$lambda$1(coroutineScope, str, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
                $composer.endReplaceGroup();
                IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ProviderQuotaSectionKt.INSTANCE.m95getLambda4$app_githubDebug(), $composer, 196608, 30);
                $composer.endReplaceGroup();
            }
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
            boolean zIsRefreshing2 = ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state).isRefreshing(str);
            $composer.startReplaceGroup(-310319717);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changed(str) | $composer.changed(mutableState) | $composer.changedInstance(context);
            it$iv2 = $composer.rememberedValue();
            if (invalid$iv2) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ProviderQuotaSectionKt.C00391.invoke$lambda$7$lambda$6$lambda$5(coroutineScope, str, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            } else {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ProviderQuotaSectionKt.C00391.invoke$lambda$7$lambda$6$lambda$5(coroutineScope, str, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv2 = value$iv5;
            }
            $composer.endReplaceGroup();
            PullToRefreshKt.PullToRefreshBox(zIsRefreshing2, (Function0) it$iv2, ColumnScope.weight$default($this$invoke_u24lambda_u247, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (PullToRefreshState) null, (Alignment) null, (Function3) null, ComposableLambdaKt.rememberComposableLambda(328359798, true, new ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3(providerInstance, state, mutableState2, mutableState), $composer, 54), $composer, 1572864, 56);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$4$lambda$3$lambda$2$lambda$1(CoroutineScope $scope, String $instanceId, Context $context, MutableState $blockedMessage$delegate) {
            ProviderQuotaSectionKt.QuotaDetailSheet$refresh($scope, $instanceId, $context, $blockedMessage$delegate);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(CoroutineScope $scope, String $instanceId, Context $context, MutableState $blockedMessage$delegate) {
            ProviderQuotaSectionKt.QuotaDetailSheet$refresh($scope, $instanceId, $context, $blockedMessage$delegate);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaDetailSheet$lambda$46$lambda$45$lambda$44(MutableState $consoleUrl$delegate) {
        $consoleUrl$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void SheetBody(final QuotaState st, final QuotaInstanceDisplay display, final ProviderInstance instance, final String blocked, final String linkUrl, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1172078444);
        ComposerKt.sourceInformation($composer3, "C(SheetBody)P(5,1,2)415@18080L7:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(st) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(display) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(instance) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(blocked) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(linkUrl) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : SessionMounts.ARGV_WARN_BYTES;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1172078444, $dirty2, -1, "com.openminis.app.ui.quota.SheetBody (ProviderQuotaSection.kt:414)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            final Modifier pad = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(12));
            if (display instanceof QuotaInstanceDisplay.Pools) {
                $composer3.startReplaceGroup(388768119);
                ComposerKt.sourceInformation($composer3, "419@18233L75,422@18421L43,423@18504L10,424@18564L11,421@18399L294");
                AccountSection(st, ((QuotaInstanceDisplay.Pools) display).getSubjectId(), instance, blocked, linkUrl, function1, $composer3, ($dirty2 & 14) | ($dirty2 & 896) | ($dirty2 & 7168) | (57344 & $dirty2) | (458752 & $dirty2));
                $composer3.startReplaceGroup(12543752);
                ComposerKt.sourceInformation($composer3, "*420@18365L21");
                for (QuotaPool pool : st.poolsOf(((QuotaInstanceDisplay.Pools) display).getSubjectId())) {
                    PoolSection(st, pool, $composer3, $dirty2 & 14);
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_sheet_footer, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(16), Dp.constructor-impl(32), 0.0f, 8, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65528);
                $composer2.endReplaceGroup();
            } else {
                $composer2 = $composer3;
                if (Intrinsics.areEqual(display, QuotaInstanceDisplay.Loading.INSTANCE)) {
                    $composer2.startReplaceGroup(12557262);
                    ComposerKt.sourceInformation($composer2, "428@18763L20,428@18744L39");
                    SheetSection(null, ComposableLambdaKt.rememberComposableLambda(1067399961, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.SheetBody.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SheetSection, Composer $composer4, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                            ComposerKt.sourceInformation($composer4, "C428@18765L16:ProviderQuotaSection.kt#flmudw");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1067399961, $changed2, -1, "com.openminis.app.ui.quota.SheetBody.<anonymous> (ProviderQuotaSection.kt:428)");
                            }
                            ProviderQuotaSectionKt.CheckingRow(pad, $composer4, 6, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 54);
                    $composer2.endReplaceGroup();
                } else if (display instanceof QuotaInstanceDisplay.Unsupported) {
                    $composer2.startReplaceGroup(12560170);
                    ComposerKt.sourceInformation($composer2, "429@18850L144,429@18831L163");
                    SheetSection(null, ComposableLambdaKt.rememberComposableLambda(2117269176, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.SheetBody.2
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(ColumnScope $this$SheetSection, Composer $composer4, int $changed2) throws NoWhenBranchMatchedException {
                            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                            ComposerKt.sourceInformation($composer4, "C430@18939L11,430@18864L120:ProviderQuotaSection.kt#flmudw");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2117269176, $changed2, -1, "com.openminis.app.ui.quota.SheetBody.<anonymous> (ProviderQuotaSection.kt:430)");
                            }
                            TextKt.Text--4IGK_g(QuotaText.INSTANCE.unsupported(context, display.getReason()), pad, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 48, 0, 131064);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 54);
                    $composer2.endReplaceGroup();
                } else if (display instanceof QuotaInstanceDisplay.Failed) {
                    $composer2.startReplaceGroup(12566726);
                    ComposerKt.sourceInformation($composer2, "432@19056L108,432@19037L127");
                    SheetSection(null, ComposableLambdaKt.rememberComposableLambda(-1127828905, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.SheetBody.3
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(ColumnScope $this$SheetSection, Composer $composer4, int $changed2) throws NoWhenBranchMatchedException {
                            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                            ComposerKt.sourceInformation($composer4, "C433@19124L13,433@19070L84:ProviderQuotaSection.kt#flmudw");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1127828905, $changed2, -1, "com.openminis.app.ui.quota.SheetBody.<anonymous> (ProviderQuotaSection.kt:433)");
                            }
                            TextKt.Text--4IGK_g(QuotaText.INSTANCE.error(context, display.getError()), pad, QuotaUiKt.quotaOrange($composer4, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 48, 0, 131064);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 54);
                    $composer2.endReplaceGroup();
                } else if (display instanceof QuotaInstanceDisplay.Empty) {
                    $composer2.startReplaceGroup(12572160);
                    ComposerKt.sourceInformation($composer2, "435@19225L134,435@19206L153");
                    SheetSection(null, ComposableLambdaKt.rememberComposableLambda(-77959690, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.SheetBody.4
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SheetSection, Composer $composer4, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                            ComposerKt.sourceInformation($composer4, "C436@19244L36,436@19304L11,436@19239L110:ProviderQuotaSection.kt#flmudw");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-77959690, $changed2, -1, "com.openminis.app.ui.quota.SheetBody.<anonymous> (ProviderQuotaSection.kt:436)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_empty, $composer4, 0), pad, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 48, 0, 131064);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 54);
                    $composer2.endReplaceGroup();
                } else {
                    if (!Intrinsics.areEqual(display, QuotaInstanceDisplay.Hidden.INSTANCE)) {
                        $composer2.startReplaceGroup(12539983);
                        $composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer2.startReplaceGroup(12578355);
                    ComposerKt.sourceInformation($composer2, "438@19418L153,438@19399L172");
                    SheetSection(null, ComposableLambdaKt.rememberComposableLambda(971909525, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.SheetBody.5
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SheetSection, Composer $composer4, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                            ComposerKt.sourceInformation($composer4, "C439@19437L55,439@19516L11,439@19432L129:ProviderQuotaSection.kt#flmudw");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(971909525, $changed2, -1, "com.openminis.app.ui.quota.SheetBody.<anonymous> (ProviderQuotaSection.kt:439)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_error_missing_credential, $composer4, 0), pad, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 48, 0, 131064);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, 54);
                    $composer2.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.SheetBody$lambda$48(st, display, instance, blocked, linkUrl, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SheetSection(final String header, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(945445275);
        ComposerKt.sourceInformation($composer2, "C(SheetSection)P(1)446@19686L791:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(header) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(945445275, $dirty, -1, "com.openminis.app.ui.quota.SheetSection (ProviderQuotaSection.kt:445)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -811274062, "C462@20397L11,457@20172L299:ProviderQuotaSection.kt#flmudw");
            $composer2.startReplaceGroup(112376893);
            ComposerKt.sourceInformation($composer2, "449@19812L21,450@19873L10,451@19934L11,448@19783L370");
            if (header != null) {
                TextKt.Text--4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(header, $composer2, $dirty & 14), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), 0.0f, Dp.constructor-impl(32), Dp.constructor-impl(8), 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 12779568, 0, 65368);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow-0d7_KjU(), (Shape) null, 2, (Object) null);
            int $changed$iv = ($dirty << 6) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv2 = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.SheetSection$lambda$50(header, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LabeledRow(final String title, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        Composer $composer3 = $composer.startRestartGroup(-924952771);
        ComposerKt.sourceInformation($composer3, "C(LabeledRow)471@20628L351:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-924952771, $dirty2, -1, "com.openminis.app.ui.quota.LabeledRow (ProviderQuotaSection.kt:470)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$LabeledRow_u24lambda_u2452 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -554316367, "C475@20829L10,475@20795L55,476@20859L29,477@20897L76:ProviderQuotaSection.kt#flmudw");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, $dirty2 & 14, 0, 65534);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv = RowScope.weight$default($this$LabeledRow_u24lambda_u2452, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenterEnd();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 266732989, "C477@20964L7:ProviderQuotaSection.kt#flmudw");
            function3 = function2;
            function3.invoke($composer3, Integer.valueOf(($dirty2 >> 3) & 14));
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
            function3 = function2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.LabeledRow$lambda$53(title, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AccountSection(final QuotaState st, final QuotaSubjectID sid, final ProviderInstance instance, final String blocked, final String linkUrl, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        int $dirty;
        Composer $composer2 = $composer.startRestartGroup(-1369759391);
        ComposerKt.sourceInformation($composer2, "C(AccountSection)P(5,4,1)490@21211L7,492@21271L45,492@21318L1646,492@21258L1706:ProviderQuotaSection.kt#flmudw");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(st) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(sid) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(instance) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(blocked) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changed(linkUrl) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 131072 : SessionMounts.ARGV_WARN_BYTES;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1369759391, $dirty3, -1, "com.openminis.app.ui.quota.AccountSection (ProviderQuotaSection.kt:489)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            QuotaSubject subject = (QuotaSubject) st.getSubjects().get(sid);
            $dirty = $dirty3;
            SheetSection(StringResources_androidKt.stringResource(R.string.quota_account_header, $composer2, 0), ComposableLambdaKt.rememberComposableLambda(1980712317, true, new AnonymousClass1(st, instance, subject, context, blocked, linkUrl, function1), $composer2, 54), $composer2, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.AccountSection$lambda$54(st, sid, instance, blocked, linkUrl, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.quota.ProviderQuotaSectionKt$AccountSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderQuotaSection.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $blocked;
        final /* synthetic */ Context $context;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ String $linkUrl;
        final /* synthetic */ Function1<String, Unit> $openLink;
        final /* synthetic */ QuotaState $st;
        final /* synthetic */ QuotaSubject $subject;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(QuotaState quotaState, ProviderInstance providerInstance, QuotaSubject quotaSubject, Context context, String str, String str2, Function1<? super String, Unit> function1) {
            this.$st = quotaState;
            this.$instance = providerInstance;
            this.$subject = quotaSubject;
            this.$context = context;
            this.$blocked = str;
            this.$linkUrl = str2;
            this.$openLink = function1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SheetSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            long jQuotaOrange;
            QuotaRefreshRecord lastRefresh;
            QuotaError it;
            QuotaRefreshRecord lastRefresh2;
            Composer composer = $composer;
            Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
            ComposerKt.sourceInformation(composer, "C499@21492L28,515@22113L30,531@22866L9,532@22926L21,532@22888L60:ProviderQuotaSection.kt#flmudw");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1980712317, $changed, -1, "com.openminis.app.ui.quota.AccountSection.<anonymous> (ProviderQuotaSection.kt:493)");
            }
            Ref.BooleanRef needsDivider = new Ref.BooleanRef();
            int i = 0;
            Function2<Composer, Integer, Unit> function2RelaySheetRows = ProviderQuotaSectionKt.relaySheetRows(this.$st, this.$instance, composer, 0);
            composer.startReplaceGroup(537887217);
            ComposerKt.sourceInformation(composer, "*500@21548L9,501@21570L6");
            if (function2RelaySheetRows != null) {
                invoke$divider(needsDivider, composer, 0);
                function2RelaySheetRows.invoke(composer, 0);
                Unit unit = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            QuotaSubject quotaSubject = this.$subject;
            Long succeededAt = (quotaSubject == null || (lastRefresh2 = quotaSubject.getLastRefresh()) == null) ? null : lastRefresh2.getSucceededAt();
            composer.startReplaceGroup(537891010);
            ComposerKt.sourceInformation(composer, "*504@21654L9,505@21687L43,505@21732L289,505@21676L345");
            if (succeededAt != null) {
                final Context context = this.$context;
                final long at = succeededAt.longValue();
                invoke$divider(needsDivider, composer, 0);
                ProviderQuotaSectionKt.LabeledRow(StringResources_androidKt.stringResource(R.string.quota_last_checked, composer, 0), ComposableLambdaKt.rememberComposableLambda(1848194414, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$AccountSection$1$2$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C508@21848L10,509@21913L11,506@21750L257:ProviderQuotaSection.kt#flmudw");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1848194414, $changed2, -1, "com.openminis.app.ui.quota.AccountSection.<anonymous>.<anonymous>.<anonymous> (ProviderQuotaSection.kt:506)");
                            }
                            TextKt.Text--4IGK_g(QuotaText.INSTANCE.stamp(context, at), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65018);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, composer, 54), composer, 48);
                Unit unit2 = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            List<Pair> notes = new ArrayList();
            List<String> listSharingLabels = ProviderQuotaSectionKt.sharingLabels(this.$st, this.$instance.getId(), composer, 0);
            if (!listSharingLabels.isEmpty()) {
                notes.add(TuplesKt.to(QuotaText.INSTANCE.sharing(this.$context, listSharingLabels), false));
            }
            QuotaSubject quotaSubject2 = this.$subject;
            if (quotaSubject2 != null && (lastRefresh = quotaSubject2.getLastRefresh()) != null && (it = lastRefresh.getError()) != null) {
                Context context2 = this.$context;
                notes.add(TuplesKt.to(context2.getString(R.string.quota_last_refresh_failed, QuotaText.INSTANCE.error(context2, it)), true));
            }
            if (this.$blocked != null) {
                notes.add(TuplesKt.to(this.$blocked, false));
            }
            composer.startReplaceGroup(537917562);
            ComposerKt.sourceInformation(composer, "*522@22506L9,525@22594L10,523@22528L284");
            for (Pair pair : notes) {
                String text = (String) pair.component1();
                boolean warning = ((Boolean) pair.component2()).booleanValue();
                invoke$divider(needsDivider, composer, i);
                TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
                if (warning) {
                    composer.startReplaceGroup(537923358);
                    ComposerKt.sourceInformation(composer, "526@22653L13");
                    jQuotaOrange = QuotaUiKt.quotaOrange(composer, i);
                } else {
                    composer.startReplaceGroup(537924801);
                    ComposerKt.sourceInformation(composer, "526@22686L11");
                    jQuotaOrange = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(text, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(10)), jQuotaOrange, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall, $composer, 48, 0, 65528);
                composer = $composer;
                listSharingLabels = listSharingLabels;
                needsDivider = needsDivider;
                i = 0;
            }
            Ref.BooleanRef needsDivider2 = needsDivider;
            $composer.endReplaceGroup();
            if (this.$linkUrl != null) {
                invoke$divider(needsDivider2, $composer, 0);
                String str = this.$linkUrl;
                $composer.startReplaceGroup(537932102);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$openLink) | $composer.changed(this.$linkUrl);
                final Function1<String, Unit> function1 = this.$openLink;
                final String str2 = this.$linkUrl;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$AccountSection$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderQuotaSectionKt.AnonymousClass1.invoke$lambda$4$lambda$3(function1, str2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                QuotaUiKt.QuotaConsoleLinkRow(str, (Function0) it$iv, null, $composer, 0, 4);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final void invoke$divider(Ref.BooleanRef needsDivider, Composer $composer, int $changed) {
            $composer.startReplaceGroup(-300623108);
            ComposerKt.sourceInformation($composer, "C(divider)496@21427L14:ProviderQuotaSection.kt#flmudw");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300623108, $changed, -1, "com.openminis.app.ui.quota.AccountSection.<anonymous>.divider (ProviderQuotaSection.kt:495)");
            }
            if (needsDivider.element) {
                ProviderQuotaSectionKt.QuotaDivider($composer, 0);
            }
            needsDivider.element = true;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 $openLink, String $linkUrl) {
            $openLink.invoke($linkUrl);
            return Unit.INSTANCE;
        }
    }

    public static final Function2<Composer, Integer, Unit> relaySheetRows(QuotaState st, ProviderInstance instance, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(instance, "instance");
        $composer.startReplaceGroup(-1916195877);
        ComposerKt.sourceInformation($composer, "C(relaySheetRows)P(1)541@23293L675:ProviderQuotaSection.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1916195877, $changed, -1, "com.openminis.app.ui.quota.relaySheetRows (ProviderQuotaSection.kt:539)");
        }
        final QuotaState.RelayDetection d = st.relayDetection(QuotaStore.INSTANCE.descriptor(instance));
        if (d != null) {
            if (!d.getFound()) {
                d = null;
            }
            if (d != null) {
                Function2<Composer, Integer, Unit> function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2068969464, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.relaySheetRows.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C542@23330L7,543@23357L41,543@23400L562,543@23346L616:ProviderQuotaSection.kt#flmudw");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2068969464, $changed2, -1, "com.openminis.app.ui.quota.relaySheetRows.<anonymous> (ProviderQuotaSection.kt:542)");
                            }
                            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = $composer2.consume(this_$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            final Context context = (Context) objConsume;
                            String strStringResource = StringResources_androidKt.stringResource(R.string.quota_relay_type, $composer2, 0);
                            final QuotaState.RelayDetection relayDetection = d;
                            ProviderQuotaSectionKt.LabeledRow(strStringResource, ComposableLambdaKt.rememberComposableLambda(-1461258685, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.relaySheetRows.1.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed3) {
                                    ComposerKt.sourceInformation($composer3, "C544@23414L538:ProviderQuotaSection.kt#flmudw");
                                    if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1461258685, $changed3, -1, "com.openminis.app.ui.quota.relaySheetRows.<anonymous>.<anonymous> (ProviderQuotaSection.kt:544)");
                                        }
                                        Alignment.Horizontal end = Alignment.Companion.getEnd();
                                        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                                        QuotaState.RelayDetection relayDetection2 = relayDetection;
                                        Context context2 = context;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Modifier modifier$iv = Modifier.Companion;
                                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, end, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                        int $changed$iv$iv = (432 << 3) & 112;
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
                                        int i = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                        int i2 = ((432 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 396708361, "C545@23561L10,545@23606L11,545@23526L136,548@23826L10,549@23891L11,546@23679L259:ProviderQuotaSection.kt#flmudw");
                                        TextKt.Text--4IGK_g(relayDetection2.getText(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65018);
                                        String string = context2.getString(R.string.quota_detected, QuotaText.relative$default(QuotaText.INSTANCE, context2, relayDetection2.getAt(), 0L, 4, null));
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        TextKt.Text--4IGK_g(string, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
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
                            }, $composer2, 54), $composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return function2RememberComposableLambda;
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return null;
    }

    private static final void PoolSection(final QuotaState st, final QuotaPool pool, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1616476206);
        ComposerKt.sourceInformation($composer2, "C(PoolSection)P(1)558@24074L7,561@24238L1877,561@24185L1930:ProviderQuotaSection.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(st) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(pool) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1616476206, $dirty2, -1, "com.openminis.app.ui.quota.PoolSection (ProviderQuotaSection.kt:557)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            final PoolStatus status = QuotaState.poolStatus$default(st, pool, 0L, 2, (Object) null);
            Iterable $this$filter$iv = st.getBindings();
            int $i$f$filter = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                QuotaPoolBinding it = (QuotaPoolBinding) element$iv$iv;
                Iterable $this$filter$iv2 = $this$filter$iv;
                int $i$f$filter2 = $i$f$filter;
                if (Intrinsics.areEqual(it.getPoolKey(), pool.getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            }
            final List scopes = (List) destination$iv$iv;
            SheetSection(QuotaText.INSTANCE.kindName(context, pool.getKind()), ComposableLambdaKt.rememberComposableLambda(1875855414, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.PoolSection.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(ColumnScope $this$SheetSection, Composer $composer3, int $changed2) throws NoWhenBranchMatchedException {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    C00381 c00381 = this;
                    Composer composer = $composer3;
                    Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
                    ComposerKt.sourceInformation(composer, "C562@24248L110,563@24367L14,564@24401L37,564@24440L279,564@24390L329,572@24728L14,573@24762L38,573@24802L274,573@24751L325,*582@25123L14,583@25150L949:ProviderQuotaSection.kt#flmudw");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1875855414, $changed2, -1, "com.openminis.app.ui.quota.PoolSection.<anonymous> (ProviderQuotaSection.kt:562)");
                    }
                    QuotaUiKt.QuotaPoolRow(pool, status, true, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(12)), $composer3, 3456, 0);
                    int i = 0;
                    ProviderQuotaSectionKt.QuotaDivider(composer, 0);
                    String strStringResource = StringResources_androidKt.stringResource(R.string.quota_source, composer, 0);
                    final Context context2 = context;
                    final QuotaPool quotaPool = pool;
                    Function2<Composer, Integer, Unit> function2 = new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.PoolSection.1.1
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(Composer $composer4, int $changed3) throws NoWhenBranchMatchedException {
                            ComposerKt.sourceInformation($composer4, "C567@24562L10,568@24623L11,565@24454L255:ProviderQuotaSection.kt#flmudw");
                            if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1088093451, $changed3, -1, "com.openminis.app.ui.quota.PoolSection.<anonymous>.<anonymous> (ProviderQuotaSection.kt:565)");
                                }
                                TextKt.Text--4IGK_g(QuotaText.INSTANCE.sourceText(context2, quotaPool.getProvenance()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65018);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    };
                    int i2 = 1;
                    ProviderQuotaSectionKt.LabeledRow(strStringResource, ComposableLambdaKt.rememberComposableLambda(1088093451, true, function2, composer, 54), composer, 48);
                    ProviderQuotaSectionKt.QuotaDivider(composer, 0);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.quota_updated, composer, 0);
                    final Context context3 = context;
                    final QuotaPool quotaPool2 = pool;
                    ProviderQuotaSectionKt.LabeledRow(strStringResource2, ComposableLambdaKt.rememberComposableLambda(-1663643838, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt.PoolSection.1.2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed3) {
                            ComposerKt.sourceInformation($composer4, "C576@24919L10,577@24980L11,574@24816L250:ProviderQuotaSection.kt#flmudw");
                            if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1663643838, $changed3, -1, "com.openminis.app.ui.quota.PoolSection.<anonymous>.<anonymous> (ProviderQuotaSection.kt:574)");
                                }
                                TextKt.Text--4IGK_g(QuotaText.INSTANCE.stamp(context3, quotaPool2.getObservedAt()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 0, 65018);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, composer, 54), composer, 48);
                    Iterator<QuotaPoolBinding> it2 = scopes.iterator();
                    while (it2.hasNext()) {
                        QuotaPoolBinding binding = it2.next();
                        ProviderQuotaSectionKt.QuotaDivider(composer, i);
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i2, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                        Context context4 = context;
                        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Iterator<QuotaPoolBinding> it3 = it2;
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv3;
                            composer.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv3;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i4 = ((390 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1194259702, "C588@25410L27,589@25454L29,590@25500L585:ProviderQuotaSection.kt#flmudw");
                        Pair<ImageVector, Color> pairScopeIcon = QuotaUiKt.scopeIcon(binding.getTarget());
                        ImageVector icon = (ImageVector) pairScopeIcon.component1();
                        long tint = ((Color) pairScopeIcon.component2()).unbox-impl();
                        QuotaUiKt.m115QuotaCircleIcon3IgeMak(icon, tint, 0, $composer3, 0, 4);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(1));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv$iv2 = Modifier.Companion;
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1815165839, "C591@25648L10,591@25579L91:ProviderQuotaSection.kt#flmudw");
                        TextKt.Text--4IGK_g(QuotaText.INSTANCE.scope(context4, binding.getTarget()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
                        $composer3.startReplaceGroup(-634179452);
                        ComposerKt.sourceInformation($composer3, "594@25821L44,595@25917L10,596@25990L11,593@25787L258");
                        if (binding.getEvidence() == QuotaPoolBinding.Evidence.assumedSubjectWide) {
                            i = 0;
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_scope_assumed, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                        } else {
                            i = 0;
                        }
                        $composer3.endReplaceGroup();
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
                        c00381 = this;
                        composer = $composer3;
                        it2 = it3;
                        i2 = 1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderQuotaSectionKt.PoolSection$lambda$57(st, pool, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
