package com.openminis.app.ui.sessions;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.RouterKt;
import androidx.compose.material.icons.outlined.VpnLockKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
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
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.network.NetworkAlertCenter;
import com.openminis.app.network.NetworkAlertEvent;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.NetworkStatusMonitor;
import com.openminis.app.network.ProxyServer;
import com.openminis.app.network.TailscaleStatus;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadServer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStatusBadges.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a=\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001a!\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u0019\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u001e\"\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013\"\u0010\u0010\u0014\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013\"\u0010\u0010\u0015\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013\"\u0010\u0010\u0016\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0004X\u008a\u0084\u0002²\u0006\u0016\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(X\u008a\u0084\u0002²\u0006\u0016\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020,0(X\u008a\u0084\u0002"}, d2 = {"NetworkStatusBadges", "", "onOpen", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Pill", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "name", "state", "color", "Landroidx/compose/ui/graphics/Color;", "onClick", "Lkotlin/Function0;", "Pill-ww6aTOc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PILL_LINE", "Landroidx/compose/ui/unit/TextUnit;", "J", "Green", "Orange", "Red", "tailscaleDisplay", "Lkotlin/Pair;", "level", "Lcom/openminis/app/network/NetworkStatusMonitor$TailscaleLevel;", "(Lcom/openminis/app/network/NetworkStatusMonitor$TailscaleLevel;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "proxyDisplay", "Lcom/openminis/app/network/NetworkStatusMonitor$ProxyLevel;", "(Lcom/openminis/app/network/NetworkStatusMonitor$ProxyLevel;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "app_githubDebug", "settings", "Lcom/openminis/app/network/NetworkSettings;", "ts", "Lcom/openminis/app/network/TailscaleStatus;", "applying", "", "lastError", "failing", "", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "Lcom/openminis/app/network/NetworkAlertEvent;", "health", "Lcom/openminis/app/network/NetworkStatusMonitor$ProxyHealth;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NetworkStatusBadgesKt {
    private static final long PILL_LINE = TextUnitKt.getSp(12);
    private static final long Green = OmegaTokens.INSTANCE.getOk-0d7_KjU();
    private static final long Orange = OmegaTokens.INSTANCE.getWarn-0d7_KjU();
    private static final long Red = OmegaTokens.INSTANCE.getBad-0d7_KjU();

    /* JADX INFO: compiled from: NetworkStatusBadges.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[NetworkStatusMonitor.TailscaleLevel.values().length];
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.NOT_LOGGED_IN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.AWAITING_APPROVAL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[NetworkStatusMonitor.TailscaleLevel.NOT_CONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NetworkStatusMonitor.ProxyLevel.values().length];
            try {
                iArr2[NetworkStatusMonitor.ProxyLevel.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[NetworkStatusMonitor.ProxyLevel.CHECKING.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[NetworkStatusMonitor.ProxyLevel.UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkStatusBadges$lambda$1(Function1 function1, int i, Composer composer, int i2) {
        NetworkStatusBadges(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkStatusBadges$lambda$14(Function1 function1, int i, Composer composer, int i2) {
        NetworkStatusBadges(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pill_ww6aTOc$lambda$18(ImageVector imageVector, String str, String str2, long j, Function0 function0, int i, Composer composer, int i2) {
        m182Pillww6aTOc(imageVector, str, str2, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void NetworkStatusBadges(final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        boolean z;
        String name;
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(1241145012);
        ComposerKt.sourceInformation($composer2, "C(NetworkStatusBadges)51@2413L16,53@2544L16,54@2601L16,55@2660L16,56@2723L16,57@2791L16,59@2813L1108:NetworkStatusBadges.kt#k9x8lb");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1241145012, $dirty, -1, "com.openminis.app.ui.sessions.NetworkStatusBadges (NetworkStatusBadges.kt:50)");
            }
            State settings$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getSettings(), (CoroutineContext) null, $composer2, 0, 1);
            if (NetworkStatusBadges$lambda$0(settings$delegate).getForceDirect() || !NetworkStatusMonitor.INSTANCE.wanted(NetworkStatusBadges$lambda$0(settings$delegate))) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return NetworkStatusBadgesKt.NetworkStatusBadges$lambda$1(function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            State ts$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getTailscale(), (CoroutineContext) null, $composer2, 0, 1);
            State applying$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getApplying(), (CoroutineContext) null, $composer2, 0, 1);
            State lastError$delegate = SnapshotStateKt.collectAsState(NetworkHub.INSTANCE.getLastError(), (CoroutineContext) null, $composer2, 0, 1);
            State failing$delegate = SnapshotStateKt.collectAsState(NetworkAlertCenter.INSTANCE.getFailing(), (CoroutineContext) null, $composer2, 0, 1);
            State health$delegate = SnapshotStateKt.collectAsState(NetworkStatusMonitor.INSTANCE.getProxyHealth(), (CoroutineContext) null, $composer2, 0, 1);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 426087557, "C:NetworkStatusBadges.kt#k9x8lb");
            $composer2.startReplaceGroup(-1925918516);
            ComposerKt.sourceInformation($composer2, "64@3151L23,65@3243L36,65@3187L92");
            if (NetworkStatusBadges$lambda$0(settings$delegate).getNodeWanted()) {
                NetworkStatusMonitor.TailscaleLevel level = NetworkStatusMonitor.INSTANCE.tailscaleLevel(NetworkStatusBadges$lambda$2(ts$delegate), NetworkStatusBadges$lambda$3(applying$delegate), NetworkStatusBadges$lambda$4(lastError$delegate), NetworkStatusBadges$lambda$5(failing$delegate).containsKey(NetworkAlertEvent.Subject.Tailscale.INSTANCE));
                Pair<String, Color> pairTailscaleDisplay = tailscaleDisplay(level, $composer2, 0);
                String state = (String) pairTailscaleDisplay.component1();
                long color = ((Color) pairTailscaleDisplay.component2()).unbox-impl();
                ImageVector vpnLock = VpnLockKt.getVpnLock(Icons.Outlined.INSTANCE);
                $composer2.startReplaceGroup(-1925908730);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkStatusBadges.kt#9igjgp");
                boolean invalid$iv = ($dirty & 14) == 4;
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return NetworkStatusBadgesKt.NetworkStatusBadges$lambda$13$lambda$8$lambda$7(function1);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                m182Pillww6aTOc(vpnLock, "Tailscale", state, color, (Function0) value$iv, $composer2, 48);
            }
            $composer2.endReplaceGroup();
            List proxies = NetworkStatusMonitor.INSTANCE.proxiesInUse(NetworkStatusBadges$lambda$0(settings$delegate));
            $composer2.startReplaceGroup(-1925904343);
            ComposerKt.sourceInformation($composer2, "70@3528L19,73@3767L138,73@3719L186");
            if (!proxies.isEmpty()) {
                Iterator it = proxies.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                ProxyServer it2 = (ProxyServer) it.next();
                Comparable comparableProxyLevel = NetworkStatusMonitor.INSTANCE.proxyLevel(it2.getId(), NetworkStatusBadges$lambda$6(health$delegate), NetworkStatusBadges$lambda$5(failing$delegate).keySet());
                while (it.hasNext()) {
                    ProxyServer it3 = (ProxyServer) it.next();
                    Iterator it4 = it;
                    Comparable comparableProxyLevel2 = NetworkStatusMonitor.INSTANCE.proxyLevel(it3.getId(), NetworkStatusBadges$lambda$6(health$delegate), NetworkStatusBadges$lambda$5(failing$delegate).keySet());
                    if (comparableProxyLevel.compareTo(comparableProxyLevel2) < 0) {
                        comparableProxyLevel = comparableProxyLevel2;
                    }
                    it = it4;
                }
                NetworkStatusMonitor.ProxyLevel worst = (NetworkStatusMonitor.ProxyLevel) comparableProxyLevel;
                Pair<String, Color> pairProxyDisplay = proxyDisplay(worst, $composer2, 0);
                String state2 = (String) pairProxyDisplay.component1();
                long color2 = ((Color) pairProxyDisplay.component2()).unbox-impl();
                final ProxyServer single = (ProxyServer) CollectionsKt.singleOrNull(proxies);
                String displayName = single != null ? single.getDisplayName() : null;
                $composer2.startReplaceGroup(-1925896647);
                ComposerKt.sourceInformation($composer2, "72@3643L40");
                if (displayName == null) {
                    name = StringResources_androidKt.stringResource(R.string.network_proxies, $composer2, 0) + " ×" + proxies.size();
                    z = false;
                } else {
                    z = false;
                    name = displayName;
                }
                $composer2.endReplaceGroup();
                ImageVector router = RouterKt.getRouter(Icons.Outlined.INSTANCE);
                $composer2.startReplaceGroup(-1925891860);
                ComposerKt.sourceInformation($composer2, "CC(remember):NetworkStatusBadges.kt#9igjgp");
                boolean zChangedInstance = $composer2.changedInstance(single);
                if (($dirty & 14) == 4) {
                    z = true;
                }
                boolean invalid$iv2 = z | zChangedInstance;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return NetworkStatusBadgesKt.NetworkStatusBadges$lambda$13$lambda$12$lambda$11(single, function1);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                m182Pillww6aTOc(router, name, state2, color2, (Function0) it$iv, $composer2, 0);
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
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkStatusBadgesKt.NetworkStatusBadges$lambda$14(function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final NetworkSettings NetworkStatusBadges$lambda$0(State<NetworkSettings> state) {
        Object thisObj$iv = state.getValue();
        return (NetworkSettings) thisObj$iv;
    }

    private static final TailscaleStatus NetworkStatusBadges$lambda$2(State<TailscaleStatus> state) {
        Object thisObj$iv = state.getValue();
        return (TailscaleStatus) thisObj$iv;
    }

    private static final boolean NetworkStatusBadges$lambda$3(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String NetworkStatusBadges$lambda$4(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final Map<NetworkAlertEvent.Subject, NetworkAlertEvent> NetworkStatusBadges$lambda$5(State<? extends Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final Map<String, NetworkStatusMonitor.ProxyHealth> NetworkStatusBadges$lambda$6(State<? extends Map<String, ? extends NetworkStatusMonitor.ProxyHealth>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkStatusBadges$lambda$13$lambda$8$lambda$7(Function1 $onOpen) {
        $onOpen.invoke("network_tailscale");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkStatusBadges$lambda$13$lambda$12$lambda$11(ProxyServer $single, Function1 $onOpen) {
        if ($single != null) {
            NetworkHub.INSTANCE.getPendingProxyEditor().setValue($single.getId());
        }
        $onOpen.invoke("network_proxies");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x033f  */
    /* JADX INFO: renamed from: Pill-ww6aTOc, reason: not valid java name */
    private static final void m182Pillww6aTOc(final ImageVector icon, final String name, final String state, final long color, final Function0<Unit> function0, Composer $composer, final int $changed) {
        MeasurePolicy measurePolicy$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(529654311);
        ComposerKt.sourceInformation($composer3, "C(Pill)P(1,2,4,0:c#ui.graphics.Color)89@4343L40,83@4043L1001:NetworkStatusBadges.kt#k9x8lb");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(name) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(state) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(color) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(529654311, $dirty, -1, "com.openminis.app.ui.sessions.Pill (NetworkStatusBadges.kt:82)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(color, 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(9), Dp.constructor-impl(2));
            $composer3.startReplaceGroup(-1151619218);
            ComposerKt.sourceInformation($composer3, "CC(remember):NetworkStatusBadges.kt#9igjgp");
            boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 896) == 256);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return NetworkStatusBadgesKt.Pill_ww6aTOc$lambda$16$lambda$15(name, state, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv = SemanticsModifierKt.semantics(modifier, true, (Function1) it$iv);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1418767937, "C91@4401L84,92@4494L27,93@4530L296,103@4835L203:NetworkStatusBadges.kt#k9x8lb");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), color, $composer3, ($dirty & 14) | 432 | ($dirty & 7168), 0);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                int $dirty2 = $dirty;
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(name, SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(80), 1, (Object) null), color, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, PILL_LINE, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 199728 | (($dirty2 >> 3) & 896), 3126, 119760);
                TextKt.Text--4IGK_g(" · " + state, (Modifier) null, color, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, PILL_LINE, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 896) | 199680, 3078, 121810);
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
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1418767937, "C91@4401L84,92@4494L27,93@4530L296,103@4835L203:NetworkStatusBadges.kt#k9x8lb");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), color, $composer3, ($dirty & 14) | 432 | ($dirty & 7168), 0);
            SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            int $dirty3 = $dirty;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(name, SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(80), 1, (Object) null), color, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, PILL_LINE, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty3 >> 3) & 14) | 199728 | (($dirty3 >> 3) & 896), 3126, 119760);
            TextKt.Text--4IGK_g(" · " + state, (Modifier) null, color, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, PILL_LINE, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty3 >> 3) & 896) | 199680, 3078, 121810);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sessions.NetworkStatusBadgesKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return NetworkStatusBadgesKt.Pill_ww6aTOc$lambda$18(icon, name, state, color, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pill_ww6aTOc$lambda$16$lambda$15(String $name, String $state, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $name + ", " + $state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Pair<String, Color> tailscaleDisplay(NetworkStatusMonitor.TailscaleLevel level, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Pair<String, Color> pair;
        $composer.startReplaceGroup(-844047135);
        ComposerKt.sourceInformation($composer, "C(tailscaleDisplay)124@5494L11:NetworkStatusBadges.kt#k9x8lb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-844047135, $changed, -1, "com.openminis.app.ui.sessions.tailscaleDisplay (NetworkStatusBadges.kt:123)");
        }
        long secondary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(159252148);
                ComposerKt.sourceInformation($composer, "126@5586L50");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_connecting, $composer, 0), Color.box-impl(secondary));
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(159255343);
                ComposerKt.sourceInformation($composer, "127@5686L49");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_connected, $composer, 0), Color.box-impl(Green));
                $composer.endReplaceGroup();
                break;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                $composer.startReplaceGroup(159258449);
                ComposerKt.sourceInformation($composer, "128@5783L50");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_badge_unavailable, $composer, 0), Color.box-impl(Orange));
                $composer.endReplaceGroup();
                break;
            case 4:
                $composer.startReplaceGroup(159261684);
                ComposerKt.sourceInformation($composer, "129@5884L53");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_status_not_logged_in, $composer, 0), Color.box-impl(Orange));
                $composer.endReplaceGroup();
                break;
            case 5:
                $composer.startReplaceGroup(159265143);
                ComposerKt.sourceInformation($composer, "130@5992L56");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_badge_awaiting_approval, $composer, 0), Color.box-impl(Orange));
                $composer.endReplaceGroup();
                break;
            case 6:
                $composer.startReplaceGroup(159268560);
                ComposerKt.sourceInformation($composer, "131@6099L52");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_badge_not_connected, $composer, 0), Color.box-impl(Red));
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(159251051);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return pair;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Pair<String, Color> proxyDisplay(NetworkStatusMonitor.ProxyLevel level, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Pair<String, Color> pair;
        $composer.startReplaceGroup(378279777);
        ComposerKt.sourceInformation($composer, "C(proxyDisplay):NetworkStatusBadges.kt#k9x8lb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(378279777, $changed, -1, "com.openminis.app.ui.sessions.proxyDisplay (NetworkStatusBadges.kt:136)");
        }
        switch (WhenMappings.$EnumSwitchMapping$1[level.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-1860361158);
                ComposerKt.sourceInformation($composer, "137@6290L48");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_badge_available, $composer, 0), Color.box-impl(Green));
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-1860358397);
                ComposerKt.sourceInformation($composer, "138@6375L52,138@6445L11");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_diagnostics_running, $composer, 0), Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU()));
                $composer.endReplaceGroup();
                break;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                $composer.startReplaceGroup(-1860354310);
                ComposerKt.sourceInformation($composer, "139@6504L50");
                pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.network_badge_unavailable, $composer, 0), Color.box-impl(Red));
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-1860362275);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return pair;
    }
}
