package com.openminis.app.mikova.wallet;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentRequestCard.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000b\u001a\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"PaymentRequestCard", "", "request", "Lcom/openminis/app/mikova/wallet/PaymentRequest;", "queue", "Lcom/openminis/app/mibot/queue/TaskRunQueue;", "modifier", "Landroidx/compose/ui/Modifier;", "onSettled", "Lkotlin/Function1;", "Lcom/openminis/app/mibot/queue/TaskRun;", "(Lcom/openminis/app/mikova/wallet/PaymentRequest;Lcom/openminis/app/mibot/queue/TaskRunQueue;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "formatCents", "", "cents", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PaymentRequestCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentRequestCard$lambda$2(PaymentRequest paymentRequest, TaskRunQueue taskRunQueue, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        PaymentRequestCard(paymentRequest, taskRunQueue, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentRequestCard$lambda$1$lambda$0(TaskRun it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.wallet.PaymentRequestCardKt$PaymentRequestCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentRequestCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<TaskRun, Unit> $onSettled;
        final /* synthetic */ TaskRunQueue $queue;
        final /* synthetic */ PaymentRequest $request;

        AnonymousClass2(PaymentRequest paymentRequest, Function1<? super TaskRun, Unit> function1, TaskRunQueue taskRunQueue) {
            this.$request = paymentRequest;
            this.$onSettled = function1;
            this.$queue = taskRunQueue;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Object value$iv;
            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C83@2746L649,92@3404L37,93@3567L11,93@3450L139,94@3598L29,95@3740L11,95@3636L126,96@3771L37,98@3835L181,100@4120L11,97@3817L342,102@4168L37,103@4214L609:PaymentRequestCard.kt#ix59k6");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1930372999, $changed, -1, "com.openminis.app.mikova.wallet.PaymentRequestCard.<anonymous> (PaymentRequestCard.kt:83)");
                }
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                PaymentRequest paymentRequest = this.$request;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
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
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1114429088, "C84@2905L11,84@2837L80,85@2930L36,86@2979L345,90@3348L21,90@3337L48:PaymentRequestCard.kt#ix59k6");
                MibotIconsKt.Glyph-1WOgKVk(LineIcons.INSTANCE.getBell(), (Modifier) null, MibotIcon.INSTANCE.getStandard-D9Ej5fM(), MibotTokens.INSTANCE.warnColor-WaAFU9c($composer, 6), false, (String) null, $composer, 384, 50);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.getS-D9Ej5fM()), $composer, 6);
                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -881572952, "C87@3030L28,87@3138L11,87@3025L135,88@3182L45,88@3281L11,88@3177L133:PaymentRequestCard.kt#ix59k6");
                TextKt.Text--4IGK_g(LangKt.t("支付请求", "Payment request", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                TextKt.Text--4IGK_g(LangKt.t("来自 " + paymentRequest + ".from", "from " + paymentRequest.getFrom(), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                MibotUiKt.StatusChip(LangKt.t("只问不付", "Ask-only", $composer, 54), ChipKind.WARN, $composer, 48);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.getM-D9Ej5fM()), $composer, 6);
                TextKt.Text--4IGK_g(PaymentRequestCardKt.formatCents(this.$request.getAmountCents()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getHero-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                TextKt.Text--4IGK_g(this.$request.getPurpose(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getBody-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getBodyLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.getM-D9Ej5fM()), $composer, 6);
                TextKt.Text--4IGK_g(LangKt.t("不会代付：确认后仍需你在微信/支付 App 里自己完成这笔付款，AI 只放行任务。", "AI never pays: after you confirm, you still make the payment yourself in WeChat/pay app; AI only releases the task.", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.getM-D9Ej5fM()), $composer, 6);
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                final Function1<TaskRun, Unit> function1 = this.$onSettled;
                final PaymentRequest paymentRequest2 = this.$request;
                final TaskRunQueue taskRunQueue = this.$queue;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv3 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((6 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1115837976, "C105@4293L17,106@4338L74,104@4257L248,110@4518L36,112@4603L46,113@4677L73,111@4567L246:PaymentRequestCard.kt#ix59k6");
                String strT = LangKt.t("拒绝", "Reject", $composer, 54);
                $composer.startReplaceGroup(1837112201);
                ComposerKt.sourceInformation($composer, "CC(remember):PaymentRequestCard.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changed(paymentRequest2) | $composer.changedInstance(taskRunQueue);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.mikova.wallet.PaymentRequestCardKt$PaymentRequestCard$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return PaymentRequestCardKt.AnonymousClass2.invoke$lambda$6$lambda$3$lambda$2(function1, paymentRequest2, taskRunQueue);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT, (Function0) value$iv, RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), false, true, false, $composer, 24576, 40);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, MibotSpace.INSTANCE.getM-D9Ej5fM()), $composer, 6);
                String strT2 = LangKt.t("确认（我本人在微信里付）", "Confirm (I'll pay myself)", $composer, 54);
                $composer.startReplaceGroup(1837123048);
                ComposerKt.sourceInformation($composer, "CC(remember):PaymentRequestCard.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(function1) | $composer.changed(paymentRequest2) | $composer.changedInstance(taskRunQueue);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.wallet.PaymentRequestCardKt$PaymentRequestCard$2$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return PaymentRequestCardKt.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4(function1, paymentRequest2, taskRunQueue);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotButton(strT2, (Function0) it$iv2, RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), false, false, false, $composer, 0, 56);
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
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(Function1 $onSettled, PaymentRequest $request, TaskRunQueue $queue) {
            $onSettled.invoke(PaymentGuard.INSTANCE.settle($request.getRunId(), $queue, false));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(Function1 $onSettled, PaymentRequest $request, TaskRunQueue $queue) {
            $onSettled.invoke(PaymentGuard.INSTANCE.settle($request.getRunId(), $queue, true));
            return Unit.INSTANCE;
        }
    }

    public static final void PaymentRequestCard(final PaymentRequest request, final TaskRunQueue queue, Modifier modifier, Function1<? super TaskRun, Unit> function1, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function1<? super TaskRun, Unit> function2;
        Function1<? super TaskRun, Unit> function3;
        Modifier modifier3;
        Function1<? super TaskRun, Unit> function4;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(queue, "queue");
        Composer $composer2 = $composer.startRestartGroup(1243469948);
        ComposerKt.sourceInformation($composer2, "C(PaymentRequestCard)P(3,2)80@2693L2,82@2736L2093,82@2705L2124:PaymentRequestCard.kt#ix59k6");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(request) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(queue) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function2 = function1;
        } else if (($changed & 3072) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function4 = function2;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (i3 != 0) {
                $composer2.startReplaceGroup(-1943928029);
                ComposerKt.sourceInformation($composer2, "CC(remember):PaymentRequestCard.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.mikova.wallet.PaymentRequestCardKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return PaymentRequestCardKt.PaymentRequestCard$lambda$1$lambda$0((TaskRun) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function3 = (Function1) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1243469948, $dirty, -1, "com.openminis.app.mikova.wallet.PaymentRequestCard (PaymentRequestCard.kt:81)");
            }
            MibotUiKt.MibotCard(modifier4, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(-1930372999, true, new AnonymousClass2(request, function3, queue), $composer2, 54), $composer2, (($dirty >> 6) & 14) | 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            function4 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Function1<? super TaskRun, Unit> function5 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.wallet.PaymentRequestCardKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return PaymentRequestCardKt.PaymentRequestCard$lambda$2(request, queue, modifier5, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String formatCents(long cents) {
        String str = String.format(Locale.CHINA, "¥%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(cents / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
