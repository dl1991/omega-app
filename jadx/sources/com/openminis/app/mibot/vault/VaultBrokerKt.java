package com.openminis.app.mibot.vault;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VaultBroker.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003²\u0006\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"VaultConfirmHost", "", "(Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "req", "Lcom/openminis/app/mibot/vault/VaultConfirmBus$Request;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VaultBrokerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VaultConfirmHost$lambda$1(int i, Composer composer, int i2) {
        VaultConfirmHost(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VaultConfirmHost$lambda$5(int i, Composer composer, int i2) {
        VaultConfirmHost(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void VaultConfirmHost(Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1780220992);
        ComposerKt.sourceInformation($composer3, "C(VaultConfirmHost)64@2620L16,*66@2724L7,68@2830L28,71@2989L344,80@3359L373,69@2876L51,70@2944L19,67@2790L949:VaultBroker.kt#dw0oft");
        if ($changed != 0 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1780220992, $changed, -1, "com.openminis.app.mibot.vault.VaultConfirmHost (VaultBroker.kt:63)");
            }
            boolean z = false;
            State req$delegate = SnapshotStateKt.collectAsState(VaultConfirmBus.INSTANCE.getPending(), (CoroutineContext) null, $composer3, 0, 1);
            final VaultConfirmBus.Request r = VaultConfirmHost$lambda$0(req$delegate);
            if (r == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return VaultBrokerKt.VaultConfirmHost$lambda$1($changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LocaleList it = ((Configuration) objConsume).getLocales();
            if (!it.isEmpty() && Intrinsics.areEqual(it.get(0).getLanguage(), "zh")) {
                z = true;
            }
            boolean zh = z;
            $composer3.startReplaceGroup(-731359289);
            ComposerKt.sourceInformation($composer3, "CC(remember):VaultBroker.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(r);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return VaultBrokerKt.VaultConfirmHost$lambda$4$lambda$3(r);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv, ComposableLambdaKt.rememberComposableLambda(1666015368, true, new AnonymousClass2(r, zh), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1597911030, true, new AnonymousClass3(r, zh), $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-566870132, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt.VaultConfirmHost.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C69@2878L47:VaultBroker.kt#dw0oft");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-566870132, $changed2, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous> (VaultBroker.kt:69)");
                    }
                    TextKt.Text--4IGK_g(r.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 196608, 0, 131038);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-51349683, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt.VaultConfirmHost.5
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C70@2946L15:VaultBroker.kt#dw0oft");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-51349683, $changed2, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous> (VaultBroker.kt:70)");
                    }
                    TextKt.Text--4IGK_g(r.getMessage(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return VaultBrokerKt.VaultConfirmHost$lambda$5($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final VaultConfirmBus.Request VaultConfirmHost$lambda$0(State<VaultConfirmBus.Request> state) {
        Object thisObj$iv = state.getValue();
        return (VaultConfirmBus.Request) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VaultConfirmHost$lambda$4$lambda$3(VaultConfirmBus.Request $r) {
        $r.getAnswer().complete(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$2, reason: invalid class name */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ VaultConfirmBus.Request $r;
        final /* synthetic */ boolean $zh;

        AnonymousClass2(VaultConfirmBus.Request request, boolean z) {
            this.$r = request;
            this.$zh = z;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VaultConfirmBus.Request $r) {
            $r.getAnswer().complete(true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C72@3024L27,72@3053L270,72@3003L320:VaultBroker.kt#dw0oft");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1666015368, $changed, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous> (VaultBroker.kt:72)");
            }
            $composer.startReplaceGroup(684796293);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultBroker.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$r);
            final VaultConfirmBus.Request request = this.$r;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return VaultBrokerKt.AnonymousClass2.invoke$lambda$1$lambda$0(request);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final boolean z = this.$zh;
            final VaultConfirmBus.Request request2 = this.$r;
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1159303995, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt.VaultConfirmHost.2.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope $this$TextButton, Composer $composer2, int $changed2) {
                    long j;
                    Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
                    ComposerKt.sourceInformation($composer2, "C73@3071L238:VaultBroker.kt#dw0oft");
                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1159303995, $changed2, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous>.<anonymous> (VaultBroker.kt:73)");
                        }
                        String str = z ? "允许" : "Allow";
                        if (request2.getDanger()) {
                            $composer2.startReplaceGroup(602714478);
                            ComposerKt.sourceInformation($composer2, "75@3180L11");
                            j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU();
                        } else {
                            $composer2.startReplaceGroup(602715664);
                            ComposerKt.sourceInformation($composer2, "75@3217L11");
                            j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                        }
                        $composer2.endReplaceGroup();
                        TextKt.Text--4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 196608, 0, 131034);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$3, reason: invalid class name */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ VaultConfirmBus.Request $r;
        final /* synthetic */ boolean $zh;

        AnonymousClass3(VaultConfirmBus.Request request, boolean z) {
            this.$r = request;
            this.$zh = z;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C81@3408L314:VaultBroker.kt#dw0oft");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1597911030, $changed, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous> (VaultBroker.kt:81)");
            }
            final VaultConfirmBus.Request request = this.$r;
            final boolean z = this.$zh;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1504524196, "C82@3451L28,82@3481L34,82@3430L85:VaultBroker.kt#dw0oft");
            $composer.startReplaceGroup(602722789);
            ComposerKt.sourceInformation($composer, "CC(remember):VaultBroker.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(request);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return VaultBrokerKt.AnonymousClass3.invoke$lambda$4$lambda$1$lambda$0(request);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1828347925, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$3$1$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope $this$TextButton, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
                    ComposerKt.sourceInformation($composer2, "C82@3483L30:VaultBroker.kt#dw0oft");
                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1828347925, $changed2, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous>.<anonymous>.<anonymous> (VaultBroker.kt:82)");
                    }
                    TextKt.Text--4IGK_g(z ? "拒绝" : "Deny", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 805306368, 510);
            $composer.startReplaceGroup(602725529);
            ComposerKt.sourceInformation($composer, "84@3594L50,84@3646L44,84@3573L117");
            if (request.getOfferAlways()) {
                $composer.startReplaceGroup(602727387);
                ComposerKt.sourceInformation($composer, "CC(remember):VaultBroker.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(request);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$3$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return VaultBrokerKt.AnonymousClass3.invoke$lambda$4$lambda$3$lambda$2(request);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) it$iv2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-254765626, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.vault.VaultBrokerKt$VaultConfirmHost$3$1$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$TextButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
                        ComposerKt.sourceInformation($composer2, "C84@3648L40:VaultBroker.kt#dw0oft");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-254765626, $changed2, -1, "com.openminis.app.mibot.vault.VaultConfirmHost.<anonymous>.<anonymous>.<anonymous> (VaultBroker.kt:84)");
                        }
                        TextKt.Text--4IGK_g(z ? "始终允许" : "Always allow", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 805306368, 510);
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(VaultConfirmBus.Request $r) {
            $r.getAnswer().complete(false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(VaultConfirmBus.Request $r) {
            $r.setAlwaysPicked(true);
            $r.getAnswer().complete(true);
            return Unit.INSTANCE;
        }
    }
}
