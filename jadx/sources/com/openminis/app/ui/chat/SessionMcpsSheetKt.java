package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.R;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mcp.oauth.MCPOAuthStore;
import com.openminis.app.ui.components.DialogTextFieldKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SessionMcpsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0002\u0010\n\u001a$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u0005H\u0000\u001a\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0012H\u0000\u001a\u0015\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0015\u001a9\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0003¢\u0006\u0002\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001f\u001a\r\u0010 \u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010!\u001a\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005H\u0002\u001a\r\u0010&\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010!\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006'²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002"}, d2 = {"MCP_NOTE_TRUNC", "", "SessionMcpsSheet", "", "sessionId", "", "mcpRepository", "Lcom/openminis/app/data/repository/MCPRepository;", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/MCPRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "filterMcpServers", "", "Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;", "servers", SearchIntents.EXTRA_QUERY, "mcpSecretNames", "map", "", "SessionMcpDetail", "server", "(Lcom/openminis/app/data/repository/MCPRepository$MCPServerConfig;Landroidx/compose/runtime/Composer;I)V", "McpDetailRow", "label", "value", "monospace", "", "onLongClick", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "McpDetailText", "text", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "McpDetailDivider", "(Landroidx/compose/runtime/Composer;I)V", "copyMcpUrl", "context", "Landroid/content/Context;", ImagesContract.URL, "EmptyMcpsCard", "app_githubDebug", "searchQuery", "filteredServers", "detailId"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SessionMcpsSheetKt {
    private static final int MCP_NOTE_TRUNC = 200;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyMcpsCard$lambda$30(int i, Composer composer, int i2) {
        EmptyMcpsCard(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpDetailDivider$lambda$27(int i, Composer composer, int i2) {
        McpDetailDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpDetailRow$lambda$25(String str, String str2, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        McpDetailRow(str, str2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpDetailText$lambda$26(String str, boolean z, int i, int i2, Composer composer, int i3) {
        McpDetailText(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMcpDetail$lambda$21(MCPRepository.MCPServerConfig mCPServerConfig, int i, Composer composer, int i2) {
        SessionMcpDetail(mCPServerConfig, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionMcpsSheet$lambda$17(String str, MCPRepository mCPRepository, Function0 function0, int i, Composer composer, int i2) {
        SessionMcpsSheet(str, mCPRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [kotlin.jvm.functions.Function2] */
    public static final void SessionMcpsSheet(final String sessionId, final MCPRepository mcpRepository, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        MCPRepository.MCPServerConfig mCPServerConfig;
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mcpRepository, "mcpRepository");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1747301237);
        ComposerKt.sourceInformation($composer2, "C(SessionMcpsSheet)P(2)82@3832L16,88@4198L228,96@4451L31,97@4510L91,103@4743L21,104@4785L42,109@5069L47,109@5042L74,124@5563L125,140@6067L4694,120@5335L5426:SessionMcpsSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(sessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(mcpRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1747301237, $dirty2, -1, "com.openminis.app.ui.chat.SessionMcpsSheet (SessionMcpsSheet.kt:81)");
            }
            final State servers$delegate = SnapshotStateKt.collectAsState(mcpRepository.getServers(), null, $composer2, 0, 1);
            Object objSessionMcpsSheet$lambda$0 = SessionMcpsSheet$lambda$0(servers$delegate);
            $composer2.startReplaceGroup(-517953594);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(objSessionMcpsSheet$lambda$0);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                SnapshotStateMap $this$SessionMcpsSheet_u24lambda_u242_u24lambda_u241 = SnapshotStateKt.mutableStateMapOf();
                for (MCPRepository.MCPServerConfig server : SessionMcpsSheet$lambda$0(servers$delegate)) {
                    $this$SessionMcpsSheet_u24lambda_u242_u24lambda_u241.put(server.getId(), Boolean.valueOf(mcpRepository.isEnabledForSession(server.getId(), sessionId)));
                }
                $composer2.updateRememberedValue($this$SessionMcpsSheet_u24lambda_u242_u24lambda_u241);
                it$iv = $this$SessionMcpsSheet_u24lambda_u242_u24lambda_u241;
            }
            SnapshotStateMap overrides = (SnapshotStateMap) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-517945695);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv2 = objMutableStateOf$default;
            }
            final MutableState searchQuery$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            Object objSessionMcpsSheet$lambda$1 = SessionMcpsSheet$lambda$0(servers$delegate);
            $composer2.startReplaceGroup(-517943747);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(objSessionMcpsSheet$lambda$1);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionMcpsSheetKt.SessionMcpsSheet$lambda$7$lambda$6(servers$delegate, searchQuery$delegate);
                    }
                });
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            State filteredServers$delegate = (State) it$iv3;
            $composer2.endReplaceGroup();
            ScrollState listScroll = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            $composer2.startReplaceGroup(-517934996);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                it$iv4 = objMutableStateOf$default2;
            }
            final MutableState detailId$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            String id = SessionMcpsSheet$lambda$10(detailId$delegate);
            if (id != null) {
                int i = 0;
                Iterator it = SessionMcpsSheet$lambda$0(servers$delegate).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    MCPRepository.MCPServerConfig it2 = (MCPRepository.MCPServerConfig) next;
                    int i2 = i;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        obj = next;
                        break;
                    }
                    i = i2;
                }
                mCPServerConfig = (MCPRepository.MCPServerConfig) obj;
            } else {
                mCPServerConfig = null;
            }
            MCPRepository.MCPServerConfig detailServer = mCPServerConfig;
            boolean detailGone = SessionMcpsSheet$lambda$10(detailId$delegate) != null && detailServer == null;
            Boolean boolValueOf = Boolean.valueOf(detailGone);
            $composer2.startReplaceGroup(-517925903);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(detailGone);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                str = null;
                Object value$iv2 = (Function2) new SessionMcpsSheetKt$SessionMcpsSheet$1$1(detailGone, detailId$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv5 = value$iv2;
            } else {
                str = null;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer2, 0);
            String id2 = detailServer != null ? detailServer.getId() : str;
            $composer2.startReplaceGroup(-517916255);
            ComposerKt.sourceInformation($composer2, "121@5390L43");
            String strStringResource = id2 == null ? StringResources_androidKt.stringResource(R.string.session_mcps_title, $composer2, 0) : id2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-517904965);
            ComposerKt.sourceInformation($composer2, "131@5764L285");
            Object objRememberComposableLambda = detailServer == null ? str : ComposableLambdaKt.rememberComposableLambda(-1203873093, true, new AnonymousClass2(detailId$delegate), $composer2, 54);
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-517910017);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SessionMcpsSheetKt.SessionMcpsSheet$lambda$16$lambda$15(detailId$delegate));
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv6 = value$iv3;
            }
            $composer2.endReplaceGroup();
            StandardChatSheetKt.StandardChatSheet(strStringResource, onDismiss, objRememberComposableLambda, 0.0f, (Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(-1452281499, true, new AnonymousClass4(detailServer, listScroll, servers$delegate, searchQuery$delegate, filteredServers$delegate, overrides, mcpRepository, sessionId, detailId$delegate), $composer2, 54), $composer2, (($dirty2 >> 3) & 112) | 221184, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SessionMcpsSheetKt.SessionMcpsSheet$lambda$17(sessionId, mcpRepository, onDismiss, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MCPRepository.MCPServerConfig> SessionMcpsSheet$lambda$0(State<? extends List<MCPRepository.MCPServerConfig>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SessionMcpsSheet$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMcpsSheet$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MCPRepository.MCPServerConfig> SessionMcpsSheet$lambda$8(State<? extends List<MCPRepository.MCPServerConfig>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List SessionMcpsSheet$lambda$7$lambda$6(State $servers$delegate, MutableState $searchQuery$delegate) {
        return filterMcpServers(SessionMcpsSheet$lambda$0($servers$delegate), SessionMcpsSheet$lambda$4($searchQuery$delegate));
    }

    private static final String SessionMcpsSheet$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMcpsSheet$lambda$11(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMcpsSheet$setAll(SnapshotStateMap<String, Boolean> snapshotStateMap, MCPRepository $mcpRepository, String $sessionId, State<? extends List<MCPRepository.MCPServerConfig>> state, boolean enabled) {
        for (MCPRepository.MCPServerConfig server : SessionMcpsSheet$lambda$8(state)) {
            snapshotStateMap.put(server.getId(), Boolean.valueOf(enabled));
            $mcpRepository.setSessionOverride($sessionId, server.getId(), enabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SessionMcpsSheet$lambda$16$lambda$15(MutableState $detailId$delegate) {
        if (SessionMcpsSheet$lambda$10($detailId$delegate) == null) {
            return false;
        }
        $detailId$delegate.setValue(null);
        return true;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionMcpsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $detailId$delegate;

        AnonymousClass2(MutableState<String> mutableState) {
            this.$detailId$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $detailId$delegate) {
            SessionMcpsSheetKt.SessionMcpsSheet$lambda$11($detailId$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C132@5803L19,132@5782L253:SessionMcpsSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1203873093, $changed, -1, "com.openminis.app.ui.chat.SessionMcpsSheet.<anonymous> (SessionMcpsSheet.kt:132)");
            }
            $composer.startReplaceGroup(156929684);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            final MutableState<String> mutableState = this.$detailId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionMcpsSheetKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$SessionMcpsSheetKt.INSTANCE.m10618getLambda1$app_githubDebug(), $composer, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: SessionMcpsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $detailId$delegate;
        final /* synthetic */ MCPRepository.MCPServerConfig $detailServer;
        final /* synthetic */ State<List<MCPRepository.MCPServerConfig>> $filteredServers$delegate;
        final /* synthetic */ ScrollState $listScroll;
        final /* synthetic */ MCPRepository $mcpRepository;
        final /* synthetic */ SnapshotStateMap<String, Boolean> $overrides;
        final /* synthetic */ MutableState<String> $searchQuery$delegate;
        final /* synthetic */ State<List<MCPRepository.MCPServerConfig>> $servers$delegate;
        final /* synthetic */ String $sessionId;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(MCPRepository.MCPServerConfig mCPServerConfig, ScrollState scrollState, State<? extends List<MCPRepository.MCPServerConfig>> state, MutableState<String> mutableState, State<? extends List<MCPRepository.MCPServerConfig>> state2, SnapshotStateMap<String, Boolean> snapshotStateMap, MCPRepository mCPRepository, String str, MutableState<String> mutableState2) {
            this.$detailServer = mCPServerConfig;
            this.$listScroll = scrollState;
            this.$servers$delegate = state;
            this.$searchQuery$delegate = mutableState;
            this.$filteredServers$delegate = state2;
            this.$overrides = snapshotStateMap;
            this.$mcpRepository = mCPRepository;
            this.$sessionId = str;
            this.$detailId$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            ComposerKt.sourceInformation($composer, "C145@6203L4552:SessionMcpsSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1452281499, $changed, -1, "com.openminis.app.ui.chat.SessionMcpsSheet.<anonymous> (SessionMcpsSheet.kt:141)");
            }
            $composer.startReplaceGroup(156938550);
            ComposerKt.sourceInformation($composer, "142@6117L30");
            if (this.$detailServer != null) {
                SessionMcpsSheetKt.SessionMcpDetail(this.$detailServer, $composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$listScroll, false, null, false, 14, null);
            State<List<MCPRepository.MCPServerConfig>> state = this.$servers$delegate;
            final MutableState<String> mutableState = this.$searchQuery$delegate;
            final State<List<MCPRepository.MCPServerConfig>> state2 = this.$filteredServers$delegate;
            final SnapshotStateMap<String, Boolean> snapshotStateMap = this.$overrides;
            final MCPRepository mCPRepository = this.$mcpRepository;
            final String str = this.$sessionId;
            MutableState<String> mutableState2 = this.$detailId$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -671810927, "C:SessionMcpsSheet.kt#6dln9g");
            if (SessionMcpsSheetKt.SessionMcpsSheet$lambda$0(state).isEmpty()) {
                $composer.startReplaceGroup(-671923117);
                ComposerKt.sourceInformation($composer, "151@6384L15");
                SessionMcpsSheetKt.EmptyMcpsCard($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-671737892);
                ComposerKt.sourceInformation($composer, "156@6587L48,155@6531L20,153@6437L436,166@7073L1586,235@10680L51");
                String strSessionMcpsSheet$lambda$4 = SessionMcpsSheetKt.SessionMcpsSheet$lambda$4(mutableState);
                String strStringResource = StringResources_androidKt.stringResource(R.string.mcps_search_placeholder, $composer, 0);
                Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, Dp.m7946constructorimpl(12), 0.0f, 0.0f, 13, null);
                $composer.startReplaceGroup(-1822785004);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMcpsSheet.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SessionMcpsSheetKt.AnonymousClass4.invoke$lambda$7$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                DialogTextFieldKt.DialogTextField(strSessionMcpsSheet$lambda$4, (Function1) it$iv, modifierM839paddingqDBjuR0$default, strStringResource, false, true, false, false, 0, null, null, null, null, null, null, $composer, 197040, 0, 32720);
                Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(16), 0.0f, 0.0f, 13, null), Dp.m7946constructorimpl(32), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 10, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -2128509904, "C174@7410L44,174@7455L21,175@7524L10,176@7593L11,173@7373L375,180@7769L38,182@7879L16,181@7828L395,190@8295L17,189@8244L397:SessionMcpsSheet.kt#6dln9g");
                TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(StringResources_androidKt.stringResource(R.string.mcp_section_servers, $composer, 0), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, TextUnitKt.getSp(0.5d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 12779520, 0, 65370);
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                $composer.startReplaceGroup(901184655);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMcpsSheet.kt#9igjgp");
                boolean invalid$iv = $composer.changed(state2) | $composer.changed(snapshotStateMap) | $composer.changedInstance(mCPRepository) | $composer.changed(str);
                Object value$iv2 = $composer.rememberedValue();
                if (invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMcpsSheetKt.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$3$lambda$2(snapshotStateMap, mCPRepository, str, state2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) value$iv2, null, false, null, null, null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(0)), null, ComposableSingletons$SessionMcpsSheetKt.INSTANCE.m10619getLambda2$app_githubDebug(), $composer, 817889280, 382);
                $composer.startReplaceGroup(901197968);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionMcpsSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(state2) | $composer.changed(snapshotStateMap) | $composer.changedInstance(mCPRepository) | $composer.changed(str);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpsSheet$4$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SessionMcpsSheetKt.AnonymousClass4.invoke$lambda$7$lambda$6$lambda$5$lambda$4(snapshotStateMap, mCPRepository, str, state2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv2, null, false, null, null, null, null, PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(0)), null, ComposableSingletons$SessionMcpsSheetKt.INSTANCE.m10620getLambda3$app_githubDebug(), $composer, 817889280, 382);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (SessionMcpsSheetKt.SessionMcpsSheet$lambda$8(state2).isEmpty()) {
                    $composer.startReplaceGroup(-669586864);
                    ComposerKt.sourceInformation($composer, "201@8767L58,202@8873L10,203@8941L11,200@8730L426");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcps_search_no_match, new Object[]{SessionMcpsSheetKt.SessionMcpsSheet$lambda$4(mutableState)}, $composer, 0), PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(24)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-669087113);
                    ComposerKt.sourceInformation($composer, "210@9252L44,211@9320L1325,209@9202L1443");
                    SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.session_mcps_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(1390901123, true, new SessionMcpsSheetKt$SessionMcpsSheet$4$1$3(state2, mutableState2, snapshotStateMap, mCPRepository, str), $composer, 54), $composer, 3072, 5);
                    $composer.endReplaceGroup();
                }
                SpacerKt.Spacer(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), $composer, 6);
                $composer.endReplaceGroup();
            }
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
        public static final Unit invoke$lambda$7$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SessionMcpsSheetKt.SessionMcpsSheet$lambda$5($searchQuery$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(SnapshotStateMap $overrides, MCPRepository $mcpRepository, String $sessionId, State $filteredServers$delegate) {
            SessionMcpsSheetKt.SessionMcpsSheet$setAll($overrides, $mcpRepository, $sessionId, $filteredServers$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(SnapshotStateMap $overrides, MCPRepository $mcpRepository, String $sessionId, State $filteredServers$delegate) {
            SessionMcpsSheetKt.SessionMcpsSheet$setAll($overrides, $mcpRepository, $sessionId, $filteredServers$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    public static final List<MCPRepository.MCPServerConfig> filterMcpServers(List<MCPRepository.MCPServerConfig> servers, String query) {
        boolean z;
        Intrinsics.checkNotNullParameter(servers, "servers");
        Intrinsics.checkNotNullParameter(query, "query");
        String q = StringsKt.trim((CharSequence) query).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        if (q.length() == 0) {
            return servers;
        }
        List<MCPRepository.MCPServerConfig> $this$filter$iv = servers;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            MCPRepository.MCPServerConfig it = (MCPRepository.MCPServerConfig) element$iv$iv;
            String lowerCase = it.getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                z = true;
            } else {
                String note = it.getNote();
                if (note == null) {
                    note = "";
                }
                String lowerCase2 = note.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public static final List<String> mcpSecretNames(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return CollectionsKt.sorted(map.keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionMcpDetail(final MCPRepository.MCPServerConfig server, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-1257976122);
        ComposerKt.sourceInformation($composer2, "C(SessionMcpDetail)260@11570L7,261@11615L7,262@11644L148,268@11888L21,265@11797L3549:SessionMcpsSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(server) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1257976122, $dirty, -1, "com.openminis.app.ui.chat.SessionMcpDetail (SessionMcpsSheet.kt:259)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            HapticFeedback haptic = (HapticFeedback) objConsume2;
            String id = server.getId();
            MCPOAuthConfig oauth = server.getOauth();
            $composer2.startReplaceGroup(-1690258245);
            ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(id) | $composer2.changed(oauth);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = Boolean.valueOf(server.getOauth() != null && MCPOAuthStore.INSTANCE.isAuthorized(context, server.getId()));
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            boolean authorized = ((Boolean) it$iv).booleanValue();
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -479253815, "C270@11944L2096,270@11928L2112,344@15289L51:SessionMcpsSheet.kt#6dln9g");
            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(660642476, true, new SessionMcpsSheetKt$SessionMcpDetail$1$1(server, authorized, haptic, context), $composer2, 54), $composer2, 3072, 7);
            String note = server.getNote();
            String string = note != null ? StringsKt.trim((CharSequence) note).toString() : null;
            if (string == null) {
                string = "";
            }
            final String note2 = string;
            $composer2.startReplaceGroup(-1539414221);
            ComposerKt.sourceInformation($composer2, "318@14161L48,318@14211L51,318@14136L126");
            if (note2.length() > 0) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.session_mcp_detail_note, $composer2, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1354415089, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpDetail$1$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer3, "C319@14229L19:SessionMcpsSheet.kt#6dln9g");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1354415089, $changed2, -1, "com.openminis.app.ui.chat.SessionMcpDetail.<anonymous>.<anonymous> (SessionMcpsSheet.kt:319)");
                            }
                            SessionMcpsSheetKt.McpDetailText(note2, false, $composer3, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 3072, 6);
            }
            $composer2.endReplaceGroup();
            final List<String> listMcpSecretNames = mcpSecretNames(server.getHeaders());
            final List<String> listMcpSecretNames2 = mcpSecretNames(server.getEnv());
            $composer2.startReplaceGroup(-1539404887);
            ComposerKt.sourceInformation($composer2, "326@14458L51,326@14511L95,326@14433L173");
            if (!listMcpSecretNames.isEmpty()) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.session_mcp_detail_headers, $composer2, 0), null, null, ComposableLambdaKt.rememberComposableLambda(968243354, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpDetail$1$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer3, "C327@14529L63:SessionMcpsSheet.kt#6dln9g");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(968243354, $changed2, -1, "com.openminis.app.ui.chat.SessionMcpDetail.<anonymous>.<anonymous> (SessionMcpsSheet.kt:327)");
                            }
                            SessionMcpsSheetKt.McpDetailText(CollectionsKt.joinToString$default(listMcpSecretNames, StringUtils.LF, null, null, 0, null, null, 62, null), true, $composer3, 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 3072, 6);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1539397345);
            ComposerKt.sourceInformation($composer2, "331@14691L47,331@14740L92,331@14666L166");
            if (!listMcpSecretNames2.isEmpty()) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.session_mcp_detail_env, $composer2, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1640824007, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$SessionMcpDetail$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope SettingsSection, Composer $composer3, int $changed2) {
                        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer3, "C332@14758L60:SessionMcpsSheet.kt#6dln9g");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1640824007, $changed2, -1, "com.openminis.app.ui.chat.SessionMcpDetail.<anonymous>.<anonymous> (SessionMcpsSheet.kt:332)");
                            }
                            SessionMcpsSheetKt.McpDetailText(CollectionsKt.joinToString$default(listMcpSecretNames2, StringUtils.LF, null, null, 0, null, null, 62, null), true, $composer3, 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, 3072, 6);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1539389901);
            ComposerKt.sourceInformation($composer2, "337@14949L57,338@15046L10,339@15106L11,336@14920L350");
            if (!listMcpSecretNames.isEmpty() || !listMcpSecretNames2.isEmpty()) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_mcp_detail_values_hidden, $composer2, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(32), 0.0f, 8, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 6, 64504);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), $composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMcpsSheetKt.SessionMcpDetail$lambda$21(server, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpDetailRow(final String label, final String value, boolean monospace, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<Unit> function1;
        Modifier.Companion companionM310combinedClickablehoGz1lA;
        Function0<ComposeUiNode> function2;
        boolean monospace2;
        Function0<Unit> function3;
        Composer $composer2 = $composer.startRestartGroup(1305047541);
        ComposerKt.sourceInformation($composer2, "C(McpDetailRow)P(!1,3)357@15631L1091:SessionMcpsSheet.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = monospace;
        } else if (($changed & 384) == 0) {
            z = monospace;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = monospace;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            monospace2 = z;
            function3 = function1;
        } else {
            final boolean monospace3 = i2 != 0 ? false : z;
            Function0<Unit> function4 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1305047541, $dirty, -1, "com.openminis.app.ui.chat.McpDetailRow (SessionMcpsSheet.kt:356)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-756296485);
            ComposerKt.sourceInformation($composer2, "362@15814L2");
            if (function4 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceGroup(-756293981);
                ComposerKt.sourceInformation($composer2, "CC(remember):SessionMcpsSheet.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                companionM310combinedClickablehoGz1lA = ClickableKt.m310combinedClickablehoGz1lA(companion, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function4, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) it$iv);
            } else {
                companionM310combinedClickablehoGz1lA = Modifier.INSTANCE;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default.then(companionM310combinedClickablehoGz1lA), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -371207585, "C371@16067L10,372@16123L11,369@16008L154,374@16171L40,375@16255L316:SessionMcpsSheet.kt#6dln9g");
            TextKt.m3225Text4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, $dirty & 14, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer2, 6);
            final Function2 text = ComposableLambdaKt.rememberComposableLambda(118596472, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$McpDetailRow$2$text$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    TextStyle textStyleM7406copyp1EtxEg;
                    ComposerKt.sourceInformation($composer3, "C*378@16336L10,381@16525L11,376@16269L292:SessionMcpsSheet.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(118596472, $changed2, -1, "com.openminis.app.ui.chat.McpDetailRow.<anonymous>.<anonymous> (SessionMcpsSheet.kt:376)");
                        }
                        TextStyle it = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                        if (monospace3) {
                            textStyleM7406copyp1EtxEg = it.m7406copyp1EtxEg((16777183 & 1) != 0 ? it.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? it.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? it.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? it.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? it.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? it.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? it.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? it.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? it.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? it.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? it.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? it.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? it.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? it.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? it.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? it.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? it.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? it.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? it.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? it.platformStyle : null, (16777183 & 1048576) != 0 ? it.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? it.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? it.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? it.paragraphStyle.getTextMotion() : null);
                        } else {
                            textStyleM7406copyp1EtxEg = it;
                        }
                        TextKt.m3225Text4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 0, 0, 65530);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54);
            if (function4 != null) {
                $composer2.startReplaceGroup(-1813069114);
                ComposerKt.sourceInformation($composer2, "385@16675L6");
                text.invoke($composer2, 6);
            } else {
                $composer2.startReplaceGroup(-1813068707);
                ComposerKt.sourceInformation($composer2, "385@16706L10,385@16687L29");
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(319955736, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$McpDetailRow$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C385@16708L6:SessionMcpsSheet.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(319955736, $changed2, -1, "com.openminis.app.ui.chat.McpDetailRow.<anonymous>.<anonymous> (SessionMcpsSheet.kt:385)");
                        }
                        text.invoke($composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, 48, 1);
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
            monospace2 = monospace3;
            function3 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = monospace2;
            final Function0<Unit> function5 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMcpsSheetKt.McpDetailRow$lambda$25(label, value, z2, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpDetailText(final String text, final boolean monospace, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(83475511);
        ComposerKt.sourceInformation($composer2, "C(McpDetailText)P(1)391@16831L411,391@16812L430:SessionMcpsSheet.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(monospace) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                monospace = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(83475511, $dirty, -1, "com.openminis.app.ui.chat.McpDetailText (SessionMcpsSheet.kt:390)");
            }
            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(2134357300, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt.McpDetailText.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    TextStyle textStyleM7406copyp1EtxEg;
                    ComposerKt.sourceInformation($composer3, "C*394@16899L10,397@17076L11,392@16841L395:SessionMcpsSheet.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2134357300, $changed2, -1, "com.openminis.app.ui.chat.McpDetailText.<anonymous> (SessionMcpsSheet.kt:392)");
                    }
                    TextStyle it = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                    if (monospace) {
                        textStyleM7406copyp1EtxEg = it.m7406copyp1EtxEg((16777183 & 1) != 0 ? it.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? it.spanStyle.getFontSize() : TextUnitKt.getSp(13), (16777183 & 4) != 0 ? it.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? it.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? it.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? it.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? it.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? it.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? it.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? it.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? it.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? it.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? it.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? it.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? it.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? it.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? it.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? it.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? it.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? it.platformStyle : null, (16777183 & 1048576) != 0 ? it.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? it.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? it.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? it.paragraphStyle.getTextMotion() : null);
                    } else {
                        textStyleM7406copyp1EtxEg = it;
                    }
                    TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 48, 0, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMcpsSheetKt.McpDetailText$lambda$26(text, monospace, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpDetailDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(178802584);
        ComposerKt.sourceInformation($composer2, "C(McpDetailDivider)412@17471L11,407@17295L229:SessionMcpsSheet.kt#6dln9g");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(178802584, $changed, -1, "com.openminis.app.ui.chat.McpDetailDivider (SessionMcpsSheet.kt:406)");
            }
            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, Dp.m7946constructorimpl(14), 0.0f, 10, null), Dp.m7946constructorimpl((float) 0.5d));
            long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f), null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMcpsSheetKt.McpDetailDivider$lambda$27($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyMcpUrl(Context context, String url) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboard = (ClipboardManager) systemService;
        clipboard.setPrimaryClip(ClipData.newPlainText(ImagesContract.URL, url));
        Toast.makeText(context, context.getString(R.string.session_mcp_url_copied), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyMcpsCard(Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-2048825716);
        ComposerKt.sourceInformation($composer2, "C(EmptyMcpsCard)425@17968L1151:SessionMcpsSheet.kt#6dln9g");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2048825716, $changed, -1, "com.openminis.app.ui.chat.EmptyMcpsCard (SessionMcpsSheet.kt:424)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(20), 0.0f, 0.0f, 13, null), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1443199936, "C431@18121L992:SessionMcpsSheet.kt#6dln9g");
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 363866997, "C442@18564L11,438@18387L239,445@18661L49,446@18750L10,447@18811L11,444@18639L215,450@18889L52,451@18981L10,452@19041L11,449@18867L236:SessionMcpsSheet.kt#6dln9g");
            ImageVector extension = ExtensionKt.getExtension(Icons.Outlined.INSTANCE);
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36));
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            IconKt.m2682Iconww6aTOc(extension, (String) null, modifierM887size3ABfNKs, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.3f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer2, 432, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.session_mcps_empty_title, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
            String strStringResource = StringResources_androidKt.stringResource(R.string.session_mcps_empty_subtitle, $composer2, 0);
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SessionMcpsSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionMcpsSheetKt.EmptyMcpsCard$lambda$30($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
