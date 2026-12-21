package com.openminis.app.mikova.oauth;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.cap.web.WebToolKt;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotRadius;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.mibot.vault.Pkce;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.glass.FrostKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000b\u001aL\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0002¨\u0006\u0016²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"OAuthContainerScreen", "", "serviceId", "", "mode", "Lcom/openminis/app/mikova/oauth/OAuthMode;", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/mikova/oauth/OAuthMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FrostedUrlBar", ImagesContract.URL, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "captureCurrent", WebToolKt.WEB, "Landroid/webkit/WebView;", "ctx", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "setStatus", "Lkotlin/Function1;", "onDone", "app_githubDebug", "initialUrl", "verifier", "address", "typedUrl", NotificationCompat.CATEGORY_PROGRESS, "", NotificationCompat.CATEGORY_STATUS, "captured", "Lcom/openminis/app/mibot/vault/Pkce$Callback;", "webRef"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OAuthContainerScreenKt {

    /* JADX INFO: compiled from: OAuthContainerScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OAuthMode.values().length];
            try {
                iArr[OAuthMode.OAUTH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OAuthMode.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FrostedUrlBar$lambda$52(String str, int i, Composer composer, int i2) {
        FrostedUrlBar(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$48(String str, OAuthMode oAuthMode, Function0 function0, int i, Composer composer, int i2) {
        OAuthContainerScreen(str, oAuthMode, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:314:0x1294  */
    /* JADX WARN: Code duplicated, block: B:315:0x1296  */
    /* JADX WARN: Code duplicated, block: B:318:0x12a7  */
    /* JADX WARN: Code duplicated, block: B:319:0x12a9  */
    /* JADX WARN: Code duplicated, block: B:326:0x12db  */
    /* JADX WARN: Code duplicated, block: B:329:0x131d  */
    /* JADX WARN: Code duplicated, block: B:330:0x1322  */
    /* JADX WARN: Code duplicated, block: B:332:0x1326  */
    /* JADX WARN: Code duplicated, block: B:333:0x1329  */
    public static final void OAuthContainerScreen(final String serviceId, final OAuthMode mode, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        MutableState verifier$delegate;
        Function0<ComposeUiNode> function0;
        int i;
        String str;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        final MutableState typedUrl$delegate;
        final MutableState webRef$delegate;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Pair pair;
        Function0<ComposeUiNode> function4;
        Object value$iv;
        final OAuthMode oAuthMode;
        Function0<ComposeUiNode> function5;
        CompositionLocalMap localMap$iv$iv;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object value$iv2;
        String str2;
        WebView webViewOAuthContainerScreen$lambda$24;
        String url;
        boolean z3;
        Function0<ComposeUiNode> function6;
        Function0<ComposeUiNode> function7;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1217574461);
        ComposerKt.sourceInformation($composer3, "C(OAuthContainerScreen)P(2)81@3325L7,82@3349L24,83@3391L36,85@3516L22,86@3558L53,88@3635L59,89@3715L53,90@3788L31,91@3840L31,92@3892L30,93@3941L31,94@3993L79,95@4091L43,98@4215L613,98@4183L645,119@4905L866,119@4880L891,146@5830L6,146@5777L7530:OAuthContainerScreen.kt#xvqenq");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(serviceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(mode) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            mode = mode;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1217574461, $dirty2, -1, "com.openminis.app.mikova.oauth.OAuthContainerScreen (OAuthContainerScreen.kt:80)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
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
            $composer3.startReplaceGroup(-334876322);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = OAuthBroker.INSTANCE.shared(ctx);
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            final OAuthBroker broker = (OAuthBroker) it$iv;
            $composer3.endReplaceGroup();
            String connectedMsg = LangKt.t("连接成功", "Connected", $composer3, 54);
            $composer3.startReplaceGroup(-334870961);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = OAuthProviders.INSTANCE.get(serviceId);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            final OAuthProvider provider = (OAuthProvider) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334868491);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            boolean invalid$iv3 = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            final MutableState initialUrl$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334865937);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 14) == 4;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv4 = mutableStateMutableStateOf$default2;
            }
            MutableState verifier$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334863623);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState address$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334861959);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState mutableState = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334860296);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            }
            final MutableState progress$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334858727);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            final MutableState status$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334857015);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv8 = mutableStateMutableStateOf$default3;
            }
            final MutableState captured$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334853915);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            MutableState mutableState2 = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-334849377);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(provider) | (($dirty2 & 112) == 32) | $composer3.changedInstance(broker) | $composer3.changed(initialUrl$delegate) | $composer3.changed(verifier$delegate2);
            Object value$iv10 = $composer3.rememberedValue();
            if (invalid$iv5 || value$iv10 == Composer.INSTANCE.getEmpty()) {
                verifier$delegate = verifier$delegate2;
                value$iv10 = new OAuthContainerScreenKt$OAuthContainerScreen$1$1(mode, provider, broker, status$delegate, initialUrl$delegate, address$delegate, verifier$delegate, null);
                $composer3.updateRememberedValue(value$iv10);
            } else {
                verifier$delegate = verifier$delegate2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(serviceId, mode, (Function2) value$iv10, $composer3, ($dirty2 & 14) | ($dirty2 & 112));
            Pkce.Callback callbackOAuthContainerScreen$lambda$21 = OAuthContainerScreen$lambda$21(captured$delegate);
            $composer3.startReplaceGroup(-334827044);
            ComposerKt.sourceInformation($composer3, r15);
            MutableState verifier$delegate3 = verifier$delegate;
            boolean invalid$iv6 = $composer3.changed(provider) | $composer3.changedInstance(broker) | $composer3.changed(verifier$delegate3) | $composer3.changedInstance(ctx) | $composer3.changed(connectedMsg) | (($dirty2 & 896) == 256);
            Object value$iv11 = $composer3.rememberedValue();
            if (invalid$iv6 || value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new OAuthContainerScreenKt$OAuthContainerScreen$2$1(provider, broker, ctx, connectedMsg, onBack, captured$delegate, status$delegate, verifier$delegate3, null);
                $composer3.updateRememberedValue(value$iv11);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(callbackOAuthContainerScreen$lambda$21, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv11, $composer3, 0);
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MibotTokens.INSTANCE.m9796cardWaAFU9c($composer3, 6), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i3 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$OAuthContainerScreen_u24lambda_u2447 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1366501147, "C154@6179L1241,148@5926L1505,181@7485L793,200@8345L341,211@8725L984,233@9794L2986:OAuthContainerScreen.kt#xvqenq");
            switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
                case 1:
                    i = 54;
                    $composer3.startReplaceGroup(1366355012);
                    ComposerKt.sourceInformation($composer3, "150@6026L19");
                    String name = provider != null ? provider.getName() : null;
                    if (name == null) {
                        name = LangKt.t("OAuth", "OAuth", $composer3, 54);
                    }
                    $composer3.endReplaceGroup();
                    str = name;
                    break;
                case 2:
                    $composer3.startReplaceGroup(2122288342);
                    ComposerKt.sourceInformation($composer3, "151@6083L29");
                    i = 54;
                    String strT = LangKt.t("浏览器登录", "Browser sign-in", $composer3, 54);
                    $composer3.endReplaceGroup();
                    str = strT;
                    break;
                default:
                    $composer3.startReplaceGroup(2122284512);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            $composer2 = $composer3;
            MibotUiKt.MibotTopBar(str, onBack, ComposableLambdaKt.rememberComposableLambda(-816511847, true, new OAuthContainerScreenKt$OAuthContainerScreen$3$1(mode, provider, r2, broker, r14, connectedMsg, onBack, status$delegate), $composer3, i), $composer3, (($dirty2 >> 3) & 112) | 384, 0);
            Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotTokens.INSTANCE.m9810getScreenPaddingD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 23134967, "C:OAuthContainerScreen.kt#xvqenq");
            if (mode == OAuthMode.BROWSER) {
                $composer3.startReplaceGroup(23162897);
                ComposerKt.sourceInformation($composer3, "183@7625L569");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function6 = constructor3;
                    $composer3.createNode(function6);
                } else {
                    function6 = constructor3;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i7 = ((384 >> 6) & 112) | 6;
                RowScope $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2434_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1373124753, "C184@7699L155,187@7875L28,188@7936L13,188@7961L198,188@7924L252:OAuthContainerScreen.kt#xvqenq");
                Modifier modifier$iv4 = RowScope.weight$default($this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2434_u24lambda_u2433, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function7 = constructor4;
                    $composer3.createNode(function7);
                } else {
                    function7 = constructor4;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2140968347, "C185@7771L17,185@7790L14,185@7750L82:OAuthContainerScreen.kt#xvqenq");
                String strOAuthContainerScreen$lambda$12 = OAuthContainerScreen$lambda$12(mutableState);
                $composer3.startReplaceGroup(1177442759);
                ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
                Object value$iv12 = $composer3.rememberedValue();
                if (value$iv12 == Composer.INSTANCE.getEmpty()) {
                    typedUrl$delegate = mutableState;
                    value$iv12 = new Function1() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$34$lambda$33$lambda$30$lambda$29$lambda$28(typedUrl$delegate, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                } else {
                    typedUrl$delegate = mutableState;
                }
                $composer3.endReplaceGroup();
                MibotControlsKt.m9766GlassFieldllUQ5bY(strOAuthContainerScreen$lambda$12, (Function1) value$iv12, LangKt.t("网址", "URL", $composer3, 54), null, "https://…", false, false, 0, 0, null, $composer3, 24624, 1000);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                String strT2 = LangKt.t("前往", "Go", $composer3, 54);
                $composer3.startReplaceGroup(-1152664899);
                ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
                Object it$iv10 = $composer3.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    webRef$delegate = mutableState2;
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$34$lambda$33$lambda$32$lambda$31(typedUrl$delegate, webRef$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv13);
                    it$iv10 = value$iv13;
                } else {
                    webRef$delegate = mutableState2;
                }
                $composer3.endReplaceGroup();
                MibotUiKt.MibotButton(strT2, (Function0) it$iv10, null, false, false, true, $composer3, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                typedUrl$delegate = mutableState;
                webRef$delegate = mutableState2;
                $composer3.startReplaceGroup(23748084);
                ComposerKt.sourceInformation($composer3, "195@8232L22");
                FrostedUrlBar(OAuthContainerScreen$lambda$9(address$delegate), $composer3, 0);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv5 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(3)), MibotTokens.INSTANCE.m9810getScreenPaddingD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv5 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            final MutableState webRef$delegate2 = webRef$delegate;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor5;
                $composer3.createNode(function2);
            } else {
                function2 = constructor5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i11 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 23986568, "C206@8652L8,201@8449L227:OAuthContainerScreen.kt#xvqenq");
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, OAuthContainerScreen$lambda$15(progress$delegate) / 100.0f), Dp.m7946constructorimpl(3)), MibotRadius.INSTANCE.getPill()), MibotTokens.INSTANCE.m9795accentWaAFU9c($composer3, 6), null, 2, null), $composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv6 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotTokens.INSTANCE.m9810getScreenPaddingD9Ej5fM(), Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv6 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor6;
                $composer3.createNode(function3);
            } else {
                function3 = constructor6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i13 = ((390 >> 6) & 112) | 6;
            RowScope $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2436 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 24467068, "C221@9353L31,222@9397L28,227@9608L11,223@9438L261:OAuthContainerScreen.kt#xvqenq");
            Pkce.Callback callbackOAuthContainerScreen$lambda$22 = OAuthContainerScreen$lambda$21(captured$delegate);
            if ((callbackOAuthContainerScreen$lambda$22 != null ? callbackOAuthContainerScreen$lambda$22.getCode() : null) != null) {
                $composer3.startReplaceGroup(-1246135013);
                ComposerKt.sourceInformation($composer3, "216@8993L20");
                pair = TuplesKt.to(LangKt.t("已拦截", "Got code", $composer3, 54), ChipKind.OK);
                $composer3.endReplaceGroup();
            } else if (StringsKt.startsWith$default(OAuthContainerScreen$lambda$18(status$delegate), "已拦截", false, 2, (Object) null) || StringsKt.startsWith$default(OAuthContainerScreen$lambda$18(status$delegate), "已连接", false, 2, (Object) null) || StringsKt.startsWith$default(OAuthContainerScreen$lambda$18(status$delegate), "已捕获", false, 2, (Object) null)) {
                $composer3.startReplaceGroup(-1246130662);
                ComposerKt.sourceInformation($composer3, "217@9129L19");
                pair = TuplesKt.to(LangKt.t("进行中", "Working", $composer3, 54), ChipKind.OK);
                $composer3.endReplaceGroup();
            } else if (StringsKt.contains$default((CharSequence) OAuthContainerScreen$lambda$18(status$delegate), (CharSequence) "失败", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) OAuthContainerScreen$lambda$18(status$delegate), (CharSequence) "缺少", false, 2, (Object) null)) {
                $composer3.startReplaceGroup(-1246127432);
                ComposerKt.sourceInformation($composer3, "218@9230L16");
                pair = TuplesKt.to(LangKt.t("出错", "Error", $composer3, 54), ChipKind.ERR);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1246125601);
                ComposerKt.sourceInformation($composer3, "219@9287L19");
                pair = TuplesKt.to(LangKt.t("进行中", "Working", $composer3, 54), ChipKind.NEUTRAL);
                $composer3.endReplaceGroup();
            }
            String chipLabel = (String) pair.component1();
            ChipKind chipKind = (ChipKind) pair.component2();
            MibotUiKt.StatusChip(chipLabel, chipKind, $composer3, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            TextKt.m3225Text4IGK_g(OAuthContainerScreen$lambda$18(status$delegate), RowScope.weight$default($this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 6, 130032);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv7 = ColumnScope.weight$default($this$OAuthContainerScreen_u24lambda_u2447, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor7;
                $composer3.createNode(function4);
            } else {
                function4 = constructor7;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 25457921, "C235@9887L2612,283@12526L229,234@9848L2922:OAuthContainerScreen.kt#xvqenq");
            $composer3.startReplaceGroup(-1246103828);
            ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
            boolean invalid$iv7 = ((r11 & 112) == 32) | $composer2.changed(provider) | $composer2.changedInstance(broker);
            Object it$iv11 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$42$lambda$39$lambda$38(mode, provider, broker, captured$delegate, address$delegate, progress$delegate, webRef$delegate2, (Context) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv11;
            }
            Function1 function8 = (Function1) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1246021763);
            ComposerKt.sourceInformation($composer3, r13);
            boolean invalid$iv8 = $composer2.changed(initialUrl$delegate) | ((r11 & 112) == 32);
            Object it$iv12 = $composer3.rememberedValue();
            if (invalid$iv8 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                oAuthMode = mode;
                Object value$iv14 = new Function1() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$42$lambda$41$lambda$40(oAuthMode, initialUrl$delegate, (WebView) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv14);
                it$iv12 = value$iv14;
            } else {
                oAuthMode = mode;
            }
            $composer3.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function8, null, (Function1) it$iv12, $composer3, 0, 2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r14.endNode();
            ComposerKt.sourceInformationMarkerEnd(r14);
            ComposerKt.sourceInformationMarkerEnd(r14);
            ComposerKt.sourceInformationMarkerEnd(r14);
            $composer3.startReplaceGroup(2122505928);
            ComposerKt.sourceInformation($composer3, "294@12915L376");
            if (oAuthMode == OAuthMode.BROWSER) {
                Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotTokens.INSTANCE.m9810getScreenPaddingD9Ej5fM(), Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                int $changed$iv$iv8 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor8;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor8;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    localMap$iv$iv = localMap$iv$iv9;
                } else {
                    localMap$iv$iv = localMap$iv$iv9;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i17 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 28528657, "C296@13060L41,297@13133L74,295@13027L250:OAuthContainerScreen.kt#xvqenq");
                    String strT3 = LangKt.t("我已登录，捕获凭据", "I'm signed in — capture", $composer3, 54);
                    $composer3.startReplaceGroup(-1246002494);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
                    boolean zChangedInstance = $composer2.changedInstance(ctx);
                    if ((r11 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zChangedInstance2 = zChangedInstance | z | $composer2.changedInstance(scope);
                    if ((r11 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = zChangedInstance2 | z2;
                    value$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
                        str2 = null;
                        value$iv2 = new Function0() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44(ctx, serviceId, scope, onBack, webRef$delegate2, status$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        str2 = null;
                    }
                    Function0 function9 = (Function0) value$iv2;
                    r4.endReplaceGroup();
                    webViewOAuthContainerScreen$lambda$24 = OAuthContainerScreen$lambda$24(webRef$delegate2);
                    if (webViewOAuthContainerScreen$lambda$24 != null) {
                        url = webViewOAuthContainerScreen$lambda$24.getUrl();
                    } else {
                        url = str2;
                    }
                    if (url != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    MibotUiKt.MibotButton(strT3, function9, null, z3, false, false, r4, 0, 52);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash8);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i19 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 28528657, "C296@13060L41,297@13133L74,295@13027L250:OAuthContainerScreen.kt#xvqenq");
                String strT4 = LangKt.t("我已登录，捕获凭据", "I'm signed in — capture", $composer3, 54);
                $composer3.startReplaceGroup(-1246002494);
                ComposerKt.sourceInformation($composer3, "CC(remember):OAuthContainerScreen.kt#9igjgp");
                boolean zChangedInstance3 = $composer2.changedInstance(ctx);
                if ((r11 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance4 = zChangedInstance3 | z | $composer2.changedInstance(scope);
                if ((r11 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChangedInstance4 | z2;
                value$iv2 = $composer3.rememberedValue();
                if (invalid$iv) {
                    str2 = null;
                    value$iv2 = new Function0() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44(ctx, serviceId, scope, onBack, webRef$delegate2, status$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    str2 = null;
                    value$iv2 = new Function0() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44(ctx, serviceId, scope, onBack, webRef$delegate2, status$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                Function0 function10 = (Function0) value$iv2;
                r4.endReplaceGroup();
                webViewOAuthContainerScreen$lambda$24 = OAuthContainerScreen$lambda$24(webRef$delegate2);
                if (webViewOAuthContainerScreen$lambda$24 != null) {
                    url = webViewOAuthContainerScreen$lambda$24.getUrl();
                } else {
                    url = str2;
                }
                if (url != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                MibotUiKt.MibotButton(strT4, function10, null, z3, false, false, r4, 0, 52);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                $composer2 = $composer2;
                mode = oAuthMode;
            }
            $composer3.endReplaceGroup();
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OAuthContainerScreenKt.OAuthContainerScreen$lambda$48(serviceId, mode, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String OAuthContainerScreen$lambda$3(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAuthContainerScreen$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String OAuthContainerScreen$lambda$9(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String OAuthContainerScreen$lambda$12(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final int OAuthContainerScreen$lambda$15(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OAuthContainerScreen$lambda$16(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final String OAuthContainerScreen$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pkce.Callback OAuthContainerScreen$lambda$21(MutableState<Pkce.Callback> mutableState) {
        MutableState<Pkce.Callback> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final WebView OAuthContainerScreen$lambda$24(MutableState<WebView> mutableState) {
        MutableState<WebView> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$47$lambda$34$lambda$33$lambda$30$lambda$29$lambda$28(MutableState $typedUrl$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $typedUrl$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$47$lambda$34$lambda$33$lambda$32$lambda$31(MutableState $typedUrl$delegate, MutableState $webRef$delegate) {
        String u = StringsKt.trim((CharSequence) OAuthContainerScreen$lambda$12($typedUrl$delegate)).toString();
        String full = StringsKt.startsWith$default(u, ProxyConfig.MATCH_HTTP, false, 2, (Object) null) ? u : "https://" + u;
        WebView webViewOAuthContainerScreen$lambda$24 = OAuthContainerScreen$lambda$24($webRef$delegate);
        if (webViewOAuthContainerScreen$lambda$24 != null) {
            webViewOAuthContainerScreen$lambda$24.loadUrl(full);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView OAuthContainerScreen$lambda$47$lambda$42$lambda$39$lambda$38(final OAuthMode $mode, final OAuthProvider $provider, final OAuthBroker $broker, final MutableState $captured$delegate, final MutableState $address$delegate, final MutableState $progress$delegate, MutableState $webRef$delegate, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WebView $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437 = new WebView(context);
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.getSettings().setJavaScriptEnabled(true);
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.getSettings().setDomStorageEnabled(true);
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Mobile Safari/537.36");
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies($this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437, true);
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.setWebViewClient(new WebViewClient() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$3$5$1$1$1$1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                if ($mode == OAuthMode.OAUTH) {
                    OAuthProvider it = $provider;
                    Pkce.Callback cb = it != null ? $broker.matchCallback(it, url) : null;
                    if (cb != null) {
                        $captured$delegate.setValue(cb);
                        view.stopLoading();
                        return true;
                    }
                }
                $address$delegate.setValue(url);
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                if ($mode == OAuthMode.OAUTH) {
                    OAuthProvider it = $provider;
                    Pkce.Callback cb = it != null ? $broker.matchCallback(it, url) : null;
                    if (cb != null && OAuthContainerScreenKt.OAuthContainerScreen$lambda$21($captured$delegate) == null) {
                        $captured$delegate.setValue(cb);
                        view.stopLoading();
                    }
                }
                $address$delegate.setValue(url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                OAuthContainerScreenKt.OAuthContainerScreen$lambda$16($progress$delegate, 100);
                $address$delegate.setValue(url);
            }
        });
        $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437.setWebChromeClient(new WebChromeClient() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$3$5$1$1$1$2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                Intrinsics.checkNotNullParameter(view, "view");
                OAuthContainerScreenKt.OAuthContainerScreen$lambda$16($progress$delegate, newProgress);
            }
        });
        $webRef$delegate.setValue($this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437);
        return $this$OAuthContainerScreen_u24lambda_u2447_u24lambda_u2442_u24lambda_u2439_u24lambda_u2438_u24lambda_u2437;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$47$lambda$42$lambda$41$lambda$40(OAuthMode $mode, MutableState $initialUrl$delegate, WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String target = OAuthContainerScreen$lambda$3($initialUrl$delegate);
        if ($mode == OAuthMode.OAUTH && target != null && !Intrinsics.areEqual(view.getUrl(), target)) {
            view.loadUrl(target);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44(Context $ctx, String $serviceId, CoroutineScope $scope, Function0 $onBack, MutableState $webRef$delegate, final MutableState $status$delegate) {
        captureCurrent(OAuthContainerScreen$lambda$24($webRef$delegate), $ctx, $serviceId, $scope, new Function1() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthContainerScreenKt.OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43($status$delegate, (String) obj);
            }
        }, $onBack);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OAuthContainerScreen$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(MutableState $status$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $status$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final void FrostedUrlBar(final String url, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-2109350158);
        ComposerKt.sourceInformation($composer2, "C(FrostedUrlBar)311@13477L47,308@13414L600:OAuthContainerScreen.kt#xvqenq");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(url) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109350158, $dirty2, -1, "com.openminis.app.mikova.oauth.FrostedUrlBar (OAuthContainerScreen.kt:307)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(FrostKt.m11207frostedvM50KUM(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotRadius.INSTANCE.getRowShape(), null, false, Dp.m7946constructorimpl(1), null, 0L, $composer2, 24630, 54), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 976539402, "C314@13601L407:OAuthContainerScreen.kt#xvqenq");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            int $changed$iv$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, $changed$iv$iv2);
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 971040375, "C315@13732L9,315@13667L75,316@13755L28,320@13925L11,317@13796L202:OAuthContainerScreen.kt#xvqenq");
            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getLock(), null, MibotIcon.INSTANCE.m9778getSmallD9Ej5fM(), MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer2, 6), false, null, $composer2, 384, 50);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            String str = url;
            if (StringsKt.isBlank(str)) {
                str = ToolTextTail.ELLIPSIS;
            }
            TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3072, 122866);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OAuthContainerScreenKt.FrostedUrlBar$lambda$52(url, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void captureCurrent(WebView web, final Context ctx, final String serviceId, final CoroutineScope scope, final Function1<? super String, Unit> function1, final Function0<Unit> function0) {
        String url = web != null ? web.getUrl() : null;
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            function1.invoke("还没有可捕获的页面");
            return;
        }
        function1.invoke("正在捕获当前页凭据…");
        String cookie = CookieManager.getInstance().getCookie(url);
        if (cookie == null) {
            cookie = "";
        }
        final String cookie2 = cookie;
        final String str2 = url;
        web.evaluateJavascript("(function(){try{return JSON.stringify(window.localStorage)}catch(e){return '{}'}})()", new ValueCallback() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$$ExternalSyntheticLambda8
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                OAuthContainerScreenKt.captureCurrent$lambda$54(scope, ctx, str2, cookie2, serviceId, function1, function0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x003f  */
    public static final void captureCurrent$lambda$54(CoroutineScope $scope, Context $ctx, String $url, String $cookie, String $serviceId, Function1 $setStatus, Function0 $onDone, String raw) {
        Object objM13175constructorimpl;
        String strReplace$default;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (raw.length() >= 2) {
                Intrinsics.checkNotNull(raw);
                if (StringsKt.startsWith$default(raw, "\"", false, 2, (Object) null)) {
                    String strSubstring = raw.substring(1, raw.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    strReplace$default = StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\\"", "\"", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null);
                } else {
                    strReplace$default = raw;
                }
            } else {
                strReplace$default = raw;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(strReplace$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "{}";
        }
        String ls = (String) objM13175constructorimpl;
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OAuthContainerScreenKt$captureCurrent$1$1($ctx, $url, $cookie, ls, $serviceId, $setStatus, $onDone, null), 3, null);
    }
}
